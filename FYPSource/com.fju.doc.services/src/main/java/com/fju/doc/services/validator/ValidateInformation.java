package com.fju.doc.services.validator;

import java.util.Objects;

import com.fju.doc.services.dto.UserInformationDTO;

public class ValidateInformation {
	public boolean validateClient(UserInformationDTO userDTO) {
		if (Objects.isNull(userDTO)) {
			return false;
		} else if ((Objects.isNull(userDTO.getFirstName()) || userDTO.getFirstName().length() == 0)
				|| (Objects.isNull(userDTO.getLastName()) || userDTO.getLastName().length() == 0)
				|| (Objects.isNull(userDTO.getFatherName()) || userDTO.getFatherName().length() == 0)
				|| (Objects.isNull(userDTO.getAge()) || userDTO.getAge() == 0)
				|| (Objects.isNull(userDTO.getCnic()) || userDTO.getCnic().length() == 0)
				|| (Objects.isNull(userDTO.getContact_no()) || userDTO.getContact_no().length() == 0)
				|| (Objects.isNull(userDTO.getEmail()) || userDTO.getEmail().length() == 0)
				|| (Objects.isNull(userDTO.getConfirm_password()) || userDTO.getConfirm_password().length() == 0)
				|| (Objects.isNull(userDTO.getPassword()) || userDTO.getPassword().length() == 0)
				|| (Objects.isNull(userDTO.getGender()) || userDTO.getGender().length() == 0
						|| userDTO.getGender().equalsIgnoreCase("-1"))) {
			return false;

		} else if ((Objects.isNull(userDTO.getFirstName()) || userDTO.getFirstName().length() == 0)
				&& (Objects.isNull(userDTO.getLastName()) || userDTO.getLastName().length() == 0)
				&& (Objects.isNull(userDTO.getFatherName()) || userDTO.getFatherName().length() == 0)
				&& (Objects.isNull(userDTO.getAge()) || userDTO.getAge() == 0)
				&& (Objects.isNull(userDTO.getCnic()) || userDTO.getCnic().length() == 0)
				&& (Objects.isNull(userDTO.getContact_no()) || userDTO.getContact_no().length() == 0)
				&& (Objects.isNull(userDTO.getEmail()) || userDTO.getEmail().length() == 0)
				&& (Objects.isNull(userDTO.getConfirm_password()) || userDTO.getConfirm_password().length() == 0)
				&& (Objects.isNull(userDTO.getPassword()) || userDTO.getPassword().length() == 0)
				&& (Objects.isNull(userDTO.getGender()) || userDTO.getGender().length() == 0
						|| userDTO.getGender().equalsIgnoreCase("-1"))) {
			return false;
		} else {

			return true;

		}
	}
}
