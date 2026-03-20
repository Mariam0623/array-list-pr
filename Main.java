import java.util.*;
public class Main{
    public static void solution(ArrayList<Integer> list) {
        for (int i=list.size()-1;i>=0;i--){
            if(isPrime(list.get(i))==true){
                list.remove(i);
            }
        }
        
    }

    public static boolean isPrime(int n){
        if(n<=1){
            return false;
        }
        for ( int c=2;c<=Math.sqrt(n);c++){
            if(n%c==0){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of the array list:");
        int n = sc.nextInt();

        ArrayList<Integer> list = new ArrayList<>();

        System.out.println("Enter the elements of the array list: ");
        for (int i=0;i<n;i++){
            list.add(sc.nextInt());
        }
        solution(list);

        System.out.println("Modified list with no prime numbers: "+list);
        sc.close();
    }

}