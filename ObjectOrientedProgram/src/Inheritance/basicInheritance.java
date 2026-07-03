class car{
    void start(){
        System.out.println("Started");
    }
}class brand extends car{
    void showBrand(){
        System.out.println("BMW");
    }
}class speed extends car{
    void showSpeed(){
        System.out.println("60 kmph");
    }
}
class main{
    public static void main(String args[]){
        brand b = new brand();
        b.start();
        b.showBrand();
    }    
}
