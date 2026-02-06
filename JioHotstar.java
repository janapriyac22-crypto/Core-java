class JioHotstar {
    public static void main(String[] args) {

        String englishMovies[] = {"Avengers: Endgame", "Iron Man", "Captain America: Civil War","Thor: Ragnarok", "Black Panther", "Doctor Strange","Guardians of the Galaxy", "Spider-Man: Homecoming","Avatar", "Titanic", "Jurassic Park", "The Lion King","Aladdin", "Frozen", "Toy Story", "Finding Nemo","Pirates of the Caribbean", "Star Wars", "Incredibles","Up"};
		String kannadaMovies[] = {"Vikrant Rona", "James", "Yuvarathnaa","Roberrt", "Kotigobba 3", "Pogaru","Bhajarangi 2", "Raajakumara","Anjaniputra", "Tagaru","Ayogya", "Yajamana","Mr. Airavata", "Mufti","Chakravarthy", "Boxer","Doddmane Hudga", "Rama Rama Re","Bell Bottom", "Drama"};
		String malayalamMovies[] = {"Drishyam", "Drishyam 2", "Premam","Bangalore Days", "Ustad Hotel", "Kumbalangi Nights","Maheshinte Prathikaaram", "Charlie", "Jallikattu","Minnal Murali", "Joji", "Take Off","Virus", "Uyare", "Sudani from Nigeria","Android Kunjappan", "Ayyappanum Koshiyum","Home", "The Great Indian Kitchen", "Nayattu"};
		String teluguMovies[] = {"Baahubali: The Beginning", "Baahubali 2: The Conclusion","RRR", "Magadheera", "Eega","Ala Vaikunta Puramuloo", "Pushpa: The Rise","Sye", "Rangasthalam", "Srimanthudu","Maharshi", "Janatha Garage","Athadu", "Pokiri", "Jersey","Arjun Reddy", "Chatrapathi","Vikramarkudu", "Leader", "Khaleja"};
		String tamilMovies[] = {"Vikram", "Kaithi", "Master","Leo", "Jailer", "Petta","Super Deluxe", "Asuran","Soorarai Pottru", "Jai Bhim","Visaranai", "96","Vada Chennai", "Anbe Sivam","Thani Oruvan", "Ghajini","Enthiran", "Sivaji","Ayan", "Mersal"};
	
		System.out.println("--The 5 different languages movies on JioHotstar are:");
	    System.out.println("----The English movies are----:");
	    for(String englishMovie : englishMovies){
		    System.out.println(englishMovie);
	    }
	    System.out.println("----The Kannada movies are-----:");
	    for(String kannadaMovie : kannadaMovies){
		    System.out.println(kannadaMovie);
	    }
	    System.out.println("----The Malayalam movies are:-----");
	    for(String malayalamMovie : malayalamMovies){
		    System.out.println(malayalamMovie);
	    }
	    System.out.println("----The Telugu movies are:----");
	    for(String teluguMovie : teluguMovies){
		    System.out.println(teluguMovie);
	    }
	    System.out.println("----The Tamil movies are:----");
	    for(String tamilMovie : tamilMovies){
		    System.out.println(tamilMovie);
	    }
	}
}