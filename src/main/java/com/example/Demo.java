package com.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** 娴嬭瘯鐢ㄧ殑婕旂ず绫伙細鏁呮剰鍩嬩簡鍑犱釜甯歌闂锛岀湅 AI 鑳藉惁妫€鍑恒€?*/
public class Demo {

    private static final Map<String, String> CACHE = new HashMap<>();

    /** 闂1锛歴 鍙兘涓?null锛岀洿鎺ヨ皟 equals 浼?NPE銆?*/
    public boolean check(String s) {
        return s.equals("abc");
    }

    /** 闂2锛欻ashMap 闈炵嚎绋嬪畨鍏紝澶氱嚎绋嬪苟鍙戝啓浼氬嚭闂銆?*/
    public void put(String k, String v) {
        CACHE.put(k, v);
    }

    /** 闂3锛氭祦娌℃湁鍏抽棴锛屽簲璇ョ敤 try-with-resources銆?*/
    public String read(String path) throws Exception {
        BufferedReader reader = new BufferedReader(new FileReader(path));
        return reader.readLine();
    }

    /** 闂4锛氬惊鐜噷鐢ㄥ瓧绗︿覆鎷兼帴 + 宓屽寰幆鍋氫簡閲嶅璁＄畻銆?*/
    public String join(List<String> items) {
        String result = "";
        for (int i = 0; i < items.size(); i++) {
            for (int j = 0; j < items.size(); j++) {
                result = result + items.get(i) + ",";
            }
        }
        return result;
    }

    /** 闂5锛氱┖ catch 鎶婂紓甯稿悶浜嗐€?*/
    public void ignoreError() {
        try {
            int x = 1 / 0;
        } catch (Exception e) {
        }
    }
    /** 问题6：数组越界，i <= arr.length 会多走一轮。 */
    public int sum(int[] arr) {
        int total = 0;
        for (int i = 0; i <= arr.length; i++) {
            total += arr[i];
        }
        return total;
    }
}