// package com.web100.sungjin;

// import java.util.List;
// import java.util.concurrent.CopyOnWriteArrayList;
// import java.util.concurrent.atomic.AtomicInteger;

// public class UserStore {
//     private final List<User> users = new CopyOnWriteArrayList<>();
//     private final AtomicInteger seq = new AtomicInteger(); 


//     public UserStore() {
//         add("성진");
//         add("sungjin@naver.com");
//     }

//     public List<User> list() {return users;}

//     public User add(String text) {
//         User m = new User(seq.incrementAndGet(), text);
//         users.add(m);
//         return m;
//     }

//     public boolean remove(int id) {
//         return users.removeIf(m -> m.getId() == id);
//     }
// }
