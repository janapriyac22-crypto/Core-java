class DiabetesExecutor{

	public static void main(String[] args){

		Diabetes d1=new Diabetes(1,"Type1","FrequentUrination","Genetic","Insulin","Insulin","Dr.Raj","Apollo",25,"Male",180,true,"India",2022,"LowSugar","Walking","Early","BloodTest","ControlDiet","RegularCheck");
		d1.display();

		Diabetes d2=new Diabetes(2,"Type2","Fatigue","Obesity","Medicine","Metformin","Dr.Sharma","Fortis",45,"Female",200,false,"India",2021,"Balanced","Yoga","Medium","BloodTest","Exercise","Checkup");
		d2.display();

		Diabetes d3=new Diabetes(3,"Type2","Thirst","Lifestyle","Medicine","Glimepiride","Dr.Kumar","Apollo",50,"Male",210,true,"India",2020,"LowSugar","Walking","Medium","BloodTest","Diet","Monitor");
		d3.display();

		Diabetes d4=new Diabetes(4,"Type1","WeightLoss","Genetic","Insulin","Insulin","Dr.Amit","AIIMS",18,"Female",190,true,"India",2023,"Balanced","Exercise","Early","BloodTest","Care","Observe");
		d4.display();

		Diabetes d5=new Diabetes(5,"Type2","BlurVision","Lifestyle","Medicine","Metformin","Dr.Ravi","Fortis",55,"Male",220,false,"India",2021,"LowSugar","Yoga","High","BloodTest","Diet","Monitor");
		d5.display();

		Diabetes d6=new Diabetes(6,"Type2","Fatigue","Obesity","Medicine","Glipizide","Dr.Kiran","Apollo",48,"Female",205,false,"India",2022,"Balanced","Walking","Medium","BloodTest","Exercise","RegularCheck");
		d6.display();

		Diabetes d7=new Diabetes(7,"Type1","Thirst","Genetic","Insulin","Insulin","Dr.Maya","AIIMS",20,"Male",195,true,"India",2023,"Balanced","Yoga","Early","BloodTest","Care","Observe");
		d7.display();

		Diabetes d8=new Diabetes(8,"Type2","Fatigue","Lifestyle","Medicine","Metformin","Dr.Ajay","Fortis",60,"Male",230,false,"India",2020,"LowSugar","Walking","High","BloodTest","Diet","Monitor");
		d8.display();

		Diabetes d9=new Diabetes(9,"Type2","BlurVision","Obesity","Medicine","Glimepiride","Dr.Kiran","Apollo",52,"Female",215,false,"India",2022,"Balanced","Yoga","Medium","BloodTest","Exercise","Checkup");
		d9.display();

		Diabetes d10=new Diabetes(10,"Type1","WeightLoss","Genetic","Insulin","Insulin","Dr.Raj","AIIMS",22,"Male",185,true,"India",2024,"Balanced","Exercise","Early","BloodTest","Care","Observe");
		d10.display();

	}
}