package com.ms.User.Service.config;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StringDemo {

    public static void main(String[] args) {

        List<String> sList= new ArrayList<>();
        sList.add("Nikhil");
        sList.add("Nikhil");
        sList.add("is");
        sList.add("very");
        sList.add("very");
        sList.add("sharp");

        Map<String,Long> sMap=sList.stream().collect(Collectors.groupingBy(s->s,Collectors.counting()));

    //System.out.println(sMap);

    String s="aaabbbdsgdjjjsuui";
    char [] c=s.toCharArray();

    StringBuffer s2= new StringBuffer();
        IntStream.range(0, c.length)
                .mapToObj(i -> c[(c.length - 1) - i]).collect(Collectors.toList()).forEach(st->{
                    s2.append(st);
                });


        System.out.println(s2.toString());

    List<Character> clist = new ArrayList<>();
    for(char c1:c){
        Character c2=(Character) c1;
        clist.add(c2);
    }

    Map<Character,Long> cMap= clist.stream().collect(Collectors.groupingBy(cc->cc,Collectors.counting()));

       // System.out.println(cMap);


        String ss="Nikhil Nikhil is very very sharp and curious";



       // System.out.println(
       // Stream.of(ss.split("\\s")).collect(Collectors.collectingAndThen(Collectors.toList(),l->{Collections.reverse(l);return l;})).stream().collect(Collectors.joining(" ")));

        /*String [] sArr=ss.split(" ");

        List<String> sList2=Arrays.asList(sArr);*/


        //Stream.of(ss.split("\\s")).

       // Map<String,Long> sMap2=sList2.stream().collect( Collectors.groupingBy(s3->s3,LinkedHashMap::new,Collectors.counting()));

        //System.out.println(sMap2);

        /*int[] i={1,2,1,1,2,2,3,4,5,6,6,7,8,44,77};

        List<Integer> iList= new ArrayList<>();

        for(int i1:i){
            Integer i2=(Integer)i1;
            iList.add(i2);
        }
        //Map<Integer,Long> iMap=iList.stream().collect(Collectors.groupingBy(i3->i3,Collectors.counting()));
*/
        /*iMap.forEach((integer, aLong) -> {
            if(aLong > 1){
                System.out.println(integer);
            }
        });*/

        Stream.of(ss.split("\\s")).collect(Collectors.groupingBy(s1->s1,LinkedHashMap::new,Collectors.counting())).forEach((e,m)->{
            System.out.println(""+e+" "+m);
        });
       // Stream.of(ss.split("\\s")).
      //  System.out.println("==========================");
/*

        List<String> l= Arrays.asList(ss.split(" "));

        LinkedHashMap<String,Integer> lm= new LinkedHashMap<>();

        for(String name:l){
            if(lm.put(name,1)==null){
                continue;
            }else{
                lm.put(name,lm.get(name)+1);
            }
        }

        lm.forEach((k,v)->{
            System.out.println(""+k+" "+v);
        });

*/


       // Stream.of(ss.split("\\s")).collect(Collectors.toList()).stream().


        String s1= "Nikhil";
        s.chars().mapToObj(c1->(char)c1).collect(Collectors.groupingBy(cr->cr,Collectors.counting())).entrySet().stream().filter(e->e.getValue()>2).collect(Collectors.toList()).forEach(en->{System.out.println(en);});
    }
}
