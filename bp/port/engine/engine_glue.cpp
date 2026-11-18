// Connects the generated engine (game_gen.h) to the host-facing API (engine_api.h). This is the only
// hand-written file that sees the game's own identifiers; the schedule, clock and screen are the
// kit's (kit/host/engine_sched.h), the class list, Runnable dispatch and state fingerprint are
// generated from port.json (gen/game_port.h).
//
// The game runs on its own thread (the canvas's run()), scheduled as a fiber on the game clock;
// other threads it starts get one slice per tick (Threads::Services, port.json oracle.threads).
// Blood+: one thread, the canvas's run() (s.run), started from showNotify. Each pass handles
// input, runs the game (n.m) and repaints; it sleeps to 20 ms per frame (s.i = 20) and steps the
// world by the measured time (s.c, at most 200 ms), so a tick is one frame. Sound is MIDI (RP55).
// State n.k: 4 splash, 21 language, 3/8/1/12/5 menus, 13 story screen, 6 gameplay, 7 paused.
#include "engine_api.h"
#include "engine_sched.h"
#include "game_gen.h"
#include "game_port.h"

namespace j2me {
namespace {
gameapi::Options g_options;
bool g_quit = false;
bool g_started = false;
Ref<PortMidlet> g_midlet;

// The canvas: what startApp set current.
PortCanvas* canvas() { return jinstanceof<PortCanvas>(Display::shown) ? jcast<Ref<PortCanvas>>(Display::shown).get() : nullptr; }
}

int hostCanvasWidth() { return gameapi::kBaseWidth; }
int hostCanvasHeight() { return gameapi::kBaseHeight; }
void hostQuit() { g_quit = true; }

} // namespace j2me

namespace gameapi {
using namespace j2me;

void configure(const Options& options) {
    // The layout width (tools/port_java/PortConfig): read when the game starts; a change while it
    // runs (the window resized in auto mode) re-runs the game's own layout (n.f).
    const bool widthChanged = g_started && PortConfig::screenWidth != options.screenWidth;
    PortConfig::screenWidth = options.screenWidth;
    if (widthChanged) PortConfig::widthChanged();
    PortConfig::smooth = options.interpolation; // label draws for the in-between frames
    sched::setInterpolation(options.interpolation);
    const bool menu = g_started ? g_options.optionsMenu : options.optionsMenu;
    g_options = options;
    g_options.optionsMenu = menu;
}

void start(std::int64_t randomSeed, bool) {
    if (g_started) return;
    g_started = true;
    // The game draws its text with its own bitmap fonts (s.a_ALj); the system font (Font.getFont(0, 0, 0))
    // only sizes a fallback. Sizes for the X1's 800x480 screen.
    fontConfigure(16, 20, 24, "Tahoma");
    sched::Config config;
    config.threads = sched::Threads::Services;
    config.canvas = [] { return static_cast<Canvas*>(canvas()); };
    config.run = portRun;
    config.isGameThread = [](const Ref<Object>& r) { return jinstanceof<PortCanvas>(r); };
    config.recordPaint = [] { return inGameplay(); };
    sched::install(config);
    sched::setInterpolation(g_options.interpolation);
    portClinitAll();
    PortConfig::screenWidth = g_options.screenWidth; // after the class initializers reset it
    PortConfig::smooth = g_options.interpolation;
    PortConfig::desktop = g_options.optionsMenu; // the PC options entry (never in the oracle's runs)
    sched::ensureScreen(g_options.screenWidth, kBaseHeight);
    (void)randomSeed; // the game seeds java.util.Random from the (deterministic) game clock
    g_midlet = jnew<PortMidlet>();
    try {
        g_midlet->startApp(); // creates the canvas, starts the game thread, setCurrent
        if (kShowNotifyAtStart)
            if (PortCanvas* c = canvas()) c->showNotify(); // setCurrent shows it (port.json oracle.show_notify)
    } catch (JavaThrow& e) {
        hostLog("startApp: " + jutf8(e.ex->toString()));
    }
    sched::startGameFiber();
}

void tick() {
    if (!g_started || g_quit) return;
    sched::ensureScreen(g_options.screenWidth, kBaseHeight);
    if (!sched::runTick()) g_quit = true;
}

bool renderInterpolated(double alpha) { return g_started && sched::renderInterpolated(alpha); }
Frame frame() { return sched::frame(); }

void keyPressed(int key) {
    if (PortCanvas* c = g_started ? canvas() : nullptr) sched::deliver("keyPressed", [&] { c->keyPressed(key); });
}
void keyReleased(int key) {
    if (PortCanvas* c = g_started ? canvas() : nullptr) sched::deliver("keyReleased", [&] { c->keyReleased(key); });
}
void hideNotify() { if (PortCanvas* c = g_started ? canvas() : nullptr) { try { c->hideNotify(); } catch (JavaThrow&) {} } }
void showNotify() { if (PortCanvas* c = g_started ? canvas() : nullptr) { try { c->showNotify(); } catch (JavaThrow&) {} } }
bool finished() { return g_quit; }

void shutdown() {
    if (!g_started || g_quit || g_midlet == nullptr) return;
    try {
        g_midlet->destroyApp(true);
    } catch (JavaThrow&) {
    }
}

double tickSeconds() { return sched::tickSeconds(); }

int gameState() { return g_started ? portState() : -1; } // port.json oracle.state (gen/game_port.h)
int levelIndex() { return -1; }
bool inGameplay() { return g_started && portState() == 6; } // 6: playing (7 is the pause menu)
int inputContext() { return inGameplay() ? 1 : 0; }

std::uint64_t stateHash() {
    StateSink sink;
    portCapture(sink, canvas());
    return sink.hash;
}

void dumpState(std::vector<std::string>& lines) {
    StateSink sink;
    sink.lines = &lines;
    portCapture(sink, canvas());
}

std::string describeState() {
    if (!g_started) return "not started";
    return "state=" + std::to_string(gameState()) + " clock=" + std::to_string(sched::clock() - sched::kClockStart);
}

std::string fontMetrics() { return j2me::fontMetrics(); }

} // namespace gameapi
