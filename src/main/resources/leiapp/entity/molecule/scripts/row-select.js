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

jQuery(document).on("click", "table.selectable tbody tr :checkbox", function(event) {
    event.stopPropagation();
});

jQuery(document).on("click", "table.selectable tbody tr button", function(event) {
    event.stopPropagation();
});

jQuery(document).on("click", "table.selectable tbody tr input", function(event) {
    event.stopPropagation();
});

function checkFromTo(checkedCheckbox, checkbox) {
    let checkedCheckboxRow = checkedCheckbox.closest("tr");
    let checkboxRow = checkbox.closest("tr");

    if (checkedCheckboxRow.prevAll().filter(checkboxRow).length !== 0) { // if checkbox is before checked checkbox
        checkedCheckboxRow.prevUntil(checkboxRow).find(":checkbox").click();
        checkbox.click();
    } else {
        checkedCheckboxRow.nextUntil(checkboxRow).find(":checkbox").click();
        checkbox.click();
    }
}

jQuery(document).on("click", "table.selectable tbody tr", function(event) {
    let checkbox = jQuery(this).find(":checkbox").first();
    let checkedCheckboxes = jQuery(this).closest('table').find(":checked");

    if (controlPressed && shiftPressed) {
        return;
    } else if (controlPressed) {
        console.log("control");
        checkbox.click();
    } else if (shiftPressed) {
        console.log("shift");
        if (checkedCheckboxes.length == 0) {
            checkbox.click();
        } else if (checkedCheckboxes.length == 1) {
            let checkedCheckbox = checkedCheckboxes.first();

            checkFromTo(checkedCheckbox, checkbox);
        } else {
            jQuery(this).closest("table").find(":checkbox:checked").not(checkbox).click();

            if (!checkbox.is(":checked")) {
                checkbox.click();
            }
        }
    } else { // nothing pressed
        if (checkedCheckboxes.length == 0) {
            checkbox.click();
        } else {
            jQuery(this).closest("table").find(":checkbox:checked").not(checkbox).click();

            if (!checkbox.is(":checked")) {
                checkbox.click();
            }
        }
    }
});
