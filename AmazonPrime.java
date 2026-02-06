class AmazonPrime{
  public static void main(String[] args) {

        String englishMovies[] = {"The Shawshank Redemption", "The Godfather", "The Dark Knight","Inception", "Interstellar", "Titanic", "Avatar","Forrest Gump", "Gladiator", "The Matrix","Jurassic Park", "The Avengers", "Iron Man","Captain America", "Spider-Man", "Doctor Strange","Black Panther", "Thor", "Ant-Man", "Guardians of the Galaxy"};
		String hindiMovies[] = {"Sholay", "3 Idiots", "Dangal", "Lagaan","Dilwale Dulhania Le Jayenge", "PK", "Bajrangi Bhaijaan","Chak De India", "Taare Zameen Par", "Kabir Singh","Andhadhun", "Drishyam", "Kesari","War", "Sultan", "Gully Boy","Padmaavat", "Brahmastra", "RRR Hindi", "Jawan"};
		String tamilMovies[] = { "Vikram", "Kaithi", "Master", "Leo","Jai Bhim", "Soorarai Pottru", "Asuran","Petta", "Enthiran", "Ghajini","Thuppakki", "Sivaji", "Visaranai","Mersal", "Kaththi", "Anniyan","24", "Alaipayuthey", "Roja", "Mudhalvan"};
		String teluguMovies[] = {"RRR", "Baahubali The Beginning", "Baahubali 2 The Conclusion","Magadheera", "Pushpa The Rise", "Eega","Ala Vaikunthapurramuloo", "Rangasthalam", "Jersey","Arjun Reddy", "Sye", "Athadu","Pokiri", "Chatrapathi", "Bichagadu","Leader", "Oopiri", "Khaidi No 150", "Tagore", "Indra"};
		String kannadaMovies[] = {"Kantara", "KGF Chapter 1", "KGF Chapter 2","777 Charlie", "Dia", "U Turn","Lucia", "Avane Srimannarayana", "Garuda Gamana Vrishabha Vahana","Rathnan Prapancha", "Godhi Banna Sadharana Mykattu","Kavalu Daari", "Ulidavaru Kandanthe","Thithi", "Bell Bottom", "Mungaru Male","Raajakumara", "Charlie 777", "Tagaru", "Mufti"};
		
		System.out.println("--The 5 different languages movies on JioHotstar are:");
	    System.out.println("----The English movies are----:");
	    for(String englishMovie : englishMovies){
		    System.out.println(englishMovie);
	    }
	    System.out.println("----The Hindi movies are-----:");
	    for(String hindiMovie : hindiMovies){
		    System.out.println(hindiMovie);
	    }
	    System.out.println("----The Tamil movies are:-----");
	    for(String tamilMovie : tamilMovies){
		    System.out.println(tamilMovie);
	    }
	    System.out.println("----The Telugu movies are:----");
	    for(String teluguMovie : teluguMovies){
		    System.out.println(teluguMovie);
	    }
	    System.out.println("----The Kannada movies are:----");
	    for(String kannadaMovie : kannadaMovies){
		    System.out.println(kannadaMovie);
	    }	
	}
}