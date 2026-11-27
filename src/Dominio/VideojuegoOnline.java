package Dominio;

import java.util.Scanner;

public class VideojuegoOnline extends Videojuego {
    private int numeroJugadoresOnline;

    public VideojuegoOnline(String nombre, String plataforma){
        super(nombre, plataforma);
        numeroJugadoresOnline = 0;
    }
    public void Online(Scanner teclado) {
        int Control = 0, control2;
        while (Control != 1) {
            System.out.println("cuantos jugadores activos");
            control2 = teclado.nextInt();
            teclado.nextLine();
            if (control2 < 0) {
                System.out.println("introducir un numero mayor o igual a 0");
            } else {
                numeroJugadoresOnline = control2;
                Control = 1;
            }
        }
    }
    @Override
    public String getDatoExtra(){
        return String.valueOf(numeroJugadoresOnline);
    }
    @Override
    public void setDatoExtra(String dato){
        int valor = Integer.parseInt(dato.trim());
        if (valor < 0){
            throw new IllegalArgumentException("valor negativo: " + valor);
        }
        numeroJugadoresOnline = valor;
    }
    @Override
    public String getTipo(){
        return "Online";
    }
    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder(super.toString());
        sb.append("\nnumero de jugadores activos: ").append(numeroJugadoresOnline);
        return sb.toString();
    }
}
