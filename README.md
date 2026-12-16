# Agenda de Contatos

Aplicação desktop simples em **Java + Swing** para gerenciar uma lista de contatos. Você digita um nome e pode adicionar, remover, buscar e contar os contatos da agenda.

## Funcionalidades

| Botão | O que faz |
| --- | --- |
| **Adicionar** | Adiciona o nome digitado à lista. Se o campo estiver vazio, mostra um aviso |
| **Remover** | Remove o contato selecionado na lista. Avisa se a lista está vazia ou se nenhum contato foi selecionado |
| **Listar** | Mostra uma mensagem com o total de contatos cadastrados (ou avisa que a agenda está vazia) |
| **Buscar** | Procura o nome digitado na lista, sem diferenciar maiúsculas de minúsculas, e informa se foi encontrado |

## Tecnologias

- Java
- Swing (`JFrame`, `JList`, `DefaultListModel`, `JOptionPane`)
- Layout `GridBagLayout`

## Estrutura do projeto

```
src/
└── projeto2/
    └── AgendaContatos.java
```

## Como executar

**Pré-requisito:** JDK instalado (Java 8 ou superior).

### Pelo terminal

```bash
# Compilar
javac -d out src/projeto2/AgendaContatos.java

# Executar
java -cp out projeto2.AgendaContatos
```

### Por uma IDE

Abra o projeto no Eclipse, IntelliJ ou NetBeans e execute a classe `AgendaContatos`.

## Como usar

1. Digite o nome do contato no campo de texto.
2. Clique em **Adicionar** para incluir na lista.
3. Para remover, clique no contato na lista e depois em **Remover**.
4. Para buscar, digite o nome no campo e clique em **Buscar**.
5. Clique em **Listar** para ver quantos contatos existem.

## Autor

Projeto acadêmico desenvolvido por **SEU NOME**.
