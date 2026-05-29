

var token = getcnic();
cnic = token;
var url='http://localhost:9999/citizeninfromation/'+cnic;
			$.get(url, {cnic:cnic},function(data, status){
				
				var button =  ' '; 

				var html = '<center><tr style="margin-left:3px;,margin-top:5px">\
		                    <td><center>Name </center></td>\
		                    <td><center>'+ data.name + '</center></td>\
		                    <td><center>FatherName</center></td>\
		                    <td><center>'+ data.fatherName + '</center></td>\
		                    </tr>\
		                    <tr>\
		                    <td><center>Date of Birth </center></td>\
		                    <td><center>'+ data.dob+ '</center></td>\
		                    <td><center>Age</center></td>\
		                    <td><center>'+data.age+'</center></td>\
		                    </tr>\
		                    <tr>\
		                    <td><center>CINC </center></td>\
		                    <td><center>'+data.cnic+'</center></td>\
		                    <td><center>Email</center></td>\
		                    <td><center>'+data.email+'</center></td>\
		                    </tr>\
		                    <tr>\
		                    <td><center>Phone</center></td>\
		                    <td><center>'+data.phone+'</center></td>\
		                    <td><center>Gender</center></td>\
		                    <td><center>'+data.gender+'</center></td>\
		                    </tr>\
		                    </center>';
				
				       var h1 = '<h1> '+data.name + '</h1>';
					        
		                $('#citizen').empty().html(html);                

                	    $('#name').empty().html(h1);
                	});

