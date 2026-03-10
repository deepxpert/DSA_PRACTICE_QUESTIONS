import java.util.*;

public class MinDiscount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n=sc.nextInt();
        sc.nextLine();

        int minDiscount=Integer.MAX_VALUE;
        String item="";

        for(int i=0;i<n;i++){
            String line=sc.nextLine();
            String[] parts=line.split(",");

            String name=parts[0];
            int price=Integer.parseInt(parts[1]);
            int discount=Integer.parseInt(parts[2]);

            int discountAmount=(price*discount)/100;

            if(discountAmount<minDiscount){
                minDiscount=discountAmount;
                item=name;
            }
        }

        System.out.println(item);
    }
}