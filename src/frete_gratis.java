import static java.lang.IO.println;

void main() {
    float valor_compra = Float.parseFloat(IO.readln("digite o valor da compra:"));
    char perfil_cliente = IO.readln("Você é cliente premium? (S/N)").charAt(0);


    if(valor_compra >= 150 || perfil_cliente == 'S'){
        println("Frete gratis");
    } else
        println("Frete pago");

}