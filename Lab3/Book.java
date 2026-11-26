public class Book{
    private String title;
    private String author;
    private int isbn;
    private boolean isAvalible;

    public Book(String title, String author, int isbn, boolean isAvalible ){
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.isAvalible = isAvalible;
    }
    void borrowBook(){
        if (isAvalible == true){
            isAvalible = false;
        }else{
            System.out.println("This book is unavaliable.");
        }
    }
    void returnBook(){
        isAvalible = true;
        System.out.println("This book is now avaliable.");
    }
    void displayBookDetails(){
        System.out.println(title);
        System.out.println(author);
        System.out.println(isbn);
        if (isAvalible == true){
             System.out.println("This book is avaliable.");
        }else{
            System.out.println("This book is not avaliable.");
        }
    }

}
public void main(String[] args){
    Book book1 = new Book("First Person", "VVP", 1234, false);
    Book book2 = new Book ("PROJECT STARGATE", "CIA", 1334, true);
    book1.displayBookDetails();
    book1.borrowBook();
    book1.returnBook();
    book2.displayBookDetails();
}
