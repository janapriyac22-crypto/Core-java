class MXPlayerMovies {
    public static void main(String[] args) {

        String hindiMovies[] = {"Ek Villain", "Aashiqui 2", "Special 26","Sonu Ke Titu Ki Sweety", "Stree", "Raid","Luka Chuppi", "Kahaani", "Badlapur","Badrinath Ki Dulhania", "Kapoor & Sons","Rockstar", "Tamasha", "Piku","Queen", "Dil Dhadakne Do","Hindi Medium", "Vicky Donor","Bareilly Ki Barfi", "Article 15"};
		String teluguMovies[] = {"DJ Tillu", "RX 100", "Uyyala Jampala","Sammohanam", "Gamyam", "Happy Days","Prasthanam", "Oopiri", "Leader","Ye Maaya Chesave", "Malli Malli Idi Rani Roju","Anand", "Godavari", "Sye","Magadheera", "Rangasthalam","Jersey", "Eega","Kanche", "Dear Comrade"};
		String tamilMovies[] = {"Kaaka Muttai", "Joker", "Subramaniapuram","Paruthiveeran", "Mynaa", "Vennila Kabadi Kuzhu","Angadi Theru", "Kadhal","Vazhakku Enn 18/9", "Mozhi","Eeram", "Chennai 600028","Soodhu Kavvum", "Nanban","Kalakalappu", "Pithamagan","Raatchasan", "Thadam","Pizza", "Aruvi"};
		String kannadaMovies[] = {"Pancharangi", "Drama","Victory", "Appu","Jothe Jotheyali","Milana", "Chakravarthy","Raajakumara", "Power","Mr. Airavata", "Hebbuli","Raate", "Junglee","Kotigobba 2", "Bharate","Kurukshetra", "Pailwaan","Yuvarathnaa", "Pogaru"};
		String malayalamMovies[] = {"Mayanadhi", "Kappela","Thondimuthalum Driksakshiyum","Njandukalude Nattil Oridavela","Jacobinte Swargarajyam","Action Hero Biju", "Guppy","Ayalum Njanum Thammil","Om Shanthi Oshaana","22 Female Kottayam","How Old Are You","Traffic", "Mumbai Police","Memories", "Vettah","Neelakasham Pachakadal Chuvanna Bhoomi","Iyyobinte Pusthakam","Artist", "North 24 Kaatham","Ustad Hotel"};
	
		System.out.println("--The 5 different languages movies on JioHotstar are:");
	    System.out.println("----The Hindi movies are----:");
	    for(String hindiMovie : hindiMovies){
		    System.out.println(hindiMovie);
	    }
	    System.out.println("----The Telugu movies are-----:");
	    for(String teluguMovie : teluguMovies){
		    System.out.println(teluguMovie);
	    }
	    System.out.println("----The Tamil movies are:-----");
	    for(String tamilMovie : tamilMovies){
		    System.out.println(tamilMovie);
	    }
	    System.out.println("----The Kannada movies are:----");
	    for(String kannadaMovie : kannadaMovies){
		    System.out.println(kannadaMovie);
	    }
	    System.out.println("----The Malayalam movies are:----");
	    for(String malayalamMovie : malayalamMovies){
		    System.out.println(malayalamMovie);
	    }		
	}
}	