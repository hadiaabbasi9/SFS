package com.edu.blockchain.contract.store;

import java.util.List;

import org.skife.jdbi.v2.sqlobject.Bind;
import org.skife.jdbi.v2.sqlobject.BindBean;
import org.skife.jdbi.v2.sqlobject.SqlQuery;
import org.skife.jdbi.v2.sqlobject.SqlUpdate;
import org.skife.jdbi.v2.sqlobject.customizers.RegisterMapper;

@RegisterMapper(SmartContractAddressMapper.class)
public interface SmartContractAddressDAO {
	
	@SqlUpdate("CREATE TABLE IF NOT EXISTS `SmartContractAddress` (" 
			+ "`scid` bigint(20) NOT NULL,"
			+ "`owner` varchar(50) NOT NULL,"
			+ "`address` varchar(255) NOT NULL,"
			+ "`description` varchar(1024) DEFAULT NULL,"
			+ " PRIMARY KEY (`scid`)"
			+ ") ENGINE=InnoDB DEFAULT CHARSET=latin1;")
	public int create();

	@SqlUpdate("insert into SmartContractAddress(scid, owner, address, description) values(:scid, :owner, :address, :description)")
	public int post(@BindBean SmartContractAddress document);

	@SqlUpdate("UPDATE SmartContractAddress SET owner=:owner, address=:address, description=:description where scid=:scid;")
	public int update(@BindBean SmartContractAddress document);

	
	@SqlQuery("select * from SmartContractAddress where owner=:owner;")
	public List<SmartContractAddress> getSmartContractAddressByOwner(@Bind("owner") String owner);

	@SqlUpdate("DELETE from SmartContractAddress WHERE scid=:scid;")
	public int delete(@Bind("scid") long scid);
	
	@SqlQuery("select * from SmartContractAddress WHERE scid=:scid;")
	public SmartContractAddress getByscid(@Bind("scid") long scid);
	
	@SqlQuery("select * from SmartContractAddress WHERE address=:address;")
	public SmartContractAddress getBySmartContractAddress(@Bind("address") String address);

	@SqlQuery("select * from SmartContractAddress;")
	public List<SmartContractAddress> list();

	@SqlQuery("Select  MAX(scid) from SmartContractAddress")
	public long getMax();

	@SqlQuery("select last_insert_id();")
	public int lastInsertId();
}
