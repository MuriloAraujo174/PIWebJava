$(document).ready(function() {
    $(".nav-lista").hide();

    $("#click-menu").click(function() {
        $(".nav-lista").toggle();
    });

    $(".form-login").submit(function(event) {
        event.preventDefault();

        let roleSelecionado = document.querySelector('input[name="role"]:checked');

        let usuario = {
            nome: document.getElementById("username").value,
            sobrenome: document.getElementById("sobrenome").value,
            email: document.getElementById("email").value,
            senha: document.getElementById("password").value,
            tipoFuncionario: roleSelecionado ? roleSelecionado.value : null
        };

        fetch("http://localhost:8080/usuario/salvar", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(usuario)
        })
        .then(response => {
            if(!response.ok) {
                throw new Error("Erro na resposta da API: " + response.status);
            }            
            return response.json();
        })
        .then(data => {
            console.log("Usuário cadastrado com sucesso:", data);
            // Aqui você pode redirecionar o usuário ou mostrar uma mensagem de sucesso
        })
        .catch(error => {
            console.error("Erro ao cadastrar usuário:", error);
            // Aqui você pode mostrar uma mensagem de erro para o usuário
        });

    });

});