package umg.edu.gt.Java_MavenArrays;
import java.util.Arrays;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        
//    	int a = 7;
//    	int b = 4;
//    	int resultado = a * b;
//    	
//    	System.out.println( "Hola mundo desde Java!" );
//     
//       System.out.println("El resultado de la operacion es: " + resultado );
    
    	
// ###########################################################################################
    	//Formas de declaracion de arreglos
    	
        // Forma 1: Declaración con tamaño fijo (se inicializa con valores por defecto)
        int[] notas = new int[5];

        // Forma 2: Declaración con inicialización directa
        int[] numeros = {5, 2, 9, 1, 3};

        // Forma 3: Usando el operador 'new' con valores explícitos
        String[] nombres = new String[]{"Ana", "Luis", "Pedro"};

        
        
// ################################################################################################
//        //Metodos de los arreglos
//        
//        // 1. Arrays.sort: Ordena el arreglo de forma ascendente
//        Arrays.sort(numeros);
//        System.out.println("1. sort: " + Arrays.toString(numeros));
//        // Resultado: [1, 2, 3, 5, 9]
//        
//        // 2. Arrays.toString: Convierte el arreglo a tipo cadena
//        System.out.println("2. toString: " + Arrays.toString(numeros));
//        // Resultado: [1, 2, 3, 5, 9]
//
//        // 3. Arrays.binarySearch: Busca el valor 5 y retorna su índice
//        int indice = Arrays.binarySearch(numeros, 5);
//        System.out.println("3. binarySearch de 5: índice " + indice);
//        // Resultado: índice 3
//
//       // 4. Arrays.equals: Compara si dos arreglos tienen los mismos elementos en el mismo orden
//        int[] otro = {1, 2, 3, 5, 9};
//        boolean sonIguales = Arrays.equals(numeros, otro);
//        System.out.println("4. equals: " + sonIguales);
//        // Resultado: true
//
//        // 5. Arrays.fill: Llena todo el arreglo con un valor específico
//        int[] ceros = new int[5];
//        Arrays.fill(ceros, 0);
//        System.out.println("5. fill con 0: " + Arrays.toString(ceros));
//        // Resultado: [0, 0, 0, 0, 0]
        
// #########################################################################################################
       // Recorridos de los arreglos 
       
     // 1. For tradicional para encontrar el indice (posición)
        for (int i = 0; i < nombres.length; i++) {
            System.out.println("Índice " + i + ": " + nombres[i]);
        }

        // 2. For-each esta es la forma más limpia cuando solo necesitas el valor
        for (int num : numeros) {
            System.out.println("Valor: " + num);
        }

        // 3. Streams para procesar datos en una línea y por ejemplo decimos que filtre por nombre que empiecen por "A"
        Arrays.stream(nombres).filter(n -> n.startsWith("A")).forEach(n -> System.out.println("Nombre: " + n));
        
        
        
        
        
        
    }
}
