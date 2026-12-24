#!/bin/sh

set -eu

echo "Validating build environment"

echo "Checking Java..."
java -version

echo "Checking Git..."
git --version

echo "Checking Maven Wrapper..."
test -f ./mvnw

echo "Checking disk space..."
df -h .

echo "Environment validation successful"