import kotlin.collections.mutableListOf
import kotlin.math.PI // Importa o valor de PI da biblioteca padrão para mais precisão
import java.time.LocalDate // Importamos a biblioteca moderna para lidar com datas.
val erro =("Erro! Apenas números são permitidos. Tente novamente.")
val erro2 =("Erro! Valores iguais não são permitidos. Tente novamente.")
fun main() {
    var executarPrograma = true
    while (executarPrograma) {
        println("\n==========================")
        println("===   MENU PRINCIPAL   ===")
        println("==========================")
        println("=== 1 - HORA DE CODAR 1 ===")
        println("=== 2 - HORA DE CODAR 2 ===")
        println("=== 3 - HORA DE CODAR 3 ===")
        println("=== 4 - HORA DE CODAR 4 ===")
        println("=== 5 - Sair do Programa ===")
        print("\nEscolha uma opção: ")
        val opcao = readlnOrNull()?.toIntOrNull() ?: 0

        when (opcao) {
            1 -> subMenuHdc1()
            2 -> subMenuHdc2()
            3 -> subMenuHdc3()
            4 -> subMenuHdc4()
            5 -> executarPrograma = false
            else -> println("Opção inválida! Por favor, escolha um número do menu.")
        }
    }
    println("Programa finalizado.")
}
fun subMenuHdc1(){
    var voltar = false
    while (!voltar) {
        println("\n--- MENU HORA DE CODAR 1 ---")
        println("1 - Ex 1")
        println("2 - Ex 2")
        println("3 - Ex 3")
        println("4 - Ex 4")
        println("5 - Voltar ao Menu Principal")
        print("Escolha qual exercício resolver: ")
        val opcaoExercicio = readlnOrNull()?.toIntOrNull() ?: 0
        when(opcaoExercicio) {
            1 -> hc1Ex1()
            2 -> hc1Ex2()
            3 -> hc1Ex3()
            4 -> hc1Ex4()
            5 -> voltar = true
            else -> println("Opção inválida!")
        }
    }

}
fun subMenuHdc2(){
    var voltar = false
    while (!voltar) {
        println("\n--- MENU HORA DE CODAR 2 ---")
        println("1 - Ex 1")
        println("2 - Ex 2")
        println("3 - Ex 3")
        println("4 - Ex 4")
        println("5 - Ex 5")
        println("6 - Ex 6")
        println("7 - Ex 7")
        println("8 - Ex 8")
        println("9 - Ex 9")
        println("10 - Ex 10")
        println("11 - Ex 11")
        println("12 - Voltar ao Menu Principal")
        print("Escolha qual exercício resolver: ")
        val opcaoExercicio = readlnOrNull()?.toIntOrNull() ?: 0
        when(opcaoExercicio) {
            1 -> hc2Ex1()
            2 -> hc2Ex2()
            3 -> hc2Ex3()
            4 -> hc2Ex4()
            5 -> hc2Ex5()
            6 -> hc2Ex6()
            7 -> hc2Ex7()
            8 -> hc2Ex8()
            9 -> hc2Ex9()
            10 -> hc2Ex10()
            11 -> hc2Ex11()
            12 -> voltar = true
            else ->
                println("Exercício não encontrado.\nOpção inválida!")

        }
    }
}

fun subMenuHdc3(){
    var voltar = false
    while (!voltar) {
        println("\n--- MENU HORA DE CODAR 3 ---")
        println("1 - Ex 1")
        println("2 - Ex 2")
        println("3 - Ex 3")
        println("4 - Ex 4")
        println("5 - Ex 5")
        println("6 - Ex 6")
        println("7 - Ex 7")
        println("8 - Ex 8")
        println("9 - Ex 9")
        println("10 - Ex 10")
        println("11 - Ex 11")
        println("12 - Voltar ao Menu Principal")
        print("Escolha qual exercício resolver: ")
        val opcaoExercicio = readlnOrNull()?.toIntOrNull() ?: 0
        when(opcaoExercicio) {
            1 -> hc3Ex1()
            2 -> hc3Ex2()
            3 -> hc3Ex3()
            4 -> hc3Ex4()
            5 -> hc3Ex5()
            6 -> hc3Ex6()
            7 -> hc3Ex7()
            8 -> hc3Ex8()
            9 -> hc3Ex9()
            10 -> hc3Ex10()
            11 -> hc3Ex11()
            12 -> voltar = true
            else ->
                println("Exercício não encontrado.\nOpção inválida!")
        }
    }
}

fun subMenuHdc4() {
    var voltar = false
    while (!voltar) {
        println("\n--- MENU HORA DE CODAR 4 ---")
        println("1 - Ex 1")
        println("2 - Ex 2")
        println("3 - Ex 3")
        println("4 - Voltar ao Menu Principal")
        print("Escolha qual exercício resolver: ")
        val opcaoExercicio = readlnOrNull()?.toIntOrNull() ?: 0
        when(opcaoExercicio) {
            1 -> hc4Ex1()
            2 -> hc4Ex2()
            3 -> hc4Ex3()
            4 -> voltar = true
            else -> println("Opção inválida!")
        }
    }
}


