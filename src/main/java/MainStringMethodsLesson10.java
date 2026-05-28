public class MainStringMethodsLesson10 {
    public static void main(String[] args) {
        String s = "Hello";
        s= "Hello worlds";
        // immutable - неизменяемый
        String s1 = s.toUpperCase();
        System.out.println(s1);


        s=s.toLowerCase();
        System.out.println(s);

        s= s.replace("llo","llo");// меняем б на р
        System.out.println(s);

        s=s.strip();
        System.out.println(s);
        // s.strip(); > same s.trim();

       String s2 = s.substring(5);
        System.out.println(s2);
        String s3=s.substring(1,3);
        System.out.println(s3);

        s="Hello course QA";
        String [] ar =s.split(" ");// Говорим как разделять тут по пробелу а можно по запятой слову или еще как ..
        //String [] ar =s.split("5");"Hello course5 QA";
        // result "Hello course
        // QA";
        //         0          1        2
        //ar -> ["Hello "] ["course"]["QA"]
        for(String st: ar ){
            System.out.println(st);


        }
        String s4="Hello course QA";
        char [] ar1=s4.toCharArray();
        // ['h']['e']['l']['l'][].....['d']
        for (char sym: ar1){
            System.out.print(sym+ " ");
        }
        String s5="ByE";
        boolean res=s5.equals("ByE");
        System.out.println(res);
        s5.equalsIgnoreCase("Bye");
        System.out.println(res);

    }
}


/*

когда присваиваем новую строгу она заменяет старую и удаляет с системы гарбичь коллектор и
01234
"Hello" s-> "bye"



 */