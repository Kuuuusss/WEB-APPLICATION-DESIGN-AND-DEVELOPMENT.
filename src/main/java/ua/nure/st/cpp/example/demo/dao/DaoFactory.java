package ua.nure.st.cpp.example.demo.dao;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import ua.nure.st.cpp.example.demo.dao.collectiondao.CollectionLDAO;
import ua.nure.st.cpp.example.demo.dao.mysqldao.MySqlConnectionManager;
import ua.nure.st.cpp.example.demo.dao.mysqldao.MySqlMobilePhoneDAO;

@Configuration
public class DaoFactory {
	private static final Logger log = LoggerFactory.getLogger(DaoFactory.class);

	@Bean(name = "CollectionMobilePhoneDAO")
	@ConditionalOnProperty(name = "type", prefix = "database", havingValue = "COLLECTION")
	public MobilePhoneDAO getCollectionDAOInstance() {
		log.debug("Creating CollectionMobilePhoneDAO bean");
		return new CollectionLDAO();
	}

	@Bean(name = "MySqlMobilePhoneDAO")
	@ConditionalOnProperty(name = "type", prefix = "database", havingValue = "MYSQL")
	public MobilePhoneDAO getMySqlDAOInstance(ConnectionManager cm) {
		log.debug("Creating MySqlMobilePhoneDAO bean");
		return new MySqlMobilePhoneDAO(cm);
	}

	@Bean
	public ConnectionManager getConnectionManager(DaoConfigurationProperties config) {
		return new MySqlConnectionManager(config);
	}
}