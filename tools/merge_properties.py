import os
import re
import sys

from lxml import etree
from sort_properties import dict_to_xml_tree, read_from_file, write_to_file, xml_tree_to_dict


def process_file(source_path_1, source_path_2, destination_path):
    root_element_1 = read_from_file(source_path_1)
    root_element_2 = read_from_file(source_path_2)
    sorted_entry_dict_1 = xml_tree_to_dict(root_element_1)
    sorted_entry_dict_2 = xml_tree_to_dict(root_element_2)

    # overwrite values from first dict with values from second dict
    for key in sorted_entry_dict_2:
        if key in sorted_entry_dict_1:
            sorted_entry_dict_1[key] = sorted_entry_dict_2[key]

    new_root_element = dict_to_xml_tree(sorted_entry_dict_1)

    write_to_file(destination_path, new_root_element)

def main(arguments):
    source_path_1 = arguments[1]
    source_path_2 = arguments[2]
    destination_path = arguments[3]

    process_file(source_path_1, source_path_2, destination_path)


if __name__ == '__main__':
    if len(sys.argv) == 4:
        main(sys.argv)
    else:
        exit(1)