fun hc1Ex1() { println("Escreva um programa que crie uma variável chamada 'nome_do_carro' \ne atribua-a um valor 'Fusca'. Exiba-a ao usuário.")
    var nomeDoCarro = "Fusca"
    var usuario = "Lilith"
    println("$usuario, seu carro é um $nomeDoCarro")
}

fun hc1Ex2() {
    println("Escreva um programa em que o usuário informe o seu nome e exiba a mensagem 'Olá, [NomeDoUsuario]'.")
    var nome: String
    println("Digite o seu nome : ")

    nome = readln ()
    println("Olá, $nome")
}

fun hc1Ex3() {
    println("Escreva um programa em que o usuário informe o seu nome e sua idade. Exiba a mensagem 'Olá, [NomeDoUsuario]! Sua Idade é: [IdadeDoUsuario] Anos'.")
    var nome: String
    println("Digite o seu nome: ")
    nome = readln()

    println ("Digite o sua idade: ")
    var idade = readln().toInt()


    if (idade>1)
    { println("Olá, $nome! Sua Idade é: $idade Ano")

    }
    else
    {
        println("Olá, $nome! Sua Idade é: $idade Ano")
    }
}
fun hc1Ex4() {
    // Apresentação do menu para o usuário
    println("Calculadora de Áreas de Figuras Planas")
    println("======================================")
    println("Escolha a figura desejada:")
    println("1 - Retângulo")
    println("2 - Quadrado")
    println("3 - Losango")
    println("4 - Trapézio")
    println("5 - Paralelogramo")
    println("6 - Triângulo")
    println("7 - Círculo")
    println("======================================")
    print("Digite o número da opção: ")

    // readln() lê a linha que o usuário digitou como um texto (String)
    // toIntOrNull() tenta converter o texto para um número inteiro. Se falhar, retorna null.
    val figuraEscolhida = readln().toIntOrNull()

    // 'when' é o equivalente do 'escolha' do Portugol. É mais poderoso.
    when (figuraEscolhida) {
        1 -> { // Retângulo
            println("\n--- Área do Retângulo ---")
            print("Qual a altura do seu retângulo? ")
            val alturaRetangulo = readln().toDouble() // Lê e já converte para número decimal (Double)

            print("Qual a medida da base do seu retângulo? ")
            val baseRetangulo = readln().toDouble()

            val area = baseRetangulo * alturaRetangulo
            // Usamos "$area" para inserir o valor da variável diretamente no texto
            println("\nA Área do seu retângulo é: $area")
        }
        2 -> { // Quadrado
            println("\n--- Área do Quadrado ---")
            print("Qual a medida do lado do seu quadrado? ")
            val lado = readln().toDouble()

            val area = lado * lado
            println("\nA Área do seu quadrado é: $area")
        }
        3 -> { // Losango
            println("\n--- Área do Losango ---")
            print("Qual a medida da diagonal maior? ")
            val dMaior = readln().toDouble()
            print("Qual a medida da diagonal menor? ")
            val dMenor = readln().toDouble()

            val area = (dMaior * dMenor) / 2
            println("\nA Área do seu losango é: $area")
        }
        4 -> { // Trapézio
            println("\n--- Área do Trapézio ---")
            print("Qual a medida da base maior? ")
            val bMaior = readln().toDouble()
            print("Qual a medida da base menor? ")
            val bMenor = readln().toDouble()
            print("Qual a altura? ")
            val altura = readln().toDouble()

            val area = ((bMaior + bMenor) * altura) / 2
            println("\nA Área do seu trapézio é: $area")
        }
        5 -> { // Paralelogramo
            println("\n--- Área do Paralelogramo ---")
            print("Qual a altura? ")
            val altura = readln().toDouble()
            print("Qual a base? ")
            val base = readln().toDouble()

            val area = base * altura
            println("\nA Área do seu paralelogramo é: $area")
        }
        6 -> { // Triângulo
            println("\n--- Área do Triângulo ---")
            print("Qual a altura? ")
            val altura = readln().toDouble()
            print("Qual a base? ")
            val base = readln().toDouble()

            val area = (base * altura) / 2
            println("\nA Área do seu triângulo é: $area")
        }
        7 -> { // Círculo
            println("\n--- Área do Círculo ---")
            print("Qual o raio? ")
            val raio = readln().toDouble()

            val area = PI * raio * raio
            println("\nA Área do seu círculo é: $area")
        }
        else -> { // Equivalente ao 'caso contrario'
            println("\nOpção inválida! Você deve digitar um número de 1 a 7.")
        }
    }
}

