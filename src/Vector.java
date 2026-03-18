import java.util.*;
import java.util.Vector
import java.util.Iterator;;
class Vector{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number");
        int n=sc.nextInt();
        Vector<Integer> number=new Vector<>();
        System.out.println("enter"+n+"integer values");
        for(int i=0;i<n;i++){
            number.add(sc.nextInt());
        }
        int sum=0;
        Iterator<Integer> li=number.iterator();
        while(li.hasNext()){
            sum+=li.next();
        }
        System.out.println(sum);
    }
}