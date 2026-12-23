package tools;

import java.util.Scanner;

public class Validations {
    private final static  Scanner scanner = new Scanner(System.in);
        public static int getPositiveInt(String msg){
        System.out.print(msg);
        while (!scanner.hasNextInt()){
            System.out.println("Invalid");
            scanner.next();
            System.out.print(msg);
        }
        int intNumber = scanner.nextInt();
        if(intNumber < 0){
            return getPositiveInt(msg);
        }
        scanner.nextLine();
        return  intNumber;
    }
    public static int getValidOption(int start, int end){
        int op;
        do{
            op = getPositiveInt("Choose option: ");
        }while (op < start|| op > end );
        return op;
    }
    public static String getValidName(String msg){
        String str;
        do{
            System.out.print(msg);
            str = scanner.nextLine();
        }while(!str.matches("[\\p{L} ]{3,}")); // has at least 3 characters
        return str;
    }
    public static String getValidStringBasedOnRegex(String msg, String regex, String validRule){
        String str;
        while(true){
            System.out.print(msg);
            str = scanner.nextLine();
            if(str.matches(regex)){
                break;
            }
            System.out.println(validRule);
        }
        return str;
    }
    public static String getValidPhoneNumber(String msg){
        String phone;
        do{
            System.out.print(msg);
            phone = scanner.nextLine().trim();
            if(phone.isEmpty()){
                break;
            }
            if(!phone.matches("^\\+?\\d{10,15}$")){
                System.out.println("Invalid Phone Number!");
            }

        }while(!phone.matches("^\\+?\\d{10,15}$"));
        return phone;
    }
    public static <T extends Enum<T>> T getValidEnum(Class<T> enumClass , String msg){
        while(true){
            System.out.print(msg);
            String input = scanner.nextLine().trim().toUpperCase();
            try {
                return Enum.valueOf(enumClass, input);
            }catch (IllegalArgumentException e){
                System.out.println("Invalid choice.");
            }
        }
    }
    public static  String getValidString(String msg){
        String str;
        do{
            System.out.print(msg);
            str = scanner.nextLine().trim();
        }while(str.isEmpty());
        return str;
    }
    public static double getPositiveDouble(String msg){
        System.out.print(msg);
        while (!scanner.hasNextDouble()){
            System.out.println("Invalid");
            scanner.next();
            System.out.print(msg);
        }
        double doubleNumber = scanner.nextDouble();
        if(doubleNumber < 0){
            return getPositiveDouble(msg);
        }
        scanner.nextLine();
        return  doubleNumber;
    }
}
