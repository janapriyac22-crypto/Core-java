class ToxicExecutor{

	public static void main(String[] args){

		Toxic t1 = new Toxic(1,"Lead","Metal","Gray","Poison",5.5,"Industry","Chemical","Pb",true,false,"Sealed","ChemCorp","USA",2022,"Bottle","High","None","HeavyMetal","HandleCarefully");
		t1.display();

		Toxic t2 = new Toxic(2,"Mercury","Liquid","Silver","Toxic",6.0,"Mine","Lab","Hg",true,false,"Glass","LabChem","UK",2021,"Bottle","High","Strong","Metal","Dangerous");
		t2.display();

		Toxic t3 = new Toxic(3,"Arsenic","Powder","White","Poison",7.0,"Soil","Chemical","As",true,false,"Container","ChemLab","India",2020,"Bottle","High","Mild","Metal","Hazard");
		t3.display();

		Toxic t4 = new Toxic(4,"Chlorine","Gas","Green","Irritant",4.5,"Factory","Cleaning","Cl",true,true,"Cylinder","CleanChem","Germany",2023,"Cylinder","Medium","Strong","Gas","Warning");
		t4.display();

		Toxic t5 = new Toxic(5,"Ammonia","Gas","Colorless","Irritant",3.5,"Farm","Fertilizer","NH3",true,true,"Cylinder","AgroChem","India",2022,"Cylinder","Medium","Sharp","Gas","Care");
		t5.display();

		Toxic t6 = new Toxic(6,"Cyanide","Compound","White","Deadly",9.0,"Lab","Chemical","CN",true,false,"Box","ChemSafe","USA",2023,"Bottle","Extreme","None","Compound","HighlyDangerous");
		t6.display();

		Toxic t7 = new Toxic(7,"Sulfur","Solid","Yellow","Irritant",2.5,"Volcano","Industry","S",false,true,"Bag","MineralCorp","Japan",2021,"Bag","Low","Mild","Element","StoreSafe");
		t7.display();

		Toxic t8 = new Toxic(8,"Benzene","Liquid","Clear","Carcinogenic",6.5,"Petroleum","Fuel","C6H6",true,true,"Bottle","OilChem","USA",2022,"Bottle","High","Sweet","Liquid","Danger");
		t8.display();

		Toxic t9 = new Toxic(9,"Formaldehyde","Liquid","Clear","Toxic",5.0,"Lab","Preservative","CH2O",true,true,"Bottle","BioChem","UK",2023,"Bottle","High","Strong","Chemical","Handle");
		t9.display();

		Toxic t10 = new Toxic(10,"Methanol","Liquid","Clear","Poison",4.8,"Industry","Fuel","CH3OH",true,true,"Bottle","FuelChem","Germany",2024,"Bottle","Medium","Alcohol","Liquid","Warning");
		t10.display();

	}
}