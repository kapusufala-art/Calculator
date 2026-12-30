import java.util.*;
class Calculator{
    public static void main(String[]args){
        Scanner s=new Scanner(System.in);
        System.out.println("Welcome to Alex Calculator");
        System.out.println("Enter first number");
              
        int a=s.nextInt();
        System.out.println("Enter second number");
        int b=s.nextInt();
        System.out.println("Enter operator");
        int o=s.next().charAt(0);
        
    switch(o){
        case '+':
            System.out.println("Sum="+(a+b));
            break;
            case '-':
                System.out.println("Difference="+(a-b));
                break;
                case '*':
                    System.out.println("Product="+(a*b));
                    break;
                    case '/':
                        System.out.println("Quotient="+(a/b));
                         break;
                          case '%':
                           System.out.println("Remainder="+(a%b));
                            break;
                            default:
                                System.out.println("Invalid operator");
    }
      s.close();
    }
   
}