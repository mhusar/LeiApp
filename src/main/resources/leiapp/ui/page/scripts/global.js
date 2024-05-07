function changeClipboardIcon(element, iconClass) {
    jQuery(element).removeClass('bi-clipboard-fill').addClass(iconClass)
        .delay(1000).queue(function (next) {
            jQuery(element).removeClass(iconClass).addClass('bi-clipboard-fill');
            next();
        });
}

function copyToClipboard(componentId, clipboardText) {
    let element = jQuery('#' + componentId);

    element.blur();
    navigator.clipboard.writeText(clipboardText).then(function () {
        changeClipboardIcon(element, 'bi-check');
    },
        function () {
            changeClipboardIcon(element, 'bi-check');
        });
}

// handle dragging/dropping events

jQuery(document).on('dragstart', '.draggable', function () {
    jQuery(this).css('opacity', '0.4');
});

jQuery(document).on('dragend', '.draggable', function () {
    jQuery(this).css('opacity', '1.0');
});

jQuery(document).on('dragenter', '[data-droppable="true"]', function (event) {
    jQuery(this).addClass('drag-over');
    event.preventDefault();
});

jQuery(document).on('dragleave', '[data-droppable="true"]', function () {
    jQuery(this).removeClass('drag-over');
});

jQuery(document).on('drop', '[data-droppable="true"]', function () {
    jQuery(this).removeClass('drag-over');
});

// https://stackoverflow.com/a/63338946
// make sure only one backdrop is rendered

jQuery(document).on('show.bs.modal', '.modal', function () {
    if (jQuery('.modal-backdrop').length > 1) {
        jQuery('.modal-backdrop').not(':first').remove();
    }
});
jQuery(document).on('hide.bs.modal', '.modal', function () {
    if (jQuery('.modal-backdrop').length > 1) {
        jQuery('.modal-backdrop').remove();
    }
});

// auto-shrink tables

function autoShrinkTable(table) {
    let parentWidth = jQuery(table).parent().width();
    let width = jQuery(table).width();
    let columnIndexes = [], columnWidths = [];

    jQuery('tbody tr:first td', table).each(function (index, element) {
        if (jQuery(element).is('.shrinkable')) {
            columnIndexes.push(index);
            columnWidths.push(jQuery(element).innerWidth());
        }
    });

    while (columnIndexes.length > 0 && width > parentWidth) {
        let maxWidth = Math.max(...columnWidths);
        let maxIndex = columnWidths.indexOf(maxWidth);

        columnWidths[maxIndex] = maxWidth - 5;
        width = width - 5;
    }

    jQuery.each(columnIndexes, function (index, element) {
        let columnIndex = element;
        let columnWidth = columnWidths[index];

        jQuery('tbody tr', table).each(function () {
            let column = jQuery('td', this).get(columnIndex);

            jQuery(column).css({ 'maxWidth': columnWidth + 'px' });
        });
    });
}

function autoShrinkTables() {
    jQuery('.table-shrinkable').each(function () {
        autoShrinkTable(this);
    });
}

// fill available vertical space

function fillAvailable() {
    jQuery('.fill-available').each(function () {
        let maxHeight = (window.innerHeight - jQuery(this).offset().top) + 'px';
        jQuery(this).css({ 'maxHeight': maxHeight });
    });
}

jQuery(document).ready(function () {
    fillAvailable();
    autoShrinkTables();
});

jQuery(window).on('resize', function () {
    fillAvailable();
});

jQuery(document).ready(function () {
    let observer = new MutationObserver(function (mutations) {
        for (const mutation of mutations) {
            if (mutation.type === 'childList') {
                let target = jQuery(mutation.target);

                target.children('.table-shrinkable').each(function () {
                    autoShrinkTable(this);
                });
            }
        }
    });

    observer.observe(jQuery('body')[0], { childList: true, subtree: true });
});

