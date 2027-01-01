//Recursion


class Factorial{
    public int findFact(int n){
        int fact=1;
        if(n==0|| n==1){
            return 1;
        }else{
            return n*findFact(n-1);
        }
    }
    class MyJava{
        public static void main (String[] args){
            Factorial f=new Factorial();
            int n=5;
            int fact=f.findFact(n);
            System.out.println(fact);

        }
    }
}