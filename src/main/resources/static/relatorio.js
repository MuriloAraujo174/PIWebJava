$(document).ready(function() {
    $(".nav-lista").hide();

    $("#click-menu").click(function() {
        $(".nav-lista").toggle();
    });

    $("#relatorio").click(function() {
        window.open("http://localhost:8080/relatorio/pdf", "_blank");
    });

});