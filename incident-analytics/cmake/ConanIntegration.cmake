macro(incident_analytics_require_package package_name)
    find_package(${package_name} CONFIG REQUIRED)
endmacro()
