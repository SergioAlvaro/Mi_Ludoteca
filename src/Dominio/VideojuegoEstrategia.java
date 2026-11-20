package Dominio;

import java.util.Scanner;

public class VideojuegoEstrategia extends Videojuego {
    private int numeroFacciones;

    public VideojuegoEstrategia(String nombre, String plataforma){
        super(nombre, plataforma);
        numeroFacciones = 0;
    }
    public void Estrategia(Scanner teclado) {
        int Control = 0, apoyo;
        while (Control != 1) {
            System.out.println("Cuantas facciones");
            apoyo = teclado.nextInt();
            teclado.nextLine();
            if (apoyo < 0) {
                System.out.println("introducir un numero mayor o igual a 0");
            } else {
                numeroFacciones = apoyo;
                Control = 1;
            }
        }
    }
    @Override
    public String getTipo(){
        return "Estrategia";
    }
    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder(super.toString());
        sb.append("\nnumero de facciones: ").append(numeroFacciones);
        return sb.toString();
    }
}
