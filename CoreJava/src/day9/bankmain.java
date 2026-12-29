package day9;

public class bankmain {

	public static void main(String[] args) {
		banking nun=new banking();
		banking a=new banking(101,"karthi","savings",15000.00);
		banking b=new banking(102,"ram","deposit",10000.00);
		banking[] obj=new banking[5];
		nun.display();
		a.display();
		b.display();
		int index=0;
		obj[index++]=new banking(103,"sri","savings",15.00);
		obj[index++]=new banking(104,"hari","savings",150.00);
		obj[index++]=new banking(105,"prasath","savings",150.00);
		for(int i=0;i<obj.length;i++) {
			obj[i]=new banking();
			obj[i].display();
		}
		System.out.println(a.getbalance());
		a.setbalance(1.0);
		System.out.println(a.getbalance());
		a.depositpub(2000.00);
		System.out.println(a.getbalance());
	}

}
