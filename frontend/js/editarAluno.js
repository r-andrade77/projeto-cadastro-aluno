function preencherFormulario(id, nomeAluno, turma, ra){

    document.getElementById('alunoId').value = id;
    document.getElementById('nome').value = nomeAluno;
    document.getElementById('turma').value = turma;
    document.getElementById('ra').value = ra;
}



async function atualizarAluno(id, aluno) {
    await fetch(`${API_URL}/${id}`, {
        method: 'PUT',
        headers: {'Content-Type': 'application/json'},
        body: JSON.stringify(aluno)
    })

    document.getElementById('alunoId').value = '';
    document.getElementById('alunoForm').reset();

    carregarTabela();
    
};