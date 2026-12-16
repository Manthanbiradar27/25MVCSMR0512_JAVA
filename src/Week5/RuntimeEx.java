package Week5;
class biradardad{
    void laddu(){
        System.out.println("dad won");
    }
}
class biradar extends biradardad{
    void laddu(){
        System.out.println("biradar won");
    }
    void shoes(){
        System.out.println("nike");
    }

}

public class RuntimeEx {
    public static void main(String[] args) {
//        biradardad obj1=new biradardad();
       biradar obj2=new biradar();

        biradardad obj=new biradar();
        obj.laddu();
        obj2.shoes();


    }
}

/*
biradardad obj = new biradar();
 (reference)        (actual object)
 */