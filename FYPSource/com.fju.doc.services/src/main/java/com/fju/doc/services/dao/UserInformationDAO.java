package com.fju.doc.services.dao;

import java.util.List;

import org.skife.jdbi.v2.sqlobject.Bind;
import org.skife.jdbi.v2.sqlobject.BindBean;
import org.skife.jdbi.v2.sqlobject.SqlQuery;
import org.skife.jdbi.v2.sqlobject.SqlUpdate;
import org.skife.jdbi.v2.sqlobject.customizers.RegisterMapper;

import com.fju.doc.service.mappers.UserInformationMapper;
import com.fju.doc.services.entities.UserInformation;

@RegisterMapper(UserInformationMapper.class)
public interface UserInformationDAO {

	@SqlQuery("select * from UserInformation ORDER BY cnic")
	public List<UserInformation> list();

	@SqlQuery("select * from  UserInformation  WHERE cnic =:cnic")
	public UserInformation getClients(@Bind("cnic") final String cnic);

	@SqlUpdate("insert into  UserInformation ("
			+ "firstName,lastName,fatherName,age,cnic, email,password,contact_no,confirm_password,gender) values("
			+ ":firstName,:lastName,:fatherName,:age,:cnic, :email,:password,:contact_no,:confirm_password,:gender)")
	public int addUser(@BindBean final UserInformation user);

	@SqlUpdate("UPDATE UserInformation SET firstName =:firstName,lastName =:lastName,fatherName =:fatherName,age =:age, email=:email,"
			+ "password=:password,contact_no=:contact_no,confirm_password=:confirm_password,gender=:gender WHERE cnic =:cnic")
	public int updateUser(@BindBean final UserInformation user, @Bind("cnic") final String CNIC);

	@SqlUpdate("DELETE FROM  UserInformation WHERE cnic =:cnic ")
	public int delete(@Bind("cnic") final String CNIC);

}
