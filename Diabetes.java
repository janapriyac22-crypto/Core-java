class Diabetes{

	int id;
	String type;
	String symptom;
	String cause;
	String treatment;
	String medicine;
	String doctor;
	String hospital;
	int patientAge;
	String gender;
	double sugarLevel;
	boolean hereditary;
	String country;
	int diagnosedYear;
	String diet;
	String exercise;
	String stage;
	String testType;
	String advice;
	String notes;

	public Diabetes(int id,String type,String symptom,String cause,String treatment,String medicine,String doctor,String hospital,int patientAge,String gender,double sugarLevel,boolean hereditary,String country,int diagnosedYear,String diet,String exercise,String stage,String testType,String advice,String notes){

		this.id=id;
		this.type=type;
		this.symptom=symptom;
		this.cause=cause;
		this.treatment=treatment;
		this.medicine=medicine;
		this.doctor=doctor;
		this.hospital=hospital;
		this.patientAge=patientAge;
		this.gender=gender;
		this.sugarLevel=sugarLevel;
		this.hereditary=hereditary;
		this.country=country;
		this.diagnosedYear=diagnosedYear;
		this.diet=diet;
		this.exercise=exercise;
		this.stage=stage;
		this.testType=testType;
		this.advice=advice;
		this.notes=notes;
	}

	public void display(){
		System.out.println(this.id);
		System.out.println(this.type);
		System.out.println(this.symptom);
		System.out.println(this.cause);
		System.out.println(this.treatment);
		System.out.println(this.medicine);
		System.out.println(this.doctor);
		System.out.println(this.hospital);
		System.out.println(this.patientAge);
		System.out.println(this.gender);
		System.out.println(this.sugarLevel);
		System.out.println(this.hereditary);
		System.out.println(this.country);
		System.out.println(this.diagnosedYear);
		System.out.println(this.diet);
		System.out.println(this.exercise);
		System.out.println(this.stage);
		System.out.println(this.testType);
		System.out.println(this.advice);
		System.out.println(this.notes);
	}
}