package Dominio;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.HashMap;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Ludoteca {
    private ArrayList<Videojuego> videojuegos;

    public Ludoteca(){
        videojuegos = new ArrayList<>();
    }
    public void añadir(Videojuego videojuego){
        if (videojuego != null){
            videojuegos.add(videojuego);
            identificador();
        }
    }
    public void vaciar(){
        videojuegos.clear();
    }
    public boolean estaVacia(){
        return videojuegos.isEmpty();
    }
    public void identificador() {
        int t = 0;
        while (t < videojuegos.size()) {
            videojuegos.get(t).setIdentificador(t + 1);
            t += 1;
        }
    }
    public void listar(){
        int reloj = 0;
        if (estaVacia()){
            System.out.println("la ludoteca esta vacia");
        }
        while (reloj < videojuegos.size()) {
            videojuegos.get(reloj).mostrarFicha();
            reloj += 1;
        }
    }
    public double calcularPuntuacionMedia(){
        int t = 0;
        double mediaPuntuacion = 0;
        if (estaVacia()){
            return 0;
        }
        while (t < videojuegos.size()){
            mediaPuntuacion += videojuegos.get(t).getPuntuacion();
            t += 1;
        }
        mediaPuntuacion /= videojuegos.size();
        return mediaPuntuacion;
    }
    public Videojuego obtenerMejorValorado(){
        int t = 0, mejorNumero = 0;
        if (estaVacia()){
            return null;
        }
        while (t < videojuegos.size()){
            if (videojuegos.get(t).getPuntuacion() > videojuegos.get(mejorNumero).getPuntuacion()){
                mejorNumero = t;
            }
            t += 1;
        }
        return videojuegos.get(mejorNumero);
    }
    public Videojuego buscarPorTitulo(String titulo){
        int t = 0;
        while (t < videojuegos.size()){
            if (videojuegos.get(t).getNombre().equals(titulo)){
                return videojuegos.get(t);
            }
            t +=1;
        }
        return null;
    }
    public Videojuego buscarPorID(int codigo){
        int t = 0;
        while (t < videojuegos.size()){
            if (videojuegos.get(t).getIdentificador() == codigo){
                return videojuegos.get(t);
            }
            t +=1;
        }
        return null;
    }
    public void BuscarJuego(Scanner teclado){
        int Daniel = -1;
        Videojuego encontrado;
        System.out.println("""
                    ------------------------------
                    Buscar por nombre          (1)
                    Buscar por referencia      (2)
                    ------------------------------"""
        );
        while (Daniel < 1 || Daniel > 2){
            Daniel = teclado.nextInt();
            teclado.nextLine();
            if (Daniel < 1 || Daniel > 2){
                System.out.println("introducir un numero valido");
            }
        }
        if (Daniel == 1) {
            System.out.println("¿que juego quieres buscar?");
            encontrado = buscarPorTitulo(teclado.nextLine());
        }else {
            System.out.println("¿que codigo quieres buscar?");
            encontrado = buscarPorID(teclado.nextInt());
            teclado.nextLine();
        }
        if (encontrado == null) {
            System.out.println("no se ha encontrado el juego");
        } else {
            encontrado.mostrarFicha();
        }
    }
    public void listadoPorPlataformas(Scanner teclado){
        System.out.println("Que plataforma quieres buscar");
        String plataforma = teclado.nextLine();
        int reloj = 0;
        int Geo = 0;
        System.out.println("Buscando los juegos de la plataforma " + plataforma);
        while (reloj < videojuegos.size()){
            if (plataforma.equals(videojuegos.get(reloj).getPlataforma())){
                videojuegos.get(reloj).mostrarFicha();
                Geo = 1;
            }
            reloj +=1;
        }
        if (Geo == 0){
            System.out.println("no se han encontrado juegos para esa plataforma");
        }
    }
    public boolean eliminarPorTitulo(String titulo){
        Videojuego juego = buscarPorTitulo(titulo);
        if (juego == null){
            return false;
        }
        videojuegos.remove(juego);
        identificador();
        return true;
    }
    public void listadoPuntuacionSuperior(double valor){
        int reloj = 0;
        int Geo = 0;
        while (reloj < videojuegos.size()){
            if (videojuegos.get(reloj).getPuntuacion() > valor){
                videojuegos.get(reloj).mostrarFicha();
                Geo = 1;
            }
            reloj +=1;
        }
        if (Geo == 0){
            System.out.println("no hay juegos con una puntuacion mayor a " + valor);
        }
    }
    public HashMap<String, Integer> contarPorTipo(){
        HashMap<String, Integer> recuento = new HashMap<>();
        recuento.put("Rol", 0);
        recuento.put("Deportivo", 0);
        recuento.put("Estrategia", 0);
        recuento.put("Online", 0);
        int t = 0;
        while (t < videojuegos.size()){
            String tipo = videojuegos.get(t).getTipo();
            if (recuento.containsKey(tipo)){
                recuento.put(tipo, recuento.get(tipo) + 1);
            }
            t += 1;
        }
        return recuento;
    }
    public void mostrarRecuentoPorTipo(){
        HashMap<String, Integer> recuento = contarPorTipo();
        System.out.println("Juegos de rol: " + recuento.get("Rol") + "\n" +
                "Juegos deportivos: " + recuento.get("Deportivo") + "\n" +
                "Juegos de estrategia: " + recuento.get("Estrategia") + "\n" +
                "Juegos online: " + recuento.get("Online") + "\n" +
                "Total de juegos: " + videojuegos.size());
    }
    public void ordenarPorPuntuacion(){
        int t = 0, r;
        Videojuego apoyo;
        while (t < videojuegos.size() - 1){
            r = 0;
            while (r < videojuegos.size() - 1 - t){
                if (videojuegos.get(r).getPuntuacion() < videojuegos.get(r + 1).getPuntuacion()){
                    apoyo = videojuegos.get(r);
                    videojuegos.set(r, videojuegos.get(r + 1));
                    videojuegos.set(r + 1, apoyo);
                }
                r += 1;
            }
            t += 1;
        }
        identificador();
    }

    // --- Reto semana 11: persistencia en fichero ---
    // Formato de cada linea: tipo;nombre;plataforma;puntuacion;horas;datoExtra
    private static final String SEPARADOR = ";";

    public boolean guardar(String ruta){
        // try-with-resources: el fichero se cierra solo aunque haya un error
        try (PrintWriter escritor = new PrintWriter(new FileWriter(ruta))) {
            int t = 0;
            while (t < videojuegos.size()){
                Videojuego v = videojuegos.get(t);
                escritor.println(v.getTipo() + SEPARADOR
                        + limpiar(v.getNombre()) + SEPARADOR
                        + limpiar(v.getPlataforma()) + SEPARADOR
                        + v.getPuntuacion() + SEPARADOR
                        + v.getHorasJugadas() + SEPARADOR
                        + limpiar(v.getDatoExtra()));
                t += 1;
            }
            if (escritor.checkError()){
                throw new IOException("error al escribir en el fichero");
            }
            System.out.println("Ludoteca guardada en " + ruta + " (" + videojuegos.size() + " juegos)");
            return true;
        } catch (IOException e) {
            System.out.println("No se ha podido guardar la ludoteca en " + ruta + ": " + e.getMessage());
            return false;
        }
    }
    private String limpiar(String texto){
        // quita el separador para que no rompa la linea al cargar
        return texto.replace(SEPARADOR, ",");
    }
    public void cargar(String ruta){
        File fichero = new File(ruta);
        if (!fichero.exists()){
            System.out.println("No se ha encontrado el fichero de datos.\nSe iniciará una nueva ludoteca vacía.");
            return;
        }
        int numeroLinea = 0, lineasErroneas = 0;
        try (BufferedReader lector = new BufferedReader(new FileReader(fichero))) {
            String linea = lector.readLine();
            while (linea != null){
                numeroLinea += 1;
                if (!linea.isBlank()){
                    try {
                        videojuegos.add(crearDesdeLinea(linea));
                    } catch (IllegalArgumentException | ArrayIndexOutOfBoundsException e) {
                        // NumberFormatException es un IllegalArgumentException
                        System.out.println("Linea " + numeroLinea + " incorrecta, se ignora: " + linea);
                        lineasErroneas += 1;
                    }
                }
                linea = lector.readLine();
            }
        } catch (IOException e) {
            System.out.println("No se ha podido abrir el fichero de datos.\nSe iniciará una nueva ludoteca vacía.");
            videojuegos.clear();
            return;
        }
        identificador();
        if (videojuegos.isEmpty() && lineasErroneas == 0){
            System.out.println("El fichero de datos está vacío. Se iniciará una nueva ludoteca vacía.");
        } else {
            System.out.println("Se han cargado " + videojuegos.size() + " juegos de " + ruta);
        }
    }
    private Videojuego crearDesdeLinea(String linea){
        String[] partes = linea.split(SEPARADOR, -1);
        if (partes.length != 6){
            throw new IllegalArgumentException("numero de campos incorrecto");
        }
        Videojuego juego;
        if (partes[0].equals("Rol")){
            juego = new VideojuegoRol(partes[1], partes[2]);
        } else if (partes[0].equals("Deportivo")) {
            juego = new VideojuegoDeportivo(partes[1], partes[2]);
        } else if (partes[0].equals("Estrategia")) {
            juego = new VideojuegoEstrategia(partes[1], partes[2]);
        } else if (partes[0].equals("Online")) {
            juego = new VideojuegoOnline(partes[1], partes[2]);
        } else {
            throw new IllegalArgumentException("tipo desconocido: " + partes[0]);
        }
        juego.setPuntuacion(Double.parseDouble(partes[3]));
        juego.setHorasJugadas(Double.parseDouble(partes[4]));
        juego.setDatoExtra(partes[5]);
        return juego;
    }
}
