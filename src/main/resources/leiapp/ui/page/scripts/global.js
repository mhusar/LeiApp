function changeIcon(element, iconClass) {
    jQuery(element).removeClass("bi-clipboard-fill").addClass(iconClass)
        .delay(1000).queue(function(next) {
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

// handle dragging events

jQuery(document).on("dragstart", ".draggable", function () {
    jQuery(this).css("opacity", "0.4");
});

jQuery(document).on("dragend", ".draggable", function () {
    jQuery(this).css("opacity", "1.0");
});

jQuery(document).on("dragenter", "[data-droppable='true']", function(event) {
     jQuery(this).addClass("drag-over");
     event.preventDefault();
});

jQuery(document).on("dragleave", "[data-droppable='true']", function () {
    jQuery(this).removeClass("drag-over");
});

function fillAvailable() {
    jQuery('.fill-available').each(function () {
        let maxHeight = (window.innerHeight - jQuery(this).offset().top) + "px";
        jQuery(this).css({ "maxHeight": maxHeight });
    });
}

jQuery(document).ready(function () {
    fillAvailable();
});

jQuery(window).on("resize", function () {
    fillAvailable();
});