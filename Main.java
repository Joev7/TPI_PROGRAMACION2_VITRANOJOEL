package integrado.prog2;

import integrado.prog2.menu.MenuPrincipal;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            MenuPrincipal menuPrincipal = new MenuPrincipal(scanner);
            menuPrincipal.iniciar();
        }
    }
}
