"""The oracle's scenarios for Blood+ (`j2pk oracle`, `j2pk verify`).

SYS_PROPS are what the original class files see (oracle.sys.* = System.getProperty, oracle.prop.* =
the manifest); scenario(seed, ticks) is the scripted input, the same for both sides.
"""
import random

from j2pk.script import DOWN, FIRE, LEFT, NUM, RIGHT, SOFT_L, SOFT_R, UP, mash, tap

# The JAR's manifest, as game_host.h's appProperty table (keep the two the same).
MANIFEST = {"Manifest-Version": "1.0", "MIDlet-1": "Blood+, /i.png, GameMIDletBLOOD", "Created-By": "1.3.1 (Sun Microsystems Inc.)", "MIDlet-Name": "Blood+", "MIDlet-Version": "1.0.0", "MIDlet-Vendor": "Glu Mobile", "MIDlet-Icon": "/i.png", "MicroEdition-Configuration": "CLDC-1.0", "MicroEdition-Profile": "MIDP-2.0", "MIDlet-Delete-Confirm": "More free games on dedomil.net", "MIDlet-Description": "Visit dedomil.net for more games!", "MIDlet-Info-URL": "http://dedomil.net",
            "Glu-Wap-Type": "0"}  # from Glu's JAD (not in the JAR): no WAP, demo or upsell
SYS_PROPS = {"oracle.sys.microedition.platform": "", **{"oracle.prop." + k: v for k, v in MANIFEST.items()},
             "oracle.width": "800", "oracle.height": "480"}


DEFAULT_TICKS = 4000  # boot reaches gameplay (state 6) by about tick 1340 on the seeds without soft keys


def boot(events, start):
    """Splash, language and title screens: FIRE every 20 ticks (states 4, 21, 3, 8, 1, 12, 5, then
    13, the story screen, and 6, gameplay). Returns the next free tick."""
    t = start
    for _ in range(10):
        tap(events, t, FIRE)
        t += 20
    return t + 20


def scenario(seed, ticks):
    rng = random.Random(seed)
    events = []
    t = boot(events, 150)
    move = [LEFT, RIGHT, RIGHT, UP, DOWN, FIRE, FIRE, NUM[0], NUM[5]]
    if seed % 3 == 0:
        move += [SOFT_L, SOFT_R]   # menus
    mash(events, rng, t, ticks, move)
    return events
