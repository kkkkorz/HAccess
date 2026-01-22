package kkk.util.nativte;

public class AccessBridge {
    // 加载C++编写的动态库
    static {
        System.loadLibrary("accessDemo");
        System.out.println("加载动态库成功");
    }

    /**
     * 执行Access数据库查询并返回JSON结果
     * @param dbPath Access数据库文件路径
     * @param sql SQL查询语句
     * @return JSON格式的查询结果字符串
     */
    public native String executeAccessQuery(String dbPath, String sql);

    /**
     * 测试连接是否正常
     * @param dbPath Access数据库文件路径
     * @return 连接成功返回true，否则返回false
     */
    public native boolean testConnection(String dbPath);
}
