
import java.util.Scanner;

//Ejercicio 2: Contraseña Segura

//Una contraseña es SEGURA si cumple TODAS estas reglas:

//1. Longitud igual o mayor (>=) de 10 caracteres
//2. Tener al menos una letra (A-Z o a-z)
//3. Tener al menos un dígito (0-9)
//4. Tener al menos un símbolo (cualquier caracter)

public class ContrasenaSegura {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese la contraseña a verificar: ");
        String contrasena = scanner.nextLine();

        verificar(contrasena);

        scanner.close();
    }

    //Verifica si la contraseña es segura e imprime el resultado.
     
    static void verificar(String contrasena) {
        //Regla 1: longitud mínima de 10
        boolean longitudOk = contrasena.length() >= 10;

        //Reglas 2, 3 y 4: se recorre cada carácter una vez
        boolean tieneLetra   = false;
        boolean tieneDigito  = false;
        boolean tieneSimbolo = false;

        for (int i = 0; i < contrasena.length(); i++) {
            char c = contrasena.charAt(i);

            if (Character.isLetter(c)) {
                tieneLetra = true;           // Letras (A-Z o a-z)
            } else if (Character.isDigit(c)) {
                tieneDigito = true;          // DígitoS (0-9)
            } else {
                tieneSimbolo = true;         // Símbolos (!@#$%&/... etc)
            }
        }

        //Resultado
        boolean esSegura = longitudOk && tieneLetra && tieneDigito && tieneSimbolo;

        System.out.println("\n--- Resultado ---");
        System.out.println("Contraseña  : \"" + contrasena + "\"");
        System.out.println("Longitud    : " + contrasena.length() + " caracteres "
                           + (longitudOk   ? "✓ (>= 10)"  : "✗ (necesita al menos 10)"));
        System.out.println("Letra       : " + (tieneLetra   ? "✓ tiene letra"    : "✗ falta letra"));
        System.out.println("Dígito      : " + (tieneDigito  ? "✓ tiene dígito"   : "✗ falta dígito"));
        System.out.println("Símbolo     : " + (tieneSimbolo ? "✓ tiene símbolo"  : "✗ falta símbolo"));
        System.out.println();

        if (esSegura) {
            System.out.println(">> La contraseña ES segura.");
        } else {
            System.out.println(">> La contraseña NO es segura.");
        }
    }
}
