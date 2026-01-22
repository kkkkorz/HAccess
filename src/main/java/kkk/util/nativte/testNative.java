package kkk.util.nativte;

public class testNative {
    public static void main(String[] args) {
        AccessBridge bridge = new AccessBridge();

        // 测试连接
        //计时器
        long startTime = System.currentTimeMillis();
        String dbPath = "C:\\Users\\L\\xwechat_files\\wxid_ygch35huzx9k22_6048\\msg\\file\\2026-01\\CigOnline.mdb";
        boolean connected = bridge.testConnection(dbPath);
        System.out.println("Connected: " + connected);
        long endTime = System.currentTimeMillis();
        System.out.println("Time taken: " + (endTime - startTime) + " milliseconds");
        //计时器

        if (connected) {
            // 执行查询
            //计时器
            startTime = System.currentTimeMillis();
            String sql = "SELECT TOP 100 * FROM Data ORDER BY DateTime DESC";
            String jsonResult = bridge.executeAccessQuery(dbPath, sql);

            // 解析JSON结果
            System.out.println("Query result: " + jsonResult);
            //计时
            endTime = System.currentTimeMillis();
            System.out.println("Time taken: " + (endTime - startTime) + " milliseconds");


            // 使用Jackson/Gson解析JSON
            // ObjectMapper mapper = new ObjectMapper();
            // JsonNode root = mapper.readTree(jsonResult);
        }

    }
}
