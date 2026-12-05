
package funciones_recursivas;

import java.util.Arrays;

public class Funciones_Recursivas {
    
    public static void main(String[] args) {
        Recursividad recursividad = new Recursividad();
        
        System.out.println("Fibonacci de 5: " + recursividad.fibonacci(5));
        
        System.out.println("Fibonacci de 40: " + recursividad.fibonacci(40));
        
        System.out.println("MCD de 45 y 75: " + recursividad.mcd(45, 75));
        
        System.out.println("MCD de 47 y 91: " + recursividad.mcd(47, 91));
        
        Object[] arregloEnteros = {1, 2, 3, 3, 2, 3, 1};
        
        System.out.println("Ocurrencias de 3 en [1, 2, 3, 3, 2, 3, 1]: "
                + recursividad.count(arregloEnteros, arregloEnteros.length, 3));
        
        System.out.println("Ocurrencias de 1 en [1, 2, 3, 3, 2, 3, 1]: "
                + recursividad.count(arregloEnteros, arregloEnteros.length, 1));
        
        Object[] arregloCaracteres = {'A', 'B', 'C', 'B', 'A', 'B', 'D'};
        
        System.out.println("Ocurrencias de 'C' en ['A', 'B', 'C', 'B', 'A', 'B', 'D']: "
                + recursividad.count(arregloCaracteres, arregloCaracteres.length, 'C'));
        
        System.out.println("Ocurrencias de 'E' en ['A', 'B', 'C', 'B', 'A', 'B', 'D']: "
                + recursividad.count(arregloCaracteres, arregloCaracteres.length, 'E'));
        
        Object[] invertirEnteros = {1, 2, 3, 4, 5};
        recursividad.reverse(invertirEnteros, 0, invertirEnteros.length - 1);
        System.out.println("Arreglo [1, 2, 3, 4, 5] invertido: " + Arrays.toString(invertirEnteros));
        
        Object[] invertirCaracteres = {'A', 'B', 'C', 'D'};
        recursividad.reverse(invertirCaracteres, 0, invertirCaracteres.length - 1);
        System.out.println("Arreglo ['A', 'B', 'C', 'D'] invertido: " + Arrays.toString(invertirCaracteres));
    }    
}
