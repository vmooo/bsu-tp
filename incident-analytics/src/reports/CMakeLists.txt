# Reporting layer: report generation via KD Reports / Qt PrintSupport.
add_library(reports STATIC
    src/ReportGenerator.cpp
    src/DailyReport.cpp
)

target_include_directories(reports
    PUBLIC
        $<BUILD_INTERFACE:${CMAKE_CURRENT_SOURCE_DIR}/include>
)

target_link_libraries(reports
    PUBLIC
        core
        Qt6::Core
        Qt6::PrintSupport
        KDReports::KDReports   # Target provided by FetchContent
)