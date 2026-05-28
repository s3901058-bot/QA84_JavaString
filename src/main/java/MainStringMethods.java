public class MainStringMethods {
    public static void main(String[] args) {

        System.out.println(isPalindrome("abba"));  // true
        System.out.println(isPalindrome("abc"));   // false

        int count= findChar("hello",'l');
        System.out.println("count="+count);



        // Создаём строку
        String str = "Hello";
        // contains()
        // Проверяет: есть ли указанный текст внутри строки
        // Здесь проверяем, есть ли буква "l"
        boolean res= str.contains("l");

        System.out.println(res);
        // indexOf()
        // Ищет первое появление символа или текста
        // Здесь ищем букву "e"

        int i =str.indexOf("e");
        System.out.println("index = "+i);

        // lastIndexOf()
        // Ищет последнее появление символа или текста
        // Здесь ищем букву "o"
        int s = str.lastIndexOf("l");
        // Выводим индекс
        System.out.println("index = "+s);


        str="";
        res =str.isBlank();//empty or only space or tab
        System.out.println(res);

        res =str.isEmpty();//Only Empty -> str=" "; str not NULL
        System.out.println(res);

        res = isPalindrome("level");
        if (res == true)
            System.out.println("PALINDROME");
        else
            System.out.println("NOT PALINDROME");


        int n = Integer.parseInt("12"); // Передаем строку получаем число
        String st = String.valueOf(12);
        // valueOf() это метод, который
        // преобразует значение
        //      int number = 25;
        //
        // Превращаем int в String
        //    String str = String.valueOf(number);
        //
        //    System.out.println(str);
        // в строку (String) или другой тип.


    }
    public static int findChar(String str,char sym) {
        // Переменная для подсчёта найденных символов
        int count = 0;
        // Цикл проходит по всей строке
        // i = индекс символа
        for (int i = 0; i < str.length(); i++) {
            // Берём текущий символ строки по индексу i
                char curr = str.charAt(i);
            // Проверяем:
            // равен ли текущий символ нужному символу
                if (curr == sym) {
                    // Если символ найден — увеличиваем счётчик
                    count++;
                }
        }
        // Возвращаем количество найденных символов
        return count;



/*
    i++                    strn lenght()
 str-> Hello  sym l

 i= 5          count=2   sym= i curr =0
     */

    }

    public static boolean isPalindrome(String str) {
       for(int i=0,j=str.length()-1;i<j;i++,j--) {
           char ci = str.charAt(i);
           char cj = str.charAt(j);
           if (ci !=  cj) {
               return false;
           }
       }
       return true;
    }
    }
  /*



           i++             str.length()=5
   str -> "level" "kazak" "anna"
               j--

 i=0 j=4 ci= V cj =v


 1. HW
 public static void printCharIndex(String str, char sym)

        012345678910
str = " hello world " sum = 'l'
output:
239

2 try to write isPalindrome ()

3. advanced

Write a function that gets two string and return the index where the 2nd string begins.

For example the function will get 2 strings:
"abcdefgh" and "def" and will return 3 since "def" is inside "abcdefgh"
and begins in index 3.


DON'T USE PYTHON BUILT IN FUNCTIONS:

substring_index(str a, str b);

{
}
 */


