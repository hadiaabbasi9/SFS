package com.edu.dsa.resources;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Date;
import java.util.List;
import java.util.Objects;

import javax.annotation.security.RolesAllowed;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.ws.rs.Consumes;
import javax.ws.rs.DELETE;
import javax.ws.rs.GET;
import javax.ws.rs.OPTIONS;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.HttpHeaders;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.Response.ResponseBuilder;
import javax.ws.rs.core.Response.Status;

import org.apache.log4j.Logger;
import org.glassfish.jersey.media.multipart.FormDataContentDisposition;
import org.glassfish.jersey.media.multipart.FormDataParam;
import org.web3j.protocol.core.methods.response.TransactionReceipt;

import com.edu.blockchain.contract.FilePropsCO;
import com.edu.blockchain.contract.FileSharingContract;
import com.edu.blockchain.contract.store.SmartContractAddressService;
import com.edu.dsa.Crypto;
import com.edu.dsa.common.AuthorizeCO;
import com.edu.dsa.common.AuthzCO;
import com.edu.dsa.common.DocumentCO;
import com.edu.dsa.common.DocumentCOList;
import com.edu.dsa.common.PathManager;
import com.edu.dsa.main.DocumentApplication;
import com.edu.dsa.persistant.Document;
import com.edu.dsa.persistant.DocumentService;
import com.edu.dsa.persistant.DocumentTransform;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

@Path("/v1")
@Api(value = "/DSA", description = "Documents Sharing Application")
public class DSAResource {

	private String redirectionPage = "http://localhost/FYPwebsite/viewhistory.php";
	private DocumentService documentService = null;
	// private final Validator validator_;
	private static final Logger logger_ = Logger.getLogger(DSAResource.class);
	// private String myURL;
	private SmartContractAddressService smartContractAddressService;

	public DSAResource(DocumentService documentService, SmartContractAddressService smartContractAddressService) {
		this.documentService = documentService;
		this.smartContractAddressService = smartContractAddressService;
	}

	@Context
	protected HttpServletResponse response;
	@Context
	protected HttpHeaders headers;

	@GET
	@Path("/owner")
	@RolesAllowed("")
	@Produces(MediaType.APPLICATION_JSON)
	@ApiOperation(value = "Find documents by owner", notes = "Return a list of dcouments upload by an owner !", response = DocumentCOList.class, responseContainer = "DocumentCOList")
	public DocumentCOList getDocsByOwner() {
		logger_.info("Calling DocumentResource --> getDocsByOwner !");
		String owner = headers.getHeaderString("owner");
		if (Objects.isNull(owner)) {
			logger_.error(PathManager.logMarker + "Unauthorized user cannot execute this function !");
			throw new WebApplicationException("You are not authorized to perform this action !");
		}
		return new DocumentTransform().to(documentService.getDocsByOwner(owner));

	}

	@GET
	@Path("/find/{owner}")
	@RolesAllowed("")
	@Produces(MediaType.APPLICATION_JSON)
	@ApiOperation(value = "Find documents by owner", notes = "Return a list of dcouments upload by an owner !", response = DocumentCOList.class, responseContainer = "DocumentCOList")
	public DocumentCOList getDocsByOwner(@PathParam("owner") final String owner) {
		logger_.info("Calling DocumentResource --> getDocsByOwner !");
		// String owner = headers.getHeaderString("owner");
		if (Objects.isNull(owner)) {
			logger_.error(PathManager.logMarker + "Unauthorized user cannot execute this function !");
			throw new WebApplicationException("You are not authorized to perform this action !");
		}
		byte ss[] = org.bouncycastle.util.encoders.Base64.decode(owner);
		String userPassword = null;
		String user = null;
		String temp = new String(ss);
		if (temp.contains(":")) {
			user = temp.substring(0, temp.indexOf(":"));
			userPassword = temp.substring(temp.indexOf(":") + 1);
		//	System.out.println(" ");
		} else {
			throw new WebApplicationException(
					Response.status(Response.Status.UNAUTHORIZED).entity("Bad request !").build());
		}

		String userCredentialPath = DocumentApplication.credentialsPath;
		List<FilePropsCO> files = null;
		try {
			files = new FileSharingContract().getOwnerFiles(userCredentialPath, user, userPassword,
					DocumentApplication.etherURL, smartContractAddressService
							.getSmartContractAddressByOwner(DocumentApplication.myName).get(0).getAddress());
			//System.out.println("");
		} catch (Exception e) {
			logger_.error(PathManager.logMarker + "Problems when geting files from blockchain !");
			System.err.println("Seems blockchain is not running !");
			e.printStackTrace();
			// throw new WebApplicationException("Problems when geting files
			// from blockchain !");
		}

		List<Document> docs = documentService.getDocsByOwner(user);
		if (files != null) {
			for (FilePropsCO file : files) {
				Document doc = new Document();
				
				doc.setDescription("Shared through blockchain !");
				doc.setUrl(file.getLocation());
				if(file.getCred().lastIndexOf("|") == -1){
					doc.setOwner("Not supported");
				} else{
					doc.setOwner(file.getCred().substring(file.getCred().lastIndexOf("|")+1));
				}
				doc.setLocation(file.getFtype());
				doc.setUploadedDate(new Date());
				docs.add(doc);
			}
		}
		return new DocumentTransform().to(docs);

	}

