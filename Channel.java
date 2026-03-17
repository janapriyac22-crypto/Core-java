class Channel {

	int channelNumber;
	String channelName;
	String category;
	double rating;

	public Channel(int channelNumber, String channelName, String category, double rating){
		this.channelNumber = channelNumber;
		this.channelName = channelName;
		this.category = category;
		this.rating = rating;
	}

	public void displayDetails(){
		System.out.println("Channel Number: " + channelNumber);
		System.out.println("Channel Name: " + channelName);
		System.out.println("Category: " + category);
		System.out.println("Rating: " + rating);
	}
}