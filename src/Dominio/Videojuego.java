package Dominio;
import java.util.Scanner;

public class Videojuego {
    private int identificador;
    private String nombre;
    private String plataforma;
    private double puntuacion;
    private double horasJugadas;

    public Videojuego(String nombre, String plataforma){
        this.nombre = nombre;
        this.plataforma = plataforma;
        this.puntuacion = 0;
        this.horasJugadas = 0;
        this.identificador = 0;
    }
    public void puntuacionValida(Scanner teclado){
        double apoyo = -1.00;
        System.out.println("que puntuacion le quieres meter");
        while (apoyo < 0|| apoyo > 100){
            apoyo = teclado.nextDouble();
            teclado.nextLine();
            if (apoyo < 0|| apoyo > 100){
                System.out.println("la puntuacion introducida no se encuentra entre los valores permitidos, introduzca valores validos (entre el 0 y el 100)");
            }
        }
        puntuacion = apoyo;
    }
    public void horasValida(Scanner teclado){
        double apoyo = -1.00;
        System.out.println("Cuantas horas tienes en el juego");
        while (apoyo<0.00){
            apoyo = teclado.nextDouble();
            teclado.nextLine();
            if (apoyo<0){
                System.out.println("no puedes tener horas negativas");
            }
        }
        horasJugadas = apoyo;
    }
    public String getNombre(){
        return nombre;
    }
    public String getPlataforma(){
        return plataforma;
    }
    public double getPuntuacion(){
        return puntuacion;
    }
    public double getHorasJugadas(){
        return horasJugadas;
    }
    public int getIdentificador(){
        return identificador;
    }
    public void setIdentificador(int identificador){
        this.identificador = identificador;
    }
    public String getTipo(){
        return "Generico";
    }
    // --- Reto semana 11: metodos para guardar y cargar desde fichero ---
    public void setPuntuacion(double puntuacion){
        if (puntuacion < 0 || puntuacion > 100){
            throw new IllegalArgumentException("puntuacion fuera de rango: " + puntuacion);
        }
        this.puntuacion = puntuacion;
    }
    public void setHorasJugadas(double horasJugadas){
        if (horasJugadas < 0){
            throw new IllegalArgumentException("horas negativas: " + horasJugadas);
        }
        this.horasJugadas = horasJugadas;
    }
    // Dato propio de cada tipo (misiones, deporte, facciones o jugadores)
    public String getDatoExtra(){
        return "";
    }
    public void setDatoExtra(String dato){
    }
    public void mostrarFicha(){
        System.out.println(toString());
        System.out.println("------------");
    }
    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("------------\n");
        sb.append(nombre).append("\n");
        sb.append("Horas jugadas: ").append(horasJugadas).append("\n");
        sb.append("Puntuacion dada: ").append(puntuacion).append("/100\n");
        sb.append("Plataforma: ").append(plataforma).append("\n");
        sb.append("identificador: ").append(identificador);
        return sb.toString();
    }
}
