public class Receita {
    int id;              // id da receita
    String titulo;       // nome da receita
    String descricao;    // descrição da receita
    Categoria categoria; // a categoria que essa receita pertence
    Usuario autor;       // o autor da receita

    public Receita(int id, String titulo, String descricao, Categoria categoria, Usuario autor) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.categoria = categoria;
        this.autor = autor;
    }
}
