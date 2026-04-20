$(document).ready(function() {
    $(".nav-lista").hide();

    $("#click-menu").click(function() {
        $(".nav-lista").toggle();
    });

    $(".form-produto").submit(function(event) {
        event.preventDefault(); // Impede o envio padrão do formulário

        const produto = {
            nome: $("#username").val(),
            quantidade: $("#quantity").val(),
            valor: $("#price").val(),
            categoria: $("#category").val()

        }

        console.log(produto); // Verifica os dados do produto no console antes de enviar a requisição

        fetch("http://localhost:8080/produto/produtos", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(produto)
        })
        .then(response => {
            if (!response.ok) {  
                throw new Error("Erro ao cadastrar produto. Por favor, tente novamente.");

            }
            return response.json(); // Retorna a resposta como JSON para o próximo .then()
        }).then(data => {
            alert("Produto cadastrado com sucesso!");
            location.href = "/index"; // Redireciona para a página de estoque após o cadastro
            $(".form-produto")[0].reset(); // Limpa o formulário após o cadastro

        }).catch(error => {
            console.error("Erro na requisição:", error);
            alert("Erro ao cadastrar produto. Por favor, tente novamente.");

        });
    });

});