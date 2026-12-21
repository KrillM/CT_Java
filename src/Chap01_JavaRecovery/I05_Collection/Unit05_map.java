package Chap01_JavaRecovery.I05_Collection;

/*

5
A100 120
B200 80
A100 50
C300 100
B200 20
4
A100
B200
C300
D400

* */

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.StringTokenizer;

public class Unit05_map {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        HashMap<String, Long> nMap = new HashMap<>();
        int n = Integer.parseInt(br.readLine());

        for(int i=0;i<n;i++){
            // 왜 내부에서 사용해야 하는가? (외부가 아니고)
            StringTokenizer st = new StringTokenizer(br.readLine());
            String id = st.nextToken();
            long num = Long.parseLong(st.nextToken());
            long total = nMap.getOrDefault(id,0L);
            nMap.put(id, total + num);
        }

        // readLine, nextToken 사용 기준은?

        int q = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();

        for(int i=0;i<q;i++){
            String id = br.readLine();
            sb.append(nMap.getOrDefault(id, 0L)).append('\n');
        }

        System.out.println(sb);

    }
}
