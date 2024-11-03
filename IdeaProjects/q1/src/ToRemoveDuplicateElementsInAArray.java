class ToRemoveDuplicateElementsInAArray {
    public static void main(String[] args){
//        Scanner input= new Scanner(System.in);
//        int num= input.nextInt();
        int a[]={1,2,2,3,4,5};
        int b[]=new int[a.length];
        b[0]=a[0];
        for (int i=1;i<a.length;i++){
            if(b[i-1]==a[i]){
                
            }else {
                b[i]=a[i];
            }
        }
        for (int x:b){
            System.out.println(x);
        }
    }
}