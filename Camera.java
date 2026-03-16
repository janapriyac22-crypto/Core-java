class Camera{
	int cameraId;
	String brand;
	String colour;
	double price;
	int megapixels;
	String lensType;
	boolean wifi;
	String company;
	double weight;
	int zoomLevel;
	boolean videoRecording;
	String country;

	public Camera(){
	}

	public Camera(int cameraId,String brand,String colour,double price,int megapixels,String lensType,boolean wifi,String company,double weight,int zoomLevel,boolean videoRecording,String country){
		this.cameraId = cameraId;
		this.brand = brand;
		this.colour = colour;
		this.price = price;
		this.megapixels = megapixels;
		this.lensType = lensType;
		this.wifi = wifi;
		this.company = company;
		this.weight = weight;
		this.zoomLevel = zoomLevel;
		this.videoRecording = videoRecording;
		this.country = country;
	}

	public void getCameraDetails(){
		System.out.println(this.cameraId);
		System.out.println(this.brand);
		System.out.println(this.colour);
		System.out.println(this.price);
		System.out.println(this.megapixels);
		System.out.println(this.lensType);
		System.out.println(this.wifi);
		System.out.println(this.company);
		System.out.println(this.weight);
		System.out.println(this.zoomLevel);
		System.out.println(this.videoRecording);
		System.out.println(this.country);
	}
}