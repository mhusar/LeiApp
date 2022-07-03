function changeIcon(element, iconClass) {
    jQuery(element).removeClass("bi-clipboard-fill").addClass(iconClass)
        .delay(1000).queue(function (next) {
            jQuery(element).removeClass(iconClass).addClass("bi-clipboard-fill");
            next();
        });
}

jQuery(document).on("click", ".text-copy-icon", function () {
    let element = jQuery(this);
    let clipboardText = element.data("clipboard");

    navigator.clipboard.writeText(clipboardText).then(function () {
        changeIcon(element, "bi-check text-success");
    },
        function () {
            changeIcon(element, "bi-x text-danger");
        });
});

// handle dragging/dropping events

jQuery(document).on("dragstart", ".draggable", function () {
    jQuery(this).css("opacity", "0.4");
});

jQuery(document).on("dragend", ".draggable", function () {
    jQuery(this).css("opacity", "1.0");
});

jQuery(document).on("dragenter", "[data-droppable='true']", function (event) {
    jQuery(this).addClass("drag-over");
    event.preventDefault();
});

jQuery(document).on("dragleave", "[data-droppable='true']", function () {
    jQuery(this).removeClass("drag-over");
});

jQuery(document).on("drop", "[data-droppable='true']", function () {
    jQuery(this).removeClass("drag-over");
});

// auto-shrink tables

function autoShrinkTable(table) {
    let parentWidth = jQuery(table).parent().width();
    let width = jQuery(table).width();
    let columnIndexes = [], columnWidths = [];

    jQuery("tbody tr:first td", table).each(function (index, element) {
        if (jQuery(element).is(".shrinkable")) {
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

        jQuery("tbody tr", table).each(function () {
            let column = jQuery("td", this).get(columnIndex);

            jQuery(column).css({ "maxWidth": columnWidth + "px" });
        });
    });
}

function autoShrinkTables() {
    jQuery(".table-shrinkable").each(function () {
        autoShrinkTable(this);
    });
}

// fill available vertical space

function fillAvailable() {
    jQuery(".fill-available").each(function () {
        let maxHeight = (window.innerHeight - jQuery(this).offset().top) + "px";
        jQuery(this).css({ "maxHeight": maxHeight });
    });
}

jQuery(document).ready(function () {
    fillAvailable();
    autoShrinkTables();
});

jQuery(window).on("resize", function () {
    fillAvailable();
});

jQuery(document).ready(function () {
    let observer = new MutationObserver(function (mutations) {
        for (const mutation of mutations) {
            if (mutation.type === 'childList') {
                let target = jQuery(mutation.target);

                target.children(".table-shrinkable").each(function () {
                    autoShrinkTable(this);
                });
            }
        }
    });

    observer.observe(jQuery("body")[0], { childList: true, subtree: true });
});