	@GET
	@Path("/finddb/{owner}")
	@RolesAllowed("")
	@Produces(MediaType.APPLICATION_JSON)
	@ApiOperation(value = "Find documents by owner", notes = "Return a list of dcouments upload by an owner !", response = DocumentCOList.class, responseContainer = "DocumentCOList")
	public DocumentCOList getDocsByOwnerFromDB(@PathParam("owner") final String owner) {
		logger_.info("Calling DocumentResource --> getDocsByOwner !");
		// String owner = headers.getHeaderString("owner");
		if (Objects.isNull(owner)) {
			logger_.error(PathManager.logMarker + "Unauthorized user cannot execute this function !");
			throw new WebApplicationException("You are not authorized to perform this action !");
		}
		byte ss[] = org.bouncycastle.util.encoders.Base64.decode(owner);
		String userPassword = null;
		String user = null;
		String temp = new String(ss);
		if (temp.contains(":")) {
			user = temp.substring(0, temp.indexOf(":"));
			userPassword = temp.substring(temp.indexOf(":") + 1);
			System.out.println(" ");
		} else {
			throw new WebApplicationException(
					Response.status(Response.Status.UNAUTHORIZED).entity("Bad request !").build());
		}

		String userCredentialPath = DocumentApplication.credentialsPath;
		List<Document> docs = documentService.getDocsByOwner(user);
		return new DocumentTransform().to(docs);

	}

	@GET
	@Path("/reci")
	@RolesAllowed("")
	@Produces(MediaType.APPLICATION_JSON)
	@ApiOperation(value = "Find documents by owner", notes = "Return a list of dcouments upload by an owner !", response = DocumentCOList.class, responseContainer = "DocumentCOList")
	public DocumentCOList getdisnDocs(@PathParam("owner") final String owner) {
		logger_.info("Calling DocumentResource --> getDocsByOwner !");
		// String owner = headers.getHeaderString("owner");
		if (Objects.isNull(owner)) {
			logger_.error(PathManager.logMarker + "Unauthorized user cannot execute this function !");
			throw new WebApplicationException("You are not authorized to perform this action !");
		}
		return new DocumentTransform().to(documentService.getdisnDocs(owner));

	}

	@GET
	@Path("/{did}")
	@RolesAllowed("")
	@Produces(MediaType.APPLICATION_JSON)
	@ApiOperation(value = "Find Dcoument by document id ", notes = "Return Dcoument against document id !", response = DocumentCO.class, responseContainer = "DocumentCO")
	public DocumentCO getDocument(@PathParam("did") final long did) {
		logger_.info("Calling DocumentResource --> getDocument !");
		return new DocumentTransform().to(isAllowed(did));
	}

