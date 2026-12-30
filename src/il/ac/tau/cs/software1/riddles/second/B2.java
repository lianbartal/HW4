package il.ac.tau.cs.software1.riddles.second;

public class B2 extends A2{

    private int num;

    public A2 getA(int num){
        this.num = num;
        return this;
    }

    @Override
    public String foo(String str){
        int length = str.length()/(num+1);
        return str.substring(0,length);
    }
	
}
