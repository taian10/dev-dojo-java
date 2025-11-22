package academy.devdojo.maratonajava.javacore.M_interfaces.test;

import academy.devdojo.maratonajava.javacore.M_interfaces.dominio.DataBaseLoader;
import academy.devdojo.maratonajava.javacore.M_interfaces.dominio.FileLoader;

public class DataLoaderTest01 {
    public static void main(String[] args) {
        DataBaseLoader dataBaseLoader = new DataBaseLoader();
        FileLoader fileLoader = new FileLoader();

        dataBaseLoader.remove();
        fileLoader.remove();

        dataBaseLoader.checkPermission();
        fileLoader.checkPermission();
    }
}
