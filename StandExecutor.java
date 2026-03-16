class StandExecutor{

	public static void main(String[] args){

		Stand s1=new Stand(1,"Laptop","Steel","Black",1500,"HP",30,2.5,"Rectangular","Office",true,true,"HP","USA",2023,"Modern","High","Matte","1year","Box");
		s1.display();

		Stand s2=new Stand(2,"Mobile","Plastic","White",500,"Boat",20,1.0,"Round","Home",true,false,"Boat","India",2022,"Simple","Medium","Gloss","6months","Packet");
		s2.display();

		Stand s3=new Stand(3,"TV","Steel","Black",2000,"Samsung",40,4.0,"Rectangular","Hall",false,true,"Samsung","Korea",2023,"Modern","High","Matte","1year","Box");
		s3.display();

		Stand s4=new Stand(4,"Camera","Aluminum","Silver",2500,"Canon",50,3.5,"Tripod","Photography",true,true,"Canon","Japan",2024,"Pro","Premium","Matte","2year","Box");
		s4.display();

		Stand s5=new Stand(5,"Speaker","Plastic","Black",900,"JBL",25,1.5,"Square","Home",false,false,"JBL","USA",2023,"Simple","Medium","Gloss","1year","Packet");
		s5.display();

		Stand s6=new Stand(6,"Tablet","Steel","Grey",1200,"Apple",28,2.0,"Rectangular","Office",true,true,"Apple","USA",2024,"Modern","High","Matte","1year","Box");
		s6.display();

		Stand s7=new Stand(7,"Book","Wood","Brown",800,"Local",35,2.8,"Rectangular","Study",false,false,"WoodCraft","India",2022,"Classic","High","Matte","6months","Box");
		s7.display();

		Stand s8=new Stand(8,"Mic","Steel","Black",1800,"Sony",45,3.0,"Tripod","Studio",true,true,"Sony","Japan",2023,"Professional","Premium","Matte","2year","Box");
		s8.display();

		Stand s9=new Stand(9,"Monitor","Steel","Black",1600,"Dell",32,2.7,"Rectangular","Office",false,true,"Dell","USA",2023,"Modern","High","Matte","1year","Box");
		s9.display();

		Stand s10=new Stand(10,"Projector","Steel","White",1700,"Epson",30,2.4,"Square","Office",true,false,"Epson","Japan",2024,"Modern","High","Gloss","1year","Box");
		s10.display();

	}
}