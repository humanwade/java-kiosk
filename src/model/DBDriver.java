package model;

import java.io.InputStream;
import java.util.Properties;

public class DBDriver {
    private static DBDriver dbd = null;

    private String url;
    private String user;
    private String pass;

    private DBDriver() throws Exception {
        Properties props = new Properties();

        // 1) 실행 디렉토리 기준
        try (InputStream input = getClass().getClassLoader().getResourceAsStream("config.properties")) {
            props.load(input);
        }

        url = props.getProperty("db.url");
        user = props.getProperty("db.user");
        pass = props.getProperty("db.password");

        Class.forName("com.mysql.cj.jdbc.Driver");
        System.out.println("DB Driver 로딩 성공");
    }

    public static DBDriver getInstance() throws Exception {
        if (dbd == null) dbd = new DBDriver();
        return dbd;
    }

    public java.sql.Connection getConnection() throws Exception {
        return java.sql.DriverManager.getConnection(url, user, pass);
    }
}