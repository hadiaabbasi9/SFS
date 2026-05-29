package com.edu.dsa.resources;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Date;
import java.util.List;
import java.util.Objects;

import javax.annotation.security.RolesAllowed;
import javax.servlet.http.HttpServletResponse;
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
import com.edu.dsa.common.AuthorizeCO;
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
public class BCDSAResource {

	private DocumentService documentService = null;
	// private final Validator validator_;
	private static final Logger logger_ = Logger.getLogger(BCDSAResource.class);
	// private String myURL;
	private SmartContractAddressService smartContractAddressService;

	public BCDSAResource(DocumentService documentService, SmartContractAddressService smartContractAddressService) {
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

		String userPassword = "1122334455";
		String user = owner;
		String userCredentialPath = DocumentApplication.credentialsPath + user;
		List<FilePropsCO> files = null;
		try {
			files = new FileSharingContract().getOwnerFiles(userCredentialPath, user, userPassword,
					DocumentApplication.etherURL,
					smartContractAddressService.getSmartContractAddressByOwner(user).get(0).getAddress());
		} catch (Exception e) {
			logger_.error(PathManager.logMarker + "Problems when geting files from blockchain !");
			System.err.println("Seems blockchain is not running !");
			// throw new WebApplicationException("Problems when geting files
			// from blockchain !");
		}

		List<Document> docs = documentService.getDocsByOwner(owner);
		if (files != null) {
			for (FilePropsCO file : files) {
				Document doc = new Document();
				doc.setDescription("Shared through blockchain !");
				doc.setUrl(file.getLocation());
				doc.setOwner(owner);
				doc.setLocation("Shared Block");
				doc.setUploadedDate(new Date());
				docs.add(doc);
			}
		}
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
	@Path("/hello")
	@RolesAllowed("")
	@Produces(MediaType.APPLICATION_JSON)
	@ApiOperation(value = "Find documents by owner", notes = "Return a list of dcouments upload by an owner !", response = DocumentCOList.class, responseContainer = "DocumentCOList")
	public Response getDocsHello() {
		return Response.ok("Here is ").build();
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
		System.out.println("result : " + result.getLocation());
		File fileDownload = new File(result.getLocation());
		System.out.println(fileDownload.getAbsolutePath());
		if (fileDownload.exists()) {
			ResponseBuilder response = Response.ok((Object) fileDownload);
			response.header("Content-Disposition", "attachment;filename=" + fileDownload.getName());
			response.header("filename", "attachment;filename=" + fileDownload.getName());

			return response.build();
		} else {
			System.err.println("File not found at location " + fileDownload.getAbsolutePath());
			return Response.ok("File not found error !").build();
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

	/*
	 * @POST
	 * 
	 * @Path("/document")
	 * 
	 * @RolesAllowed("")
	 * 
	 * @Consumes(MediaType.MULTIPART_FORM_DATA)
	 * 
	 * @Produces(MediaType.APPLICATION_JSON)
	 * 
	 * @ApiOperation(value = "Upload a document ", notes =
	 * "Uppload a document ", response = String.class)
	 * 
	 * @ApiResponses({ @ApiResponse(code = 200, message = "OK"),
	 * 
	 * @ApiResponse(code = 500, message = "Internal Server error !"),
	 * 
	 * @ApiResponse(code = 401, message = "Unauthorized access !") }) public
	 * Response uploadBIXDocument(@FormDataParam("type") String fileType,
	 * 
	 * @FormDataParam("file") InputStream uploadedInputStream,
	 * 
	 * @FormDataParam("file") FormDataContentDisposition fileDetail) throws
	 * IOException {
	 * 
	 * String owner = headers.getHeaderString("owner"); if
	 * (Objects.isNull(owner)) { logger_.error(PathManager.logMarker +
	 * "Unauthorized user cannot execute this function !"); throw new
	 * WebApplicationException("You are not authorized to perform this action !"
	 * ); } String locDir = PathManager.getPathManager().getParenDirectory() +
	 * File.separator + owner + File.separator;
	 * 
	 * if (!new File(locDir).exists()) { java.nio.file.Path path =
	 * Paths.get(locDir); Files.createDirectories(path); } long did =
	 * System.currentTimeMillis(); String location = locDir + did + "_" +
	 * fileDetail.getFileName(); System.out.println(new
	 * File(location).getAbsolutePath()); try { writeToFile(uploadedInputStream,
	 * location); } catch (IOException e) { return
	 * Response.serverError().build(); } Document so = new Document();
	 * so.setUploadedDate(new Date()); so.setOwner(owner);
	 * so.setLocation(location); so.setUrl(DocumentApplication.myIP +"/v1/" +
	 * did); so.setDid(did); Document result = documentService.post(so);
	 * result.setLocation("no used"); if (!Objects.isNull(result)) { return
	 * Response.ok(new DocumentTransform().to(result)).build(); } else {
	 * logger_.error(PathManager.logMarker +
	 * " Problems when uploading a document !"); throw new
	 * WebApplicationException("Problems when uploading a document !"); } }
	 */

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
		String location = locDir + did + "_" + fileDetail.getFileName();
		System.out.println(new File(location).getAbsolutePath());
		try {
			writeToFile(uploadedInputStream, location);
		} catch (IOException e) {
			return Response.serverError().build();
		}
		Document so = new Document();
		so.setUploadedDate(new Date());
		so.setOwner(owner);
		so.setLocation(location);
		so.setUrl(DocumentApplication.myIP + "/v1/download/" + did);
		so.setDid(did);
		Document result = documentService.post(so);
		result.setLocation("no used");
		if (!Objects.isNull(result)) {
			return Response.ok(new DocumentTransform().to(result)).build();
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

	/*
	 * @POST
	 * 
	 * @Path("/document/authorize")
	 * 
	 * @RolesAllowed("")
	 * 
	 * @Consumes(MediaType.APPLICATION_JSON)
	 * 
	 * @Produces(MediaType.APPLICATION_JSON)
	 * 
	 * @ApiOperation(value = "Authorize a document ", notes =
	 * "Authorize document ", response = String.class)
	 * 
	 * @ApiResponses({ @ApiResponse(code = 200, message = "OK"),
	 * 
	 * @ApiResponse(code = 500, message = "Internal Server error !"),
	 * 
	 * @ApiResponse(code = 401, message = "Unauthorized access !") }) public
	 * void authorize(@PathParam("authorizeCO") final AuthorizeCO authorizeCO) {
	 * try { String userPassword = "1122334455"; String user =
	 * authorizeCO.getSender(); String userCredentialPath =
	 * DocumentApplication.credentialsPath + user; for (String recipient :
	 * authorizeCO.getRecipient()) { FilePropsCO filePropsCO = new
	 * FilePropsCO(); filePropsCO.setRecipient(recipient);
	 * filePropsCO.setLocation(authorizeCO.getLocation());
	 * filePropsCO.setFtype(authorizeCO.getFtype());
	 * filePropsCO.setCred(authorizeCO.getCred()); TransactionReceipt ss = new
	 * FileSharingContract().addFile(userCredentialPath, userPassword,
	 * DocumentApplication.etherURL, smartContractAddressService
	 * .getSmartContractAddressByOwner(filePropsCO.getRecipient()).get(0).
	 * getAddress(), filePropsCO); } } catch (Exception e) { // TODO
	 * Auto-generated catch block e.printStackTrace(); } }
	 */
}
