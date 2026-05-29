package com.fju.doc.services.resources;

import java.text.ParseException;
import java.util.List;

import javax.annotation.security.RolesAllowed;
import javax.validation.Valid;
import javax.validation.Validator;
import javax.ws.rs.Consumes;
import javax.ws.rs.DELETE;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.Response.Status;
import javax.ws.rs.core.SecurityContext;

import com.edu.blockchain.contract.FileSharingContract;
import com.edu.blockchain.contract.eth.AccountsManager;
import com.edu.blockchain.contract.eth.EtherTransferManager;
import com.edu.blockchain.contract.store.SmartContractAddressService;
import com.fju.doc.services.Transform.UserInformationTransform;
import com.fju.doc.services.auth.Person;
import com.fju.doc.services.dbservices.UserInformationServices;
import com.fju.doc.services.dto.DataReturn;
import com.fju.doc.services.dto.UserInformationDTO;
import com.fju.doc.services.dto.UserInformationListDTO;
import com.fju.doc.services.entities.UserInformation;
import com.fju.doc.services.main.ShareApplication;
import com.fju.doc.services.validator.ValidateInformation;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

@Path("/share")
@Api(value = "/Share", description = "Blocks Case study")
public class UserInformationResource {
	private final Validator validator_;
	private UserInformationServices userService;
	private UserInformation userInformation;
	private static final String USER_NOT_FOUND = "Information Send From The Form Is Empty";
	private ValidateInformation validate = new ValidateInformation();
	private SmartContractAddressService smartContractAddressService;

	public UserInformationResource(UserInformationServices userService, Validator validator, SmartContractAddressService smartContractAddressService) {
		validator_ = validator;
		this.userService = userService;
		this.smartContractAddressService =smartContractAddressService;
	}

	@Context
	SecurityContext context;

	@GET
	@ApiOperation(value = "Test!", notes = "Test!", response = String.class)
	@ApiResponses({ @ApiResponse(code = 200, message = "OK"),
			@ApiResponse(code = 500, message = "Internal Server error !"),
			@ApiResponse(code = 404, message = "Not found !"),
			@ApiResponse(code = 401, message = "Unauthorized access !") })
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	@Path("/verify")
	@RolesAllowed("")
	public Response test(@Context SecurityContext context) {
		Person userPrincipal = (Person) context.getUserPrincipal();
		System.out.println(userPrincipal.getUsername());
		System.out.println(userPrincipal.getPassword());

			AccountsManager accountsManager = new AccountsManager();
			                
			try {
				
				String temp = new FileSharingContract().fetchPublicKey(ShareApplication.credentialsPath, userPrincipal.getUsername(), userPrincipal.getUsername(), userPrincipal.getPassword(),
						ShareApplication.etherURL,
						  smartContractAddressService.getSmartContractAddressByOwner(ShareApplication.myName).get(0).getAddress());
				System.out.println("Address reterived from smart contract :"+temp);
				if(temp.equals("0x0000000000000000000000000000000000000000")){
				String ourAddress = accountsManager.createAccount(ShareApplication.credentialsPath, userPrincipal.getUsername(), userPrincipal.getPassword());
				
				new EtherTransferManager().transferEtherToMe(0, "9000000000", ShareApplication.credentialsPath, userPrincipal.getUsername(), userPrincipal.getPassword(), ShareApplication.etherURL, ShareApplication.keysStore);
				
				System.out.printf("Balance [%s]: %f\n",ourAddress,new EtherTransferManager().getEthBalance(ShareApplication.etherURL, ourAddress));
				new FileSharingContract().addPublicKey(ShareApplication.credentialsPath, userPrincipal.getUsername(), userPrincipal.getPassword(),
						ShareApplication.etherURL,
						  smartContractAddressService.getSmartContractAddressByOwner(ShareApplication.myName).get(0).getAddress());
				temp = new FileSharingContract().fetchPublicKey(ShareApplication.credentialsPath, userPrincipal.getUsername(), userPrincipal.getUsername(), userPrincipal.getPassword(),
						ShareApplication.etherURL,
						  smartContractAddressService.getSmartContractAddressByOwner(ShareApplication.myName).get(0).getAddress());
				System.out.println("After registering, Address reterived from smart contract :"+temp);
				}
			} catch (Exception e) {
				throw new WebApplicationException(String.format("Problems when creating account !"), Status.NOT_FOUND);
			} 
		
		
		return Response.ok(new DataReturn("client")).build();

	}

