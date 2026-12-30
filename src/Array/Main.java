package Array;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        Arrayss arr=new Arrayss();

        int[]a={3,17,8,4,9,2,12,7,1};
        Arrays.sort(a);
        arr.traversal(a);
        //int []a2= new int[7];
        //arr.input(a2);
        //int[]a={4,7,3,8,9};
        //arr.update(a,7,9);
       // arr.delete(a,2);
        //arr.traversal(a);
        int result=arr.binarysearch(a,13,0,a.length-1);
        if(result!=-1)
            System.out.println("value found at index:"+result);
        else
            System.out.println("found not found");


        //arr.traversal(a2);
        // arr.reverse_traversal(a2);
        //arr.traversal2(a2);


       // for(int e:a)
            //System.out.println(e);


        //System.out.println(Arrays.toString(a2));
    }
}
