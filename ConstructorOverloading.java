package capg;
class Demo{
	int a=0;
	int b=0;
	Demo (){
		System.out.println("hello empty cons");
	}
	Demo (int a){
		this.a = a;
	}
	Demo (int a , int b){
		this.a = a;
		this.b = b;
	}
	int area(){
		return a*b;
	}
}
public class ConstructorOverloading {
	public static void main(String[] args) {
		Demo d = new Demo();
		System.out.println(d.a+" "+d.b);
		
		Demo d2 = new Demo(20);
		System.out.println(d2.a+" "+d2.b);
		
		Demo d3 = new Demo(10 , 20);
		System.out.println(d3.a+" "+d3.b);
		
		System.out.println(d3.area());
	}

}
