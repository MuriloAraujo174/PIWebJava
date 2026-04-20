$(document).ready(function() {
    $(".nav-lista").hide();

    $("#click-menu").click(function() {
        $(".nav-lista").toggle();
    });

    $(".form-Fornecedor").submit(function(event) {

        event.preventDefault(); // Impede o envio padrão do formulário

        const fornecedor = {
            nome: $("#username").val(),
            produto: $("#produto").val(),
            rua: $("#rua").val(),
            bairro: $("#bairro").val(),
            cep: $("#cep").val(),
            pais: $("#pais").val(),
            estado: $("#estado").val(),
            contatto: $("#contato").val(),
            cnpj: $("#cnpj").val()
            
        }


        fetch("http://localhost:8080/fornecedor", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(fornecedor)
        }).then(response => {
            if (!response.ok) {
                throw new Error("Erro ao cadastrar fornecedor. Por favor, tente novamente.");
            }
            return response.json();
        }).then(data => {
            alert("Fornecedor cadastrado com sucesso!");
            // Limpa os campos do formulário após o cadastro
            $(".form-Fornecedor")[0].reset();
        }).catch(error => {
            console.error("Erro ao cadastrar fornecedor:", error);
            alert("Erro ao cadastrar fornecedor. Por favor, tente novamente.");
        });

    });

});