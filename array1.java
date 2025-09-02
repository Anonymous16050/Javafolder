public class array1 {
    public static void main(String[] args) {
        int[] Raj ={1,7,5,3,4,6,8,9,0};
        Raj[2]=42;
        System.out.println("index2: "+Raj[2]);
        for(int i=Raj.length-1;i>=0;i--){
            System.out.println(Raj[i]);


        }
        System.out.println(Raj[6]);
        System.out.println(Raj.length);

    }

    
}