fun hc2Ex1() {
    println("Escreva um programa em que o usuário informe dois números. Então escreva\nem tela o maior deles.")
    println("==================================================================================================")
    var num1: Int
    var num2: Int

    println("Informe o primeiro número: ")
    num1=readln().toInt()
    println("Informe o segundo número: ")
    num2=readln().toInt()

    if(num1 > num2) {
        println("O número $num1 é maior. ")
    } else if(num1 == num2){
        println("Os números sâo iguais. ")
    } else {
        println("O número $num2 é o maior. ")
    }
    println("==================================================================================================")
}

fun hc2Ex2() {
    println("Faça um programa que leia um valor informado pelo usuário e diga se o valor\ninformado é positivo, negativo ou zero.")
    println("==================================================================================================")
    var valor:Int
    println("Informe um valor: ")
    valor = readln().toInt()
    if ( valor > 0) {
        println("O valor é positivo.")
    }      else if ( valor < 0){
        println("O valor é positivo.")
    }   else{
        println("O valor é zero.")
    }

    println("==================================================================================================")
}

fun hc2Ex3() {
    println("Faça um programa para ler 3 valores (considere que não serão informados\nvalores iguais) e escrever o maior deles.")
    println("==================================================================================================")

    val numeros = mutableListOf<Double>()

    // Usamos um loop 'while' para adicionar números à lista até termos 3 válidos.
    while (numeros.size < 3) {
        // Pedimos um número baseado no tamanho atual da lista (1º, 2º, 3º).
        print("Informe o ${numeros.size + 1}º número: ")
        val input = readln()
        val numero = input.toDoubleOrNull()

        // 1. Checamos se a entrada é um número válido.
        if (numero == null) {
            println(erro)
            continue // Pula para a próxima iteração do loop.
        }

        // 2. Checamos se o número já foi inserido antes.
        if (numeros.contains(numero)) {
            println(erro2)
            continue // Pula para a próxima iteração.
        }

        // Se passou nas duas checagens, adicionamos à lista.
        numeros.add(numero)
    }
    println("O maior número é: ${numeros.maxOrNull()}")
    println("==================================================================================================")
}

fun hc2Ex4() {
    println("Faça um programa que leia 3 valores informados pelo usuário (considere que\nnão serão informados valores iguais) e escrever a soma dos 2 maiores.")
    println("==================================================================================================")

    val numeros = mutableListOf<Double>()

    while (numeros.size < 3) {
        print("Informe o ${numeros.size + 1}º número: ")
        val numero = readln().toDoubleOrNull()

        if (numero == null) {
            println(erro)
            continue
        }

        if (numeros.contains(numero)) {
            println(erro2)
            continue
        }

        numeros.add(numero)
    }
    // Ordena a lista em ordem decrescente, pega os dois primeiros e soma.
    val soma = numeros.sortedDescending().take(2).sum()


    println("A soma dos dois maiores valores é: $soma")
    println("==================================================================================================")
}

fun hc2Ex5() {
    println("Faça um programa que leia 6 valores informados pelo usuário, calcule, exiba os\nnúmeros informados e escreva a média aritmética desses valores lidos.")
    println("==================================================================================================")
    val totalDeNumeros = 6
    var numeros =mutableListOf<Double>()
    var input: Double?
    println("Informe $totalDeNumeros números válidos e que não se repitam.")
    for (i in 1..totalDeNumeros){
        do{
            print("Informe o ${i}º número: ")
            input=readln().toDoubleOrNull()
            if(input==null){
                println(erro)
            }

            if (numeros.contains(input)){
                println(erro2)
            }
        }while(input==null||numeros.contains(input))
        numeros.add(input)
    }
    println("\nOs números informados foram:")
    numeros.forEach { numero ->
        println(numero)
    }
    val media = numeros.average()

    println("\nA média aritmética dos seis valores é: $media")
    println("==================================================================================================")
}

fun hc2Ex6() {
    println("Faça um programa que receba quatro valores informados pelo usuário, mas\ninforme somente o primeiro, o último e o maior de todos eles (considere que todos\nos números informados serão diferentes)")
    println("==================================================================================================")
    val totalDeNumeros = 4
    var numeros =mutableListOf<Double>()
    var input: Double?
    println("Informe $totalDeNumeros números válidos e que não se repitam.")
    for (i in 1..totalDeNumeros){
        do{
            print("Informe o ${i}º número: ")
            input=readln().toDoubleOrNull()
            if(input==null){
                println(erro)
            }

            if (numeros.contains(input)){
                println(erro2)
            }
        }while(input==null||numeros.contains(input))
        numeros.add(input)
    }

    val primeiroValor = numeros.first() // Pega o primeiro elemento da lista
    val ultimoValor = numeros.last()    // Pega o último elemento da lista
    val maiorValor = numeros.maxOrNull()  // Encontra o maior valor na lista
    println("O primeiro valor informado foi: $primeiroValor")
    println("O último valor informado foi: $ultimoValor")
    println("O maior de todos os valores é: $maiorValor")
    println("==================================================================================================")
}

