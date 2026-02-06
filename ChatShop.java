class ChatShop{
  public static void main(String[] args){
	String chatNames[] = {"Pani puri", "Masala Chat", "Papdi Chat", "Bhel Puri", "Sev Puri","Dahi Puri", "Gobi manchurian", "Mushroom manchurian", "Chana Chat", "Samosa Chat","Aloo Tikki", "Mango Chat", "Pineapple Chat", "Custard Chat", "Fruit Chat"};
	String teaNames[] = {"Masala Chai", "Gulabi Chai", "Lemon Tea", "Green Tea", "Black Tea","Oolong Tea", "White Tea", "Chai Latte", "Tea Latte", "Iced Tea","Ginger Tea", "Tulsi Tea", "Jasmine Tea", "Earl Grey", "English Breakfast"};
    
	System.out.println("--The chats available in the chat shop are:--");
	for(String chatName : chatNames){
		System.out.println(chatName);
	}
	System.out.println("--The teas available in the chat shop are:--");
	for(String teaName : teaNames){
		System.out.println(teaName);
	}
  }
}  