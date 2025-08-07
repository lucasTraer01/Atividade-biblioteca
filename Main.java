public class Livro {
    // Atributos privados
    private String titulo;
    private String autor;
    private int anoPublicacao;
    private double preco;
    private boolean disponivel;

    // Construtor que recebe todos os parâmetros
    public Livro(String titulo, String autor, int anoPublicacao, double preco, boolean disponivel) {
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
        this.preco = preco;
        this.disponivel = disponivel;
    }

    // Getters e Setters
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public int getAnoPublicacao() { return anoPublicacao; }
    public void setAnoPublicacao(int anoPublicacao) { this.anoPublicacao = anoPublicacao; }

    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }

    public boolean isDisponivel() { return disponivel; }
    public void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }

    // Métodos de comportamento
    public void emprestar() {
        if (disponivel) {
            disponivel = false;
            System.out.println("Livro '" + titulo + "' emprestado com sucesso!");
        } else {
            System.out.println("Livro '" + titulo + "' não está disponível.");
        }
    }

    public void devolver() {
        disponivel = true;
        System.out.println("Livro '" + titulo + "' devolvido com sucesso!");
    }

    public int obterIdade(int anoAtual) {
        return anoAtual - anoPublicacao;
    }

    public void aplicarDesconto(double percentual) {
        if (percentual > 0 && percentual <= 100) {
            preco = preco * (1 - percentual / 100);
            System.out.println("Desconto aplicado! Novo preço: R$ " + preco);
        } else {
            System.out.println("Percentual inválido.");
        }
    }
}

class Biblioteca {
    private Livro[] livros;
    private int quantidadeLivros;
    private static final int CAPACIDADE_MAXIMA = 10;

    public Biblioteca() {
        livros = new Livro[CAPACIDADE_MAXIMA];
        quantidadeLivros = 0;
    }

    public boolean adicionarLivro(Livro livro) {
        if (quantidadeLivros < CAPACIDADE_MAXIMA && livro != null) {
            livros[quantidadeLivros] = livro;
            quantidadeLivros++;
            System.out.println("Livro '" + livro.getTitulo() + "' adicionado à biblioteca!");
            return true;
        }
        System.out.println("Não foi possível adicionar o livro. Biblioteca cheia ou livro inválido.");
        return false;
    }

    public Livro buscarLivroPorTitulo(String titulo) {
        for (int i = 0; i < quantidadeLivros; i++) {
            if (livros[i].getTitulo().equalsIgnoreCase(titulo)) {
                return livros[i];
            }
        }
        return null;
    }

    public void listarLivrosDisponiveis() {
        System.out.println("=== LIVROS DISPONÍVEIS ===");
        boolean encontrou = false;
        for (int i = 0; i < quantidadeLivros; i++) {
            if (livros[i].isDisponivel()) {
                System.out.println("- " + livros[i].getTitulo() +
                        " por " + livros[i].getAutor() +
                        " (R$ " + livros[i].getPreco() + ")");
                encontrou = true;
            }
        }
        if (!encontrou) {
            System.out.println("Nenhum livro disponível no momento.");
        }
    }

    public double calcularValorTotal() {
        double total = 0;
        for (int i = 0; i < quantidadeLivros; i++) {
            total += livros[i].getPreco();
        }
        return total;
    }
}

public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        Livro livro1 = new Livro("O Senhor dos Anéis", "J.R.R. Tolkien", 1954, 120.0, true);
        Livro livro2 = new Livro("O Pequeno Príncipe", "Antoine de Saint-Exupéry", 1943, 50.0, true);
        Livro livro3 = new Livro("1984", "George Orwell", 1949, 80.0, true);

        biblioteca.adicionarLivro(livro1);
        biblioteca.adicionarLivro(livro2);
        biblioteca.adicionarLivro(livro3);

        biblioteca.listarLivrosDisponiveis();

        livro2.emprestar();
        livro2.emprestar();
        livro2.devolver();

        livro1.aplicarDesconto(20);

        System.out.println("O livro '" + livro1.getTitulo() + "' tem " + livro1.obterIdade(2025) + " anos.");

        Livro encontrado = biblioteca.buscarLivroPorTitulo("1984");
        if (encontrado != null) {
            System.out.println("Livro encontrado: " + encontrado.getTitulo() + " - Autor: " + encontrado.getAutor());
        } else {
            System.out.println("Livro não encontrado.");
        }

        System.out.println("Valor total dos livros: R$ " + biblioteca.calcularValorTotal());
    }
}