fun hc2Ex7() {
    println("Faça um programa que leia 6 números que o usuário vai informar. Todos os\nnúmeros lidos com valor inferior a 72 devem ser somados. Escreva o valor final da\nsoma efetuada e também todos valores que o usuário informou.")
    println("==================================================================================================")
    var numeros= mutableListOf<Double>()
    var soma: Double = 0.0
    // Laço para ler os 6 números do usuário
    var count = 0
    val limit = 6
    while (count < limit) {
        print("Informe o ${count + 1}º número: ")
        var numero= readln().toDouble()
        numeros.add(numero)

        if(numero< 72){
            soma += numero

        }

        count++

    }


    println("Todos os números informados foram: ${numeros.joinToString(", ")}")
    println("A soma dos valores inferiores a 72 é: $soma")
    println("==================================================================================================")
}

fun hc2Ex8() {
    println("Escreva um programa que calcule a média de quatro números informados pelo\nusuário, mas somente se esses números forem maiores que 0 e menores que 10.\nNo final, se a média for maior que cinco o usuário receberá uma mensagem 'Você\npassou no teste'. Em qualquer outra situação, ele receberá uma mensagem de\n'tente novamente'")
    println("==================================================================================================")
    var notas= mutableListOf<Double>()
    // Laço para ler os 6 números do usuário
    var count = 0
    val limit = 4
    while (count < limit) {
        print("Informe a ${count + 1}º nota: ")
        var nota= readln().toDouble()
        if(nota>0 && nota<10){
            notas.add(nota)
        }

        count++

    }
    var media = notas.average()

    if(media>5){
        println("Sua média foi $media. \nParabéns, você passou no teste!")
    } else{
        println("Sua média foi $media. \nVocê não atingiu a nota minima para passar, tente novamente!")
    }
    println("==================================================================================================")
}

fun hc2Ex9() {
    println("Escreva um programa para ler o ano de nascimento de uma pessoa e escrever\numa mensagem que diga se ela poderá ou não votar este ano.")
    println("==================================================================================================")
    // --- 1. OBTENDO A DATA ATUAL ---
    // Usamos LocalDate.now() para pegar a data atual de forma simples e segura.
    val dataAtual = LocalDate.now()
    val anoAtual = dataAtual.year
    val mesAtual = dataAtual.monthValue

    println("--- Consulta de Elegibilidade para Votação ---")
    println("Vamos verificar se você pode votar em $anoAtual.\n")

    // --- 2. LENDO E VALIDANDO O ANO DE NASCIMENTO ---
    var anoNascimento: Int
    while (true) { // Laço infinito que só será quebrado com um input válido.
        print("Por favor, digite o seu ANO de nascimento (ex: 2005): ")
        val inputAno = readln().toIntOrNull() // Tenta converter para Int, retorna null se falhar.

        // Verificamos se a conversão funcionou E se o ano está no intervalo válido.
        if (inputAno != null && inputAno in 1900..anoAtual) {
            anoNascimento = inputAno
            break // Quebra o laço, pois o ano é válido.
        } else {
            println("--> Ano inválido! Por favor, digite um ano realista entre 1900 e $anoAtual.")
        }
    }

    // --- 3. LENDO E VALIDANDO O MÊS DE NASCIMENTO ---
    var mesNascimento: Int
    while (true) {
        print("Agora, digite o MÊS do seu nascimento (um número de 1 a 12): ")
        val inputMes = readln().toIntOrNull()

        if (inputMes != null && inputMes in 1..12) {
            mesNascimento = inputMes
            break // Quebra o laço, pois o mês é válido.
        } else {
            println("--> Mês inválido! O número deve ser entre 1 e 12.")
        }
    }

    // --- 4. CALCULANDO A IDADE CORRETA ---
    // A lógica de cálculo é a mesma do seu código Portugol.
    var idade = anoAtual - anoNascimento

    // Se o mês de aniversário ainda não chegou este ano, a pessoa não completou a idade.
    if (mesNascimento > mesAtual) {
        idade-- // Forma curta de escrever idade = idade - 1
    }

    // --- 5. EXIBINDO O RESULTADO FINAL ---
    println("\n--------------------------------------------")
    println("Sua idade atual é: $idade anos.\n")

    if (idade >= 16) {
        println("Parabéns! Você já tem idade para votar este ano.")
    } else {
        println("Você ainda não tem 16 anos completos, portanto não poderá votar este ano.")
    }
    println("==================================================================================================")
}

