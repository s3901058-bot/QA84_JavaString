public class MainStringTest {
    public static void main(String[] args) {
        String str = "Hello";
        String str2 = new String("Hello");
        System.out.println(str.length());// длина страка считает
        System.out.println(str.charAt(4));// возврашяет символ по индексу
        printStrColum("performer");
        printStrReverse("Performance");

    }
    public static void printStrColum(String s) {

        for (int i = 0; i < s.length(); i++) {
            System.out.println(s.charAt(i));
        }
    }
    public static void printStrReverse(String s){

        for (int i = s.length()-1; i >= 0; i--) {
            System.out.print(s.charAt(i));

        }
        System.out.println();
    }
}

/*
public static void printStrReverse()


   012345                        012345
str =["Hello"]             s2 -> [hello]
str3 =["Hello"]
   object1                    object2



 */