	@GET
	@Path("/download/{did}")
	@RolesAllowed("")
	@Produces(MediaType.APPLICATION_OCTET_STREAM)
	public Response downloadFileWithGet(@PathParam("did") final long did) {
		System.out.println("DID : " + did);
		Document result = isAllowed(did);
		System.out.println("result : " + result);
		File fileDownload = new File(result.getLocation());
		
		String name = fileDownload.getName();
		if(!name.endsWith(".enc")){
			if(fileDownload.exists()){
			ResponseBuilder response = Response.ok((Object) fileDownload );
			response.header("Content-Disposition", "attachment;filename=" + fileDownload .getName());
			response.header("filename", "attachment;filename=" + fileDownload .getName());
			return response.build();
			} else{
				logger_.error(PathManager.logMarker + "File not found !" + fileDownload.getAbsolutePath());
				throw new WebApplicationException("File not found!");
			}
		}
		String parent = fileDownload.getParent();
		File parentDir = new File(parent + File.separator + "download");
		if (!parentDir.exists()) {
			parentDir.mkdirs();
		}
		name = name.substring(0, name.length() - 4);
		String downloadable = parentDir + File.separator + name;
		System.out.println(downloadable);
		// Apply here crypto
		byte key[] = Base64.getDecoder().decode(result.getCred());
		SecretKey originalKey = new SecretKeySpec(key, 0, key.length, "DES");

		try {
			new Crypto().applyReceiverCrypto(fileDownload.getAbsolutePath(), downloadable, originalKey,
					result.getHash());
			File downloadableFile =new File(downloadable);
			System.out.println(downloadableFile.getAbsolutePath() + "     " + downloadableFile.exists());
			if (!downloadableFile.exists()) {
				logger_.error(PathManager.logMarker + "File not found !" + downloadableFile.getAbsolutePath());
				throw new WebApplicationException("File not found!");
			}
			ResponseBuilder response = Response.ok((Object) downloadableFile);
			response.header("Content-Disposition", "attachment;filename=" + downloadableFile.getName());
			response.header("filename", "attachment;filename=" + downloadableFile.getName());
			return response.build();
		} catch (Exception e) {
			logger_.error(PathManager.logMarker + "File not found !" + downloadable);
			throw new WebApplicationException("File not found!");
		}
	}

	@OPTIONS
	@Path("/download/{did}")
	@RolesAllowed("")
	@Produces(MediaType.APPLICATION_OCTET_STREAM)
	public Response downloadFileWithGetOption(@PathParam("did") final long did) {
		System.out.println("DID : " + did);
		Document result = isAllowed(did);
		System.out.println("result : " + result);
		File fileDownload = new File(result.getLocation());
		ResponseBuilder response = Response.ok((Object) fileDownload);
		response.header("Content-Disposition", "attachment;filename=" + fileDownload.getName());
		response.header("filename", "attachment;filename=" + fileDownload.getName());
		return response.build();
	}

