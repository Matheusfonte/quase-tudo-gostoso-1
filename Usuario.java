public class Usuario {
    int id;        // id do usuário
    String nome;   // nome do usuário
    String email;  // email do usuário

    // construtor que cria o usuário já com id, nome e email
    public Usuario(int id, String nome, String email) {
        this.id = id;
        this.nome = nome;
        this.email = email;
    }
}
