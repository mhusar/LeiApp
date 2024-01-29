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

jQuery(document).keyup(function(event) {
    if (event.which == 16) {
        shiftPressed = false;
    }

    if (event.which == 17) {
        controlPressed = false;
    }
});

jQuery(document).on("click", "table.table-clickable tbody tr button", function(event) {
    event.stopPropagation();
});

jQuery(document).on("click", "table.table-clickable tbody tr input", function(event) {
    event.stopPropagation();
});

jQuery(document).on("click", "table.table-selectable tbody tr button", function(event) {
    event.stopPropagation();
});

jQuery(document).on("click", "table.table-selectable tbody tr input", function(event) {
    event.stopPropagation();
});

function clickCheckbox(checkbox) {
    checkbox.click();

    if (jQuery(checkbox).is(":checked")) {
        jQuery(checkbox).closest('tr').addClass("table-info");
    } else {
        jQuery(checkbox).closest('tr').removeClass("table-info");
    }
}

function checkFromTo(checkedCheckbox, checkbox) {
    let checkedCheckboxRow = checkedCheckbox.closest("tr");
    let checkboxRow = checkbox.closest("tr");

    if (checkedCheckboxRow.prevAll().filter(checkboxRow).length !== 0) { // if checkbox is before checked checkbox
        checkedCheckboxRow.prevUntil(checkboxRow).find(":checkbox").each(function() {
            clickCheckbox(this);
        });
        clickCheckbox(checkbox);
    } else {
        checkedCheckboxRow.nextUntil(checkboxRow).find(":checkbox").each(function() {
            clickCheckbox(this);
        });
        clickCheckbox(checkbox);
    }
}

jQuery(document).on("click", "table.table-clickable tbody tr", function(event) {
    let checkbox = jQuery(this).find(":checkbox").first();
    let checkedCheckboxes = jQuery(this).closest('table').find(":checked");

    if (checkedCheckboxes.length == 0) {
        clickCheckbox(checkbox);
    } else {
        jQuery(this).closest("table").find(":checkbox:checked").not(checkbox).each(function() {
            clickCheckbox(this);
        });

        if (!checkbox.is(":checked")) {
            clickCheckbox(checkbox);
        }
    }
});

jQuery(document).on("click", "table.table-selectable tbody tr", function(event) {
    let checkbox = jQuery(this).find(":checkbox").first();
    let checkedCheckboxes = jQuery(this).closest('table').find(":checked");

    if (controlPressed && shiftPressed) {
        return;
    } else if (controlPressed) {
        clickCheckbox(checkbox);
    } else if (shiftPressed) {
        if (checkedCheckboxes.length == 0) {
            clickCheckbox(checkbox);
        } else if (checkedCheckboxes.length == 1) {
            let checkedCheckbox = checkedCheckboxes.first();

            checkFromTo(checkedCheckbox, checkbox);
        } else { // checkedCheckboxes.length > 1
            jQuery(this).closest("table").find(":checkbox:checked").not(checkbox).each(function() {
                clickCheckbox(this);
            });

            if (!checkbox.is(":checked")) {
                clickCheckbox(checkbox);
            }
        }
    } else { // nothing pressed
        if (checkedCheckboxes.length == 0) {
            clickCheckbox(checkbox);
        } else {
            jQuery(this).closest("table").find(":checkbox:checked").not(checkbox).each(function() {
                clickCheckbox(this);
            });

            if (!checkbox.is(":checked")) {
                clickCheckbox(checkbox);
            }
        }
    }
});
