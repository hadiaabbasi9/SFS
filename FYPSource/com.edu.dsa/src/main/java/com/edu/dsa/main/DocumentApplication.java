package com.edu.dsa.main;

import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import javax.sql.DataSource;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;

import org.apache.log4j.Logger;
import org.glassfish.jersey.media.multipart.MultiPartFeature;
import org.skife.jdbi.v2.DBI;

import com.edu.blockchain.contract.store.SmartContractAddress;
import com.edu.blockchain.contract.store.SmartContractAddressService;
import com.edu.dsa.filter.CORSFilter;
import com.edu.dsa.persistant.DocumentService;
import com.edu.dsa.resources.DSAResource;

import io.dropwizard.Application;
import io.dropwizard.assets.AssetsBundle;
import io.dropwizard.auth.AuthDynamicFeature;
import io.dropwizard.configuration.EnvironmentVariableSubstitutor;
import io.dropwizard.configuration.SubstitutingSourceProvider;
import io.dropwizard.db.DataSourceFactory;
import io.dropwizard.migrations.MigrationsBundle;
import io.dropwizard.setup.Bootstrap;
import io.dropwizard.setup.Environment;
import io.dropwizard.views.ViewBundle;
import io.federecio.dropwizard.swagger.SwaggerBundle;
import io.federecio.dropwizard.swagger.SwaggerBundleConfiguration;

public class DocumentApplication extends Application<DocumentConfiguration> {

	private static final Logger logger_ = Logger.getLogger(DocumentApplication.class);

	public static final String myName = "filesharing-hadia";
	public static String credentialsPath = "F:/FYPSource/credentials/";
	public static String etherURL = "http://localhost:8545";
	public static String kyeStores = "C:/Users/PC/store.txt";
	
	public static String myIP = "";

	public DocumentApplication() {
	}

	public static void main(String[] args) throws Exception {

		new DocumentApplication().run(args);
	}

	@Override
	public String getName() {
		return "DSA";
	}

	public List<String> getIPAddresses() throws SocketException {
		Enumeration e = NetworkInterface.getNetworkInterfaces();
		List<String> ips = new ArrayList<String>();
		while (e.hasMoreElements()) {
			NetworkInterface n = (NetworkInterface) e.nextElement();
			Enumeration ee = n.getInetAddresses();
			while (ee.hasMoreElements()) {
				InetAddress i = (InetAddress) ee.nextElement();
				if (!i.getHostAddress().contains(":")) {	
					//if(!i.getHostAddress().startsWith("127.")){
					ips.add(i.getHostAddress());
					
				}
			}
		}
		if(ips.size() ==0 ){
			ips.add("localhost");
		}
		return ips;
	}

	@Override
	public void initialize(Bootstrap<DocumentConfiguration> bootstrap) {

		// Enable variable substitution with environment variables
		bootstrap.setConfigurationSourceProvider(new SubstitutingSourceProvider(
				bootstrap.getConfigurationSourceProvider(), new EnvironmentVariableSubstitutor(false)));

		bootstrap.addBundle(new AssetsBundle());
		bootstrap.addBundle(new MigrationsBundle<DocumentConfiguration>() {
			@Override
			public DataSourceFactory getDataSourceFactory(DocumentConfiguration configuration) {
				return configuration.getDataSourceFactory();
			}
		});
		// bootstrap.addBundle(hibernateBundle);
		bootstrap.addBundle(new ViewBundle<DocumentConfiguration>() {
			@Override
			public Map<String, Map<String, String>> getViewConfiguration(DocumentConfiguration configuration) {
				return configuration.getViewRendererConfiguration();
			}
		});

		bootstrap.addBundle(new SwaggerBundle<DocumentConfiguration>() {
			@Override
			public SwaggerBundleConfiguration getSwaggerBundleConfiguration(DocumentConfiguration configuration) {
				return configuration.getSwaggerBundleConfiguration();
			}
		});
	}

	private static final String SQL = "sql";

