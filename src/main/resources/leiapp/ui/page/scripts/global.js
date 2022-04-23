jQuery(document).on("click", ".text-copy-icon", function() {
    jQuery(this).removeClass("bi-clipboard-fill").addClass("bi-check")
        .delay(1000).queue(function(next) {
            $(this).removeClass("bi-check").addClass("bi-clipboard-fill");
            next();
        });
});