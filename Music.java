class Music{
  public static void main(String[] args){
	String songNames[] = {"AppuDance","JackieJackie","Paravashanadhenu","Titanic Heroine","Hamma Hamma","HawaHawa","Jothejotneyali","Anthuinthu","Katheyondhahelidhe","Justmaathmathalli"};
	int size = songNames.length;
	System.out.println("the no of songs in the list are:" + size);
	System.out.println("the list of songs are:");
	for(String songName : songNames){
	  System.out.println(songName);
	}
  }
}  