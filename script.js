
document.getElementById("formAnimal").addEventListener("submit", async function(event) {
    event.preventDefault();

    const dados = new FormData();

    const name = document.getElementById("name").value;
    const tipo = document.getElementById("tipo").value;
    const raca = document.getElementById("raca").value;
    const idade = document.getElementById("idade").value;
    const sexo = document.getElementById("sexo").value;
    const tutornome = document.getElementById("tutornome").value;
    const foto = document.getElementById("foto").files[0];

    if (!name || !tipo || !raca || !idade || !sexo || !tutornome || !foto) {
        alert("Preencha todos os campos e selecione uma foto!");
        return;
    }

    if (isNaN(Number(idade))) {
        alert("Informe uma idade válida!");
        return;
    }

    dados.append("name", name);
    dados.append("tipo", tipo);
    dados.append("raca", raca);
    dados.append("idade", idade);
    dados.append("sexo", sexo);
    dados.append("tutornome", tutornome);
    dados.append("foto", foto);

    try {
        const response = await fetch("http://localhost:8080/animal/create", {
            method: "POST",
            body: dados
        });

        if (!response.ok) {
            const erro = await response.text();
            throw new Error(erro);
        }

        alert("Animal cadastrado com sucesso!");
        document.getElementById("formAnimal").reset();

    } catch (error) {
        console.error("Erro:", error);
        alert("Erro ao cadastrar: " + error.message);
    }
});
