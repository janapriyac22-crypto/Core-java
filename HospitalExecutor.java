class HospitalExecutor{

	public static void main(String[] args){
		
	String branches[] = {"MG","RR","Kengeri"};
	
	
	/*
	hospital.hospitalId = 1;
	hospital.hospitalName = "fortis";
	hospital.branches = branches;
	*/
	
	Doctor doctor = new Doctor();
	doctor.doctorId = 1;
	doctor.doctorName = "Dr.Manavi";
	doctor.specialization = "gyno";
	doctor.fees = 2500;
	
	Hospital hospital = new Hospital("fortis", 1, branches , doctor);
	
	//hospital.doctor = doctor;
	hospital.getHospitalDetails();
	}
}