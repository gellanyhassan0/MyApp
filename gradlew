#!/bin/sh
# Lightweight Gradle wrapper bootstrap. Downloads the Gradle distribution declared by this project.
set -eu

APP_HOME=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
PROPERTIES="$APP_HOME/gradle/wrapper/gradle-wrapper.properties"
DIST_URL=$(sed -n 's/^distributionUrl=//p' "$PROPERTIES" | sed 's/\\:/:/g' | sed 's/\\=/=/g')
DIST_NAME=${DIST_URL##*/}
GRADLE_VERSION=${DIST_NAME#gradle-}
GRADLE_VERSION=${GRADLE_VERSION%-bin.zip}
CACHE_ROOT=${GRADLE_USER_HOME:-"$HOME/.gradle"}/wrapper/dists/myapp-gradle-$GRADLE_VERSION
GRADLE="$CACHE_ROOT/gradle-$GRADLE_VERSION/bin/gradle"

if [ ! -x "$GRADLE" ]; then
    mkdir -p "$CACHE_ROOT"
    ZIP="$CACHE_ROOT/$DIST_NAME"
    if [ ! -f "$ZIP" ]; then
        echo "Downloading Gradle $GRADLE_VERSION..."
        if command -v curl >/dev/null 2>&1; then
            curl -fL "$DIST_URL" -o "$ZIP"
        elif command -v wget >/dev/null 2>&1; then
            wget -O "$ZIP" "$DIST_URL"
        else
            echo "Install curl or wget to download Gradle." >&2
            exit 1
        fi
    fi
    unzip -q -o "$ZIP" -d "$CACHE_ROOT"
fi
exec "$GRADLE" -p "$APP_HOME" "$@"
