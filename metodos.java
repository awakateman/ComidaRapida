import java.util.Scanner;

public class metodos {
    public objComidaRapida[][] Ingresarpedidos(int n, Scanner sc){
        objComidaRapida[][] m = new objComidaRapida[n][n];
        int TipoComida=0, opt=0;
        int Tamano=0;
        Double Precio=0;
        int Cantidad=0;
        Double TotalPagar=0;
        String Descripcion="";
        String Notas;
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m.length; j++) {
                System.out.println("Bienvenido al expendio de comidas rápidas para los parciales");
                System.out.println("Seleccione el tipo de comida");
                System.out.println("1) Perro");
                System.out.println("2) Perra");
                System.out.println("3) Salchipapa");
                System.out.println("4) Hamburguesa");
                TipoComida=sc.nextInt();
                while(!sc.hasNext()){
                    System.out.println("Por favor ingrese un número válido");
                }
                System.out.println("Ingrese tamaño");
                System.out.println("1) Pequeño");
                System.out.println("2) Mediano");
                System.out.println("3) Grande");
                while (!sc.hasNext()) {
                    
                    
                }
            }
        }
        return m;
    }
}
