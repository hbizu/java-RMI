# Sistema de Correção Automática de Provas 📚

## Descrição do Projeto
Este projeto foi desenvolvido como parte da disciplina de Programação Paralela e Distribuída e consiste em uma aplicação distribuída implementada em Java RMI (Remote Method Invocation) para correção automática de provas fictícias. A aplicação permite que múltiplos clientes se comuniquem com um servidor centralizado, responsável por processar respostas de uma prova com cinco questões de múltipla escolha (A, B, C, D ou E) e calcular a nota final. A persistência de dados é gerenciada por um banco de dados MySQL, que armazena o gabarito das questões e as respostas dos usuários. A interface gráfica, implementada com Java Swing, facilita a interação do usuário com o sistema.

## Funcionalidades Principais

### Cliente:

- Interface gráfica para inserção do nome do usuário e respostas das cinco questões.
- Geração de um arquivo de texto (.txt) contendo as respostas no formato <número da questão>-<resposta> (ex.: 1-A).
- Envio do arquivo ao servidor e exibição da nota final retornada.

### Servidor:
- Recebe e valida o arquivo de texto enviado pelo cliente.
- Consulta o gabarito no banco de dados MySQL para comparar respostas.
- Calcula a nota final (1 ponto por questão correta, 0 para questões não respondidas ou incorretas).
- Armazena as respostas do usuário e a nota final no banco de dados.

### Banco de Dados:
- Banco MySQL.

#### Tabela gabarito:
- id_da_questao (int, chave primária): Identificador da questão.
- resposta_correta (varchar(1)): Resposta correta (A, B, C, D ou E).

#### Tabela respostas_dos_usuarios:
- id (int, chave primária, auto-incremento): Identificador único.
- nome_do_usuario (varchar(50)): Nome do usuário.
- resposta_q1 a resposta_q5 (varchar(1)): Respostas das questões.
- nota_final (int): Nota final calculada.
