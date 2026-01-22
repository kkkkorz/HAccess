package kkk.util.service;

import kkk.util.nativte.AccessBridge;

public class QueryImpl implements  Query{
    @Override
    public String query(String dbPath,String sql) {
        AccessBridge accessBridge = new AccessBridge();
        //测试连接
        boolean connected = accessBridge.testConnection(dbPath);
        if(! connected){
            return "连接失败";
        }
        return accessBridge.executeAccessQuery(dbPath, sql);
    }
}
