class Zee5Movies {
    public static void main(String[] args) {

        String hindiMovies[] = {"Kashmir Files", "Tanu Weds Manu", "Dream Girl","Uri: The Surgical Strike", "Rustom", "Toilet: Ek Prem Katha","Mulk", "Article 15", "Bareilly Ki Barfi","Shaadi Mein Zaroor Aana", "Kedarnath", "Raazi","Badhaai Ho", "Manmarziyaan", "Judgementall Hai Kya","Gabbar Is Back", "Gold", "Mission Mangal","Bajrangi Bhaijaan", "Satyameva Jayate"};
		String teluguMovies[] = {"Agent Sai Srinivasa Athreya", "Jersey", "Maharshi","Eega", "Leader", "Prati Roju Pandaage","Hello Guru Prema Kosame", "Fidaa","Majili", "Dear Comrade", "Sita Ramam","Goodachari", "Brochevarevarura", "Kanche","Yuvathaa", "Shyam Singha Roy","Uyyala Jampala", "Oopiri","Rangasthalam", "Janatha Garage"};
		String tamilMovies[] = {"Vikram Vedha", "Asuran", "96","Jai Bhim", "Visaranai", "Ratsasan","Thani Oruvan", "Super Deluxe","Aruvi", "Pariyerum Perumal","Vada Chennai", "Soorarai Pottru","Ayan", "Ghajini", "Enthiran","Sivaji", "Mersal", "Aadukalam","Pizza", "Kaaka Muttai"};
		String kannadaMovies[] = {"Kavalu Daari", "Birbal Trilogy","French Biryani", "Godhi Banna Sadharana Mykattu","Humble Politician Nograj", "Law","Operation Alamelamma", "Kendasampige","Gultoo", "Sarkari Hi. Pra. Shaale","Rama Rama Re", "Ondalla Eradalla","Amruthavarshini", "Mayabazar 2016","Act 1978", "Shuddhi","Thithi", "Aa Dinagalu","Karvva", "Bell Bottom"};
		String malayalamMovies[] = {"Forensic", "Helen","CU Soon", "Driving Licence","Varathan", "Ishq","Kettiyolaanu Ente Malakha","June", "Moothon","Unda", "Anjaam Pathiraa","Trance", "Joseph","Ezra", "The Priest","Kala", "Cold Case","Bhoothakaalam", "Aarkkariyam","Thinkalazhcha Nishchayam"};
    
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
