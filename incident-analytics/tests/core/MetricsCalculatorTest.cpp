#include "core/MetricsCalculator.h"

#include <gtest/gtest.h>

TEST(MetricsCalculatorTest, CanBeConstructed) {
    const core::MetricsCalculator calculator;
    SUCCEED();
}
