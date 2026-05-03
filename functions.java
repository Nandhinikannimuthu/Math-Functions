import java.util.Random;
import java.util.Scanner;
class minfun{
    public static void main(String[] args){
        int a=10;
        int b=18;
        int h=-67;
        float c=2.3f;
        float d=3.4f;
        double num1=1.23;
        double num2=8.29;
        // absolute
        int absolute=Math.abs(h);
        System.out.println(absolute);
        // min,square,ceil,floor,power,cube
        System.out.println("min : "+Math.min(c,d));
        System.out.println("Square : "+Math.sqrt(a));
        System.out.println("power: "+Math.pow(7,2));
        System.out.println("cube: "+Math.cbrt(a));
        System.out.println("num1 ceil : "+Math.ceil(num1));
        System.out.println("num2 ceil : "+Math.ceil(num2));
        System.out.println("num1 floor : "+Math.floor(num1));
        System.out.println("num2 floor : "+Math.floor(num2));
        // tan,sin,cos fun
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter angle: ");
        double deg=sc.nextDouble();
        double rad=Math.toRadians(deg);
        double tan=Math.tan(rad);
        double cos=Math.cos(rad);
        double sin=Math.sin(rad);
        System.out.println("tan: "+tan);
        System.out.println("sin"+sin);
        System.out.println("cos"+cos);
        // random
        Random r=new Random();
        int l=r.nextInt(100);
        int m=r.nextInt(100);
        int max=Math.max(l,m);
        System.out.println("A: "+l);
        System.out.println("B: "+m);
        System.out.println("max: "+max);
        // log,exp
        System.out.println("log: "+Math.log(a));
        System.out.println("exp: "+Math.exp(b));
    }
}


