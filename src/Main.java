import java.util.Scanner;
import java.util.InputMismatchException;
import Dominio.Ludoteca;
import Dominio.Videojuego;
import Dominio.VideojuegoRol;
import Dominio.VideojuegoDeportivo;
import Dominio.VideojuegoEstrategia;
import Dominio.VideojuegoOnline;

Scanner teclado = new Scanner(System.in);
Ludoteca Ludoteca = new Ludoteca();
final String FICHERO = "ludoteca.txt";
void main(){
    Ludoteca.cargar(FICHERO);
    if (Ludoteca.estaVacia()) {
        try {
            ejecutar();
        } catch (InputMismatchException e) {
            System.out.println("Has introducido un dato no valido. Se vuelve al menu.");
            teclado.nextLine();
        }
    }
    int Opciones;
    while (true) {
        System.out.println("""
                        ------------------------------------------------------------------------
                        ------------------------------------------------------------------------
                        ------------------------------------------------------------------------
                        --------------▒▒▒    ▒▒▒   ▒▒▒▒▒▒▒▒   ▒▒▒    ▒▒  ▒▒    ▒▒---------------
                        --------------▒▒ ▒  ▒ ▒▒   ▒▒         ▒▒ ▒   ▒▒  ▒▒    ▒▒---------------
                        --------------▒▒  ▒▒  ▒▒   ▒▒▒▒▒▒▒▒   ▒▒  ▒  ▒▒  ▒▒    ▒▒---------------
                        --------------▒▒      ▒▒   ▒▒         ▒▒   ▒ ▒▒  ▒▒    ▒▒---------------
                        --------------▒▒      ▒▒   ▒▒▒▒▒▒▒▒   ▒▒    ▒▒▒  ▒▒▒▒▒▒▒▒---------------
                        ------------------------------------------------------------------------
                        -------------------------------OPCIONES---------------------------------
                        ------------------------------------------------------------------------
                        -----------------------LISTADO DE JUEGOS       (1)----------------------
                        -----------------------BUSCAR MEJOR JUEGO      (2)----------------------
                        -----------------------BUSCAR JUEGO            (3)----------------------
                        -----------------------CAMBIAR LISTADO         (4)----------------------
                        -----------------------MEDIA PUNTUACION JUEGOS (5)----------------------
                        -----------------------LISTADO POR PLATAFORMA  (6)----------------------
                        -----------------------ORDENAR POR PUNTUACION  (7)----------------------
                        -----------------------AÑADIR JUEGOS           (8)----------------------
                        -----------------------ELIMINAR JUEGO          (9)----------------------
                        -----------------------JUEGOS CON NOTA MAYOR A (10)---------------------
                        -----------------------RECUENTO POR TIPO       (11)---------------------
                        -----------------------SALIR                   (12)---------------------
                        ------------------------------------------------------------------------
                        ------------------------------------------------------------------------""");
        try {
            Opciones = teclado.nextInt();
            teclado.nextLine();
            if (Opciones == 1) {
                Ludoteca.listar();
                teclado.nextLine();
            }
            else if (Opciones == 2) {
                Videojuego mejor = Ludoteca.obtenerMejorValorado();
                if (mejor == null){
                    System.out.println("no hay juegos en la ludoteca");
                }
                else {
                    System.out.println("El mejor juego de la lista es el " + mejor.getNombre() + " con una puntuacion de " + mejor.getPuntuacion());
                }
                teclado.nextLine();
            }
            else if (Opciones ==3 ) {
                Ludoteca.BuscarJuego(teclado);
                teclado.nextLine();
            }
            else if (Opciones == 4) {
                Ludoteca.vaciar();
                ejecutar();
            }
            else if (Opciones == 5) {
                System.out.println("La media de puntuacion de los juegos es: " + Ludoteca.calcularPuntuacionMedia());
                teclado.nextLine();
            }
            else if (Opciones == 6) {
                Ludoteca.listadoPorPlataformas(teclado);
                teclado.nextLine();
            }
            else if (Opciones == 12){
                break;
            }
            else if (Opciones == 8){
                ejecutar();
            }
            else if (Opciones == 9){
                System.out.println("¿que juego quieres eliminar?");
                if (Ludoteca.eliminarPorTitulo(teclado.nextLine())){
                    System.out.println("juego eliminado");
                }
                else {
                    System.out.println("no se ha encontrado el juego");
                }
                teclado.nextLine();
            }
            else if (Opciones == 10){
                System.out.println("¿a partir de que puntuacion?");
                double valor = teclado.nextDouble();
                teclado.nextLine();
                Ludoteca.listadoPuntuacionSuperior(valor);
                teclado.nextLine();
            }
            else if (Opciones == 11){
                Ludoteca.mostrarRecuentoPorTipo();
                teclado.nextLine();
            }
            else if (Opciones == 7){
                Ludoteca.ordenarPorPuntuacion();
                Ludoteca.listar();
                teclado.nextLine();
            }
            else {
                System.out.println("introduzca un numero valido");
                teclado.nextLine();
            }
        } catch (InputMismatchException e) {
            System.out.println("Has introducido un dato no valido (se esperaba un numero). Se vuelve al menu.");
            teclado.nextLine();
        }
    }
    Ludoteca.guardar(FICHERO);
    teclado.close();
}
void ejecutar (){
    int control = -1, control2 = -1;
    String nombre, plataforma;
    Videojuego juego;
    while (control != 2){
        System.out.println("Que juego quieres introducir");
        nombre = teclado.nextLine();
        System.out.println("En que plataforma está el juego");
        plataforma = teclado.nextLine();
        System.out.println("que tipo de juego es");
        control2 = -1;
        while (control2 < 1 || control2 > 4){
            System.out.println("""
                        1) VIDEOJUEGO DE ROL
                        2) VIDEOJUEGO DEPORTIVO
                        3) VIDEOJUEGO DE ESTRATEGIA
                        4) VIDEOJUEGO ONLINE""");
            control2 = teclado.nextInt();
            teclado.nextLine();
            if (control2 < 1 || control2 > 4){
                System.out.println("introduce un valor valido");
            }
        }
        if (control2 == 1){
            VideojuegoRol videojuegoRol = new VideojuegoRol(nombre, plataforma);
            videojuegoRol.puntuacionValida(teclado);
            videojuegoRol.horasValida(teclado);
            videojuegoRol.Rol(teclado);
            juego = videojuegoRol;
        }
        else if (control2 == 2) {
            VideojuegoDeportivo videojuegoDeportivo = new VideojuegoDeportivo(nombre, plataforma);
            videojuegoDeportivo.puntuacionValida(teclado);
            videojuegoDeportivo.horasValida(teclado);
            videojuegoDeportivo.Deportivo(teclado);
            juego = videojuegoDeportivo;
        }
        else if (control2 == 3) {
            VideojuegoEstrategia videojuegoEstrategia = new VideojuegoEstrategia(nombre, plataforma);
            videojuegoEstrategia.puntuacionValida(teclado);
            videojuegoEstrategia.horasValida(teclado);
            videojuegoEstrategia.Estrategia(teclado);
            juego = videojuegoEstrategia;
        }
        else {
            VideojuegoOnline videojuegoOnline = new VideojuegoOnline(nombre, plataforma);
            videojuegoOnline.puntuacionValida(teclado);
            videojuegoOnline.horasValida(teclado);
            videojuegoOnline.Online(teclado);
            juego = videojuegoOnline;
        }
        Ludoteca.añadir(juego);
        control = -1;
        while (control < 1||control>2) {
            System.out.println("""
                        1) añadir otro juego.
                        2) terminar de añadir.""");
            control = teclado.nextInt();
            teclado.nextLine();
            if (control < 1||control>2){
                System.out.println("presione 1 o 2");
            }
        }
    }
}
