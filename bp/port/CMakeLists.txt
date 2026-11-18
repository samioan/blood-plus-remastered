cmake_minimum_required(VERSION 3.20)
project(bloodplus VERSION 0.1.0 LANGUAGES CXX)

# Where the launcher looks for updates (GitHub releases). Everything else, the targets, tests and
# package layout, is the kit's (kit/cmake/j2me_port.cmake), with names from ../../port.json.
set(GAME_UPDATE_OWNER "samioan" CACHE STRING "GitHub owner to check for updates")
set(GAME_UPDATE_REPO "blood-plus-remastered" CACHE STRING "GitHub repo to check for updates")
include(../../kit/cmake/j2me_port.cmake)
add_j2me_port()
