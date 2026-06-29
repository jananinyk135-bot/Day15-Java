import java.util.*;
class stringpalindrome{
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
String s = sc.nextLine().toLowerCase();
String rev = "";
for(int i = s.length()-1; i >= 0; i--){
 rev += s.charAt(i);      
}
if(s.equals(rev)){
System.out.println("palindrome");
}else{
System.out.println("not palindrome");
}
}}