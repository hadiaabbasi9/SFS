var  token = getcnic();
cnic = token;
myToken = sessionStorage.getItem('token')
tt = myToken.split(' ')[1].split('&');
var url='http://localhost:18998/v1/finddb/'+ tt;
      $.get(url, function(response, status){

      	var checkbox = '<option value=-1>Select Document You Want to share with Clients --</option> ';
                for (var i=0; i<response.length; i++)
                {
                  checkbox+='<option  value="'+ response[i].location + '">[' +response[i].did + "] " + response[i].location + '</option>'; 
                }
                $('#doc').empty().html(checkbox);
});




var url ='http://localhost:9999/share';
      $.get(url, function(response, status){

        var box = '<option value=-1>Select Receipients Cnic ---</option> ';
                for (var i=0; i<response.length; i++)
                {
                  box+='<option id="recii" value="'+ response[i].cnic + '">' + response[i].cnic + '</option>'; 
                }
                $('#recip').empty().html(box);
});

	function shareFile(filename, recipients){
		alert(filename);
          alert("Update There  is Selected Documents: " + filename + "\n" + "Selected Clients: " + recipients);
           	var shareInfo = {
							resources : filename  ,
							recipients: recipients,
							cnic : sessionStorage.getItem('token')
												};
					//alert(JSON.stringify(shareInfo));

           $.ajax({
					    url: 'http://localhost:18998/v1/document/authzz',
					    dataType: 'json',
					    type: 'post',
					    contentType: 'application/json',
					    data: JSON.stringify(shareInfo),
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

