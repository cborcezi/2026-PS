# BiblioTech
​
Sistema de emprestimo de livros para a biblioteca do campus.
​
## 1. O projeto
​
(escreva aqui, com as suas palavras: quem e o cliente, qual problema o sistema resolve e para quem)

## 2. Historias de usuario
​
| # | Historia de usuario |
|---|---|
| HU01 | Como leitor, quero consultar a disponibilidade de um livro, para saber se posso pega-lo emprestado sem ir ate o balcao. |
| HU02 | Como leitor, quero devolver um livro, para nao ficar com pendencia na biblioteca. |
| HU03 | Como bibliotecaria, quero registrar um emprestimo, para saber quem esta com cada exemplar. |
| HU04 | Como bibliotecaria, quero cadastrar um livro novo, para que ele possa ser encontrado no sistema. |
| HU05 | Como bibliotecaria, quero ver os emprestimos atrasados, para cobrar a devolucao. |
| HU06 | Como leitor, quero reservar um livro que esteja emprestadao, para garantir que eu possa pegá-lo quando estiver disponível. |

## 3. Requisitos
​
### Requisitos funcionais
​
| # | Requisito funcional | Veio da |
|---|---|---|
| RF01 | O sistema deve permitir que a bibliotecaria cadastre um livro no acervo. | HU04 |
| RF02 | O sistema deve permitir que a bibliotecaria cadastre um leitor. | regra de acesso: so quem tem cadastro leva livro |
| RF03 | O sistema deve permitir que o leitor consulte a disponibilidade de um livro. | HU01 |
| RF04 | O sistema deve permitir que a bibliotecaria registre a devolucao de um livro. | HU02 |
| RF05 | O sistema deve permitir que a bibliotecaria registre o emprestimo de um livro. | HU03 |
| RF06 | O sistema deve permitir o leitor reservar um livro que esteja emprestado | HU06 - nosso caderno. |
​
### Requisitos nao funcionais
​
| # | Requisito nao funcional |
|---|---|
| RNF01 | A consulta de disponibilidade deve responder em menos de 3 segundos. |
| RNF02 | Somente usuarios identificados como bibliotecarios podem alterar o acervo. |

## 4. Diagramas (feitos em APS)
​
### Casos de uso
​
![Diagrama de casos de uso do BiblioTech](docs/casos-de-uso.svg)
​
### Classes
​
![Diagrama de classes do BiblioTech](docs/classes.svg)

## 5. O que o codigo devolveu ao diagrama (Aula 37)

- Livro ganhou o atributo disponivel: boolean, porque estaDisponivel() precisa guardar o estado.
- Leitor ganhou livrosEmMaos: int, porque podePegarEmprestado() compara com o limite.

## 6. Como executar

No Codespace, dentro da pasta `bibliotech`:

```
javac*.java
java TesteRequisitos
java TelaBiblioteca
```

`TesteRequisitos` confere os requisitos no terminal. `TelaBiblioteca` abre a janela na area trabalho do Codespace (porta 6080).

## 7. Requisitos e verificacoes

| # | onde esta no codigo | Como verifico |
| --- | --- | --- |
| RF01 | `Biblioteca.cadastrarLivro()` | TesteRequisitos: 1 verificacao RF01 |
| RF02 | `Biblioteca.cadastrarLeitor()` | TesteRequisitos: 1 verificacao RF02 |
| RF03 | `Biblioteca.buscarLivro()` e `Livro.estaDisponivel()`; area do acervo na janela | TesteRequisitos: 2 verificacoes RF03 |
| RF04 | `Biblioteca.devolver()`, que chama `Emprestimo.registrarDevolucao()`; botao Devolver | TesteRequisitos: 3 verificacoes RF04 |
| RF05 | `Biblioteca.emprestar()`, que chama `Emprestimo.realizarEmprestimo()`; botao Emprestar | TesteRequisitos: 5 verificacoes RF05 |
| RF06 | ainda nao implementado | sem verificacao |

## 8. O que o BiblioTech ainda nao faz

- HU05: ver os emprestimos atrasados. O emprestimo ainda nao tem prazo.
- RNF02: qualquer pessoa que abre a janela pode emprestar e devolver; nao ha login de bibliotecario.
- Cadastrar livro e leitor pela janela: hoje o cadastro esta no `main` de `TelaBiblioteca`.
- Guardar os dados: ao fechar o programa, os emprestimos se perdem.
- Reservar livros: o sistema ainda não permite que o leitor reserve um livro que esteja emprestado.

## 9. Persistência de Dados
O sistema utiliza o **MariaDB** para armazenar os dados dos livros no banco `bibliotech`.

- `Conexao.java`: realiza a conexão com o banco de dados.
- `LivroDAO.java`: implementa os métodos para adicionar, atualizar e excluir livros.
- `TesteConexao.java`: testa a conexão com o banco.
- `TesteLivroDAO.java`: testa a inserção, atualização e exclusão de um livro pelo ID.

### Como executar

Configure as variáveis de ambiente `DB_USER` e `DB_PASSWORD`, utilizadas para acessar o banco:

```bash
export DB_USER="seu_usuario"
export DB_PASSWORD="sua_senha"
```

Na pasta `bibliotech`, execute:

```bash
javac -cp "./lib/*" Conexao.java LivroDAO.java TesteConexao.java TesteLivroDAO.java
java -cp ".:./lib/*" TesteConexao
java -cp ".:./lib/*" TesteLivroDAO
```

## Banco de dados: como recriar

A estrutura está em `banco.sql`. No Codespace, dentro da pasta `bibliotech`:

