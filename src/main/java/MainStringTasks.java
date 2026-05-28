public class MainStringTasks {
    public static void main(String[] args) {
        printSentenceReverse("Hello course QA");

    }

    public static void printSentenceReverse(String str){
        String [] ar =str.split(" ");
        for(int i= ar.length-1;i>=0;i--){
            System.out.println(ar[i]+" ");
        };
        System.out.println();
    }

/*

    str -> "hello course QA"
                          i--
      0         1         2
    ["Hello"]["course"]["QA"] -> split
    output
    "QA course Hello"


               HW


  1
  public static void printSentenceReverse1(String sentence)
  sentence -> "Hello course QA 84"
  output:
  84
  QA
  course
  hello

 2 advanced
 public static void printSentenceReverse2(String sentence)
 sentence -> "hello course QA 84"
 output;
 48
 AQ
 esruoc
 olleH

3 advance
public static boolean isPalindrom(String str)   написать чтобы он не учитывал апер и ловер кейс

str -> "level"

4 advance ***
public static boolean isPalindrome (String str)
string ->"Name no one man"     это тоже палиндром  сделать чтобы было тру


  */
}
