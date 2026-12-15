
# Biblioteca de Hogwarts

Aplicativo Android para gerenciar livros da Biblioteca de Hogwarts: cadastro, consulta, edição e exclusão de livros mágicos organizados por seção.

## Identificação

- **Aluno:** Vítor Antenor de Oliveira Orrico
- **Turma:** G-101662
- **Tema:** Biblioteca

## Tecnologias

- Java
- XML
- SQLite
- RecyclerView
- JUnit 4

## Requisitos funcionais
(Temas e requisitos gerados por IA)

- **RF01:** O app deve permitir cadastrar um livro com título, autor, ano e seção.
- **RF02:** O app deve listar todos os livros cadastrados.
- **RF03:** O app deve exibir os detalhes de um livro buscando pelo seu id.
- **RF04:** O app deve permitir editar os dados de um livro.
- **RF05:** O app deve permitir excluir um livro, depois que o usuário confirmar.
- **RF06:** O app deve recusar livros com título ou autor vazios, ano inválido ou seção inexistente.
- **RF07:** O app deve calcular o prazo de empréstimo pela seção (Seção Restrita: 3 dias; demais seções: 14 dias).

## Estrutura

- `model`: `Livro`
- `data`: `BancoHelper` (cria o banco) e `LivroDao` (CRUD com `ContentValues` e `?`, sem concatenar SQL)
- `validacao`: `LivroValidator`, `RegrasEmprestimo` e `DadosInvalidosException`
- `ui`: `MainActivity`, `FormLivroActivity`, `DetalheLivroActivity`, `LivroAdapter` e `TelaHelper`

## Matriz de rastreabilidade

| Requisito | Classe | Teste |
|---|---|---|
| RF01 | `FormLivroActivity`, `LivroDao.inserir` | Manual |
| RF02 | `MainActivity`, `LivroAdapter`, `LivroDao.listarTodos` | Manual |
| RF03 | `DetalheLivroActivity`, `LivroDao.buscarPorId` | Manual |
| RF04 | `FormLivroActivity`, `LivroDao.atualizar` | Manual |
| RF05 | `DetalheLivroActivity`, `LivroDao.excluir` | Manual |
| RF06 | `LivroValidator`, `DadosInvalidosException` | `LivroValidatorTest` (5 testes) |
| RF07 | `RegrasEmprestimo` | `RegrasEmprestimoTest` (3 testes) |

<img src="docs/prints/testes.png" alt="Testes JUnit passando" width="500">

## Como rodar

1. Clone o repositório:
   ```bash
   git clone https://github.com/vitororrico-senai/ProjetoFinal---Programa-o-de-Aplicativos.git
   ```
2. Abra no Android Studio e aguarde o Gradle sincronizar.
3. Rode a configuração `app` num celular ou emulador com Android 7.0 ou superior.

Testes: botão direito em `app/src/test/java/.../validacao` > **Run 'Tests in validacao'**.

## Telas

| Lista | Cadastro | Validação |
|---|---|---|
| <img src="docs/prints/05_lista.png" alt="Lista" width="200"> | <img src="docs/prints/02_cadastro.png" alt="Cadastro" width="200"> | <img src="docs/prints/03_validacao.png" alt="Validação" width="200"> |

| Detalhes | Seção Restrita | Exclusão |
|---|---|---|
| <img src="docs/prints/06_detalhes.png" alt="Detalhes" width="200"> | <img src="docs/prints/07_detalhes_restrita.png" alt="Seção Restrita" width="200"> | <img src="docs/prints/09_exclusao.png" alt="Exclusão" width="200"> |

## Defeito corrigido com o depurador

**Sintoma:** no modo escuro do celular, a lista de seções do cadastro ficava com texto preto sobre fundo escuro, ilegível.

**Onde estava:** breakpoint em `spinnerSecao.setAdapter(adapterSecoes);` no `FormLivroActivity.configurarSpinner()`. Pelo Evaluate Expression vi que o aparelho estava em modo escuro (`UI_MODE_NIGHT_YES` = `true`), que o texto tinha cor fixa `#111111` (`item_secao.xml`) e que o fundo da lista vinha do tema DayNight, que escurece nesse modo.

**Correção:** `android:popupBackground="@drawable/bg_campo"` no Spinner, deixando o fundo sempre amarelo.

| Antes | Depurador | Depois |
|---|---|---|
| <img src="docs/prints/defeito_antes.png" alt="Antes" width="200"> | <img src="docs/prints/defeito_depurador.png" alt="Depurador" width="200"> | <img src="docs/prints/defeito_depois.png" alt="Depois" width="200"> |

Projeto escolar sem fins comerciais. Harry Potter e Hogwarts pertencem aos seus donos.
