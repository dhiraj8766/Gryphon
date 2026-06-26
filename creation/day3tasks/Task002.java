package com.creation.day3tasks;



class Book{
    private String bookID;
    private String bookName;
    private String AuthorName;


    public String getBookID() {
        return bookID;
    }

    public void setBookID(String bookID) {
        this.bookID = bookID;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public String getAuthorName() {
        return AuthorName;
    }

    public void setAuthorName(String authorName) {
        AuthorName = authorName;
    }
}

public class Task002 {
    public static void main(String[] args) {
        Book book = new Book();
        book.setBookID("1");
        book.setBookName("Book 1");
        book.setAuthorName("Author 1");

        System.out.println(book.getBookID());
        System.out.println(book.getBookName());
        System.out.println(book.getAuthorName());
    }
}
