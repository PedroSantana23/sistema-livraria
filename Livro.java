import java.util.Date;

public class Livro {
    private int id;
    private String titulo;
    private Autor autor;
    private boolean disponivel;
    private Date dataCadastro;
    private Date dataAtualizacao;

    public Livro(int id, String titulo, Autor autor) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.disponivel = true;
        this.dataCadastro = new Date();
        this.dataAtualizacao = new Date();
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Autor getAutor() {
        return autor;
    }

    public boolean getDisponibilidade() {
        return disponivel;
    }

    public void setDisponibilidade(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public Date getDataCadastro() {
        return dataCadastro;
    }

    public Date getDataAtualizacao() {
        return dataAtualizacao;
    }

    public void setDataAtualizacao() {
        this.dataAtualizacao = new Date();
    }

    
    public String imprimirLivro() {
        return "=== Livro ====\nid: " + id + 
        "\nTítulo: " + titulo + 
        "\nAutor: " + autor + 
        "\nDisponível: " + disponivel +
        "\nData de Cadastro: " + dataCadastro + 
        "\nData de Atualização: " + dataAtualizacao
        ;
    }
}
