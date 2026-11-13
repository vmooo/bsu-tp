cmake_minimum_required(VERSION 3.16...3.28)
project(IncidentAnalytics
    VERSION 1.0.0
    DESCRIPTION "Analytics and reporting system for critical network incidents"
    LANGUAGES CXX
)

# ── C++17 standard ─────────────────────────────────────────────────────────
set(CMAKE_CXX_STANDARD 17)
set(CMAKE_CXX_STANDARD_REQUIRED ON)
set(CMAKE_CXX_EXTENSIONS OFF)

# ── Conan 2 integration ────────────────────────────────────────────────────
# `conan install` generates conan_toolchain.cmake and *-config.cmake files
# inside the build output folder (see README for the exact command).
list(APPEND CMAKE_PREFIX_PATH "${CMAKE_BINARY_DIR}")
include(${CMAKE_BINARY_DIR}/conan_toolchain.cmake OPTIONAL RESULT_VARIABLE _conan_toolchain)

if(NOT _conan_toolchain)
    message(FATAL_ERROR
        "conan_toolchain.cmake was not found. Run:\n"
        "  conan install . --output-folder=build --build=missing\n"
        "  cmake -B build -S . -DCMAKE_BUILD_TYPE=Release"
    )
endif()

# ── Qt code generation (moc, uic, rcc) ────────────────────────────────────
set(CMAKE_AUTOMOC ON)
set(CMAKE_AUTOUIC ON)
set(CMAKE_AUTORCC ON)

# ── Package lookup ────────────────────────────────────────────────────────
find_package(Qt6 REQUIRED COMPONENTS Core Widgets Sql Charts PrintSupport)
find_package(GTest REQUIRED)

# ── KD Reports (not available in Conan Center) ────────────────────────────
# Fetch it from the upstream repository. Override the tag if needed.
include(FetchContent)
FetchContent_Declare(
    KDReports
    GIT_REPOSITORY https://github.com/KDAB/KDReports.git
    GIT_TAG        v2.3.0
    GIT_SHALLOW    TRUE
)
set(KDREPORTS_BUILD_TESTS    OFF CACHE BOOL "" FORCE)
set(KDREPORTS_BUILD_EXAMPLES OFF CACHE BOOL "" FORCE)
FetchContent_MakeAvailable(KDReports)

# ── Subdirectories ────────────────────────────────────────────────────────
add_subdirectory(src/core)
add_subdirectory(src/data)
add_subdirectory(src/reports)
add_subdirectory(src/ui)
add_subdirectory(src/app)

# ── Tests ─────────────────────────────────────────────────────────────────
enable_testing()
add_subdirectory(tests)