	@POST
	@Path("/document")
	@RolesAllowed("")
	@Consumes(MediaType.MULTIPART_FORM_DATA)
	@Produces(MediaType.APPLICATION_JSON)
	@ApiOperation(value = "Upload a document ", notes = "Uppload a document ", response = String.class)
	@ApiResponses({ @ApiResponse(code = 200, message = "OK"),
			@ApiResponse(code = 500, message = "Internal Server error !"),
			@ApiResponse(code = 401, message = "Unauthorized access !") })
	public Response uploadBIXDocument(@FormDataParam("type") String fileType,
			@FormDataParam("file") InputStream uploadedInputStream,
			@FormDataParam("file") FormDataContentDisposition fileDetail, @FormDataParam("cnnic") String cnic)
			throws IOException {

		String owner = cnic;// headers.getHeaderString("owner");
		if (Objects.isNull(owner)) {
			logger_.error(PathManager.logMarker + "Unauthorized user cannot execute this function !");
			throw new WebApplicationException("You are not authorized to perform this action !");
		}
		String locDir = PathManager.getPathManager().getParenDirectory() + File.separator + owner + File.separator;

		if (!new File(locDir).exists()) {
			java.nio.file.Path path = Paths.get(locDir);
			Files.createDirectories(path);
		}
		long did = System.currentTimeMillis();
		String location = locDir + did + "_" + fileDetail.getFileName()+ ".enc";
		System.out.println(new File(location).getAbsolutePath());
		Document so = new Document();
		try {
			SecretKey key = KeyGenerator.getInstance("DES").generateKey();
			String encoded = new String(Base64.getEncoder().encode(key.getEncoded()));
			String hash = new Crypto().applyUploadCrypto(uploadedInputStream, location , key);
			so.setCred(encoded);
			so.setHash(hash);
			// writeToFile(uploadedInputStream, location);
		} catch (Exception e) {
			return Response.serverError().build();
		}

		so.setUploadedDate(new Date());
		so.setOwner(owner);
		so.setLocation(location);
		so.setUrl(DocumentApplication.myIP + "/v1/download/" + did);
		so.setDid(did);
		Document result = documentService.post(so);
		result.setLocation("no used");
		if (!Objects.isNull(result)) {
			// return Response.ok(new DocumentTransform().to(result)).build();
			try {
				URI redirectLoc = new java.net.URI(redirectionPage);
				return Response.temporaryRedirect(redirectLoc).build();
			} catch (URISyntaxException e) {
				logger_.error(PathManager.logMarker + " Problems when uploading a document !");
				throw new WebApplicationException("Problems when uploading a document !");
			}
		} else {
			logger_.error(PathManager.logMarker + " Problems when uploading a document !");
			throw new WebApplicationException("Problems when uploading a document !");
		}
	}

	@DELETE
	@Path("/{did}")
	@Produces(MediaType.APPLICATION_JSON)
	@ApiOperation(value = "Delete by document id ", notes = "Delete Dcoument against document id !", response = DocumentCO.class, responseContainer = "DocumentCO")
	public DocumentCO deleteDocument(@PathParam("did") final long did) {
		logger_.info("Calling DocumentResource --> getDocument !");
		isAllowed(did);
		Document doc = documentService.delete(did);
		if (Objects.isNull(doc)) {
			logger_.error(PathManager.logMarker + " Problems when deleting a document !");
			throw new WebApplicationException("Problems when deleting a document !", Status.NOT_FOUND);
		}
		return new DocumentTransform().to(doc);
	}

	public void deleteOldFile(String oldFile) {
		File f = new File(oldFile);
		if (f.exists()) {
			f.delete();
		}
	}

	// save uploaded file to new location
	private void writeToFile(InputStream uploadedInputStream, String uploadedFileLocation) throws IOException {
		int read;
		final int BUFFER_LENGTH = 1024;
		final byte[] buffer = new byte[BUFFER_LENGTH];
		OutputStream out = new FileOutputStream(new File(uploadedFileLocation));
		while ((read = uploadedInputStream.read(buffer)) != -1) {
			out.write(buffer, 0, read);
		}
		out.flush();
		out.close();
	}

	private Document isAllowed(long did) {
		String owner = headers.getHeaderString("owner");
		if (Objects.isNull(owner)) {
			logger_.error(PathManager.logMarker + "Unauthorized user cannot execute this function !");
			throw new WebApplicationException("You are not authorized to perform this action !");
		}
		Document result = documentService.getDocument(did);
		if (Objects.isNull(result)) {
			logger_.error(PathManager.logMarker + "Document does not exisit !");
			throw new WebApplicationException("Document does not exisit !");
		}
		/*
		 * if (result.getOwner().equalsIgnoreCase(owner)) { return result; }
		 */
		// return null;
		return result;
	}

