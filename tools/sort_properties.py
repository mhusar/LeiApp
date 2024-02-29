import os
import re
import sys

from lxml import etree


def read_from_file(source_path):
    parser = etree.XMLParser(load_dtd=False, remove_blank_text=True, resolve_entities=False)
    return etree.parse(source_path, parser).getroot()


def write_to_file(destination_path, root_element):
    doctype_definition = '<?xml version="1.0" encoding="UTF-8"?>\n<!DOCTYPE properties SYSTEM "http://java.sun.com/dtd/properties.dtd">\n'
    xml_string = etree.tostring(root_element, encoding='unicode', method='xml', pretty_print=True)
    xml_string = doctype_definition + xml_string

    file = open(destination_path, 'w')
    file.write(xml_string)
    file.close()


def xml_tree_to_dict(root_element):
    entry_elements = root_element.findall('.//entry')
    entry_dict = {}

    for entry_element in entry_elements:
        key = entry_element.attrib['key']
        xml_string = etree.tostring(entry_element, encoding='unicode')
        value = re.sub(r'<\/?entry[^>]*>', r'', re.sub(r'\s*\n\s*', r' ', xml_string)).strip()
        entry_dict[key] = value

    return dict(sorted(entry_dict.items()))


def dict_to_xml_tree(sorted_entry_dict):
    new_root_element = etree.Element('properties')
    new_root_element.text = '\n    '

    for index, key in enumerate(sorted_entry_dict):
        entry_element = etree.Element('entry')
        entry_element.attrib['key'] = key
        entry_element.text = sorted_entry_dict[key]

        if index != len(sorted_entry_dict.keys()) - 1:
            entry_element.tail = '\n    '
        else:
            entry_element.tail = '\n' 

        new_root_element.append(entry_element)

    return new_root_element


def process_file(source_path, destination_path):
    root_element = read_from_file(source_path)
    sorted_entry_dict = xml_tree_to_dict(root_element)
    new_root_element = dict_to_xml_tree(sorted_entry_dict)

    write_to_file(destination_path, new_root_element)


def main(arguments):
    source_path = arguments[1]
    destination_path = arguments[2]

    process_file(source_path, destination_path)


if __name__ == '__main__':
    if len(sys.argv) == 3:
        main(sys.argv)
    else:
        exit(1)