fun hc2Ex10() {
    println("Tendo como entrada a altura e o gênero designado ao nascer (codificado da\nseguinte forma: 1: feminino - 2: masculino - ) de uma pessoa, construa um\nprograma que calcule e imprima seu peso ideal, utilizando as seguintes fórmulas.")
    println("==================================================================================================")
    var sexoBiologicoEscolhido: Int
    println("1-Sexo Biológico Femenino\n")
    println("2-Sexo Biológico Masculino\n")
    print("Escolha uma das opções (1 ou 2): ")
    sexoBiologicoEscolhido=readln().toInt()
    when (sexoBiologicoEscolhido){
        1-> pesoIdealFeminino()
        2-> pesoIdealMasculino()
    }
    println("==================================================================================================")
}
fun pesoIdealFeminino(){
    println("\n=============== PESO IDEAL FEMININO ===============\n")
    var peso: Double
    print("Qual a altura da pessoa em questão (em metros, ex: 1.65)? ")
    val alturaFeminina = readln().replace(',', '.').toDoubleOrNull()

    if (alturaFeminina == null) {
        println("erro")
        return
    }
    peso = (62.1 * alturaFeminina) - 44.7
    val pesoFormatado = String.format("%.2f", peso)

    println("\nSeguindo a fórmula (62.1 x $alturaFeminina) - 44.7:")
    println("O peso ideal dessa pessoa é: $pesoFormatado kg")
    println("\n===================================================\n")
}
fun pesoIdealMasculino(){
    println("\n=============== PESO IDEAL MASCULINO ===============\n")
    var peso: Double
    print("Qual a altura da pessoa em questão (em metros, ex: 1.65)? ")
    val alturaMasculina= readln().replace(',', '.').toDoubleOrNull()

    if (alturaMasculina == null) {
        println("erro")
        return
    }
    peso= (72.7 * alturaMasculina) - 58
    val pesoFormatado = String.format("%.2f", peso)

    println("\nSeguindo a fórmula (72,7 x $alturaMasculina)− 58:")
    println("O peso ideal dessa pessoa é: $pesoFormatado kg")
    println("\n===================================================\n")
}
fun hc2Ex11() {
    println("Escreva um programa para ler 2 valores inteiros informados pelo usuário e uma das\nseguintes operações a serem executadas (codificada da seguinte forma:\n1. Adição, 2.Subtração, 3. Divisão, 4. Multiplicação).\nO programa deve calcular e escrever o resultado dessa operação sobre os dois valores\nlidos. \n" +
            "\n" +
            "Observação: Considere que só serão lidos os valores 1, 2, 3 ou 4 para as operações.")
    println("==================================================================================================")
    println("\n-------------------------------\n")
    println("--------MINI CALCULADORA--------")
    println("-------------------------------")
    println("=== 1 - ADIÇÃO ===")
    println("=== 2 - SUBTRAÇÃO ===")
    println("=== 3 - DIVISÃO ===")
    println("=== 4 - MULTIPLICAÇÃO ===")
    println("-------------------------------")
    print("Escolha uma opção: ")
    println("-------------------------------")
    var operacao = readln().toIntOrNull() ?:0

    when (operacao) {
        1-> adicao()
        2-> subtracao()
        3-> divisao()
        4-> multiplicacao()
        else -> println("Opção inválida! Por favor, escolha um número da operação a ser executada.")
    }
    println("==================================================================================================")

}
fun primeiroNumero(): Int{
    print("Informe o 1º valor: ")
    var numero = readln().toIntOrNull() ?:0
    return numero
}
fun segundoNumero(): Int{
    print("Informe o 2º valor: ")
    var numero = readln().toIntOrNull() ?:0
    return numero
}
fun adicao(){
    println("\n=============== ADIÇÃO ===============\n")
    var numPri = primeiroNumero()
    var numSeg = segundoNumero()
    var resultado = numPri + numSeg
    println("A adição de $numPri + $numSeg é: $resultado")
    println("\n=======================================\n")
}
fun subtracao(){
    println("\n=============== SUBTRAÇÃO ===============\n")
    var numPri = primeiroNumero()
    var numSeg = segundoNumero()
    var resultado = numPri - numSeg
    println("A subtração de $numPri + $numSeg é: $resultado")
    println("\n=========================================\n")
}
fun divisao(){
    println("\n=============== DIVISÃO ===============\n")
    var numPri = primeiroNumero()
    var numSeg = segundoNumero()
    var resultado = numPri / numSeg
    println("A divisão de $numPri / $numSeg é: $resultado")
    println("\n=======================================\n")
}
fun multiplicacao(){
    println("\n=============== MULTIPLIÇÃO ===============\n")
    var numPri = primeiroNumero()
    var numSeg = segundoNumero()
    var resultado = numPri * numSeg
    println("A multiplicação de $numPri * $numSeg é: $resultado")
    println("\n===========================================\n")
}


