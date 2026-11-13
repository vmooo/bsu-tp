#pragma once

#include "data/IIncidentRepository.h"

namespace data {

class PostgresIncidentRepository : public IIncidentRepository {
public:
    PostgresIncidentRepository() = default;
};

} // namespace data
