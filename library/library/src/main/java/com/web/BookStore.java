package com.web;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

public class BookStore {
    private final List<Book> books = new CopyOnWriteArrayList<>();
    private final AtomicInteger seq = new AtomicInteger();

    public BookStore() {
        add("채식주의자", "한강","창비", "17000","2024년 노벨문학상 수상작가","2023-2-28","","");
        add("돈의 속성", "김승호","스노우폭스북스", "17800","돈에 대한 깊은 통찰로 경제적 자유를 향한 실천적 지혜를 주는 안내서","2020-6-15","","");
        add("모순", "양귀자","쓰다", "13000","삶의 모순을 마주하고 스스로를 이해하게 하는 소설","2013-4-01","","");
        add("괴테는 모든 것을 말했다", "스즈키 유이","리프", "17000","〈B tv 이동진의 파이아키아〉 선정 올해의 책, 제172회 아쿠타가와상 수상작","2025-11-18","","");
    }

    public List<Book> list() { return books; }

    public Book add(String title, String author, String publisher, String price, String description, String date, String saved_fileName, String origin_fileName) {
        int p = Integer.parseInt(price);
        Book b = new Book(seq.incrementAndGet(), title, author, publisher, p, description, date, saved_fileName,origin_fileName);
        books.add(b);
        return b;
    }
    public boolean hasTitle(String title) {
        return books.stream().anyMatch(b -> b.getTitle().equalsIgnoreCase(title));
    }
    
    public List<Book> findAll(String keyword) {
        List<Book> result = new ArrayList<>();

        for (Book b : books) {
            if (keyword == null || keyword.isBlank() || b.getTitle().contains(keyword)) {
                result.add(b);
            }
        }
        return result;
    }
    public Book findById(int id) {
        
        for (Book b : books) {
            if (b.getId() == id) {
                return b;
            }
        }
        return null;
    }

}
