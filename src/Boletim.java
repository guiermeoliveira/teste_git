void main() {
    float nota_1 = Float.parseFloat(IO.readln("Qual a nota 1 do aluno? "));
    float nota_2 = Float.parseFloat(IO.readln("Qual a nota 2 do aluno? "));
    float nota_3 = Float.parseFloat(IO.readln("Qual a nota 3 do aluno? "));
    float media = (nota_1 + nota_2 + nota_3) / 3;
    float frequencia = Float.parseFloat(IO.readln("Qual a frequencia do aluno? "));

    if (media >= 7 && frequencia >= 75)
        IO.println("Aprovado");
    else if (media < 5 && frequencia < 75) {
        IO.println("Você está reprovado");
    } else IO.println("Você está de recuperação");
}