fun hc3Ex1() {
    val tempoInicial = 30
    println("==================================================================================================")
    println("ALERTA: Uma bomba foi plantada! Contagem regressiva iniciada...")
    println("==================================================================================================")
    Thread.sleep(2000)
    for (timer in tempoInicial downTo 1) {
        val blocosRestantes = timer
        val blocosApagados = tempoInicial - timer


        val fusivelAceso = "▓".repeat(blocosRestantes)
        val fusivelApagado = "░".repeat(blocosApagados)


        val aviso = if (timer <= 10) "!!! URGENTE !!!" else "Em contagem..."


        val display = "\r[FUSÍVEL: $fusivelApagado$fusivelAceso] T-${String.format("%02d", timer)}s | Status: $aviso"

        print(display)
        Thread.sleep(1000)
    }

    print("\r" + " ".repeat(120) + "\r")
    Thread.sleep(500)
    println("--------------------------------------------------------------------------------------------------")
    println("""
          \                           /
           \                         /
            \                       /
             💥💥💥 BOOOOM! 💥💥💥
            /                       \
           /                         \
          /                           \
    """.trimIndent())
    println("--------------------------------------------------------------------------------------------------")

}

fun hc3Ex2() {  println("Escreva um algoritmo para ler 2 valores informados pelo usuário e enquanto o\nsegundo valor informado for igual ou menor que ZERO, deve ser lido um novo valor,\nmas para a mesma variável. Ou seja, para o segundo valor não pode ser aceito o.\nvalor zero nem um valor negativo.\n" +
        "\n" +
        "O seu programa deve imprimir o resultado da divisão do primeiro valor lido pelo\nsegundo valor e exibir o resultado ao usuário.")
    println("==================================================================================================")
    print("Informe o 1° valor: ")
    var primeiroNumero = readln().toDoubleOrNull() ?:0.0
    var segundoNumero : Double

    do {
        print("Informe o 2° valor: ")
        segundoNumero = readln().toDoubleOrNull() ?: 0.0
        if (segundoNumero <= 0){
            println("ERRO: Entrada Inválida!\nO divisor não pode ser zero ou negativo.\nPor favor, tente novamente com um número\npositivo.")
        }
    }while (segundoNumero <= 0)
    var resultado = primeiroNumero / segundoNumero
    println("$primeiroNumero / $segundoNumero = ${primeiroNumero / segundoNumero}")
    println("-----------------------------------------")
    println("             Resultado Final             ")
    println("-----------------------------------------")
    println("\n\n• Dividendo: $primeiroNumero\n• Divisor:   $segundoNumero\n\n • O resultado da divisão é: $resultado")
    println("==================================================================================================")
}

fun hc3Ex3() {
    println(" Escreva um algoritmo para imprimir os números de 1 (inclusive) a 10 (inclusive) em ordem decrescente.\nExemplo: 10, 9, 8, 7, 6, 5, 4, 3, 2, 1")
    println("==================================================================================================")

    val tempoDeContagem = 10
    println("🚀 Preparando para o lançamento em T-$tempoDeContagem segundos...")
    Thread.sleep(1500)

    // Laço de contagem regressiva de 10 até 1
    for (i in tempoDeContagem downTo 1) {
        // --- Lógica para criar a barra de progresso ---
        val progresso = tempoDeContagem - i + 1
        val barraCheia = "▓".repeat(progresso)
        val barraVazia = "░".repeat(tempoDeContagem - progresso)


        //  '\r' (carriage return) faz o cursor voltar ao início da linha.
        // Isso cria o efeito de animação, reescrevendo a mesma linha a cada passo.
        val texto = "\rContagem: [$barraCheia$barraVazia] T-${String.format("%2d", i)}s "

        print(texto)

        Thread.sleep(500)
    }

    println("\n\n✨Decolagem concluída com sucesso! 🛰️")
    println("==================================================================================================")
}
fun hc3Ex4() {
    println("Faça um algoritmo que calcule e escreva a média aritmética dos números\nsinteiros entre 15 (inclusive) e 100 (inclusive).")
    println("==================================================================================================")
    val inicio = 15
    val fim = 100

    // 1. Calcular o tamanho do array (100 - 15 + 1 = 86)
    val tamanho = fim - inicio + 1

    // 2. Criar e preencher o IntArray
    //    'it' é o índice (0, 1, 2...)
    //    { it + inicio } mapeia o índice 0 para 15, 1 para 16, ..., 85 para 100
    val numeros = IntArray(tamanho) { it + inicio }

    val soma = (numeros.sum())


    val contagem = numeros.size


    val media = soma.toDouble() / contagem

    println("O array contém $contagem números (de 15 a 100).")
    println("A soma dos números é: $soma")
    println("A média aritmética é: $media")
    println("==================================================================================================")
}
fun hc3Ex5() {
    println(" Faça um algoritmo que calcule e escreva a média aritmética dos dois números.\ninteiros informados pelo usuário e todos os números inteiros entre eles. Considere\nque o primeiro sempre será menor que o segundo.")
    println("==================================================================================================")
    println("Digite o primeiro número inteiro (menor):")
    val num1 = readln().toInt()

    println("Digite o segundo número inteiro (maior):")
    val num2 = readln().toInt()

    // A média de uma progressão aritmética é (primeiro + último) / 2
    // Usamos 2.0 para garantir que o resultado seja um Double (ponto flutuante)
    val media = (num1 + num2) / 2.0

    println("A média aritmética (cálculo eficiente) é: $media")
    println("==================================================================================================")
}
fun hc3Ex6() {
    println("Escreva um programa para ler 2 notas de um aluno, calcular e imprimir a média\nfinal. Considere que a nota de aprovação é 9,5. Logo após escrever a mensagem\n'Calcular a média de outro aluno Sim/Não?\" e solicitar um resposta. Se a resposta\nfor \"S\", o programa deve ser executado novamente, caso contrário deve ser\nencerrado exibindo a quantidade de alunos aprovados.")
    println("==================================================================================================")
    var quantidadeAprovados = 0
    var respostaUsuario: String


    do {

        val foiAprovado = calcularMediaDeUmAluno()


        if (foiAprovado) {
            quantidadeAprovados++ // Incrementa o contador
        }

        println("\n===============================")
        println("Calcular a média de outro aluno?\n (S para Sim / N para Não):")
        println("===============================")


        respostaUsuario = readln()


    } while (respostaUsuario.equals("S", ignoreCase = true))


    println("\n--- Fim do Programa ---")


    println("Total de alunos aprovados: $quantidadeAprovados\n")
}


