jQuery(document).keyup(function() {
    if (event.key == 16) {
        shiftPressed = false;
    }

    if (event.key == 17) {
        controlPressed = false;
    }
});

function changeIcon(element, iconClass) {
    jQuery(element).removeClass('bi-clipboard-fill').addClass(iconClass)
        .delay(1000).queue(function (next) {
            jQuery(element).removeClass(iconClass).addClass('bi-clipboard-fill');
            next();
        });
}

jQuery(document).on('click', '.text-copy-icon', function () {
    let element = jQuery(this);
    let clipboardText = element.data('clipboard');

    navigator.clipboard.writeText(clipboardText).then(function () {
        changeIcon(element, 'bi-check text-success');
    },
        function () {
            changeIcon(element, 'bi-x text-danger');
        });
});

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

const SpecialCharacters = (function() {
    let element, locked = false, panel, visible = false;

    let enter = function () {
        let selectedItem = jQuery('.special-characters .selected');

        if (selectedItem.length) {
            const letter = selectedItem.text();

            insertLetter(letter);
        }
    };

    let insertLetter = function(letter) {
        let selection = getSelection(element);

        if (selection.start > 0 && selection.start === selection.end) {
            let characters = jQuery(element).val().split('');
            characters[selection.start - 1] = letter;

            jQuery(element).val(characters.join(''));
            jQuery(element).focus();
            setSelection(element, selection.start - 1 + letter.length);
            jQuery(element).trigger('input');
        }

        hide();
        lock();
    };

    let hide = function () {
        if (panel !== null) {
            visible = false;

            jQuery(panel).hide();
            jQuery(panel).empty();
            jQuery("body").css('user-select', 'auto');
        }
    }

    let isVisible = function () {
        return visible;
    }

    let getSelection = function(element) {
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
    }

    let lock = function() {
        locked = true;
    }

    let next = function() {
        let selectedItem = jQuery('.special-characters .selected');

        if (selectedItem.length) {
            let nextItem = selectedItem.next('li');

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

    let onClick = function(event) {
        const letter = jQuery(event.target).text();

        event.preventDefault();
        event.stopPropagation();
        insertLetter(letter);
    };

    let previous = function() {
        let selectedItem = jQuery('.special-characters .selected');

        if (selectedItem.length) {
            let previousItem = selectedItem.prev('li');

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

    let setSelection = function(element, position) {
        element.setSelectionRange(position, position);
    }

    let unlock = function() {
        locked = false;
    }

    let update = function(event, letters) {
        element = event.target;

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

    let show = function () {
        if (locked) return;

        if (panel !== null) {
            visible = true;

            jQuery(panel).show();
            jQuery("body").css('user-select', 'none');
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
    'A': ['A̯', 'À', 'Á', 'Á̯', 'Â', 'Ã', 'Ä', 'Å', 'Ā', 'Ă', 'Ǻ', 'Ἀ', 'Ἄ'],
    'a': ['ä', 'á', 'à']
};
const controlKeys = ['ArrowLeft', 'ArrowRight', 'Enter'];

jQuery(document).ready(function() {
    const duration = 500;
    let lastKey, timer, reset;

    reset = function() {
        SpecialCharacters.hide();
        SpecialCharacters.unlock();
        window.clearTimeout(timer);
        timer = null;
        lastKey = null;
    };

    jQuery(document).on('keydown', function(event) {
        if (controlKeys.indexOf(event.key) > -1) {
            if (SpecialCharacters.isVisible()) {
                event.preventDefault();
                event.stopPropagation();

                if (event.key === 'ArrowLeft') {
                    SpecialCharacters.previous();
                } else if (event.key === 'ArrowRight') {
                    SpecialCharacters.next();
                } else if (event.key === 'Enter') {
                    SpecialCharacters.enter();
                }

                return;
            }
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
    });

    jQuery(document).on('keyup', function(event) {
        if (controlKeys.indexOf(event.key) > -1) return;
        if (lastKey != null) {
            reset();
        }
    });
});

const event = new Event('longKeydown');

jQuery(document).on('longKeydown', 'input[type=text], textarea', function (event) {
    if (SpecialCharacters.isVisible()) {
        return;
    }

    if (specialCharacters.hasOwnProperty(event.key)) {
        SpecialCharacters.update(event, specialCharacters[event.key]);
        SpecialCharacters.show();
    }
});
