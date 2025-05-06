package Mark;
import java.util.Random;
import java.util.Scanner;
public class DiceGame {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the target value:");
		int nn=sc.nextInt();
	if(nn>0) {
		Random ra=new Random();
		int total=0;
		int k=1;
		do {
			int n=1;
			if(n>0) {
				n=0;
				System.out.println("Enter the number 1:");
				n=sc.nextInt();
			}
			int random=ra.nextInt(1,7);
			String s1 =   "________\n"+
                          "|      |\n"+
                          "|  ●   |\n"+
                          "|      |\n"+
                          "|______| \n";
			
			
			String s2 =   "________\n"+
                          "|      |\n"+
                          "| ●  ● |\n"+
                          "|      |\n"+
                          "|______|\n";
			
			String s3 =   "________\n"+
                          "|●    ●|\n"+
                          "|      |\n"+
                          "|  ●   |\n"+
                          "|______|\n";
			String s4 =   "________\n"+
                          "|●    ●|\n"+
                          "|      |\n"+
                          "|●    ●|\n"+
                          "|______| \n";
			String s5 =   "________\n"+
                          "|●    ●|\n"+
                          "|  ●   |\n"+
                          "|●    ●|\n"+
                          "|______|\n";
			String s6 =   "__________\n"+
                          "|●  ●  ● |\n"+
                          "|        |\n"+
                          "|●  ●  ● |\n"+
                          "|________| \n";
			
			String s7 =    "__________\n"+
                           "|●  ●  ● |\n"+
                           "|   ●    |\n"+
                           "|●  ●  ● |\n"+
                           "|________|\n";
			
		System.out.println();
		switch(random) {
		case 1 -> System.out.print(s1);
     	case 2 -> System.out.print(s2);
		case 3 -> System.out.print(s3);
		case 4 -> System.out.print(s4);
		case 5 -> System.out.print(s5);
		case 6 -> System.out.print(s6);
		case 7 -> System.out.print(s7);
		}
           total+=random;		
           k++;
        System.out.println("Try Again once more 😊: "+total);
		}while(total<nn);
		System.out.println("\n\nSucessfully complete the process✔✔");
		System.out.println("\n\nNumber of counts:"+k +"  Value:"+total);
	}
	}

}
