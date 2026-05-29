package com.fju.doc.services.main;

import java.sql.SQLException;
import java.util.EnumSet;
import java.util.Map;
import javax.servlet.DispatcherType;
import javax.servlet.FilterRegistration;
import javax.sql.DataSource;
import javax.swing.UIManager;
import org.eclipse.jetty.servlets.CrossOriginFilter;
import org.skife.jdbi.v2.DBI;

import com.edu.blockchain.contract.store.SmartContractAddressService;
import com.fju.doc.services.auth.Person;
import com.fju.doc.services.auth.PersonAuthenticator;
import com.fju.doc.services.dbservices.UserInformationServices;
import com.fju.doc.services.resources.UserInformationResource;
import com.fju.doc.services.schema.DocSchema;

import io.dropwizard.Application;
import io.dropwizard.assets.AssetsBundle;
import io.dropwizard.auth.AuthDynamicFeature;
import io.dropwizard.auth.AuthValueFactoryProvider;
import io.dropwizard.auth.basic.BasicCredentialAuthFilter;
import io.dropwizard.configuration.EnvironmentVariableSubstitutor;
import io.dropwizard.configuration.SubstitutingSourceProvider;
import io.dropwizard.setup.Bootstrap;
import io.dropwizard.setup.Environment;
import io.dropwizard.views.ViewBundle;
import io.federecio.dropwizard.swagger.SwaggerBundle;
import io.federecio.dropwizard.swagger.SwaggerBundleConfiguration;

public class ShareApplication extends Application<ShareConfiguration> {
	private static final String SQL = "sql";

	public static final String myName = "filesharing-hadia";
	public static String credentialsPath = "F:/FYPSource/credentials/";
	public static String etherURL = "http://localhost:8545";
	public static String keysStore = "C:/Users/PC/store.txt";
	
	public ShareApplication() {
	}

	public static void main(String[] args) throws Exception {
		UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
		new ShareApplication().run(args);
	}

	@Override
	public void initialize(Bootstrap<ShareConfiguration> bootstrap) {
		bootstrap.setConfigurationSourceProvider(new SubstitutingSourceProvider(
				bootstrap.getConfigurationSourceProvider(), new EnvironmentVariableSubstitutor(false)));
		bootstrap.addBundle(new AssetsBundle());
		bootstrap.addBundle(new ViewBundle<ShareConfiguration>() {
			@Override
			public Map<String, Map<String, String>> getViewConfiguration(ShareConfiguration configuration) {
				return configuration.getViewRendererConfiguration();
			}
		});

		bootstrap.addBundle(new SwaggerBundle<ShareConfiguration>() {
			@Override
			public SwaggerBundleConfiguration getSwaggerBundleConfiguration(ShareConfiguration configuration) {
				return configuration.getSwaggerBundleConfiguration();
			}
		});
	}

	@Override
	public void run(ShareConfiguration configuration, Environment environment) throws SQLException {

		final FilterRegistration.Dynamic cors = environment.servlets().addFilter("CORS", CrossOriginFilter.class);

		// Configure CORS parameters
		cors.setInitParameter(CrossOriginFilter.ALLOWED_ORIGINS_PARAM, "*");
		cors.setInitParameter(CrossOriginFilter.ALLOWED_HEADERS_PARAM,
				"X-Requested-With,Content-Type,Accept,Origin,Authorization");
		cors.setInitParameter(CrossOriginFilter.ALLOWED_METHODS_PARAM, "OPTIONS,GET,PUT,POST,DELETE,HEAD");
		cors.setInitParameter(CrossOriginFilter.ALLOW_CREDENTIALS_PARAM, "true");

		final DataSource dataSource = configuration.getDataSourceFactory().build(environment.metrics(), SQL);

		for (String table : DocSchema.tables) {
			dataSource.getConnection().createStatement().executeUpdate(table);
		}

		DBI dbi = new DBI(dataSource);
		UserInformationServices userServices = dbi.onDemand(UserInformationServices.class);
		SmartContractAddressService smartContractAddressService = dbi.onDemand(SmartContractAddressService.class);
		
		cors.addMappingForUrlPatterns(EnumSet.allOf(DispatcherType.class), true, "/*");
		UserInformationResource blockResource = new UserInformationResource(userServices, environment.getValidator(), smartContractAddressService);
		environment.jersey().register(blockResource);

		environment.jersey().register(new AuthDynamicFeature(new BasicCredentialAuthFilter.Builder<Person>()
				.setAuthenticator(new PersonAuthenticator(userServices)).setRealm("Unauthorized!").buildAuthFilter()));
		environment.jersey().register(new AuthValueFactoryProvider.Binder<>(Person.class));
	}
}
