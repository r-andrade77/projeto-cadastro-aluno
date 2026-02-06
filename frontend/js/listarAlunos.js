async function carregarTabela(){
    const response = await fetch(API_URL);
    const alunos = await response.json();
    const tabela = document.getElementById('corpoTabela');

    tabela.innerHTML = '';

    alunos.forEach(aluno => {
        const linha = `
        <tr>
            <td>${aluno.ra}</td>
            <td>${aluno.nomeAluno}</td>
            <td>${aluno.turma}</td>
            <td>
                <button class = "btn-del" onclick="deletarAluno(${aluno.id})">Excluir</button>
                <button class= "btn-edit" onclick="preencherFormulario(${aluno.id},'${aluno.nomeAluno}','${aluno.turma}', '${aluno.ra}')">Editar</button>

            
            </td>
        </tr>
        `;
        tabela.innerHTML += linha;
    }); 
}
carregarTabela();