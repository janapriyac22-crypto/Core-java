class Brain{

	int id;
	String type;
	String function;
	String color;
	double weight;
	String species;
	String healthStatus;
	String doctor;
	String hospital;
	boolean healthy;
	boolean active;
	String country;
	int studyYear;
	String researchField;
	String intelligenceLevel;
	String memoryLevel;
	String neuronCount;
	String protection;
	String condition;
	String notes;

	public Brain(int id,String type,String function,String color,double weight,String species,String healthStatus,String doctor,String hospital,boolean healthy,boolean active,String country,int studyYear,String researchField,String intelligenceLevel,String memoryLevel,String neuronCount,String protection,String condition,String notes){

		this.id=id;
		this.type=type;
		this.function=function;
		this.color=color;
		this.weight=weight;
		this.species=species;
		this.healthStatus=healthStatus;
		this.doctor=doctor;
		this.hospital=hospital;
		this.healthy=healthy;
		this.active=active;
		this.country=country;
		this.studyYear=studyYear;
		this.researchField=researchField;
		this.intelligenceLevel=intelligenceLevel;
		this.memoryLevel=memoryLevel;
		this.neuronCount=neuronCount;
		this.protection=protection;
		this.condition=condition;
		this.notes=notes;
	}

	public void display(){
		System.out.println(this.id);
		System.out.println(this.type);
		System.out.println(this.function);
		System.out.println(this.color);
		System.out.println(this.weight);
		System.out.println(this.species);
		System.out.println(this.healthStatus);
		System.out.println(this.doctor);
		System.out.println(this.hospital);
		System.out.println(this.healthy);
		System.out.println(this.active);
		System.out.println(this.country);
		System.out.println(this.studyYear);
		System.out.println(this.researchField);
		System.out.println(this.intelligenceLevel);
		System.out.println(this.memoryLevel);
		System.out.println(this.neuronCount);
		System.out.println(this.protection);
		System.out.println(this.condition);
		System.out.println(this.notes);
	}
}