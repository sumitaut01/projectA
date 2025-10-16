#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(pwd)"
CORE_DIR="${ROOT_DIR}/automation-core"
CLIENT_DIR="${ROOT_DIR}/projectA-tests"

CORE_GROUP="com.framework"
CORE_ARTIFACT="automation-core"
CORE_VERSION="1.0.0"

echo "1) Building automation-core..."
cd "${CORE_DIR}"
mvn clean install -DskipTests

echo "2) Building projectA-tests (will resolve local core jar)..."
cd "${CLIENT_DIR}"
mvn -B -DskipTests clean package

echo "3) Done. To run tests:"
echo "   cd ${CLIENT_DIR}"
echo "   mvn test -Denv=qa -Dbrowser=chrome"
