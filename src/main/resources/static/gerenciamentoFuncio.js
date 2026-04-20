$(document).ready(function() {
    $(".nav-lista").hide();

    $("#click-menu").click(function() {
        $(".nav-lista").toggle();
    });

    fetch("http://localhost:8080/usuario/lista").then(response => {
        if (!response.ok) {
            throw new Error("Erro ao buscar funcionários. Por favor, tente novamente.");
        }
        return response.json(); // Retorna a resposta como JSON para o próximo .then()
    })
    .then(data => {
        const tabela = $("#tabela-funcionario");
        tabela.empty(); // Limpa a tabela antes de preencher com os dados

        data.forEach(usuario => {
            const linha = `<tr>
                <td>${usuario.id}</td>
                <td>${usuario.nome}</td>
                <td>${usuario.sobrenome}</td>
                <td>${usuario.cpf}</td>
                <td>${usuario.email}</td>
            </tr>`;
            tabela.append(linha);
        });

         
    }).catch(error => {
        console.error("Erro ao buscar funcionários:", error);
    });

});