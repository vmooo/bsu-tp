#include "data/SqliteIncidentRepository.h"

#include <gtest/gtest.h>

TEST(SqliteIncidentRepositoryTest, CanBeConstructed) {
    const data::SqliteIncidentRepository repository;
    SUCCEED();
}
