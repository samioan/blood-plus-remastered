cmake_minimum_required(VERSION 3.20)
project(bloodplus VERSION 0.1.0 LANGUAGES CXX)

# Where the launcher looks for updates (GitHub releases). Everything else, the targets, tests and
# package layout, is the kit's (kit/cmake/j2me_port.cmake), with names from ../../port.json.
set(GAME_UPDATE_OWNER "samioan" CACHE STRING "GitHub owner to check for updates")
set(GAME_UPDATE_REPO "blood-plus-remastered" CACHE STRING "GitHub repo to check for updates")
include(../../kit/cmake/j2me_port.cmake)
add_j2me_port()

# bloodplus.exe (the game) and BloodPlus.exe (the launcher) are one file name on Windows: linked into
# the same folder, one overwrites the other. The game goes to bin/, as in the package, where the
# launcher looks first.
set_target_properties(j2me_game PROPERTIES RUNTIME_OUTPUT_DIRECTORY "${CMAKE_BINARY_DIR}/bin")
