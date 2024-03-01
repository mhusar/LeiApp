#!/bin/bash

readarray -d '' UTF8_PROPERTIES < <(find src/main/resources -name '*.utf8.properties' -print0)
readarray -d '' XML_PROPERTIES < <(find src/main/resources -name '*.properties.xml' -print0)

declare -a ALL_PROPERTIES=()

get_utf8_properties() {
    for i in "${UTF8_PROPERTIES[@]}"; do
        # if file doesn’t end with newline, add one
        if [ -s "$i" ] && [ "$(tail -c1 "$i"; echo x)" != $'\nx' ]; then
            echo "" >> "$i"
        fi

        cat "$i" | while read line; do
            key=$(echo -n "$line" | cut -d '=' -f1)
            value=$(echo -n "$line" | cut -d '=' -f2-)
            echo "$key"
        done
    done
}

get_xml_properties() {
    for i in "${XML_PROPERTIES[@]}"; do
        xmlstarlet select -T -t -m /properties/entry -v @key -o "=" -v . -n "$i" | while read line; do
            key=$(echo -n "$line" | cut -d '=' -f1)
            value=$(echo -n "$line" | cut -d '=' -f2-)
            echo "$key"
        done
    done
}

ALL_PROPERTIES+=($(get_utf8_properties))
ALL_PROPERTIES+=($(get_xml_properties))

for property in "${ALL_PROPERTIES[@]}"; do
    if ! grep --include=*.java --include=*.html -q -r "\"$property\"" src/main/; then
        echo "$property"
    fi
done