const SpecialCharactersPanel = (function() {
    let element, elementIsCodeMirror, locked = false, panel;

    const enter = function () {
        const selectedItem = jQuery('.special-characters .selected');

        if (selectedItem.length) {
            const letter = selectedItem.text();

            if (elementIsCodeMirror) {
                insertLetterCM(letter);
            } else {
                insertLetter(letter);
            }
        }
    };

    const insertLetterCM = function(letter) {
        const editor = jQuery(element).closest('.CodeMirror')[0].CodeMirror;
        const cursor = editor.getCursor();

        if (cursor.ch > 0) {
            const from = {
                line: cursor.line,
                ch: cursor.ch - 1
            };

            editor.getDoc().replaceRange(letter, from, cursor);
        }

        hide();
        lock();
    };

    const insertLetter = function(letter) {
        const selection = getSelection(element);

        if (selection.start > 0 && selection.start === selection.end) {
            const characters = jQuery(element).val().split('');
            characters[selection.start - 1] = letter;

            jQuery(element).val(characters.join(''));
            jQuery(element).focus();
            setSelection(element, selection.start - 1 + letter.length);
            jQuery(element).trigger('input');
        }

        hide();
        lock();
    };

    const hide = function () {
        if (panel !== null) {
            jQuery(panel).hide();
            jQuery(panel).empty();
            jQuery('body').css('user-select', 'auto');
        }
    };

    const isVisible = function () {
        return jQuery(panel).is(':visible');
    };

    const getSelection = function(element) {
        if (element.selectionStart || element.selectionStart == '0') {
            return {
                'start': element.selectionStart,
                'end': element.selectionEnd
            };
        } else {
            return {
                'start': 0,
                'end': 0
            };
        }
    };

    const lock = function() {
        locked = true;
    };

    const next = function() {
        const selectedItem = jQuery('.special-characters .selected');

        if (selectedItem.length) {
            const nextItem = selectedItem.next('li');

            if (nextItem.length) {
                selectedItem.removeClass('selected');
                nextItem.addClass('selected');
            } else {
                selectedItem.removeClass('selected');
                jQuery('.special-characters li').first().addClass('selected');
            }
        } else {
            jQuery('.special-characters li').first().addClass('selected');
        }
    };

    const onClick = function(event) {
        const letter = jQuery(event.target).text();

        event.preventDefault();
        event.stopPropagation();

        if (elementIsCodeMirror) {
            insertLetterCM(letter);
        } else {
            insertLetter(letter);
        }
    };

    const previous = function() {
        const selectedItem = jQuery('.special-characters .selected');

        if (selectedItem.length) {
            const previousItem = selectedItem.prev('li');

            if (previousItem.length) {
                selectedItem.removeClass('selected');
                previousItem.addClass('selected');
            } else {
                selectedItem.removeClass('selected');
                jQuery('.special-characters li').last().addClass('selected');
            }
        } else {
            jQuery('.special-characters li').last().addClass('selected');
        }
    };

    const setSelection = function(element, position) {
        element.setSelectionRange(position, position);
    };

    const unlock = function() {
        locked = false;
    };

    const update = function(event, letters) {
        element = event.target;
        elementIsCodeMirror = jQuery(element).closest('.CodeMirror').length ? true : false;

        if (jQuery('.special-characters').length) {
           panel = jQuery('.special-characters');
        } else {
           panel = jQuery('<ul class="special-characters"></ul>');

           jQuery('body').append(panel);
        }

        panel.empty();
        letters.forEach(function(item) {
            const letterItem = jQuery('<li></li>').text(item);

            letterItem.on('click', onClick);
            panel.append(letterItem);
        });
    };

    const show = function () {
        if (locked) return;

        if (panel !== null) {
            jQuery(panel).show();
            jQuery('body').css('user-select', 'none');
        }
    };

    return {
        enter: enter,
        hide: hide,
        isVisible: isVisible,
        lock: lock,
        next: next,
        previous: previous,
        unlock: unlock,
        update: update,
        show: show
    };
})();

