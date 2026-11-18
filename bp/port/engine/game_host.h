// Blood+'s identity for the kit's host, checker and launcher (kit/host/host_util.h includes this):
// the supported JAR, what the MIDlet and handset report, the original screen and the files the engine
// opens. Free of <windows.h> and of generated headers.
#pragma once
#include <string>
#include <vector>

namespace gameapi {
// The original handset's screen; the port widens it.
constexpr int kBaseWidth = 800, kBaseHeight = 480;
} // namespace gameapi

namespace j2mehost {

// Blood+ 1.0.0, 800x480 (glu_bloodplus_sonye_x1_de_en_es_fr_it_pt_v1_0_0_full.jar).
constexpr const char* kExpectedJarSha256 = "9a625bba321b982d2bf1ca76466d3ef114f737e44ef942a540755bc0dd7ef941";
constexpr const char* kExpectedJarName = "Blood+ (glu_bloodplus_sonye_x1_de_en_es_fr_it_pt_v1_0_0_full.jar)";
constexpr const wchar_t* kTitle = L"Blood+";
constexpr const wchar_t* kUserFolder = L"BloodPlus";              // %LOCALAPPDATA%\<this>: save and settings
constexpr const wchar_t* kWindowClass = L"BloodPlusWindow";
constexpr const wchar_t* kDevDataDir = L"bp\\extracted";        // tried upwards from the exe in a checkout
constexpr const char* kCheckDataDir = "bp/extracted";           // the checker's default --data
constexpr const char* kSaveRecord = "1";                          // the record store --save-in/--save-out use (s: RecordStore "1")
// What the MIDlet and the handset report (manifest values; the platform the game expects).
constexpr const char* kMidletVersion = "1.0.0";
constexpr const char* kMidletName = "Blood+";
constexpr const char* kPlatform = "";                  // the game never reads microedition.platform
// The JAR's manifest (+ Glu-Wap-Type 0, which Glu's JAD gave: no WAP, demo or upsell): what MIDlet.getAppProperty returns, null for other keys (tools/scenarios.py
// gives the oracle the same table).
inline const char* appProperty(const std::string& key) {
    static const char* const kManifest[][2] = {{"Manifest-Version", "1.0"}, {"MIDlet-1", "Blood+, /i.png, GameMIDletBLOOD"}, {"Created-By", "1.3.1 (Sun Microsystems Inc.)"}, {"MIDlet-Name", "Blood+"}, {"MIDlet-Version", "1.0.0"}, {"MIDlet-Vendor", "Glu Mobile"}, {"MIDlet-Icon", "/i.png"}, {"MicroEdition-Configuration", "CLDC-1.0"}, {"MicroEdition-Profile", "MIDP-2.0"}, {"MIDlet-Delete-Confirm", "More free games on dedomil.net"}, {"MIDlet-Description", "Visit dedomil.net for more games!"}, {"MIDlet-Info-URL", "http://dedomil.net"}, {"Glu-Wap-Type", "0"}};
    for (const auto& kv : kManifest) if (key == kv[0]) return kv[1];
    return nullptr;
}

// Display: s.run() sleeps to 20 ms per frame (s.i = 20).
constexpr int kNativeFps = 50;
constexpr int kStartWidth = 854;                              // the first window's width (auto mode)
constexpr int kWidthChoices[] = {0, 800, 854, 1120};
constexpr const char* kWidthHelp = "800 = original, 854 = 16:9, 1120 = 21:9.";
constexpr const wchar_t* kWidthHelpW = L"800, 854, 1120 or auto";

// Files the engine opens, used to validate a data directory: r.a(int) loads "/RP" + n on demand, so
// every RP file; n also loads /dual.png and /brand0.png (i.png is only the MIDlet icon).
inline const std::vector<std::string>& requiredDataFiles() {
    static const std::vector<std::string> files{"RP1", "RP10", "RP11", "RP12", "RP13", "RP14", "RP15", "RP16", "RP17", "RP18", "RP19", "RP2", "RP20", "RP21", "RP22", "RP23", "RP24", "RP25", "RP26", "RP27", "RP28", "RP29", "RP3", "RP30", "RP4", "RP41", "RP42", "RP43", "RP44", "RP45", "RP46", "RP47", "RP48", "RP49", "RP5", "RP50", "RP51", "RP52", "RP54", "RP55", "dual.png", "brand0.png"};
    return files;
}

} // namespace j2mehost
