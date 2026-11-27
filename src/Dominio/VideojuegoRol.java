package Dominio;

import java.util.Scanner;

public class VideojuegoRol extends Videojuego {
    private int numeroMisiones;

    public VideojuegoRol(String nombre, String plataforma){
        super(nombre, plataforma);
        numeroMisiones = 0;
    }
    public void Rol(Scanner teclado){
        int Control = 0, apoyo;
        while (Control != 1) {
            System.out.println("Cuantas misiones");
            apoyo = teclado.nextInt();
            teclado.nextLine();
            if (apoyo < 0){
                System.out.println("introducir un numero mayor o igual a 0");
            }
            else {
                numeroMisiones = apoyo;
                Control = 1;
            }
        }
    }
    @Override
    public String getDatoExtra(){
        return String.valueOf(numeroMisiones);
    }
    @Override
    public void setDatoExtra(String dato){
        int valor = Integer.parseInt(dato.trim());
        if (valor < 0){
            throw new IllegalArgumentException("valor negativo: " + valor);
        }
        numeroMisiones = valor;
    }
    @Override
    public String getTipo(){
        return "Rol";
    }
    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder(super.toString());
        sb.append("\nel numero de misiones es: ").append(numeroMisiones);
        return sb.toString();
    }
}
