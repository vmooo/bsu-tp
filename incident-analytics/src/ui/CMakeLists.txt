# Presentation layer: Qt Widgets UI (main window, dashboard, filter dialog).
add_library(ui STATIC
    src/MainWindow.cpp
    src/DashboardWidget.cpp
    src/FilterDialog.cpp
)

target_include_directories(ui
    PUBLIC
        $<BUILD_INTERFACE:${CMAKE_CURRENT_SOURCE_DIR}/include>
)

target_link_libraries(ui
    PUBLIC
        core
        Qt6::Widgets
        Qt6::Charts
        Qt6::Core
)