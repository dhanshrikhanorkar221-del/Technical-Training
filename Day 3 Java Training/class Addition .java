class Addition {
    public void add(int a,int b){
        System.out.println(a+b);
    }
    public void add(int a,int b,int c){
        System.out.println(a+b+c);
    }
}
    class More{
        public static void main (String[] args){
            Addition a =new Addition();
            a.add(11,22);
            a.add(33,44,55);

        }
    }

