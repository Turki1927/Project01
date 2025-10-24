import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public  static void printBord(char [][]bord ){
try {


    System.out.println("|" + bord[0][0] + "|" + bord[0][1] + "|" + bord[0][2] + "|");
    System.out.println("-+-+--+-");
    System.out.println("|" + bord[1][0] + "|" + bord[1][1] + "|" + bord[1][2] + "|");
    System.out.println("-+-+--+-");
    System.out.println("|" + bord[2][0] + "|" + bord[2][1] + "|" + bord[2][2] + "|");

    System.out.println("**************************************************");
}catch (ArrayIndexOutOfBoundsException e){
    System.out.println("The board size is incorrect");
}catch (NullPointerException e){
    System.out.println("The board has not been initialized");
}
    }

public static void movePlace(char [] [] bord, String postion,char symbol){

     switch (postion){
         case "1":
             bord[0][0]=symbol;
         break;
         case "2":
             bord[0][1]=symbol;
             break;
             case "3":
             bord[0][2]=symbol;
             break;
             case "4":
             bord[1][0]=symbol;
             break;
             case "5":
             bord[1][1]=symbol;
             break;
             case "6":
             bord[1][2]=symbol;
             break;
             case "7":
             bord[2][0]=symbol;
             break;
             case "8":
             bord[2][1]=symbol;
             break;
             case "9":
             bord[2][2]=symbol;
             break;
         default:
             System.out.println("some thing wrong!");




     }

}
public static void userTurn (char [][] bord,Scanner input)
{
    String userPostion;
while (true) {
    System.out.println("Enter number to play tic tac toe(1-9) ");
    userPostion = input.next();
    if (isValidPlace(bord, userPostion)) {
break;
    }else {
        System.out.println("is not valid place");
    }
}
    movePlace(bord,userPostion,'X');

}


public  static  void computerTurn(char [][] bord){
    int computerPostion;
        Random rad = new Random();

    while (true) {
        computerPostion = rad.nextInt(9)+1;
        if (isValidPlace(bord,Integer.toString(computerPostion))){
            break;
        }
    }
    System.out.println("computer chose "+ computerPostion);
    movePlace(bord, Integer.toString(computerPostion), 'O');

}


public static boolean isValidPlace(char [][] bord,String postion) {
   try {


       switch (postion) {
           case "1":
               return (bord[0][0] == '1');
           case "2":
               return (bord[0][1] == '2');
           case "3":
               return (bord[0][2] == '3');
           case "4":
               return (bord[1][0] == '4');
           case "5":
               return (bord[1][1] == '5');
           case "6":
               return (bord[1][2] == '6');
           case "7":
               return (bord[2][0] == '7');
           case "8":
               return (bord[2][1] == '8');
           case "9":
               return (bord[2][2] == '9');
           default:
               return false;
       }
   }catch (NullPointerException | ArrayIndexOutOfBoundsException e){
       System.out.println("error while checking board position.");
       return false;
   }

}



    public static boolean hasWin(char[][] board, char symbol) {
        if ((board[0][0] == symbol && board [0][1] == symbol && board [0][2] == symbol) ||
                (board[1][0] == symbol && board [1][1] == symbol && board [1][2] == symbol) ||
                (board[2][0] == symbol && board [2][1] == symbol && board [2][2] == symbol) ||

                (board[0][0] == symbol && board [1][0] == symbol && board [2][0] == symbol) ||
                (board[0][1] == symbol && board [1][1] == symbol && board [2][1] == symbol) ||
                (board[0][2] == symbol && board [1][2] == symbol && board [2][2] == symbol) ||
// ************************************
                (board[0][0] == symbol && board [1][1] == symbol && board [2][2] == symbol) ||
                (board[0][2] == symbol && board [1][1] == symbol && board [2][0] == symbol) ) {
            return true;
        }
        return false;
    }

