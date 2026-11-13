# Unit tests for the domain layer.
add_executable(core_tests
    core/MetricsCalculatorTest.cpp
)
target_link_libraries(core_tests PRIVATE core GTest::gtest_main)
include(GoogleTest)
gtest_discover_tests(core_tests)

# Unit tests for the data-access layer.
add_executable(data_tests
    data/SqliteRepositoryTest.cpp
)
target_link_libraries(data_tests PRIVATE data GTest::gtest_main)
gtest_discover_tests(data_tests)