import java.util.ArrayList;
import java.util.List;

public class Biblioteca {

    private List<Livro> livros = new ArrayList<>();

    public void adicionarLivro(Livro livro) {
        livros.add(livro);
    }

    public void listarLivros() {
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado.");
        } else {
            for (Livro l : livros) {
                System.out.println("Título: " + l.getTitulos() +
                        " | Autor: " + l.getAutores() +
                        " | Ano: " + l.getAno() +
                        " | Status: " + l.getStatus());
            }
        }
    }

    // Apaga livro pelo título (retorna true se apagou, false se não achou)
    public boolean apagarLivroPorTitulo(String titulo) {
        return livros.removeIf(l -> l.getTitulos().equalsIgnoreCase(titulo));
    }

    // Apaga todos os livros
    public void apagarTodosLivros() {
        livros.clear();
    }

    public static class Livro {
        private final int ano;
        private String autores;
        private String titulos;
        private String status;

        public Livro(int ano, String autores, String titulos, String status) {
            this.ano = ano;
            this.autores = autores;
            this.titulos = titulos;
            this.status = status;
        }

        public int getAno() { return ano; }
        public String getAutores() { return autores; }
        public String getTitulos() { return titulos; }
        public String getStatus() { return status; }
        public void setAutores(String autores) { this.autores = autores; }
        public void setTitulos(String titulos) { this.titulos = titulos; }
        public void setStatus(String status) { this.status = status; }
    }
}
