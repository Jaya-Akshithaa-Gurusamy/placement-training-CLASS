import java.util.*; 

public class Main
{
    public static char[] arrayvalue(int n){
        if(n == 2) return new char[] {'a','b','c'};
        else if(n == 3)  return new char[] {'d','e','f'};
        else if(n == 4) return new char[] {'g','h','i'};
        else if(n == 5) return new char[] {'j','k','l'};
        else if(n == 6) return new char[] {'m','n','o'};
        else if(n == 7) return new char[] {'p','q','r','s'};
        else if(n == 8) return new char[] {'t','u','v'};
        else if(n == 9) return new char[] {'w','x','y','z'};
        else return new char[0];
    }
	public static void main(String[] args) {
	    
		Scanner sc = new Scanner(System.in);
		String input = " ";
		input = sc.nextLine();
		
		int len = input.length();
		if(len <= 0 || len > 4) System.out.print("[]");
		int n = Integer.parseInt(input);
		if(len == 1){
		    char a[] = arrayvalue(n);
		    for (int j = 0;j<a.length;j++){
		        System.out.print(a[j]);
		    } 
		}
		if(len == 2){
		    char a[] = arrayvalue(n/10);
		    char a1[] = arrayvalue(n%10);
		    for (int i = 0;i<a.length;i++){
		        for (int j = 0;j<a1.length;j++){
		            System.out.print(a[i]+" "+a1[j]+" ");
		        }
		    } 
		}
	}
}