public  static boolean gamefinhs(char[][] bord){
        if(hasWin(bord,'X')){
            printBord(bord);
            System.out.println("the player win");
            return true;
        }


    if(hasWin(bord,'O')){
        printBord(bord);
        System.out.println("the computer win");
        return true;
    }

    for (int i = 0; i < bord.length; i++) {
        for (int j = 0; j < bord[i].length; j++) {
            if (bord[i][j] != 'X' && bord[i][j] != 'O') {
                return false;
            }
        }
    }
    System.out.println("The game is ended in tie");
    return true;
}









    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {


            System.out.println("1- play one round");
            System.out.println("2- play three rounds");
            int ch = input.nextInt();

            if (ch == 1) {
                char[][] bord = {{'1', '2', '3'},
                        {'4', '5', '6'},
                        {'7', '8', '9'}};
                while (true) {
                    userTurn(bord, input);
                    if (gamefinhs(bord)) {
                        break;
                    }

                    printBord(bord);
                    computerTurn(bord);

                    if (gamefinhs(bord)) {
                        break;
                    }
                    printBord(bord);
                }

            } else if (ch == 2) {
                int playerWin = 0;
                int computerWin = 0;

                for (int i = 0; i < 3; i++) {
                    char[][] bord = {{'1', '2', '3'},
                            {'4', '5', '6'},
                            {'7', '8', '9'}};

                    printBord(bord);
                    while (true) {
                        userTurn(bord, input);
                        if (gamefinhs(bord)) {
                            if (hasWin(bord, 'X') == true) {
                                playerWin++;
                            } else if (hasWin(bord, 'O') == true) {
                                computerWin++;
                            }
                            break;
                        }
                        printBord(bord);
                        computerTurn(bord);
                        if (gamefinhs(bord)) {
                            if (hasWin(bord, 'X') == true) {
                                playerWin++;
                            } else if (hasWin(bord, 'O') == true) {
                                computerWin++;
                            }
                            break;
                        }
                        printBord(bord);
                    }

                    System.out.println("Score: Player " + playerWin + " - Computer " + computerWin);

                    if (playerWin == 2 || computerWin == 2) {
                        break;
                    }//
                }//for


                if (playerWin > computerWin) {
                    System.out.println("the player won the game.");
                } else if (computerWin > playerWin) {
                    System.out.println("The computer won the game.");
                } else {
                    System.out.println("its a tie need a tiebreaker round");
                }
            } else {
                System.out.println("wrong choice. Please select 1 or 2");
            }

        }catch (InputMismatchException e){
            System.out.println("please enter only numbers 1 or 2");
        } catch (NoSuchElementException e) {
            System.out.println("no input detected");
        } catch (Exception e) {
            System.out.println("unexpected error");
        } finally {
            input.close();
        }
    }//end main
}


//************************************************************
//*********************calculator*****************************
/*




import java.util.InputMismatchException;
import java.util.Scanner;
public class Main {
    public static  double addition (double num1 , double num2){
double result = num1 + num2;
        System.out.println("the sum of " +num1+"+"+num2 +"="+ result);
return result;
    }
    public static  double subtraction (double num1 , double num2){
        double result = num1 - num2;
        System.out.println("the subtract of " +num1+"-"+num2 +"="+result);
        return result;
    }
    public static  double multiplyction (double num1 , double num2){
        double result = num1 * num2;
        System.out.println("the multiply of " +num1+"*"+num2 +"="+result);
        return result;
    }

    public static  double division (double num1 , double num2){
        double result = num1 / num2;
        System.out.println("the division of " +num1+"/"+num2 +"="+result);
        return result;
    }


    public static  double modulus (double num1 , double num2){
        double result = num1 % num2;
        System.out.println("the reminder of " +num1+"%"+num2 +"="+result);
        return result;
    }


    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        String userChoice;
        int userOpretion, num1, num2;
        System.out.println("calculator");

try {


    System.out.print("Please enter the first number: ");
    num1 = input.nextInt();
    System.out.print("Please enter the second number to display the menu: ");
    num2 = input.nextInt();

    do {
        System.out.println("Menu of operations: ");
        System.out.println("Enter 1 to addition the numbers");
        System.out.println("Enter 2 to subtraction the numbers");
        System.out.println("Enter 3 to multiplication the numbers");
        System.out.println("Enter 4 to division the numbers");
        System.out.println("Enter 5 to modulus the numbers");
        System.out.println("Enter 0 to exit the calculator");

        System.out.print("Please enter your option: ");
        userOpretion = input.nextInt();

        switch (userOpretion) {
            case 1:
                addition(num1, num2);
                break;
            case 2:
                subtraction(num1, num2);

                break;
            case 3:
                multiplyction(num1, num2);

                break;
            case 4:
                division(num1, num2);

                break;
            case 5:
                modulus(num1, num2);

                break;
            case 0:
                System.out.println("exiting the calculator thank you");
                return;
            default:
                System.out.println("invalid option Please try again");
        }
        System.out.println("do you want to continue? (yes / no)");
        userChoice = input.next();
if (userChoice.matches("\\d+")){
   throw new Exception("enter only yse or no") ;
}
    } while (userChoice.equalsIgnoreCase("Yes"));

}catch (InputMismatchException e){
    System.out.println("enter only numbers");
}catch (Exception e){
    System.out.println("something wrong! "+e.getMessage());
}


    }// end main
}


















 */