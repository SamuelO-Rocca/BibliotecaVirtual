import java.util.ArrayList;
import java.util.List;

public class Cliente {

    private List<Usuario> usuarios = new ArrayList<>();

    public void adicionarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public void listarUsuarios() {
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário listado.");
        } else {
            for (Usuario u : usuarios) {
                System.out.println("ID: " + u.getID() + " | Nome: " + u.getNome());
            }
        }
    }

    // Apaga usuário pelo nome (retorna true se apagou, false se não achou)
    public boolean apagarUsuarioPorNome(String nome) {
        return usuarios.removeIf(u -> u.getNome().equalsIgnoreCase(nome));
    }

    // Apaga todos os usuários
    public void apagarTodosUsuarios() {
        usuarios.clear();
    }

    public static class Usuario {
        private int ID;
        private String Nome;

        public Usuario(int ID, String Nome) {
            this.ID = ID;
            this.Nome = Nome;
        }

        public int getID() { return ID; }
        public String getNome() { return Nome; }
        public void setID(int ID) { this.ID = ID; }
        public void setNome(String Nome) { this.Nome = Nome; }
    }
}