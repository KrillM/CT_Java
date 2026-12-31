package Chap01_JavaRecovery.I08_Test;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.StringTokenizer;

public class N03_MES {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        HashMap<String, Integer> lot = new HashMap<>();
        int num = Integer.parseInt(br.readLine().trim());
        br.readLine();

        for(int i=0;i<num;i++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            String typing = st.nextToken();
            String[]x = typing.split(" ");
            String type = x[0];

            switch (type){
                case "IN":
                    int quality = Integer.parseInt(x[2]);
                    // 그냥 입고 -> put
//                    lot.put(x[1], quality);

                    // 추가 -> merge
                    lot.merge(x[1], quality, Integer::sum);
                    break;
                case "OUT":
                    int outNum = Integer.parseInt(x[2]);

                    // 키의 값을 구하고자 할 때 String.valueOf() 사용
                    int originalNum = lot.get(String.valueOf(x[1]));
                    int correctNum = originalNum - outNum;

                    if(correctNum >=0) {
                        lot.replace(x[1], correctNum);
                    }
                    else {
                        System.out.println("FAIL");
                    }
                    break;
                case "CHECK":
                    // 키 포함 여부를 알려주는 메소드
                    if(lot.containsKey(x[1])) {
                        System.out.println(lot.get(String.valueOf(x[1])));
                    }
                    else{
                        System.out.println("0");
                    }
                    break;
                default:
                    System.out.println(lot.size());
                    break;
            }
        }
    }
}
