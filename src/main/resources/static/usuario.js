$(document).ready(function() {
    $(".nav-lista").hide();

    $("#click-menu").click(function() {
        $(".nav-lista").toggle();
    });

    let usuarioLogado = localStorage.getItem("usuarioLogado");

    if(!usuarioLogado) {
        alert("Usuário não logado. Redirecionando para a página de login.");
        location.href = "/login"; // Redireciona para a página de login se o usuário não estiver logado
        return;
    }

    usuarioLogado = JSON.parse(usuarioLogado); // Converte a string JSON de volta para um objeto

    document.getElementById("nome").value = usuarioLogado.nome;
    document.getElementById("sobrenome").value = usuarioLogado.sobrenome;
    document.getElementById("email").value = usuarioLogado.email;

});