package com.java.interview.practice5.java11;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

public class Java11MethodExamples {
    public static void main(String[] args) throws IOException {

        final List<Integer> list = List.of(1, 2, 3, 4, 5, 7);

        //list.add(6);                    // not allowed
        //list.set(1,9);                      // not allowed
        //list.add(null);             // not allowed

        System.out.println(list);


        /**
         * takeWhile and dropWhile example
         */
        Stream.of(1,2,3,4,5).takeWhile(x->x<3).forEach(System.out::print);
        System.out.println();
        Stream.of(1,2,3,4,5).dropWhile(x->x<3).forEach(System.out::print);
        System.out.println();
        /**
         * stream.iterate()
         */

        Stream.iterate(1,x->x<=5,x->x+1).forEach(System.out::print);
        System.out.println();
        long count = Stream.ofNullable(null).count();
        System.out.println(count);

        /**
         * var variable
         */

        var name ="Anand Kumar";
        System.out.println(name.getClass());

        var a =12;
        var b=4;
        var c=a+b;
        System.out.println(c+" ");


        /**
         * New String methonds in java 11
         *
         *  a. isBlank()
         *  b. lines()
         *  c. strip()
         *  d. stripLeading()
         *  e.stripTrailing()
         *  f. repeat()
         *
         */

        var string =" ";
        System.out.println("isBlank method: "+string.isBlank());
        System.out.println("isEmpty method: "+string.isEmpty());

        // lines
        System.out.println("lines method");
        String text = "Java\nSpring\nHibernate";
        text.lines().forEach(System.out::println);

        // strip example
        String str ="  Anand Kumar Yadav ";
        System.out.println("[" +str.strip()+"]");
        System.out.println("["+str.stripLeading()+"]");
        System.out.println("["+str.stripTrailing()+"]");

        //repeat
        System.out.println();
        var names ="Anand";
        System.out.println(names.repeat(2));


        /**
         * var in lambda
         * new files method
         */
        PrivateMethodInterface inter = (var x, var y)->(x+y);
        System.out.println(inter.method(2,3));

        Path path = Path.of("F:\\FilePath\\file.txt");
        Files.writeString(path,"Hello Anand Kumar");
        String data = Files.readString(path);
        System.out.println(data);


    }
}
