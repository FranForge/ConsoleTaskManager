package franforge.es;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //Crea el scanner que analizara el texto de la consola.
        Scanner sc = new Scanner(System.in);

        //Muestra por pantalla un texto para que el usuario indique el nombre de la tarea.
        System.out.println("Por favor indique un nombre para su tarea");

        //Recoge el nombre de la tarea.
        String taskName = sc.nextLine();

        Task task = new Task("0", taskName, LocalDate.now());

        System.out.println("Su tarea con ID:" + task.id +
                ", NOMBRE: " + task.getName() + ", se ha creado con exito a las " + task.getCreatedDate());

        System.out.println("Si desea indicar una descripcion indique Y, " +
                "en caso contrario pulse cualquier otra tecla");

        String response = sc.nextLine();

        if(response.equalsIgnoreCase("y")){
            System.out.println("Indique la descripcion a continuacion");

            String description = sc.nextLine();

            task.setDescription(description);

            System.out.println("La descripcion de su tarea ha cambiado a: " + task.getDescription());
        }
    }
}