fun calcularMediaDeUmAluno(): Boolean {

    val erro = "ERRO!\nA nota deve ser um valor entre 0 e 10.\nTente novamente.\n\n"


    val notas = DoubleArray(2)

    println("\n---------- Cálculo de Novo Aluno -----------")
    println("Informe as duas notas de 0 à 10 para que a média seja cálculada.")


    for (i in notas.indices) {

        var nota: Double?


        do {

            print("Informe a ${i + 1}ª nota: ")


            nota = readln().toDoubleOrNull()


            if (nota == null || nota < 0.0 || nota > 10.0) {

                println(erro)
            }


        } while (nota == null || nota < 0.0 || nota > 10.0)


        notas[i] = nota!!
    }


    val somaDasNotas = notas.sum()

    val media = somaDasNotas / 2.0


    if (media >= 9.5) {
        println("====================")

        println("\n Média: $media.\n Aluno APROVADO!\n")
        println("====================")
        return true
    } else {
        println("====================")
        println("\n Média: $media.\n Aluno REPROVADO!\n")
        println("====================")
        return false
    }


}
fun hc3Ex7() {
    println("Escreva um algoritmo para ler as notas de avaliações de um aluno, calcule e\nimprima a média (simples) desse aluno. Só devem ser aceitos valores válidos\ndurante a leitura (0 a 10) para cada nota. São 6 notas ao total.\nCaso o valor informado para qualquer uma das notas esteja fora do limite estabelecido,\ndeve ser solicitado um novo valor ao usuário.")
    println("==================================================================================================")
    var notas = mutableListOf<Double>()
    var count = 0
    val limit = 6
    println("Informe $limit notas válidas (entre 0 e 10).")
    while (count < limit) {
        print("Informe a ${count + 1}º nota: ")
        var nota = readln().toDoubleOrNull()
        if (nota == null || nota < 0 || nota > 10) {
            println("ERRO!\nA nota deve ser um valor entre 0 e 10.\nTente novamente.\n")
        } else {
            notas.add(nota)
            count++
        }
    }
    val media = notas.average()
    println("A média aritmética das notas informadas é: $media")
    println("==================================================================================================")

}
fun hc3Ex8() {
    println("Ler um valor N e imprimir todos os valores inteiros entre 1 (inclusive) e N\n(inclusive). Considere que o N será sempre maior que ZERO.\n" +
            "N  é um valor informado pelo usuário")
    println("==================================================================================================")
    var n: Int
    do {
        print("Informe um valor inteiro maior que ZERO: ")
        n = readln().toInt()
        if (n <= 0) {
            println("ERRO: O valor deve ser maior que ZERO. Tente novamente.")
        }
    } while (n <= 0)
    println("Os números inteiros entre 1 e $n são:")
    for (i in 1..n) {
        print("$i ")
    }
    println()

    println("==================================================================================================")
}
fun hc3Ex9() {
    println("Escreva um algoritmo para imprimir os 10 primeiros números inteiros maiores\n que 100.")
    println("==================================================================================================")
    var startNumber = 101
    var endNumber = startNumber + 10
    var count = 0
    while (count < 10) {
        print("$startNumber ")
        startNumber++
        count++
    }
    println("\n==================================================================================================")
}
fun hc3Ex10() {
    println("Escreva um programa em que o usuário informe 10 valores e escreva quantos\n desses valores lidos estão entre os números 24 e 42 (incluindo os valores 24 e 42)\n e quantos deles estão fora deste intervalo.")
    println("==================================================================================================")
    var valoresDentroDoIntervalo = 0
    var valoresForaDoIntervalo = 0
    val totalDeValores = 10
    println("Informe $totalDeValores valores:")
    for (i in 1..totalDeValores) {
        print("Informe o ${i}º valor: ")
        var valor = readln().toDouble()
        if (valor in 24.0..42.0) {
            valoresDentroDoIntervalo++
        } else {
            valoresForaDoIntervalo++
        }
    }
    println("Quantidade de valores entre 24 e 42 (inclusive): $valoresDentroDoIntervalo")
    println("Quantidade de valores fora do intervalo: $valoresForaDoIntervalo")

    println("==================================================================================================")
}
fun hc3Ex11() {
    println(" Escreva um programa para imprimir todas as tabuadas de 1 a N. N será\ninformado pelo usuário.")
    println("==================================================================================================")
    var n: Int
    print("Informe o valor de N para imprimir as tabuadas de 1 a N: ")
    n = readln().toInt()
    for (i in 1..n) {
        println("\n--- Tabuada do $i ---")
        for (j in 1..10) {
            val resultado = i * j
            println("$i x $j = $resultado")
        }
    }

    println("==================================================================================================")
}
fun hc4Ex1(){
    println("Crie um programa onde o usuário possa cadastrar estudantes sem limites, e, em seguida,\n Se o usuário digitar 'PARE' o programa deve exibir a quantidade de estudantes\n cadastrados e a lista com cada um deles.")
    println("================================================================================================================================")
    var estudantes = mutableListOf<String>()
    var nomeEstudante: String
    println("Digite os nomes dos estudantes para cadastrar.\nQuando quiser parar, digite 'PARE'.")
    do {
        print("Nome do estudante: ")
        nomeEstudante = readln()
        if (!nomeEstudante.equals("PARE", ignoreCase = true)) {
            estudantes.add(nomeEstudante)
        }
    } while (!nomeEstudante.equals("PARE", ignoreCase = true))
    println("\nQuantidade de estudantes cadastrados: ${estudantes.size}")
    println("Lista de estudantes cadastrados:")
    estudantes.joinToString("\n").also { println(it) }

    println("================================================================================================================================")
}
fun hc4Ex2(){
    println("Crie uma array de planetas que\n inclua 'Terra', 'Marte', 'Plutão', 'Vênus', 'Júpite', 'Saturno'  e, em seguida, peça ao usuário \n para digitar o nome de um planeta.\n"+

            " Verifique se o planeta que o usuário informou está na array e informe ao usuário.")
    println("================================================================================================================================")
    val planetas = arrayOf("Terra", "Marte", "Plutão", "Vênus", "Júpiter", "Saturno")
    print("Digite o nome de um planeta: ")
    val planetaUsuario = readln()
    if (planetas.any { it.equals(planetaUsuario, ignoreCase = true) }) {
        println("O planeta $planetaUsuario está na lista.")
    } else {
        println("O planeta $planetaUsuario NÃO está na lista.")
    }
    println("================================================================================================================================")
}
fun hc4Ex3(){
    println("Vamos criar uma lista de compras.\n"+
            "Crie uma array de frutas, exiba-a ao usuário e, em seguida, peça ao usuário para digitar o nome de uma das frutas.\n"+
            "Caso a fruta esteja no array, remova-a e exiba a mensagem 'Fruta foi retirada da lista'.\n"+
            "Peça novamente para o usuário digitar o nome de uma fruta para ser removida.\n"+
            "Sempre que o usuário procurar por uma fruta que não está no array exiba a mensagem 'Fruta indisponível no nosso mercado.\n"+
            "Quando o array não possuir mais itens dentro de si, escreva 'Lista de compras finalizada'.\n")
    println("================================================================================================================================")

    val frutas = mutableListOf("Maçã", "Banana", "Laranja", "Uva", "Manga", "Abacaxi")
    println("Lista de frutas disponíveis: ${frutas.joinToString(", ")}")
    while (frutas.isNotEmpty()) {
        print("Digite o nome de uma fruta para remover da lista: ")
        val frutaUsuario = readln()
        if (frutas.any { it.equals(frutaUsuario, ignoreCase = true) }) {
            frutas.removeIf { it.equals(frutaUsuario, ignoreCase = true) }
            println("Fruta '$frutaUsuario' foi retirada da lista.")
        } else {
            println("Fruta '$frutaUsuario' indisponível no nosso mercado.")
        }
        if (frutas.isNotEmpty()) {
            println("Frutas restantes na lista: ${frutas.joinToString(", ")}")
        }
    }
    println("Lista de compras finalizada.")
    println("================================================================================================================================")
}



