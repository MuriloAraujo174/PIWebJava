$(document).ready(function() {
    $(".nav-lista").hide();

    $("#click-menu").click(function() {
        $(".nav-lista").toggle();
    });

    $(".form-funcionario").submit(function(event) {

        event.preventDefault(); // Impede o envio padrão do formulário

        const funcionario = {
            nome: $("#username").val(),
            sobrenome: $("#sobrenome").val(),
            cpf: $("#cpf").val(),
            email: $("#email").val(),
            senha: $("#password").val()
        }

        fetch("http://localhost:8080/usuario/salvar", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(funcionario)
        }).then(response => {
            if (!response.ok) {
                throw new Error("Erro ao cadastrar funcionário. Por favor, tente novamente.");
            }
            return response.json(); // Retorna a resposta como JSON para o próximo .then()
        }).then(data => {
            alert("Funcionário cadastrado com sucesso!");
            location.href = "/index";
        }).catch(error => {
            alert(error.message);
        });

    });

});