	@GET
	@ApiOperation(value = "Get list of blocks !", notes = "Provides a list of all stored blocks !", response = String.class)
	@ApiResponses({ @ApiResponse(code = 200, message = "OK"),
			@ApiResponse(code = 500, message = "Internal Server error !"),
			@ApiResponse(code = 404, message = "Not found !"),
			@ApiResponse(code = 401, message = "Unauthorized access !") })
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	public Response list() {
		List<UserInformation> list = userService.list();
		UserInformationListDTO listUserDTO = new UserInformationListDTO();
		for (UserInformation user : list) {
			UserInformationDTO blocksDTO = new UserInformationTransform().UserInformationdto(user);
			listUserDTO.add(blocksDTO);
		}
		return Response.ok(listUserDTO).build();

	}

	
	
	
	@GET
	@Path("/{cnic}")
	@ApiOperation(value = "Get list of User !", notes = "Provides a list of all stored User !", response = String.class)
	@ApiResponses({ @ApiResponse(code = 200, message = "OK"),
			@ApiResponse(code = 500, message = "Internal Server error !"),
			@ApiResponse(code = 404, message = "Not found !"),
			@ApiResponse(code = 401, message = "Unauthorized access !") })
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	public Response list(@PathParam("cnic") String cnic) {
		UserInformationDTO userDTO = new UserInformationTransform().UserInformationdto(userService.getClients(cnic));
		return Response.ok(userDTO).build();

	}

	@POST
	@Path("/save")
	@ApiOperation(value = "Storing block !", notes = "Stroing block in database !", response = String.class)
	@ApiResponses({ @ApiResponse(code = 200, message = "OK"),
			@ApiResponse(code = 500, message = "Internal Server error !"),
			@ApiResponse(code = 404, message = "Not found !"),
			@ApiResponse(code = 401, message = "Unauthorized access !") })
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	public Response post(@Valid UserInformationDTO userDTO) throws ParseException {
		System.out.println("Received user registration request !");
		if (validate.validateClient(userDTO)) {
			
			AccountsManager accountsManager = new AccountsManager();
			                
			try {
				System.out.println("Creating Eth account !");
				String ourAddress = accountsManager.createAccount(ShareApplication.credentialsPath, userDTO.getCnic(), userDTO.getPassword());
				System.out.println("New Account created  :"+ourAddress);
				new EtherTransferManager().transferEtherToMe(0, "9000000000", ShareApplication.credentialsPath, userDTO.getCnic(), userDTO.getPassword(), ShareApplication.etherURL, ShareApplication.keysStore);
				System.out.println("Ether transfered to newly created account :"+ourAddress);
				System.out.printf("Balance [%s]: %f\n",ourAddress,new EtherTransferManager().getEthBalance(ShareApplication.etherURL, ourAddress));
				System.out.println("Registering public key for "+userDTO.getCnic()+"\n"+ourAddress);
				new FileSharingContract().addPublicKey(ShareApplication.credentialsPath, userDTO.getCnic(), userDTO.getPassword(),
						ShareApplication.etherURL,
						  smartContractAddressService.getSmartContractAddressByOwner(ShareApplication.myName).get(0).getAddress());
				String temp = new FileSharingContract().fetchPublicKey(ShareApplication.credentialsPath, userDTO.getCnic(), userDTO.getCnic(), userDTO.getPassword(),
						ShareApplication.etherURL,
						  smartContractAddressService.getSmartContractAddressByOwner(ShareApplication.myName).get(0).getAddress());
				System.out.println("Address reterived from smart contract :"+temp);
			} catch (Exception e) {
				e.printStackTrace();
				throw new WebApplicationException(String.format("Problems when creating account !"), Status.INTERNAL_SERVER_ERROR);
			} 
			return Response.ok(new UserInformationTransform()
					.UserInformationdto(userService.addUser(new UserInformationTransform().userInformation(userDTO))))
					.build();
		} else {
			throw new WebApplicationException(String.format(USER_NOT_FOUND), Status.NOT_FOUND);
		}
	}

	@PUT
	@Path("/{usercnic}")
	@ApiOperation(value = "Update User.", notes = "Update User", response = String.class)
	@ApiResponses({ @ApiResponse(code = 200, message = "Updated User"),
			@ApiResponse(code = 500, message = "Internal Server error !"),
			@ApiResponse(code = 404, message = "Not found !"),
			@ApiResponse(code = 401, message = "Unauthorized access !") })
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	public Response put(@Valid UserInformationDTO userDTO,
			@PathParam("UserName") String usercnic/*
													 * , @Context
													 * SecurityContext context
													 */) throws ParseException {
		return Response.ok(userService.updateUser(new UserInformationTransform().userInformation(userDTO), usercnic))
				.build();
	}

	@DELETE
	@Path("/{usercnicc}")
	@ApiOperation(value = "Delete User !", notes = "Delete User !", response = String.class)
	@ApiResponses({ @ApiResponse(code = 200, message = "User successfully deleted !"),
			@ApiResponse(code = 500, message = "Internal Server error !"),
			@ApiResponse(code = 404, message = "Not found !"),
			@ApiResponse(code = 401, message = "Unauthorized access !") })
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	public Response del(@PathParam("usercnicc") String usercnicc) {
		return Response.ok(userService.delete(usercnicc)).build();
	}
}
