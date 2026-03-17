class Hospital{

	String hospitalName;
	int hospitalId;
	String[] branches;
	Doctor doctor;
	
	public Hospital(String hospitalName, int hospitalId, String[] branches, Doctor doctor){
		this.hospitalName = hospitalName;
		this.hospitalId = hospitalId;
		this.branches = branches;
		this.doctor = doctor;
	}
	
	public void getHospitalDetails(){
		this.doctor.getDoctorDetails();
		System.out.println("hospital name is:" + hospitalName);
		System.out.println("hospital ID is:" + hospitalId);
		System.out.println("hospital branches are:\n " );
		
		for(String branch : branches){
			System.out.println(branch);
		}
	}
}
	
		
		
	