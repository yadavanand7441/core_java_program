package com.java.interview.practice6.java11;


import org.w3c.dom.Text;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

public class Java11MethodExamples implements PrivateMethodInterface {
    public static void main(String[] args) throws IOException {

        /**
         *      Java 11 important new method include
         *          1. private method in interface
         *          2.  collector-factory method
         *          3. new string method
         *          4. new files method
         */

        //  1. private method in interface
        PrivateMethodInterface i = new Java11MethodExamples();
        i.add(6, 7);
        i.subtract(13, 7);


        /**
         *  collection-factory method
         *
         */

        List<Integer> list = List.of(1, 2, 3, 4, 5, 6);
        //list. set(3,7);                 // not allowed
        //list.add(8);                    // not allowed
        //list.add(null);                  // not allowed
        //list.remove(2);                   // not allowed
        System.out.println(list);

        /**
         * takeWhile and dropWhile in stream
         */
        Stream.of(1, 2, 3, 4, 5, 6).takeWhile(x -> x < 3).forEach(System.out::print);
        System.out.println();
        Stream.of(1, 2, 3, 4, 5, 6).dropWhile(x -> x < 3).forEach(System.out::print);
        System.out.println();

        /**
         * stream.iterate()
         */
        Stream.iterate(1, x -> x <= 5, x -> x + 1).forEach(System.out::print);
        System.out.println();


        /**
         *  var keyword
         */
        var s = "Anand Kumar";
        System.out.println("length is: "+s.length());

        /**
         *  new string method
         *  lines(), isBlank(), isEmpty(), strip(), stripLeading(), stripTrailing(), repeat()
         */
        var s1 =" ";
        System.out.println(s1.isBlank());
        System.out.println(s1.isEmpty());

        String text ="java\nDeveloper";
        text.lines().forEach(System.out::println);
        String str ="  Anand Kumar Yadav ";
        System.out.println("["+str.strip()+"]");
        System.out.println("["+str.stripLeading()+"]");
        System.out.println("["+str.stripTrailing()+"]");

        String s2 ="java";
        System.out.println(s2.repeat(3)+" ");

        /**
         *  var in lambda
         */


        /**
         * new files method
         */
        System.out.println("files example");
        Path filePath = Path.of("F:\\FilePath\\test.txt");
        Files.writeString(filePath, "Java Developer");
        String readFiles = Files.readString(filePath);
        System.out.println(readFiles);


    }
}
