/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.cajeroautomatico;

/**
 *
 * @author ADMINISTRATOR
 */
public class Cajeroautomatico {

    public static void main(String[] args) {
        double saldo_Disponible = 567.89;// Saldo actual en la cuenta del usuario
        double valor_Retirar = 250; // Cantidad que el usuario retira del cajero
        double Limite_Maximo_Retiro = 300; // Límite máximo por transacción
        System.out.println("--- Proceso de Retiro ---");
         System.out.println("\nSaldo actual: $" + saldo_Disponible);
         System.out.println("\nValor a Retirara: $" + valor_Retirar);
         System.out.println("\nValor permitido a retirara: $" + Limite_Maximo_Retiro);
         // Utilizamos if-else para evaluar las condiciones
         if (valor_Retirar <= saldo_Disponible)// uitilizamos condicional para evualuar valores de retiro
         { 
             // Si hay suficiente saldo, verificamos el límite máximo de retirar
             if (valor_Retirar <= Limite_Maximo_Retiro)
             {
                 // Si ambas condiciones son verdaderas, el retiro es ejecuta
                 // utilizamos double para decimales y String.format para controlar el número de decimales seguido %.2f para trabajar con dos decimales
               double saldo_Actual = saldo_Disponible - valor_Retirar; // Actualizamos el saldo  
               System.out.println("\nRetiro exitoso");
               System.out.println("\nNuevo saldo disponible: $" + String.format("%.2f", saldo_Actual));

             }
             // Si la cantidad excede el límite máximo se mostrara este mensaje
             else
                     System.out.println("\nEl valor a retirar excede el valor permitido.");
             }
             // Si no hay suficiente saldo en la cuenta se mostrara este mensaje   
             else
                 {
                    System.out.println("\nRetiro denegado: Saldo actual $"+ saldo_Disponible + "\nCantidad solicitada $"+ valor_Retirar); 
                 }
         
         {
             // Finalizamos el proceso   
             // En la salida de mensaje utilice \n par dar salto y tener una mejor imagen 
            System.out.println("\n---Proceso Finalizado----");
         }
         }
         
         
    }

