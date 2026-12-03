import java.net.URI;

public class UrlParts {
    public static void main(String[] args) {
        String text = args.length > 0 ? args[0]
                : "https://shop.example.com:8443/board/list?page=2&sort=new#comment-3";

        // java UrlParts "[https://example.com/test](https://example.com/test)"처럼 인자를 넘겨 실행하면 args.length > 0이 참이 되어 전달한 URL을 바로 파싱

        URI uri = URI.create(text);

        int port = uri.getPort();
        String portNote = "";
        if (port == -1) {
            port = defaultPort(uri.getScheme());
            portNote = " (생략됨 → 기본 포트)";
        }
        String path = uri.getRawPath() == null || uri.getRawPath().isEmpty() ? "/" : uri.getRawPath();
        String target = uri.getRawQuery() == null ? path : path + "?" + uri.getRawQuery();

        System.out.println("URL      : " + text);
        System.out.println("scheme   : " + uri.getScheme());
        System.out.println("host     : " + uri.getHost());
        System.out.println("port     : " + port + portNote);
        System.out.println("path     : " + path);
        System.out.println("query    : " + uri.getRawQuery());
        System.out.println("fragment : " + uri.getRawFragment());
        System.out.println("서버로 보내는 요청 대상 : " + target);
    }

    static int defaultPort(String scheme) {
        if ("http".equalsIgnoreCase(scheme)) {
            return 80;
        }
        if ("https".equalsIgnoreCase(scheme)) {
            return 443;
        }
        return -1;
    }
}

// 왜 0이나 null이 아니라 -1인가?

// getPort()의 반환형이 원시 타입 int이므로 "값 없음(미지정)"을 표현하려면 null을 쓸 수 없습니다.

// 0은 예약된 특수 포트 의미가 생길 수 있으므로, 유효한 포트 번호(0~65535 범위의 양수/0)와 명확히 구분되는 센티널 값으로 -1을 사용
