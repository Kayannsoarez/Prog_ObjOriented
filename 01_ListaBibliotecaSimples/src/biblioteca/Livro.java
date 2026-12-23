package biblioteca;

public class Livro {

    private String titulo;
    private String autor;
    private String editora;
    private int anoPublicacao;

    // Questão 1a: outros atributos.
    // O ISBN é um texto porque tem 13 dígitos (não cabe em um int) e pode ter hífens.
    private String isbn;
    private int numeroPaginas;

    // Questão 1b: construtor padrão (construtor 1)
    public Livro() {

    }

    // Questão 1b: construtor com todos os atributos (construtor 2)
    public Livro(String titulo, String autor, String editora, int anoPublicacao,
                 String isbn, int numeroPaginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.editora = editora;
        this.anoPublicacao = anoPublicacao;
        this.isbn = isbn;
        this.numeroPaginas = numeroPaginas;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getEditora() {
        return editora;
    }

    public void setEditora(String editora) {
        this.editora = editora;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(int anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public void setNumeroPaginas(int numeroPaginas) {
        this.numeroPaginas = numeroPaginas;
    }

    @Override
    public String toString() {
        return "Livro{titulo='" + titulo + "', autor='" + autor + "', editora='" + editora +
                "', anoPublicacao=" + anoPublicacao + ", isbn='" + isbn +
                "', numeroPaginas=" + numeroPaginas + "}";
    }

    public static void main(String[] args) {

        // 2a: duas variáveis do tipo Livro
        Livro livro1, livro2;

        // 2b: um construtor diferente para cada uma
        livro1 = new Livro();
        livro2 = new Livro("Uma Breve História do Tempo", "Stephen Hawking", "Intrínseca",
                1988, "978-85-8057-646-7", 256);

        // 2c: imprime null. O construtor padrão não atribui valor ao título, e um
        // atributo do tipo String que não foi inicializado vale null.
        System.out.println("2c) Título do livro1: " + livro1.titulo);

        // 2d: imprime o título, porque o construtor 2 inicializou o atributo.
        System.out.println("2d) Título do livro2: " + livro2.titulo);

        // 2e: valores dos atributos do livro2
        System.out.println("2e) livro2: " + livro2);

        // 2f: cria um objeto com o construtor 1 e atribui a livro2
        Livro livro3 = new Livro();
        livro2 = livro3;

        // 2g: livro2 e livro3 apontam para o mesmo objeto, com os valores padrão (null e 0).
        // Nenhuma variável aponta mais para o livro do Hawking, que será descartado pelo
        // coletor de lixo.
        System.out.println("2g) livro2: " + livro2);
        System.out.println("    livro3: " + livro3);
        System.out.println("    livro2 e livro3 são o mesmo objeto? " + (livro2 == livro3));

        // 2h: muda a referência de livro2
        livro2 = livro1;

        // 2i: livro2 passa a apontar para o objeto de livro1. O livro3 não muda: continua
        // apontando para o objeto criado em 2f. Os valores impressos são iguais, porque os
        // dois objetos foram criados com o construtor 1, mas são objetos diferentes.
        System.out.println("2i) livro2: " + livro2);
        System.out.println("    livro3: " + livro3);
        System.out.println("    livro2 e livro1 são o mesmo objeto? " + (livro2 == livro1));
        System.out.println("    livro2 e livro3 são o mesmo objeto? " + (livro2 == livro3));
    }
}
