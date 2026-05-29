function getchecked()
	 	{
	 		var pass = document.getElementById('password').value;
	 		var cpass = document.getElementById('confirm_password').value;
	 		/*console.log("pass " + " " + pass + "cpass " + cpass);*/
	 		if(cpass!=pass)
	 		{
	 			document.getElementById('message').style.color = 'red';
    			document.getElementById('message').innerHTML = 'not matching';
    		}
	 			
	 		else
	 		{
	 			document.getElementById('message').style.color = 'green';
                document.getElementById('message').innerHTML = 'matching';
	 		}
	 			
	 		
		}


function registerUser(){

    var firstName = $("#ffname").val();
    console.log("firstName:  "  + firstName);
    var lastName = $("#lname").val();
    console.log("lastName:  " + lastName);
    var age = $("#age").val(); 
    var fatherName = $("#fname").val();
	var cnic = $("#cnic").val();
	var email = $("#email").val();
	var password = $("#password").val();
	var contact_no = $("#number").val();
	var confirm_password = $("#confirm_password").val();
	var gender = $("#gender").val();
	console.log("gender:  "  + gender);

	var cInfo = {
							firstName : firstName  ,
							lastName: lastName,			    
						    age: age,
						    fatherName:fatherName,
						    cnic: cnic,
						    email : email,
						    email: email,
						    password:password,
						    contact_no:contact_no,
						    confirm_password:confirm_password,
						    gender:gender


					};
					$.ajax({
					    url: 'http://localhost:9999/share/save',
					    dataType: 'json',
					    type: 'post',
					    contentType: 'application/json',
					    data: JSON.stringify(cInfo),
					    processData: false,
					    success: function( data, textStatus, jqXHR ){
					    	
					    	if(jqXHR.status == 200 ){
					    		alert(" You are Successfully Registered");	
					    		window.location.assign('login.html');
					    	} else{
					    		alert('Fail');	
					    	}
					    }
					});
   
}