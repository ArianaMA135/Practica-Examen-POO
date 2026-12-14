import java.util.Scanner;

public class Practica {
        public static void main(String[] args) {
            // Crear una instancia de InnerPractica
            InnerPractica a = new InnerPractica();
          
            // Pedir datos del usuario
            a.pedirDatos();
            // Imprimir nombre y cuenta ingresados
            System.out.println(a.nombre);
            System.out.println(a.cuenta);
            System.out.println("====================");
            // Mostrar el menú para realizar operaciones
            a.menu();
            
        }
}

/**
 * Clase que maneja la interacción con el usuario y el menú principal
 */
class InnerPractica {
    Scanner sc = new Scanner(System.in);
    String nombre; // Nombre del usuario
    String cuenta; // Número o identificador de cuenta
    int op;       // Opción del menú seleccionada
    transaciones tr = new transaciones(); // Instancia para manejar transacciones
    
    // Método para solicitar al usuario su nombre y cuenta
    public void pedirDatos(){

        System.out.println("Ingrese su nombre: ");
        nombre = sc.nextLine();
        System.out.println("Ingrese su cuenta: ");
        cuenta = sc.nextLine();

    }
    
    // Método que imprime el menú y captura la opción del usuario
    public int mostrarMenu(){
        System.out.println("1. Hacer deposito");
        System.out.println("2. Hacer retiro");
        System.out.println("3. Ver estado de cuenta");
        System.out.println("4. Salir");
        System.out.println("Ingrese opcion: ");
        op = sc.nextInt();
        return op;
    }

    // Método principal del menú que ejecuta acciones según la opción elegida
    public void menu(){
        do {
            op= mostrarMenu();
                   switch (op) {
            case 1:
                // Realiza un depósito
                tr.deposito();
                break;
        
            case 2:
                // Realiza un retiro
                tr.retiro();
                break;
            case 3:
                // Muestra el estado de cuenta y movimientos
                estadoCuenta();
                break;
            case 4:
                // Salir del menú y cerrar Scanner
                System.out.println("SALIENDO......");
                sc.close();
                break;            
            default: 
            // Opción no válida
            System.out.println("OPCION NO VALIDA");

                break;
        }
        } while (op!=4);

    }

    // Método para mostrar el historial de movimientos y el balance
    public void estadoCuenta(){
        for(int i=0; i<tr.totalMovimientos;i++ ){
            System.out.println(tr.historial[i]);    
        }
        System.out.println("Balance: "+ tr.fondos);
        return ;
    }
    
}

// Clase que maneja las transacciones de depósito y retiro
class transaciones {

    Scanner sc = new Scanner(System.in);

    double deposito;    // Monto a depositar
    double retiro;      // Monto a retirar
    double fondos;      // Saldo disponible

    String [] historial = new String[20]; // Historial de movimientos
    int totalMovimientos; // Contador de movimientos realizados

    int maxDeposito=10;  // Límite máximo de depósitos permitidos
    int maxRetiros=10;   // Límite máximo de retiros permitidos

    // Método para realizar un depósito
    public void deposito(){
        System.out.println("Ingrese cantididad a depositar:");
        deposito = sc.nextDouble();
        

        // Validar que el depósito sea mayor que cero
        if (deposito<=0) {
            System.out.println("DEPOSITO DEBE SER MAYOR A CERO");
            System.out.println("NO SE REALIZO EL DEPOSITO");
            return ;
        } else if(maxDeposito<1){
            // Validar que no se haya alcanzado el máximo de depósitos
            System.out.println("MAXIMO DE DEPOSTIOS ALCANZADO");
            System.out.println("NO SE REALIZO EL DEPOSITO");
            return ;
        }

        // Decrementar el número de depósitos disponibles
        --maxDeposito;
        // Actualizar fondos con el depósito realizado
        fondos+=deposito;

        // Registrar movimiento en el historial
        String movimiento= "Deposito: " + deposito;
        historial[totalMovimientos]= movimiento;
        totalMovimientos++;    
        return;

    }

    // Método para realizar un retiro
    public void retiro(){
           System.out.println("Ingrese cantididad a retirar:");
        retiro = sc.nextDouble();        

        // Validaciones previas al retiro
        if (retiro<=0) {
            System.out.println("RETIRO DEBE SER MAYOR A CERO");
            System.out.println("NO SE REALIZO EL RETIRO");
            return ;
        } else if(maxRetiros<1){
            System.out.println("MAXIMO DE RETIRO ALCANZADO");
            System.out.println("NO SE REALIZO EL RETIRO");
            return ;
        }else if(retiro>fondos){
            System.out.println("RETIRO ES MAYOR A FONDOS DISPONIBLES");
            System.out.println("NO SE REALIZO EL RETIRO");
            return ;
        }

        // Decrementar el número de retiros disponibles
        --maxRetiros;
        // Actualizar fondos disminuyendolos por el retiro
        fondos-=retiro;

         // Registrar el movimiento en el historial
         String movimiento= "Retiro: " + retiro;
        historial[totalMovimientos]= movimiento;
        totalMovimientos++;
        return ;
    }

    
}
