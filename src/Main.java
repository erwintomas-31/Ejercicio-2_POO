import java.util.Scanner;

public class Main {
    private Scanner scanner;
    private Jugador jugador;
    private GestionPuntajes gestionPuntajes;

    public Main() {
        scanner = new Scanner(System.in);
    }

    public static void main(String[] args) {
        Main aplicacion = new Main();
        aplicacion.mostrarMenu();
    }

    public void mostrarMenu(){
        crearJugador();
        int opcion;
        do{
        System.out.println("Bienvenido: "+ jugador.getNombre()+ " " + jugador.getNickname());
        System.out.println("1. Nuevo jugador");
        System.out.println("2. Registrar nueva partida");
        System.out.println("3. Consultar puntajes");
        System.out.println("4. Consultar una partida");
        System.out.println("5. Modificar puntaje");
        System.out.println("6. Mostrar promedio");
        System.out.println("7. Mostrar mejor y peor puntaje");
        System.out.println("8. Consultar partidas disponibles");
        System.out.println("9. Salir");
        System.out.print("Seleccione una opcion: ");
        opcion = Integer.parseInt(scanner.nextLine());

        switch (opcion) {
            case 1:
                crearJugador();
                break;
            case 2:
                registrarPartida();
                break;
            case 3:
                consultarPuntajes();
                break;
            case 4:
                consultarPartida();
                break;
            case 5:
                modificarPuntaje();
                break;
            case 6:
                mostrarPromedio();
                break;
            case 7:
                mostrarMejorYPeorPuntaje();
                break;
            case 8:
                consultarPartidasDisponibles();
                break;
            case 9:
                System.out.println("Gracias por usuar el sistema");
                break;
            default:
                System.out.println("Opcion invalida");
            }  
        }while (opcion != 9);
    }   

    private void crearJugador() {
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Nickname: ");
        String nickname = scanner.nextLine();
        System.out.print("Edad: ");
        int edad = Integer.parseInt(scanner.nextLine());
 
        jugador = new Jugador(nombre, nickname, edad);
        gestionPuntajes = new GestionPuntajes();
        System.out.println("Jugador registrado");
    }
 
    private void registrarPartida() {
        if (gestionPuntajes.obtenerPartidasDisponibles() == 0) {
            System.out.println("Ya se registraron las 10 partidas permitidas");
            return;
        }
 
        System.out.print("Ingrese el puntaje obtenido (0-100): ");
        int puntaje = Integer.parseInt(scanner.nextLine());
 
        if (!validarPuntaje(puntaje)) {
            System.out.println("Puntaje invalido. Debe estar entre 0 y 100");
            return;
        }
 
        gestionPuntajes.registrarPuntaje(puntaje);
        System.out.println("Puntaje registrado");
    }
 
    private void consultarPuntajes() {
        int partidasJugadas = gestionPuntajes.getPartidasJugadas();
 
        if (partidasJugadas == 0) {
            System.out.println("Aun no se han registrado partidas");
            return;
        }
 
        System.out.println("Puntajes registrados:");
        for (int i = 1; i <= partidasJugadas; i++) {
            System.out.println("Partida " + i + ": " + gestionPuntajes.obtenerPuntaje(i));
        }
    }
 
    private void consultarPartida() {
        int partidasJugadas = gestionPuntajes.getPartidasJugadas();
 
        if (partidasJugadas == 0) {
            System.out.println("Aun no se han registrado partidas");
            return;
        }
 
        System.out.print("Ingrese el numero de partida a consultar: ");
        int numeroPartida = Integer.parseInt(scanner.nextLine());
 
        if (numeroPartida < 1 || numeroPartida > partidasJugadas) {
            System.out.println("Numero de partida invalido");
            return;
        }
 
        System.out.println("Puntaje de la partida " + numeroPartida + ": " + gestionPuntajes.obtenerPuntaje(numeroPartida));
    }
 
    private void modificarPuntaje() {
        int partidasJugadas = gestionPuntajes.getPartidasJugadas();
 
        if (partidasJugadas == 0) {
            System.out.println("Aun no se han registrado partidas");
            return;
        }
 
        System.out.print("Ingrese el numero de partida a modificar: ");
        int numeroPartida = Integer.parseInt(scanner.nextLine());
 
        if (numeroPartida < 1 || numeroPartida > partidasJugadas) {
            System.out.println("No se puede modificar la partida porque no se ha registrado");
            return;
        }
 
        System.out.print("Ingrese el nuevo puntaje (0-100): ");
        int nuevoPuntaje = Integer.parseInt(scanner.nextLine());
 
        if (!validarPuntaje(nuevoPuntaje)) {
            System.out.println("Puntaje invalido. Debe estar entre 0 y 100");
            return;
        }
 
        gestionPuntajes.modificarPuntaje(numeroPartida, nuevoPuntaje);
        System.out.println("Puntaje modificado");
    }
 
    private void mostrarPromedio() {
        if (gestionPuntajes.getPartidasJugadas() == 0) {
            System.out.println("Aun no se han registrado partidas");
            return;
        }
        System.out.println("Promedio de puntajes: " + gestionPuntajes.calcularPromedio());
    }
 
    private void mostrarMejorYPeorPuntaje() {
        if (gestionPuntajes.getPartidasJugadas() == 0) {
            System.out.println("Aun no se han registrado partidas");
            return;
        }
        System.out.println("Puntaje mas alto: " + gestionPuntajes.obtenerPuntajeMasAlto());
        System.out.println("Puntaje mas bajo: " + gestionPuntajes.obtenerPuntajeMasBajo());
    }
 
    private void consultarPartidasDisponibles() {
        System.out.println("Partidas jugadas: " + gestionPuntajes.getPartidasJugadas());
        System.out.println("Partidas disponibles: " + gestionPuntajes.obtenerPartidasDisponibles());
    }

    public boolean validarPuntaje(int puntaje){
        return puntaje >= 0 && puntaje <= 100;
    }
}