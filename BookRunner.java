class BookRunner {

    public static void main(String[] args) {

        Novel novel = new Novel();

        novel.title = "Harry Potter";

        System.out.println("Book title is: " + novel.title);

        String title = novel.getTitle();   
        System.out.println("Title from method: " + title);
    }
}