# Data-access layer: repository implementations for SQLite and PostgreSQL.
add_library(data STATIC
    src/SqliteIncidentRepository.cpp
    src/PostgresIncidentRepository.cpp
)

target_include_directories(data
    PUBLIC
        $<BUILD_INTERFACE:${CMAKE_CURRENT_SOURCE_DIR}/include>
)

target_link_libraries(data
    PUBLIC
        core
        Qt6::Sql
        Qt6::Core
    PRIVATE
        # Qt SQL driver plugins; linked explicitly for clarity.
        Qt6::QSQLiteDriverPlugin
        Qt6::QPSQLDriverPlugin
)