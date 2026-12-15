package com.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** 测试用的演示类：故意埋了几个常见问题，看 AI 能否检出。 */
public class Demo {

    private static final Map<String, String> CACHE = new HashMap<>();

    /** 问题1：s 可能为 null，直接调 equals 会 NPE。 */
    public boolean check(String s) {
        return s.equals("abc");
    }

    /** 问题2：HashMap 非线程安全，多线程并发写会出问题。 */
    public void put(String k, String v) {
        CACHE.put(k, v);
    }

    /** 问题3：流没有关闭，应该用 try-with-resources。 */
    public String read(String path) throws Exception {
        BufferedReader reader = new BufferedReader(new FileReader(path));
        return reader.readLine();
    }

    /** 问题4：循环里用字符串拼接 + 嵌套循环做了重复计算。 */
    public String join(List<String> items) {
        String result = "";
        for (int i = 0; i < items.size(); i++) {
            for (int j = 0; j < items.size(); j++) {
                result = result + items.get(i) + ",";
            }
        }
        return result;
    }

    /** 问题5：空 catch 把异常吞了。 */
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

    /** 问题7：s 为 null 时会 NPE。 */
    public int length(String s) {
        return s.length();
    }

    /** 问题8：除数为 0 时直接抛 ArithmeticException，没有校验。 */
    public int divide(int a, int b) {
        return a / b;
    }

    /** 问题9：流没关闭，异常被吞，还返回 null。 */
    public String readFirstLine(String path) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader(path));
            return reader.readLine();
        } catch (Exception e) {
            return null;
        }
    }
}