const specialCharacters = {
    'A': ['À', 'Á', 'Ā', 'Ă'],
    'C': ['Ç'],
    'E': ['È', 'É', 'Ē', 'Ĕ'],
    'I': ['Ì', 'Ī', 'Ĭ'],
    'O': ['Ò', 'Ö', 'Ō'],
    'S': ['Š'],
    'U': ['Ù', 'Ū', 'Ŭ'],
    'a': ['ǟ́', 'à', 'á', 'â', 'ã', 'ã́', 'ä', 'ä̀', 'ä́', 'ä̃́', 'å', 'å̄', 'å̄́', 'æ', 'ā', 'ā́', 'ā̃', 'ă', 'ǟ́', 'ǻ'],
    'c': ['c̓', 'c̓́', 'ç', 'ć', 'č'],
    'd': ['ḍ'],
    'e': ['ę', 'è', 'é', 'ę́', 'ê', 'ë', 'ë́', 'ē', 'ē̃́', 'ę̄', 'ę̄́', 'ĕ', 'ę', 'ę́', 'ę̃́', 'ę̄', 'ę̄́', 'ḗ', 'ę̄́', 'ẹ', 'ẹ́', 'ẹ̄́',
        'ẽ', 'ẽ́', 'ə', 'ə́'],
    'g': ['g̓', 'g̓́', 'ǧ', 'ǵ'],
    'h': ['ḥ'],
    'i': ['ī́', 'i̯', 'ì', 'í', 'î', 'ï', 'ĩ', 'ĩ́', 'ī', 'ī́', 'ī̃́', 'ĭ', 'į́'],
    'k': ['k̗', 'k̩', 'k͕'],
    'l': ['ĺ', 'ł', 'ɫ'],
    'n': ['n̄', 'ñ', 'ń', 'ŋ', 'ŋ̃'],
    'o': ['ò', 'ó', 'ô', 'õ', 'ö', 'ö́', 'ō', 'ṓ', 'ō̃', 'ō̃́', 'Ŏ', 'ŏ', 'ǫ', 'ǫ́', 'ǫ̃́', 'ǭ', 'ǭ́', 'ṍ', 'ṓ', 'ọ', 'ọ́',
        'ọ̃́', 'ọ̄', 'ọ̄́', 'ọ̈́'],
    'p': ['p̗', 'p̩'],
    'r': ['ŕ', 'r͕', 'ř', 'ṛ'],
    's': ['s̗', 's̩', 'ś', 's͕', 'ś', 'ŝ', 'ş', 'š', 'ṣ'],
    't': ['t̗', 't̩', 'ţ', 'ṭ'],
    'u': ['ù', 'ú', 'û', 'ü', 'ũ', 'ū', 'ū́', 'ū̃́', 'ŭ', 'ų', 'ǖ', 'ǖ́', 'ǘ', 'ǜ', 'ṹ'],
    'y': ['ý', 'ỳ'],
    'z': ['ź', 'ž', 'ẓ'],
    '1': ['«', '»', '‘', '’', '“', '”', '⸢', '⸣'],
    '2': ['·', '–', '—', '…', '→', '−́'],
    '3': ['§', 'þ'],
    '0': ['α', 'α̊', 'β', 'γ', 'δ', 'ε', 'ζ', 'η', 'θ', 'ι', 'κ', 'λ', 'μ', 'ν', 'ξ', 'ο', 'π', 'ρ', 'ς', 'σ', 'τ', 'υ',
        'φ', 'χ', 'ψ', 'ω', 'ϑ', 'ἀ', 'ἄ', 'Ἀ', 'ἐ', 'ἰ', 'ὀ', 'ά', 'έ', 'ή', 'ί', 'ό', 'ύ', 'ώ', 'ᾶ', 'ῆ', 'ῖ', 'ῦ',
        'ῶ']
};

specialCharacters['o'] = specialCharacters['o'].concat(['œ', 'œ́', 'œ̄', 'œ̄́', 'œ̣', 'œ̣́', 'œ̣̄́', 'œ̨́', 'œ̨́', 'œ̨̄́', 'œ̨̄́']);
specialCharacters['s'] = specialCharacters['s'].concat(['ß']);
const event = new Event('longKeydown');

