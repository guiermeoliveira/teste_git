void main() {
    String User = IO.readln("digite seu usuario: ");
    String Senha_user = IO.readln("digite sua senha: ");
    String Usuario = "admin";
    String Senha = "1234";

    if (User.equals(Usuario) && Senha_user.equals(Senha))
        IO.println("Login efetuado");
    else IO.println("Usuario ou senha incorretos");

}