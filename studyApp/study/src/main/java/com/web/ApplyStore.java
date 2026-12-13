package com.web;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

public class ApplyStore {
    private final List<Apply> applies = new CopyOnWriteArrayList<>();
    private final AtomicInteger seq = new AtomicInteger();

    public ApplyStore() {
        add("홍길동", "gildong88@gmail.com", "Java");
    }

    public List<Apply> list() { return applies; }

    public Apply add(String userName, String userEmail, String userSubject) {
        Apply a = new Apply(seq.incrementAndGet(), userName, userEmail, userSubject);
        applies.add(a);
        return a;
    }
    public boolean hasEmail(String userEmail) {
    
        return applies.stream().anyMatch(a -> a.getUserEmail().equalsIgnoreCase(userEmail));
        /* equalsIgnoreCase 대소문자 달라도 중복 막아줌 */
    }
}
