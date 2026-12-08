import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

import jakarta.servlet.ServletContext;

public class OrderStore {
    
    private final List<Order> orders = new CopyOnWriteArrayList<>();
    private final AtomicInteger seq = new AtomicInteger();

    //final -> 변수가 가리키는 객체를 바꿀 수 없을 뿐이고, 객체 내부는 바뀜, 실수로 교체되는 것을 막기 위해 

    public static synchronized OrderStore of(ServletContext ctx) {
        OrderStore store = (OrderStore) ctx.getAttribute("orderStore");
        if (store == null) {
            store = new OrderStore();
            ctx.setAttribute("orderStore", store);
        }
        return store;
    }
    
    public Order add(String item, int qty) {
        Order o = new Order(seq.incrementAndGet(), item, qty);
        orders.add(o);
        return o;
    }
    public Order find(int id) {
        for (Order o : orders) {
            if(o.getId() == id) {
                return o;
            }
        }
        return null;
    }

    public int count() {
        return orders.size();
    }
}
