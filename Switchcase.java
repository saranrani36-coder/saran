import java.util.scanner;
class switchcase{
    public static void main(string[] args){
        scanner input=new scanner(system.in);
        int a=input.nextInt();
        int b=input.nextInt();
        char c=input.next().charAt(index:0);
        switch(c){
            case '+':
                system.out.println(a+b);
                break;
            case '-':
                system.out.println(a-b);
                break;
                case'*':
                system.out.println(a*b);
                break;
                case'/':
                system.out.println(a/b);
                break;
        }
    }
}