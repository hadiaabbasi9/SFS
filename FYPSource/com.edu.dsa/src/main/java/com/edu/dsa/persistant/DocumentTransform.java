package com.edu.dsa.persistant;

import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Objects;

import com.edu.dsa.common.DocumentCO;
import com.edu.dsa.common.DocumentCOList;

public class DocumentTransform {

	public DocumentCO to(Document so) {
		DocumentCO soco = new DocumentCO();
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
		if (!Objects.isNull(so.getUploadedDate())) {
			soco.setUploadedDate(sdf.format(so.getUploadedDate()));
		}
		soco.setDescription(so.getDescription());
		soco.setDid(so.getDid());
		soco.setUrl(so.getUrl());
		soco.setLocation(so.getLocation());
		soco.setOwner(so.getOwner());
		return soco;
	}

	public Document to(DocumentCO soco) throws Exception {
		Document so = new Document();
		so.setDescription(soco.getDescription());
		so.setDid(soco.getDid());
		so.setUrl(soco.getUrl());
		so.setLocation(soco.getLocation());
		so.setOwner(soco.getOwner());
		return so;
	}

	public DocumentCOList to(List<Document> docs){
		DocumentCOList documentCOList = new DocumentCOList ();
		
		for(Document doc : docs){
			
			String fileName= doc.getLocation();
			if(fileName.contains("_")){
				fileName = fileName.substring(fileName.indexOf("_")+1, fileName.length());
			}
			System.out.println(""+fileName);
			doc.setLocation(fileName);
			documentCOList.add(to(doc)); 
		}
		return documentCOList;
	}

}