	@Override
	public void run(DocumentConfiguration configuration, Environment environment) throws SocketException {

		final DataSource dataSource = configuration.getDataSourceFactory().build(environment.metrics(), SQL);
		DBI dbi = new DBI(dataSource);
		DocumentService documentService = dbi.onDemand(DocumentService.class);
		documentService.create();

		SmartContractAddressService smartContractAddressService = dbi.onDemand(SmartContractAddressService.class);
		smartContractAddressService.create();
		if (smartContractAddressService.getSmartContractAddressByOwner(myName).size() == 0) {
			SmartContractAddress smartContractAddress = new SmartContractAddress();
			smartContractAddress.setOwner(myName);
			Object scAdress = JOptionPane.showInputDialog("Please enter smart contract adderss !");
			if (Objects.isNull(scAdress)) {
				return;
			}
			smartContractAddress.setAddress(scAdress.toString());
			smartContractAddress.setDescription("Automatically added !");
			smartContractAddressService.post(smartContractAddress);
		} else {
			int option = JOptionPane.showConfirmDialog(null, "Do you want to update exisitng smart contract address ?",
					"Smart Contract", JOptionPane.YES_NO_OPTION);
			if (option == JOptionPane.OK_OPTION) {
				SmartContractAddress smartContractAddress = new SmartContractAddress();
				smartContractAddress.setOwner(myName);
				Object scAdress = JOptionPane.showInputDialog("Please enter smart contract adderss !");
				if (Objects.isNull(scAdress)) {
					return;
				}
				smartContractAddress.setAddress(scAdress.toString());
				smartContractAddress.setDescription("Automatically added !");
				smartContractAddressService.update(smartContractAddress.getOwner(), smartContractAddress.getAddress());
			}
		}

		Object[] optionsStr = getIPAddresses().toArray();
		String option  = null;
		
		JComboBox jcd = new JComboBox(optionsStr);
		jcd.setEditable(false);

		// create a JOptionPane
		Object[] options = new Object[] {};
		option = JOptionPane.showInputDialog(null, "Please slect IPD Address ?", "IP Address Manager",
				JOptionPane.QUESTION_MESSAGE, null, optionsStr, optionsStr[0]).toString();
		
		myIP = "http://" + option + ":18998";
System.err.println(myIP);
		// -------------------------------------
		//try {
			//new Preprocessing().manageAccounts(0, "9000000000", credentialsPath+"agha", "1122334455", etherURL);
			
			//credentialsPath= credentialsPath+"agha";
			/*
			 * new FileSharingContract().addPublicKey(credentialsPath, "agha", "1122334455",
			 * etherURL,
			 * smartContractAddressService.getDocsByOwner(myName).get(0).getAddress());
			 * 
			 * JOptionPane.showMessageDialog(null, "Done here 1 ");
			 *//*
				 * System.out.println(new FileSharingContract().fetchPublicKey(credentialsPath,
				 * "agha", "agha", "1122334455", etherURL,
				 * smartContractAddressService.getDocsByOwner(myName).get(0).getAddress()));
				 * JOptionPane.showMessageDialog(null, "Done here 2 "); FilePropsCO filePropsCO
				 * = new FilePropsCO(); filePropsCO.setRecipient("agha");
				 * filePropsCO.setLocation("http://hello.com");
				 * filePropsCO.setFtype("confidential"); filePropsCO.setCred("BASE64KEY");
				 * 
				 * TransactionReceipt ss = new FileSharingContract().addFile(credentialsPath,
				 * "abdul", "1122334455", etherURL,
				 * smartContractAddressService.getDocsByOwner(myName).get(0).getAddress(),
				 * filePropsCO); System.out.println(ss.getStatus());
				 * JOptionPane.showMessageDialog(null, "Done here 3 ");
				 */
			/*System.out.println(new FileSharingContract().getOwnerFiles(credentialsPath, "agha","1122334455", etherURL,
					smartContractAddressService.getSmartContractAddressByOwner(myName).get(0).getAddress()));
			JOptionPane.showMessageDialog(null, "Done here 4 ");
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}*/

		DSAResource idmsDocsResource = new DSAResource(documentService, smartContractAddressService);
		environment.jersey().register(MultiPartFeature.class);
		environment.jersey().register(idmsDocsResource);
		DocumentVerificationFilter verificationRedirection = new DocumentVerificationFilter();
		environment.jersey().register(new AuthDynamicFeature(verificationRedirection));
		environment.jersey().register(new CORSFilter());
	}
}
