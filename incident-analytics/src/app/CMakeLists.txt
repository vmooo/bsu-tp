# Application entry point; wires together UI, data and reporting layers.
add_executable(incident_analytics main.cpp)

target_link_libraries(incident_analytics
    PRIVATE
        ui
        data
        reports
        Qt6::Widgets
        Qt6::Core
)