# Incident Analytics

Analytics and reporting system for tracking critical errors in an
enterprise computer network. Implements the SRS defined in
`ТП-лаб-4-Михолап.pdf` (IEEE Std 830-1998 style).

## Tech stack

- **Language:** C++17
- **Framework:** Qt 6 (Core, Widgets, Sql, Charts, PrintSupport)
- **Build system:** CMake 3.16+
- **Dependency manager:** Conan 2
- **Database:** SQLite (embedded) / PostgreSQL (server)
- **Reports:** KD Reports
- **Tests:** Google Test (via CTest)

## Prerequisites

Install the following tools before building:

- CMake **3.16+**
- Conan **2.x** (`pip install "conan>=2.0"`)
- A C++17 compiler (GCC 9+, Clang 10+, or MSVC 2019+)
- Git (required to fetch KD Reports)
- A working Qt 6 build is provided by Conan — no system Qt is needed

## Project layout

```
incident-analytics/
├── CMakeLists.txt # Root build script (Conan + subprojects)
├── conanfile.txt # Third-party dependencies
├── src/
│ ├── core/ # Domain logic (metrics: MTTR, repeat incidents, ratios)
│ ├── data/ # Repository implementations (SQLite / PostgreSQL)
│ ├── reports/ # Report generation (KD Reports / QPrinter)
│ ├── ui/ # Qt Widgets UI (dashboard, filters, main window)
│ └── app/ # main.cpp — application entry point
└── tests/ # Google Test suites
```

## Build instructions

### 1. Install dependencies with Conan

Conan 2 uses an explicit output folder. Run from the repository root:

```bash
conan install . --output-folder=build --build=missing
```

### 2. Configure the project with CMake

```bash
cmake -B build -S . -DCMAKE_BUILD_TYPE=Release
```

### 3. Build

```bash
cmake --build build --parallel
```

### 4. Run tests

```bash
ctest --test-dir build --output-on-failure
```