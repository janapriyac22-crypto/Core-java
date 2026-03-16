class PVRExecutor{

	public static void main(String[] args){

		PVR p1 = new PVR(1,"PVR Orion","Mall","Bangalore","Karnataka",10,250,"3D","Dolby",true,true,"PVR","India",2015,"Recliner","Yes","Basement","IMAX","Multi","4.5");
		p1.display();

		PVR p2 = new PVR(2,"PVR Forum","Mall","Bangalore","Karnataka",8,220,"2D","Dolby",true,true,"PVR","India",2014,"Normal","Yes","Yes","Digital","Multi","4.2");
		p2.display();

		PVR p3 = new PVR(3,"PVR Phoenix","Mall","Chennai","TamilNadu",9,240,"3D","DolbyAtmos",true,true,"PVR","India",2016,"Recliner","Yes","Yes","IMAX","Multi","4.6");
		p3.display();

		PVR p4 = new PVR(4,"PVR CityCenter","Mall","Hyderabad","Telangana",7,200,"2D","Dolby",true,true,"PVR","India",2013,"Normal","Yes","Yes","Digital","Multi","4.1");
		p4.display();

		PVR p5 = new PVR(5,"PVR Select","Mall","Delhi","Delhi",11,300,"3D","DolbyAtmos",true,true,"PVR","India",2018,"Luxury","Yes","Yes","IMAX","Multi","4.7");
		p5.display();

		PVR p6 = new PVR(6,"PVR Pacific","Mall","Delhi","Delhi",6,210,"2D","Dolby",true,true,"PVR","India",2014,"Normal","Yes","Yes","Digital","Multi","4.0");
		p6.display();

		PVR p7 = new PVR(7,"PVR Lulu","Mall","Kochi","Kerala",9,230,"3D","DolbyAtmos",true,true,"PVR","India",2017,"Recliner","Yes","Yes","IMAX","Multi","4.4");
		p7.display();

		PVR p8 = new PVR(8,"PVR MallOfIndia","Mall","Noida","UP",10,260,"3D","DolbyAtmos",true,true,"PVR","India",2019,"Luxury","Yes","Yes","IMAX","Multi","4.6");
		p8.display();

		PVR p9 = new PVR(9,"PVR Vega","Mall","Bangalore","Karnataka",8,240,"3D","Dolby",true,true,"PVR","India",2020,"Recliner","Yes","Yes","Digital","Multi","4.3");
		p9.display();

		PVR p10 = new PVR(10,"PVR Icon","Mall","Mumbai","Maharashtra",12,320,"IMAX","DolbyAtmos",true,true,"PVR","India",2021,"Luxury","Yes","Yes","IMAX","Multi","4.8");
		p10.display();

	}
}