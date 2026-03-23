import java.lang.*;

import static java.lang.IO.println;
import static java.lang.IO.readln;

void main() {
    IO.println(String.format("Por favor, informe sua altura: "));
    float Altura = Float.parseFloat(readln());
    IO.println(String.format("Você tem algum problema cardíaco?: (Sim/Não)"));
    String problema = readln();
    if (Altura >= 1.50 && !problema.equals("Sim"))
        IO.println("Pode ir no brinquedo");
     else
        println("não recomendamos que vá ao brinquedo devido a condição de saude");
}


