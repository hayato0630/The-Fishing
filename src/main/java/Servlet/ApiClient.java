package Servlet;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ApiClient {

    // 📡 FastAPIサーバーが待ち受けているURLとエンドポイント
    private static final String FASTAPI_URL = "http://localhost:8000/receive-url"; 
    
    // 🔗 送信するURL
    private static final String TARGET_URL = "https://www.google.com/search?q=fastapi"; 

    public static void main(String[] args) {
        sendUrlToFastApi(FASTAPI_URL, TARGET_URL);
    }

    public static void sendUrlToFastApi(String apiUrl, String urlToSend) {
        // FastAPIが受け取るデータモデルに合わせてJSON形式で作成
        // ここではキーを "url" としています。
        String jsonPayload = String.format("{\"url\": \"%s\"}", urlToSend);

        HttpClient client = HttpClient.newHttpClient();
        
        // POSTリクエストの構築
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(apiUrl))
                .header("Content-Type", "application/json") // JSONであることを明示
                .POST(HttpRequest.BodyPublishers.ofString(jsonPayload))
                .build();

        try {
            // リクエストの実行
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            // レスポンスの確認
            System.out.println("FastAPIサーバーからのステータスコード: " + response.statusCode());
            System.out.println("FastAPIサーバーからのレスポンス: " + response.body());

            if (response.statusCode() == 200) {
                System.out.println("✅ URL送信成功！");
            } else {
                System.out.println("❌ URL送信失敗: ステータスコード " + response.statusCode());
            }

        } catch (IOException | InterruptedException e) {
            System.err.println("リクエスト送信中にエラーが発生しました: " + e.getMessage());
            // e.printStackTrace();
        }
    }
}
