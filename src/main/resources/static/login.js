$(document).ready(function() {
    $(".nav-lista").hide();

    $("#click-menu").click(function() {
        $(".nav-lista").toggle();
    });

    $(".form-login").submit(function(event) {
        event.preventDefault();

        let usuario = {
            email: document.getElementById("email").value,
            senha: document.getElementById("password").value
        };

        fetch("http://localhost:8080/usuario/login", {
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
            console.log("Login bem-sucedido:", data);
            // Aqui você pode redirecionar o usuário ou mostrar uma mensagem de sucesso

            localStorage.setItem("usuarioLogado", JSON.stringify(data)); // Armazena os dados do usuário logado no localStorage

            location.href = "/index"; // Redireciona para a página inicial após o login

        })
        .catch(error => {
            console.error("Erro ao fazer login:", error);
        });

    });


});