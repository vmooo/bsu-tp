#pragma once

#include "data/IIncidentRepository.h"

namespace data {

class SqliteIncidentRepository : public IIncidentRepository {
public:
    SqliteIncidentRepository() = default;
};

} // namespace data
