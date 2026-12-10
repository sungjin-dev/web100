const list = document.getElementById("list");
const msg = document.getElementById("msg");

async function load() {
    const res = await fetch("api/memos");
    const memos = await res.json();  //json문자열을 자바스크립트 객체로
    list.replaceChildren(); // 특정 요소(또는 문서)의 기존 자식 노드를 새 노드나 문자열로 한 번에 교체하는 DOM 메서드
    // 기존 목록 초기화
    for (const m of memos) {
        const li = document.createElement("li");  // HTML의 <li> 요소를 메모리에 새로 생성
        li.textContent = m.id + ". " + m.text + " "; 
        const del = document.createElement("button");
        del.textContent = "삭제";   // 받은 데이터를 화면에 넣을 때는 'textContent'
        del.addEventListener("click", () => remove(m.id));
        li.appendChild(del);
        list.appendChild(li);
    }
}

async function remove(id) {
    const res = await fetch("api/memos/" + id, { method: "DELETE"});
    msg.textContent = res.status === 204 ? "삭제했습니다." : "삭제하지 못했습니다.";
    load();
}

document.getElementById("memoForm").addEventListener("submit", async (e) => {
    e.preventDefault();
    const text = document.getElementById("text").value;
    const res = await fetch("api/memos", { method: "POST", body: new URLSearchParams({ text }) })
    const data = await res.json();  // POST 본문을 URLSearchParams로 만들면 폼과 같은 
                                    // application/x-www-form-urlencoded 로 전송되어 서블릿이 getParameter로 읽음
    if (res.status === 201) {
        msg.textContent = data.id + "번 메모를 추가했습니다.";
        document.getElementById("text").value = "";  // 메모 초기화
        load();
    } else {
        msg.textContent = data.error;
    }
});

load();