	// resources, recipients
	@POST
	@Path("/document/authzz")
	// @RolesAllowed("")
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	@ApiOperation(value = "Authorize a document ", notes = "Authorize document ", response = String.class)
	@ApiResponses({ @ApiResponse(code = 200, message = "OK"),
			@ApiResponse(code = 500, message = "Internal Server error !"),
			@ApiResponse(code = 401, message = "Unauthorized access !") })
	public void authorizeResource(@NotNull @Valid final AuthzCO authzCO) {

		System.out.println("=========================================================");
		System.out.println("File authorization request received !");
		String value = authzCO.getCnic();
		String username = null;
		String password = null;

		if (Objects.isNull(value)) {
			throw new WebApplicationException(
					Response.status(Response.Status.UNAUTHORIZED).entity("You are not authorized to access !").build());
		}
		value = value.trim();
		
		String temp = value.substring(0, value.indexOf(" "));
		temp = temp.trim().toLowerCase();

		if (temp.equalsIgnoreCase("basic")) {
			temp = value.substring(value.indexOf(" "));
			byte ss[] = org.bouncycastle.util.encoders.Base64.decode(temp);

			temp = new String(ss);
			if (temp.contains(":")) {
				username = temp.substring(0, temp.indexOf(":"));
				password = temp.substring(temp.indexOf(":") + 1);
			} else {
				throw new WebApplicationException(
						Response.status(Response.Status.UNAUTHORIZED).entity("Bad request !").build());
			}
		} else {
			throw new WebApplicationException(Response.status(Response.Status.UNAUTHORIZED)
					.entity("Does not support '" + temp + "' authentication protocol !").build());
		}

		System.out.println("Sender : "+username);
		String resources = authzCO.getResources();
		System.out.println("File :"+resources);
		String resips = authzCO.getRecipients();
		
		System.out.println(authzCO.getRecipients());
		String[] resp = resips.split(";");
		System.out.println(authzCO.getResources());
		String resourceID = resources.substring(resources.indexOf("[") + 1, resources.indexOf("]"));
		List<String> repList = new ArrayList();
		for (String str : resp) {
			System.out.println("Recipient :"+str);
			repList.add(str);
		}

		Document doc = documentService.getDocument(Long.parseLong(resourceID));
		AuthorizeCO authorizeCO = new AuthorizeCO();
		authorizeCO.setLocation(doc.getUrl());
		authorizeCO.setRecipient(repList);
		authorizeCO.setSender("");
		System.out.println("File URL :"+authorizeCO.getLocation());
		// applySenderCrypto(String clearTextFile, String encryptedTextFile, SecretKey
		// key)
		authorizeCO.setCred(doc.getCred()+"|"+doc.getHash()+"|"+username);
		authorizeCO.setFtype(doc.getLocation());
		try {
			String userCredentialPath = DocumentApplication.credentialsPath;
			for (String recipient : authorizeCO.getRecipient()) {
				FilePropsCO filePropsCO = new FilePropsCO();
				filePropsCO.setRecipient(recipient);
				filePropsCO.setLocation(authorizeCO.getLocation());
				filePropsCO.setFtype(authorizeCO.getFtype());
				filePropsCO.setCred(authorizeCO.getCred());
				TransactionReceipt ss = new FileSharingContract().addFile(
						userCredentialPath, username, password,
						DocumentApplication.etherURL, smartContractAddressService
								.getSmartContractAddressByOwner(DocumentApplication.myName).get(0).getAddress(),
						filePropsCO);
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@POST
	@Path("/document/authorize")
	@RolesAllowed("")
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	@ApiOperation(value = "Authorize a document ", notes = "Authorize document ", response = String.class)
	@ApiResponses({ @ApiResponse(code = 200, message = "OK"),
			@ApiResponse(code = 500, message = "Internal Server error !"),
			@ApiResponse(code = 401, message = "Unauthorized access !") })
	public void authorize(@NotNull @Valid final AuthorizeCO authorizeCO) {
		try {
			String userPassword = authorizeCO.getCred();
			String user = authorizeCO.getSender();
			String userCredentialPath = DocumentApplication.credentialsPath + user;
			for (String recipient : authorizeCO.getRecipient()) {
				FilePropsCO filePropsCO = new FilePropsCO();
				filePropsCO.setRecipient(recipient);
				filePropsCO.setLocation(authorizeCO.getLocation());
				filePropsCO.setFtype(authorizeCO.getFtype());
				filePropsCO.setCred(authorizeCO.getCred());
				TransactionReceipt ss = new FileSharingContract().addFile(userCredentialPath, user, userPassword,
						DocumentApplication.etherURL, smartContractAddressService
								.getSmartContractAddressByOwner(filePropsCO.getRecipient()).get(0).getAddress(),
						filePropsCO);
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
