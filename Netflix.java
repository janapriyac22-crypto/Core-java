class Netflix {
    public static void main(String[] args){
	  String englishMovies[] = {"The Shawshank Redemption", "The Godfather", "The Dark Knight", "12 Angry Men", "Schindler's List", "The Lord of the Rings", "Pulp Fiction", "The Matrix", "Forrest Gump", "The Silence of the Lambs", "Se7en", "Fight Club", "Inception", "Goodfellas", "The Good, the Bad and the Ugly", "The Big Lebowski", "The Princess Bride", "The Terminator", "Alien"};
      String hindiMovies [] = {"Sholay", "Dilwale Dulhania Le Jayenge", "Lagaan", "Taare Zameen Par", "3 Idiots", "Chennai Express", "Bajirao Mastani", "PK", "Dangal", "Baahubali", "Kangalal Kaidhu Sei", "Rombha Nallavan Da Nee", "Vikram Vedha", "KGF", "Sarkar", "Thani Oruvan", "I", "24", "Aramm"};
	  String kannadaMovies[] = {"Garuda Gamana Vrishabha Vahana","Kantara","777 Charlie","K.G.F Chapter 1","K.G.F Chapter 2","U Turn","Godhi Banna Sadharana Mykattu","Kavalu dhari","Thithi","Dia","The Great Indian Kitchen","Avane Srimannarayana","Rathnan Prapancha","Lucia"};
      String spanishMovies[] = {"City of God", "The Motorcycle Diaries", "Pan's Labyrinth", "Volver", "All About My Mother", "Talk to Her", "The Secret in Their Eyes", "The Intouchables", "Amélie", "8 Women", "La Haine", "Amores Perros", "Y Tu Mamá También", "The Sea Inside", "The Chorus", "Memento", "The Orphanage", "The Others", "Open Your Eyes", "Lucia y el sexo"};
      String frenchMovies[] = {"Amélie", "The 400 Blows", "Breathless", "Jules and Jim", "The Red Balloon", "Elevator to the Gallows", "The 5th Wave", "The Artist", "The Intouchables", "Les Misérables", "Belle et Sébastien", "Populaire", "Potiche", "Les Choristes", "The Chorus", "8 Women", "La Haine", "La Vie en Rose", "Amour"};
    
	  System.out.println("--The 5 different languages movies are:");
	  System.out.println("----The English movies are----:");
	  for(String englishMovie : englishMovies){
		System.out.println(englishMovie);
	  }
	  System.out.println("----The Hindi movies are-----:");
	  for(String hindiMovie : hindiMovies){
		System.out.println(hindiMovie);
	  }
	  System.out.println("----The Kannada movies are:-----");
	  for(String kannadaMovie : kannadaMovies){
		System.out.println(kannadaMovie);
	  }
	  System.out.println("----The Spanish movies are:----");
	  for(String spanishMovie : spanishMovies){
		System.out.println(spanishMovie);
	  }
	  System.out.println("----The French movies are:----");
	  for(String frenchMovie : frenchMovies){
		System.out.println(frenchMovie);
	  }	
	}    
}    
