package hr.algebra.projekt2.utils;

import hr.algebra.projekt2.moduls.Config;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseUtil {
    private static final Config config = Config.getConfig();

    private static final Connection INSTANCE;
    private static final String URL = config.getConnString();

    private DatabaseUtil(){}
    public static Connection getConnection(){return INSTANCE;}

    static{
        try{

            INSTANCE = DriverManager.getConnection(URL, config.getUserName(), config.getPassword());
            initSchema(INSTANCE);
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    private static void initSchema(Connection conn) throws Exception {
        String ddl = new String(
                DatabaseUtil.class.getResourceAsStream(
                        "/hr/algebra/projekt2/sql/init_ddl.sql"
                ).readAllBytes()
        );
        try (Statement stmt = conn.createStatement()) {

            for (String sql : ddl.split(";")) {
                String trimmed = sql.trim();
                if (!trimmed.isEmpty()) {
                    stmt.execute(trimmed);
                }
            }
        }
    }

    public static void deleteData() throws IOException {
        String ddl = new String(
                DatabaseUtil.class.getResourceAsStream(
                        "/hr/algebra/projekt2/sql/delete.sql"
                ).readAllBytes()
        );
        try(Statement stmt = INSTANCE.createStatement()){
            for(String sql : ddl.split(";")){
                String trimmed = sql.trim();
                if(!trimmed.isEmpty()){
                    stmt.execute(trimmed);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}