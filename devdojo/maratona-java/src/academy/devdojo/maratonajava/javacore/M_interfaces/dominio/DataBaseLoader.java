package academy.devdojo.maratonajava.javacore.M_interfaces.dominio;

public class DataBaseLoader implements DataLoader, DataRemover {

    @Override
    public void load() {
        System.out.println("carregando dados do banco de dados");
    }

    @Override
    public void remove() {
        System.out.println("removendo do banco de dados");
    }

    @Override
    public void checkPermission() {
        System.out.println("checando permissoes no banco de dados");
    }
}