```bash
sudo service mariadb start
sudo mariadb < banco.sql
```

O arquivo cria o banco `bibliotech` e a tabela `livros`, já com a coluna `capa`. O usuário `bibliotech` e a senha dele não estão no arquivo: crie como na Aula 42 e informe pelas variáveis `DB_USER` e `DB_PASSWORD`.

## Correções da Aula 47

| # | Sintoma | Causa | Onde corrigi | Como verifico |
|---|---|---|---|---|
| P1 | Livro lido do banco aparecia como emprestado | O construtor `id` não iniciava `disponivel` | `Livro.java` | `java -cp ".:lib/*" TesteCorrecoes` |
| P2 | `ALTER TABLE` recusado, erro 1142 | O usuário `bibliotech` não pode mudar a estrutura | `banco.sql`, rodado como administrador | `DESCRIBE livros;` |
| P3 | O cadastro com validação não compilava | A chamada mandava um `Livro` e o DAO recebe título, autor e ano | `TelaCadastroLivro.java` | Botão Novo Livro e `TesteCorrecoes` |
| P4 | A busca dizia "Livro não encontrado" com o banco parado | O DAO devolvia `null` para dois motivos diferentes | `LivroDAO.java` e `TelaLivros.java` | Parar o MariaDB e buscar |

## Emprestimos (Aula 49)

O emprestimo e a devolucao passaram a morar no banco. Um livro esta disponivel quando nao existe emprestimo dele sem data de devolucao: a disponibilidade deixou de ser um atributo e virou uma pergunta ao banco.

| Camada | Arquivo | O que faz |
|---|---|---|
| tabela | `banco.sql` (tabela `emprestimos`) | liga um livro a um leitor, com a data da retirada, o prazo e a data da devolucao; duas chaves estrangeiras |
| regras | `EmprestimoDAO.registrarEmprestimo()` | recusa, com o motivo: livro que nao existe, leitor que nao existe, livro ja emprestado, leitor no limite |
| DAO | `EmprestimoDAO.java` | registra emprestimo e devolucao, responde se um livro esta disponivel, lista os emprestados agora |
| janela | `TelaEmprestimos.java` | o balcao: emprestar, devolver e ver quem esta com cada livro |
| teste | `TesteEmprestimos.java` | 15 verificacoes de RF03, RF04 e RF05 contra o banco |

O prazo de devolucao e de 7 dias (`EmprestimoDAO.PRAZO_DIAS`).

Para conferir:

```
sudo mariadb < banco.sql
javac -cp ".:lib/*" *.java
java -cp ".:lib/*" TesteEmprestimos
java -cp ".:lib/*" TelaEmprestimos
```

O que ainda falta: os relatorios (quem esta atrasado, a situacao do acervo) e uma tela que junte as janelas. A `TelaBiblioteca` da Aula 40 continua no projeto, mas trabalha so na memoria.

## O BiblioTech completo (Aula 50)

As secoes 6 a 8, acima, descrevem a primeira versao do sistema (Aula 41), que trabalhava so na memoria. Esta secao descreve o sistema como ele e hoje, com banco de dados.

### Como executar

No Codespace, dentro da pasta `bibliotech`:

```
sudo service mariadb start
sudo mariadb < banco.sql
export DB_USER=bibliotech
read -rs -p "Senha do banco: " DB_PASSWORD; echo; export DB_PASSWORD
javac -cp ".:lib/*" *.java
java -cp ".:lib/*" TelaPrincipal
```

A `TelaPrincipal` abre na area de trabalho do Codespace (porta 6080) e tem um botao para cada janela: Livros, Leitores, Emprestimos e Relatorios.

### Requisitos, onde estao e como verifico

| # | O que o sistema faz | Onde esta | Como verifico |
|---|---|---|---|
| RF01 | cadastrar um livro | `LivroDAO`, `TelaCadastroLivro` | `TesteCorrecoes` |
| RF02 | cadastrar um leitor | `LeitorDAO`, `TelaLeitores` | `TesteLeitores` |
| RF03 | consultar a disponibilidade de um livro | `EmprestimoDAO.livroDisponivel()`; relatorio Acervo e situacao | `TesteEmprestimos`, `TesteRelatorios` |
| RF04 | registrar a devolucao | `EmprestimoDAO.registrarDevolucao()`, `TelaEmprestimos` | `TesteEmprestimos` |
| RF05 | registrar o emprestimo | `EmprestimoDAO.registrarEmprestimo()`, `TelaEmprestimos` | `TesteEmprestimos` |
| HU05 | ver os emprestimos atrasados | `RelatorioDAO.emprestimosAtrasados()`, `TelaRelatorios` | `TesteRelatorios` |

Os quatro relatorios: Acervo e situacao, Emprestados agora, Atrasados e Por leitor.

Para rodar todos os testes:

```
java -cp ".:lib/*" TesteCorrecoes
java -cp ".:lib/*" TesteLeitores
java -cp ".:lib/*" TesteEmprestimos
java -cp ".:lib/*" TesteRelatorios
java TesteRequisitos
```

### O que o BiblioTech ainda nao faz

- RNF02: nao ha login. Qualquer pessoa que abre o sistema pode cadastrar, emprestar e devolver.
- Dois balcoes ao mesmo tempo: o emprestimo pergunta e depois grava, sem transacao.
- Renovar emprestimo, cobrar multa e excluir leitor pela janela.
- A `TelaBiblioteca` da Aula 40 continua no projeto como registro da primeira versao; ela nao usa o banco.