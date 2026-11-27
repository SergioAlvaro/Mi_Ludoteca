package Dominio;

import java.util.Scanner;

public class VideojuegoDeportivo extends Videojuego {
    private String deporte;

    public VideojuegoDeportivo(String nombre, String plataforma){
        super(nombre, plataforma);
        deporte = "";
    }
    public void Deportivo(Scanner teclado){
        System.out.println("Que deporte es");
        deporte = teclado.nextLine();
    }
    @Override
    public String getDatoExtra(){
        return deporte;
    }
    @Override
    public void setDatoExtra(String dato){
        deporte = dato;
    }
    @Override
    public String getTipo(){
        return "Deportivo";
    }
    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder(super.toString());
        sb.append("\nel deporte es: ").append(deporte);
        return sb.toString();
    }
}
