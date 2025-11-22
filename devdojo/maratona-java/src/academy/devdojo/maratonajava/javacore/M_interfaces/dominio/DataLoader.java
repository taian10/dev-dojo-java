package academy.devdojo.maratonajava.javacore.M_interfaces.dominio;

public interface DataLoader {

    // todos os metodos são public e abstract na interface, coloca se quiser
    public abstract void load();

    public default void checkPermission(){
        System.out.println("fazendo checagem de permissões, nivel interface");
    }
}
