void main() {
    IO.println("Bem vindo, para começar o processo de adoção nos responda as seguintes perguntas ");
    char adocao = IO.readln("você deseja adotar um pet?(S/N) ").charAt(0);
    char quintal = IO.readln("Você possui um quintal grande em casa?:(S/N) ").charAt(0);
    char passear = IO.readln("Você possui disponibilidade para passear 2x ao dia?:(S/N) ").charAt(0);

    if (adocao != 'N' || adocao != 'n' || quintal == 'S' || quintal == 's' || passear == 'S' || passear == 's')
        IO.println("Pode seguir com a adoção");
    else IO.println("Recomendamos que não adote um pet nesse momento");

}