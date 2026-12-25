package ua.nure.st.cpp.example.demo.dao.mysqldao;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import org.slf4j.Logger;
import ua.nure.st.cpp.example.demo.dao.exception.DataAccessException;

public class SqlUtil {

	static void close(AutoCloseable ac) {
		if (ac != null) {
			try {
				ac.close();
			} catch (Exception e) {
				throw new DataAccessException(e);
			}
		}
	}

	static void rollback(Connection con) {
		if (con != null) {
			try {
				con.rollback();
			} catch (SQLException e) {
				throw new DataAccessException(e);
			}
		}
	}

    static void logQuery(Logger log, Statement ps) {
        log.debug("query: {}", ps.toString().replace("** NOT SPECIFIED **", "?"));
    }
}
