class Loop{
    int a;
    int b;
    return a+b;
}




class Array_First{
    public static void main(String[] args) {
        int[] nums ={10,20,30,40};
        System.out.println(nums);
        System.out.println("_____________________");
        for (int i = 0; i < nums.length; i++) {
            System.out.println(nums[i]);
        }
        System.out.println("_____________________");
        for(int x: nums){
            System.out.println(x);
        }
        int a= 12;
        int b= 13;
        Loop x = new Loop();
        System.out.println(x.a,x.b);

    }
}