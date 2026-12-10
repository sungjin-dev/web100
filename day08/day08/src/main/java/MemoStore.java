import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

public class MemoStore {
    private final List<Memo> memos = new CopyOnWriteArrayList<>();
    private final AtomicInteger seq = new AtomicInteger(); 
    // 빈자리를 채우는 느낌은 아닌듯? 1,2,3 4번을 삭제하면 5번이 생성됨 시퀀스특성


    public MemoStore() {
        add("첫 메모");
        add("JSON으로 주고받기");
    }

    public List<Memo> list() {return memos;}

    public Memo add(String text) {
        Memo m = new Memo(seq.incrementAndGet(), text);
        memos.add(m);
        return m;
    }

    public boolean remove(int id) {
        return memos.removeIf(m -> m.getId() == id);
    }
}
