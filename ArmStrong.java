public class ArmStrong {
    public static void main(String args[]){
        int num = 153;
        int temp=num;
        int rev=0;
        while(num>0){
           int rem=num%10;
           rev=rev+(rem*rem*rem);
           num=num/10;
        }
        if(temp==rev){
            System.out.println(temp+" is an Armstrong number.");
        }else {
            System.out.println(temp+" is not an Armstrong number.");
        }
    }
}
