package com.fju.doc.services.Transform;

import java.text.ParseException;
import java.text.SimpleDateFormat;

import javax.ws.rs.WebApplicationException;

import com.fju.doc.services.dto.UserInformationDTO;
import com.fju.doc.services.entities.UserInformation;
import javax.ws.rs.core.Response.Status;

public class UserInformationTransform {

	public UserInformationDTO UserInformationdto(UserInformation user) {

		UserInformationDTO userDTO = new UserInformationDTO();
		userDTO.setFirstName(user.getFirstName());
		userDTO.setLastName(user.getLastName());
		userDTO.setFatherName(user.getFatherName());
		userDTO.setAge(user.getAge());
		userDTO.setCnic(user.getCnic());
		userDTO.setEmail(user.getEmail());
		userDTO.setPassword(user.getPassword());
		userDTO.setConfirm_password(user.getConfirm_password());
		userDTO.setContact_no(user.getContact_no());
		userDTO.setGender(user.getGender());
		return userDTO;

	}

	public UserInformation userInformation(UserInformationDTO userDTO) {

		UserInformation user = new UserInformation();

		
     		user.setFirstName(userDTO.getFirstName());
			user.setLastName(userDTO.getLastName());
			user.setFatherName(userDTO.getFatherName());
			user.setAge(userDTO.getAge());
			user.setCnic(userDTO.getCnic());
			user.setEmail(userDTO.getEmail());
			user.setPassword(userDTO.getPassword());
			user.setConfirm_password(userDTO.getConfirm_password());
			user.setContact_no(userDTO.getContact_no());
			user.setGender(userDTO.getGender());		

		
		return user;

	}

}
