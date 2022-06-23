let controlPressed = false;
let shiftPressed = false;

jQuery(document).keydown(function(event) {
    if (event.which == "17") {
        controlPressed = true;
    } else if (event.shiftKey) {
        shiftPressed = true;
    }
});

jQuery(document).keyup(function() {
    if (event.which == "17") {
        controlPressed = false;
    } else if (event.shiftKey) {
        shiftPressed = false;
    }
});

jQuery(document).on("click", "table.selectable tr", function() {
    let checkbox = jQuery(this).find(":checkbox").first();

    if (checkbox.prop("checked")) {
        checkbox.prop("checked", false);
        jQuery(this).removeClass("table-info");
    } else {
        checkbox.prop("checked", true);
        jQuery(this).addClass("table-info");
    }
});
