package ua.nure.st.cpp.example.demo.dao.mysqldao;

import java.sql.Connection;
import java.sql.SQLException;

import com.mysql.cj.jdbc.MysqlConnectionPoolDataSource;

import ua.nure.st.cpp.example.demo.dao.ConnectionManager;
import ua.nure.st.cpp.example.demo.dao.DaoConfigurationProperties;

public class MySqlConnectionManager implements ConnectionManager {
	
	final DaoConfigurationProperties config;
	private MysqlConnectionPoolDataSource dataSource;

	public MySqlConnectionManager(DaoConfigurationProperties config) {
		super();
		this.config = config;
		dataSource = new MysqlConnectionPoolDataSource();
		dataSource.setUrl(config.getUrl());
		dataSource.setUser(config.getUser());
		dataSource.setPassword(config.getPassword());
	}

	@Override
    public Connection getConnection() throws SQLException {
        return getConnection(true);
    }

	@Override
    public Connection getConnection(boolean autoCommit) throws SQLException {
        Connection con = dataSource.getConnection();
        con.setAutoCommit(autoCommit);
        return con;
    }

	@Override
	public Connection getConnection(boolean autoCommit, int transactionIsolation) throws SQLException {
		Connection con = getConnection(autoCommit);
		con.setTransactionIsolation(transactionIsolation);
		return con;
	}

}
