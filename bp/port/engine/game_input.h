// Blood+'s desktop controls for kit/host/host_win32.cpp, which includes this inside its anonymous
// namespace after PadButton: the actions (the four directions first, and ActPause, the one action
// Esc may be rebound to), their settings names and menu labels, default bindings, the phone key each
// sends, and the F1 help text.
//
// From the game's own help (RP54, the Sony Ericsson X1 text): 4/A and 6/D run, 2/W jumps (twice for a
// double jump, at a ledge to climb), 8/S blocks and opens trunks and switches, 5 attacks (combos when
// pressed rapidly), Q activates Bloodlust when its meter is full, P pauses. On the X1 the game maps Q
// to the left softkey (-6) and P to the right softkey (-7) (s's key table); the right softkey pauses in
// gameplay (state 6 -> 7, checked on the native engine). The arrow keys send the phone's d-pad codes,
// which the game reads like 2/4/6/8.
#pragma once

enum Action { ActUp, ActDown, ActLeft, ActRight, ActFire, ActAlt, ActStar, ActPound, ActConfirm, ActPause, ActBack, ActSoftLeft, ActCount };
constexpr int kFirstButtonAction = ActFire; // gamepad-bindable actions start here (the d-pad and stick always steer)
const char* const kActionNames[ActCount] = {"jump", "block", "left", "right", "attack", "bloodlust", "star", "pound", "confirm",
                                            "pause", "back", "left_softkey"};
const char* const kActionLabels[ActCount] = {"JUMP / UP", "BLOCK / DOWN", "LEFT", "RIGHT", "ATTACK", "BLOODLUST", "KEY *", "KEY #",
                                             "CONFIRM / JUMP", "PAUSE", "BACK", "LEFT SOFTKEY"};

inline void gameDefaultBindings(std::vector<int> (&keys)[ActCount], unsigned (&pad)[ActCount]) {
    keys[ActUp] = {VK_UP, 'W'};
    keys[ActDown] = {VK_DOWN, 'S'};
    keys[ActLeft] = {VK_LEFT, 'A'};
    keys[ActRight] = {VK_RIGHT, 'D'};
    keys[ActFire] = {VK_SPACE, 'J', VK_CONTROL};
    keys[ActAlt] = {'Q', 'K'};
    keys[ActStar] = {};  // numpad * (the host's phone keypad)
    keys[ActPound] = {}; // numpad /
    keys[ActConfirm] = {VK_RETURN};
    keys[ActPause] = {VK_ESCAPE, 'P'};
    keys[ActBack] = {VK_BACK};
    keys[ActSoftLeft] = {VK_TAB};
    pad[ActFire] = PadX | PadRT;
    pad[ActAlt] = PadY | PadLT;
    pad[ActConfirm] = PadA;
    pad[ActBack] = PadB;
    pad[ActPause] = PadStart;
    pad[ActSoftLeft] = PadBack;
}

// Desktop action -> phone key, depending on what the game is showing (ctx = gameapi::inputContext():
// 0 menus, 1 gameplay; engine_glue.cpp decides). The same keys work in both; the softkeys are the
// menus' OK/back and, in gameplay, Bloodlust (left) and pause (right). Confirm (Enter, pad A, the
// bottom face button) is OK in menus and jumps in gameplay, so the pad plays like a console game:
// A jumps, X attacks.
inline int gameKeyFor(Action a, int ctx) {
    switch (a) {
        case ActUp: return gameapi::KeyUp;
        case ActDown: return gameapi::KeyDown;
        case ActLeft: return gameapi::KeyLeft;
        case ActRight: return gameapi::KeyRight;
        case ActFire: return gameapi::KeyFire;
        case ActAlt: return gameapi::KeySoftLeft;
        case ActStar: return gameapi::KeyStar;
        case ActPound: return gameapi::KeyPound;
        case ActConfirm: return ctx == 1 ? gameapi::KeyUp : gameapi::KeyFire;
        case ActPause: return gameapi::KeySoftRight;
        case ActBack: return gameapi::KeySoftRight;
        case ActSoftLeft: return gameapi::KeySoftLeft;
        default: return 0;
    }
}

constexpr const char* kControlsHelp =
    "Run: Left/Right or A/D   Jump: Up / W (twice: double jump)   Block, open: Down / S\n"
    "Attack: Space / J / Ctrl   Bloodlust: Q   Pause: Esc / P   Menus: Enter OK (in play: jump), Backspace back\n"
    "Softkeys: Tab left, Esc right   Phone keypad: 0-9\n"
    "Gamepad: A jump (menus: OK), X / RT attack, Y / LT Bloodlust, B back, Start pause, Back left softkey\n";
