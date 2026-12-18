#!/bin/bash

if [ "$1" = "test" ]; then
  command[0]="run"
  command[1]="-DslackLogLevel=debug"
else
  command[0]="run"
fi

for i in $(grep -v '^#' .env) ; do
    export "${i?}"
done

./gradlew "${command[@]}"