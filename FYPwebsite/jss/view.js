function viewAllClients()
{
	
	var url='http://localhost:9999/share';
      $.get(url, function(response, status){

        var html = '\
                        <thead>\
                            <tr>\
                                <th> <center>S.no </center></th>\
                                 <th><center>CINC</center></th>\
                                <th><center>First Name </center></th>\
                                <th><center>LastName</center></th>\
                                <th><center>FatherName</center></th>\
                                <th><center>Age</center></th>\
                                <th><center>Email</center></th>\
                                <th><center>Phone</center></th>\
                                <th><center>Gender</center></th>\
                            </tr>\
                        </thead>\
                        <tbody>';


                for(var i=0;i<response.length;i++){
                    
                                html+= '<tr style="margin-top: 20%" >\
                                <td><center>' + (i+1)+ '</center></td>\
                                <td ><center>' + response[i].cnic + '</center></td>\
                                <td><center>' + response[i].firstName+ '</center></td>\
                                <td ><center>' +response[i].lastName  +'</center></td>\
                                <td ><center>' + response[i].fatherName + '</center></td>\
                                <td ><center>' + response[i].age+ '</center></td>\
                                <td ><center>' + response[i].email + '</center></td>\
                                <td ><center>' + response[i].contact_no + '</center></td>\
                                <td ><center>' + response[i].gender +'</center></td>';                           
                            html+='</tr>';
                }
                html += '</tbody>';
                html+='<tfoot>\
              <tr>\
                                <th> <center>S.no </center></th>\
                                 <th><center>CINC</center></th>\
                                <th><center>First Name </center></th>\
                                <th><center>LastName</center></th>\
                                <th><center>FatherName</center></th>\
                                <th><center>Age</center></th>\
                                <th><center>Email</center></th>\
                                <th><center>Phone</center></th>\
                                <th><center>Gender</center></th>\
                            </tr>\
                </tfoot>';
                console.log(response.contact_no);
                $('#example1').empty().html(html);
               
            });

}
