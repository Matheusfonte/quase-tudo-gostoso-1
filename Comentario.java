public class Comentario {
    int id;           // id do comentário
    String texto;     // texto que o usuário escreveu
    Usuario autor;    // quem fez o comentário
    Receita receita;  // em qual receita foi feito o comentário

    public Comentario(int id, String texto, Usuario autor, Receita receita) {
        this.id = id;
        this.texto = texto;
        this.autor = autor;
        this.receita = receita;
    }
}
