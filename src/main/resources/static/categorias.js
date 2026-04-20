$(document).ready(function() {
    $(".nav-lista").hide();

    $("#click-menu").click(function() {
        $(".nav-lista").toggle();
    });

    $("#categoria").change(function() {
        const categoria =  $(this).val();

        fetch(`http://localhost:8080/produto/categoria/${categoria}`)
        .then(response => {
            if (!response.ok) {
                throw new Error('Erro na requisição: ' + response.status);
            }
            return response.json();
        })
        .then(produtos => {

            const div = $(".produtos");
            div.empty();

            produtos.forEach(produto => {
                div.append(`<p>${produto.nome}</p>`);
            });

        })
        .catch(error => {
            console.error('Erro ao processar os dados:', error);
        });

    });
        

});