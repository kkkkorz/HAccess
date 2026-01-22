package kkk.util;

import kkk.util.service.Query;
import kkk.util.service.QueryImpl;

public class Main {
    private static final String DB_PATH = "C:\\Users\\L\\xwechat_files\\wxid_ygch35huzx9k22_6048\\msg\\file\\2026-01\\CigOnline.mdb";
    private static final String SQL = "SELECT TOP 10 * FROM Data";
    public static void main(String[] args) {
        // 创建Query对象
        //开始计时
        long startTime = System.currentTimeMillis();
        Query query = new QueryImpl();
        String res = query.query(DB_PATH, SQL);
        System.out.println(res);
        long endTime = System.currentTimeMillis();
        System.out.println("Time taken: " + (endTime - startTime) + " milliseconds");
    }
}
