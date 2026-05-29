package com.edu.dsa.persistant;

import java.util.List;

import org.skife.jdbi.v2.sqlobject.Bind;
import org.skife.jdbi.v2.sqlobject.BindBean;
import org.skife.jdbi.v2.sqlobject.SqlQuery;
import org.skife.jdbi.v2.sqlobject.SqlUpdate;
import org.skife.jdbi.v2.sqlobject.customizers.RegisterMapper;

@RegisterMapper(DocumentMapper.class)
public interface DocumentDAO {
	
	@SqlUpdate("CREATE TABLE IF NOT EXISTS `Document` (" 
			+ "`did` bigint(20) NOT NULL,"
			+ "`owner` varchar(50) NOT NULL,"
			+ "`location` varchar(255) NOT NULL,"
			+ "`url` varchar(510) NOT NULL,"
			+ "`uploadedDate` timestamp NOT NULL,"
			+ "`description` varchar(1024) DEFAULT NULL,"
			+ "`cred` varchar(24) DEFAULT NULL,"
			+ "`hash` varchar(42) DEFAULT NULL,"
			+ " PRIMARY KEY (`did`)"
			+ ") ENGINE=InnoDB DEFAULT CHARSET=latin1;")
	public int create();

	
	@SqlUpdate("insert into Document(did, owner, location, url,uploadedDate, description, cred, hash) values(:did, :owner, :location, :url, :uploadedDate, :description, :cred, :hash)")
	public int post(@BindBean Document document);
	
	@SqlQuery("select * from Document ORDER BY owner")
	public List<Document> getDocsByOwner();

	@SqlQuery("select * from Document where owner=:owner;")
	public List<Document> getDocsByOwner(@Bind("owner") String owner);
	
	@SqlQuery("select DISTINCT * from Document where owner=:owner;")
	public List<Document> getdisnDocs(@Bind("owner") String owner);

	@SqlUpdate("DELETE from Document WHERE did=:did;")
	public int delete(@Bind("did") long did);
	
	@SqlQuery("select * from Document WHERE did=:did;")
	public Document getDocument(@Bind("did") long did);

	@SqlQuery("select * from Document;")
	public List<Document> list();

	@SqlQuery("Select  MAX(did) from Document")
	public long getMax();

	@SqlQuery("select last_insert_id();")
	public int lastInsertId();
}
