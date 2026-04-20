$(document).ready(function() {
    $(".nav-lista").hide();

    $("#click-menu").click(function() {
        $(".nav-lista").toggle();
    });

    $("#search-bar").on("keyup", function() {
        const nome = $(this).val();

        if(nome.length < 2) {
            return;
        }

        fetch(`http://localhost:8080/produto/buscar?nome=${nome}`).then(response => {
            if(!response.ok) {
                throw new Error("Erro na requisição");
            } 
            return response.json();
        }).then(data => {
            $(".form-estoque").empty();

            data.forEach(produto => {
                $(".form-estoque").append(`

                    <div class="produto-item">
                        <p><strong>Nome:</strong> ${produto.nome}</p>
                        <p><strong>Quantidade:</strong> ${produto.quantidade}</p>
                        <p><strong>Preço:</strong> R$ ${produto.valor}</p>
                        <hr>
                    </div>
                    
                    `)
            });

        }).catch(error => {
            console.error("Erro ao buscar produtos:", error);
             $(".form-estoque").html("<p>Erro ao buscar produtos. Tente novamente mais tarde.</p>");
        });


    });

});