package validadorPerfil;

import java.util.Scanner;

public class ValidadorPerfilUsuario {


    public static void main(String[] args){

        //? 1. Preparación y Captuura de Datos;
        Scanner input = new Scanner(System.in);
        String nombreUsuario;
        int edad;
        double saldoCuenta;
        boolean esPremium;

        System.out.println("\nIngrese su Nombre : ");
        nombreUsuario = input.nextLine();
        System.out.println("\nIngrese su edad : ");
        edad = input.nextInt();
        input.nextLine();
        System.out.println("\nIngrese saldo de cuenta : ");
        saldoCuenta = input.nextInt();
        input.nextLine();
        System.out.println("\nEres Premium, digita true o false : ");
        esPremium = input.nextBoolean();
        input.close();

        //? 2. Lógica de Validación

        //1.
        boolean accesoExclusivo = edad >= 18 && esPremium;
        boolean calificaPromocion = saldoCuenta > 1000 || edad < 25;
        boolean perfilIncompleto = saldoCuenta == 0 || !nombreUsuario.equals("invitado");
        boolean perfilActivoTotal = !perfilIncompleto && (!accesoExclusivo || calificaPromocion);

        System.out.println("\naccesoExclusivo : " + accesoExclusivo);
        System.out.println("\ncalificaPromocion: " + calificaPromocion);
        System.out.println("\nperfilIncompleto : " + perfilIncompleto);
        System.out.println("\nPerfilActivoTotal : " + perfilActivoTotal);

    }
}
