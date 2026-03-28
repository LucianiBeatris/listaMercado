// Importa o Scanner para leitura de dados do teclado
import java.util.Scanner

// Lista que armazena todas as mercadorias cadastradas
val listaMercadorias = mutableListOf<Mercadoria>()

// Responsável por ler os dados digitados pelo usuário
val scanner = Scanner(System.`in`)

fun main() {
    var opcao: Int // Variável que guarda a opção do menu

    // Estrutura de repetição que mantém o programa rodando
    do {
        println("\n==== LISTA DE SUPERMERCADO ====")
        println("1 - Adicionar mercadoria")
        println("2 - Remover mercadoria")
        println("3 - Alterar preço")
        println("4 - Listar mercadorias")
        println("0 - Sair")
        print("Escolha uma opção: ")

        // Lê a opção digitada e converte para número
        // Se der erro, assume -1 (opção inválida)
        opcao = scanner.nextLine().toIntOrNull() ?: -1

        // Executa a função escolhida
        when (opcao) {
            1 -> adicionarMercadoria()
            2 -> removerMercadoria()
            3 -> alterarPreco()
            4 -> listarMercadorias()
            0 -> println("Encerrando o programa...")
            else -> println("Opção inválida! Tente novamente.")
        }

    } while (opcao != 0) // Repete até o usuário escolher sair
}

// Função responsável por adicionar uma nova mercadoria
fun adicionarMercadoria() {
    print("\nDigite o nome da mercadoria: ")
    val nome = scanner.nextLine() // Lê o nome

    print("Digite o preço da mercadoria: ")
    val preco = scanner.nextLine().toDoubleOrNull() // Lê o preço

    // Verifica se o preço é válido
    if (preco == null || preco < 0) {
        println("Preço inválido!")
        return
    }

    // Adiciona a mercadoria na lista
    listaMercadorias.add(Mercadoria(nome, preco))
    println("Mercadoria adicionada com sucesso!")
}

// Função responsável por remover uma mercadoria
fun removerMercadoria() {
    // Verifica se a lista está vazia
    if (listaMercadorias.isEmpty()) {
        println("\nA lista está vazia.")
        return
    }

    // Mostra as mercadorias antes de remover
    listarMercadorias()

    print("\nDigite o número da mercadoria que deseja remover: ")
    val indice = scanner.nextLine().toIntOrNull()

    // Validação do índice
    if (indice == null || indice < 1 || indice > listaMercadorias.size) {
        println("Opção inválida!")
        return
    }

    // Remove a mercadoria escolhida
    val removida = listaMercadorias.removeAt(indice - 1)
    println("Mercadoria '${removida.nome}' removida com sucesso!")
}

// Função responsável por alterar o preço de uma mercadoria
fun alterarPreco() {
    // Verifica se a lista está vazia
    if (listaMercadorias.isEmpty()) {
        println("\nA lista está vazia.")
        return
    }

    // Mostra as mercadorias
    listarMercadorias()

    print("\nDigite o número da mercadoria que deseja alterar: ")
    val indice = scanner.nextLine().toIntOrNull()

    // Validação do índice
    if (indice == null || indice < 1 || indice > listaMercadorias.size) {
        println("Opção inválida!")
        return
    }

    print("Digite o novo preço: ")
    val novoPreco = scanner.nextLine().toDoubleOrNull()

    // Validação do preço
    if (novoPreco == null || novoPreco < 0) {
        println("Preço inválido!")
        return
    }

    // Atualiza o preço da mercadoria
    listaMercadorias[indice - 1].preco = novoPreco
    println("Preço alterado com sucesso!")
}

// Função que lista todas as mercadorias cadastradas
fun listarMercadorias() {
    // Verifica se a lista está vazia
    if (listaMercadorias.isEmpty()) {
        println("\nNenhuma mercadoria cadastrada.")
        return
    }

    println("\n==== MERCADORIAS CADASTRADAS ====")

    // Percorre a lista mostrando índice, nome e preço
    for ((indice, mercadoria) in listaMercadorias.withIndex()) {
        println("${indice + 1} - ${mercadoria.nome} | R$ %.2f".format(mercadoria.preco))
    }
}