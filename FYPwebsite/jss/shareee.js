var  token = getcnic();
cnic = token;

var url='http://localhost:18998/v1/find/'+ token;
      $.get(url, function(response, status){
      var checkbox = ' ' ;
                for (var i=0; i<response.length; i++)
                {
                
                checkbox+='<input type="checkbox"  name ="location[]" value ="'+ response[i].location + '"  style= "text-align:left;margin-left:15px"/> '+ response[i].location;
                checkbox+='<br/>';
                  //checkbox+='<option id="docc" value="'+ response[i].location + '">' +response[i].location + " " + response[i].did + '</option>'; 
                }
                $('#checkboxess').empty().html(checkbox);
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



