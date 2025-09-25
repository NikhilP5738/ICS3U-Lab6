import java.util.Scanner;

public class Main {
   public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
       char[][] b = {{' ', ' ', ' ',}, {' ', ' ', ' ',}, {' ', ' ', ' '}};
       char a = 'X';
       boolean over = false;

       while (!over) {
           for (int i = 0; i < 3; i++) {
               System.out.print("-----------------");
               System.out.print("|" + b[i][0] + "|" + b[i][1] + "|" + b[i][2] + "|");
           }
           System.out.print("-----------------");

           System.out.println("Player " + a + "(row col 1-3)");
           int r = scanner.nextInt() -1;
           int c = scanner.nextInt() -1;
           if (r < 0 || r > 3 || c < 0 || c > 3 || b [r] [c] != ' ') {
               System.out.println("Invalid input");
               over = true;
           }
           b [r] [c] = a;
           for (int i = 0; i < 3; i++) {
               if (b[i][0] == a && b[i][1] == a && b[i][2] == a) {
                   over = true;
               }
           }
           for (int i = 0; i < 3; i++) {
               if (b[0][i] == a && b[1][i] == a && b[2][i] == a) {
                   over = true;
               }
           }
           if (over) {
               System.out.println("Player " + a + "wins!");
               break;
           }
           boolean draw = true;
           for (int i = 0; i < 3; i++) {
               for (int j = 0; j < 3; j++) {
                   if (b[i][j] != ' ') {
                       draw = false;
                   }
                   if (b[i][j] == a) {
                       draw = true;
                       break;
                   }
               }
           }
           a= (a=='X')?'O':'X';
       }
       scanner.close();

   }
}