const SpecialCharactersState = (function() {
    const controlKeys = ['ArrowLeft', 'ArrowRight', 'Enter'];
    const duration = 500;
    let lastKey = null, timer = null;

    const onKeyDown = function(event) {
        if (controlKeys.indexOf(event.key) > -1) {
            if (SpecialCharactersPanel.isVisible()) {
                event.preventDefault();
                event.stopPropagation();

                if (event.key === 'ArrowLeft') {
                    SpecialCharactersPanel.previous();
                } else if (event.key === 'ArrowRight') {
                    SpecialCharactersPanel.next();
                } else if (event.key === 'Enter') {
                    SpecialCharactersPanel.enter();
                }
            }

            return;
        }

        if (lastKey != null && event.key === lastKey) {
            event.preventDefault();
            return;
        }

        reset();

        lastKey = event.key;
        timer = window.setInterval(function() {
            jQuery(event.target).trigger({
                type: 'longKeydown',
                key: event.key,
                keyCode: event.keyCode,
                which: event.which
            });
        }, duration);
    };

    const onKeyUp = function(event) {
        if (controlKeys.indexOf(event.key) > -1) return;
        if (lastKey != null) {
            reset();
        }
    };

    const onLongKeyDown = function(event) {
        if (SpecialCharactersPanel.isVisible()) {
            return;
        }

        if (specialCharacters.hasOwnProperty(event.key)) {
            SpecialCharactersPanel.update(event, specialCharacters[event.key]);
            SpecialCharactersPanel.show();
        }
    };

    const reset = function() {
        SpecialCharactersPanel.hide();
        SpecialCharactersPanel.unlock();
        window.clearTimeout(timer);
        timer = null;
        lastKey = null;
    };

    return {
        onKeyDown: onKeyDown,
        onKeyUp: onKeyUp,
        onLongKeyDown: onLongKeyDown
    };
})();

const XmlEditor = (function() {
    const insertTag = function(textareaId, openText, closeText) {
        const textarea = document.getElementById(textareaId);
        const editor = jQuery(textarea).next('.CodeMirror')[0].CodeMirror;
        const doc = editor.getDoc();

        if (doc.somethingSelected()) {
            doc.replaceSelection(openText + doc.getSelection() + closeText);
        } else {
            doc.replaceRange(openText + closeText, editor.getCursor());
        }
    };

    const insertText = function(textareaId, text) {
        const textarea = document.getElementById(textareaId);
        const editor = jQuery(textarea).next('.CodeMirror')[0].CodeMirror;
        const doc = editor.getDoc();

        if (doc.somethingSelected()) {
            doc.replaceSelection(text);
        } else {
            doc.replaceRange(text, editor.getCursor());
        }
    };

    return {
        insertTag: insertTag,
        insertText: insertText
    };
})();

jQuery(document).ready(function() {
    jQuery(document).on('keydown', 'input[type=text], textarea', function(event) {
        if (jQuery(event.target).closest('.CodeMirror').length) {
            return;
        }

        SpecialCharactersState.onKeyDown(event);
    });

    jQuery(document).on('keyup', function(event) {
        if (jQuery(event.target).closest('.CodeMirror').length) {
            return;
        }

        SpecialCharactersState.onKeyUp(event);
    });

    jQuery(document).on('longKeydown', SpecialCharactersState.onLongKeyDown);
});

let tifyInstances = {};

const destroyTify = function(id) {
    if (tifyInstances.hasOwnProperty(id)) {
        jQuery('#' + id).off('click');
        tifyInstances[id].destroy();
        delete tifyInstances[id];
    }
};

const initTify = function(id, subId, manifestUrl, pages) {
    destroyTify(id);

    // property urlQueryKey has to be unique for each instance of Tify
    // subId has to be different each time
    const tify = new Tify({
        container: '#' + id,
        manifestUrl: manifestUrl,
        pageLabelFormat: 'L',
        pages: pages,
        urlQueryKey: 'tify-' + id + '-' + subId,
        urlQueryParams: []
    });
    tifyInstances[id] = tify;

    jQuery('#' + id).on('click', function(event) {
        event.preventDefault();
        event.stopPropagation();
    });
};

const initXmlEditor = function(id) {
    const textarea = document.getElementById(id);
    const editor = CodeMirror.fromTextArea(textarea, {
        lineNumbers: true,
        lineWrapping: true,
        mode: 'xml'
    });

    editor.refresh();

    // problem solved: editor is refreshed only after it is clicked inside a bootstrap tab
    // see: https://stackoverflow.com/a/40569014
    $(document).on('shown.bs.tab', '[data-bs-toggle="tab"]', function() {
        this.refresh();
    }.bind(editor));

    editor.on('change', function() {
        textarea.value = editor.getDoc().getValue();
    });
    editor.on('keydown', function(cm, event) {
        SpecialCharactersState.onKeyDown(event);
    });
    editor.on('keyup', function(cm, event) {
        SpecialCharactersState.onKeyUp(event);
    });
    editor.on('resize', function() {
        editor.refresh();
    });
};
