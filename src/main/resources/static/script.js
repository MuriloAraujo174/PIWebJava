$(document).ready(function() {
    $(".nav-lista").hide();

    $("#click-menu").click(function() {
        $(".nav-lista").toggle();
    });

    fetch("http://localhost:8080/produto/lista").then(response => response.json())
    .then(data => {
        let container = document.getElementById("produtoContainer");

        data.forEach(produto => {
            let card = `
                <div class="col-6 mb-3">
                    <div class="caixar-dados">
                        <div class="dados-info">
                            <p class="nomeproduto">${produto.nome}</p>
                            <p class="quantity">${produto.quantidade}</p>
                            <p class="valor">R$ ${produto.valor}</p>
                        </div>
                    </div>
                </div>
            `;

            container.innerHTML += card;

        });

    })

});