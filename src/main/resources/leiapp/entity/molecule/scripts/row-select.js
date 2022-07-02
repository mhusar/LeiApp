let controlPressed = false;
let shiftPressed = false;

jQuery(document).keydown(function(event) {
    if (event.which == 16) {
        shiftPressed = true;
        document.getSelection().removeAllRanges();
    }

    if (event.which == 17) {
        controlPressed = true;
    }
});

jQuery(document).keyup(function() {
    if (event.which == 16) {
        shiftPressed = false;
    }

    if (event.which == 17) {
        controlPressed = false;
    }
});

jQuery(document).on("click", "table.selectable tbody tr button", function(event) {
    event.stopPropagation();
});

jQuery(document).on("click", "table.selectable tbody tr input", function(event) {
    event.stopPropagation();
});

function updateSelectedRowsData(tableSelector, dragHandleSelector) {
    let selectedRows = jQuery(tableSelector).find("[data-selected='true']");
    let selectedIds = [];

    selectedRows.each(function() {
        selectedIds.push(parseInt(jQuery(this).attr("data-id")));
    });

    let data = JSON.stringify(selectedIds) + "#MoleculePlaceholder";
    jQuery(dragHandleSelector).attr("ondragstart", `event.dataTransfer.setData("text/plain", "${data}")`);
}

function setSelected(row, selected, dontUpdate) {
    if (selected) {
        row.addClass("table-info");
        row.attr("data-selected", "true");
    } else {
        row.removeClass("table-info");
        row.attr("data-selected", "false");
    }

    if (dontUpdate === true) {
        return;
    }

    updateSelectedRowsData("#moleculePlaceholderDataTable", "#moleculeMoveDragHandle");
}

function selectFromTo(selectedRow, row) {
    if (selectedRow.prevAll().filter(row).length !== 0) { // if row is before selected row
        selectedRow.prevUntil(row).each(function() {
            setSelected(jQuery(this), true, true);
        });
        setSelected(row, true, true);
    } else {
        selectedRow.nextUntil(row).each(function() {
            setSelected(jQuery(this), true, true);
        });
        setSelected(row, true, true);
    }

    updateSelectedRowsData("#moleculePlaceholderDataTable", "#moleculeMoveDragHandle");
}

jQuery(document).on("click", "#moleculePlaceholderDataTable tbody tr", function(event) {
    let selectedRows = jQuery(this).closest('table').find("[data-selected='true']");

    if (controlPressed && shiftPressed) {
        return;
    } else if (controlPressed) {
        if (jQuery(this).is("[data-selected='true']")) {
            setSelected(jQuery(this), false);
        } else {
            setSelected(jQuery(this), true);
        }
    } else if (shiftPressed) {
        if (selectedRows.length == 0) {
            setSelected(jQuery(this), true);
        } else if (selectedRows.length == 1) {
            selectFromTo(selectedRows.first(), jQuery(this));
        } else { // selectedRows.length > 1
            jQuery(this).closest("table").find("[data-selected='true']").not(jQuery(this)).each(function() {
                setSelected(jQuery(this), false);
            });
            setSelected(jQuery(this), true);
        }
    } else { // nothing pressed
        if (selectedRows.length == 0) {
            setSelected(jQuery(this), true);
        } else {
            jQuery(this).closest("table").find("[data-selected='true']").not(jQuery(this)).each(function() {
                setSelected(jQuery(this), false);
            });
            setSelected(jQuery(this), true);
        }
    }
});

jQuery(document).ready(function(){
    let parent = jQuery("#moleculePlaceholderDataTable").parent()[0];
    let observer = new MutationObserver(function(mutations) {
        for (const mutation of mutations) {
            if (mutation.type === 'childList') {
                updateSelectedRowsData("#moleculePlaceholderDataTable", "#moleculeMoveDragHandle");
            }
        }
    });

    observer.observe(parent, { childList: true });
});
