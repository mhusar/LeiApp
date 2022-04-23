function changeIcon(element, iconClass) {
    jQuery(element).removeClass("bi-clipboard-fill").addClass(iconClass)
        .delay(1000).queue(function(next) {
            jQuery(element).removeClass(iconClass).addClass("bi-clipboard-fill");
            next();
        });
}

jQuery(document).on("click", ".text-copy-icon", function() {
    let element = jQuery(this);
    let clipboardText = element.data("clipboard");

    navigator.clipboard.writeText(clipboardText).then(function() {
        changeIcon(element, "bi-check text-success");
    },
    function() {
        changeIcon(element, "bi-x text-danger");
    });
});