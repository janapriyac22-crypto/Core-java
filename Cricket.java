class Cricket{

	String teamName;
	String captain;
	int players;
	String format;
	String stadium;
	int overs;
	String bowler;
	String batsman;
	int score;
	int wickets;
	int extras;
	String country;
	String coach;
	int year;
	String umpire;
	String sponsor;
	String jerseyColor;
	String opponent;
	String matchType;
	int audience;

	Cricket(){
	}

	Cricket(String teamName,String captain,int players,String format,String stadium,int overs,String bowler,String batsman,int score,int wickets,int extras,String country,String coach,int year,String umpire,String sponsor,String jerseyColor,String opponent,String matchType,int audience){

		this.teamName=teamName;
		this.captain=captain;
		this.players=players;
		this.format=format;
		this.stadium=stadium;
		this.overs=overs;
		this.bowler=bowler;
		this.batsman=batsman;
		this.score=score;
		this.wickets=wickets;
		this.extras=extras;
		this.country=country;
		this.coach=coach;
		this.year=year;
		this.umpire=umpire;
		this.sponsor=sponsor;
		this.jerseyColor=jerseyColor;
		this.opponent=opponent;
		this.matchType=matchType;
		this.audience=audience;
	}
}