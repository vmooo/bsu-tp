# Domain layer: metric calculations (MTTR, repeat incidents, critical ratio).
# Depends only on Qt6::Core so it can be unit-tested without a GUI.
add_library(core STATIC
    src/MetricsCalculator.cpp
    src/Incident.cpp
)

target_include_directories(core
    PUBLIC
        $<BUILD_INTERFACE:${CMAKE_CURRENT_SOURCE_DIR}/include>
        $<INSTALL_INTERFACE:include>
)

target_link_libraries(core
    PUBLIC
        Qt6::Core
)

# Strict warnings
if(MSVC)
    target_compile_options(core PRIVATE /W4)
else()
    target_compile_options(core PRIVATE -Wall -Wextra -pedantic)
endif()