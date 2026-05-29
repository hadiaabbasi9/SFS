function authenticate(){
var user = document.getElementById("user").value;
var password = document.getElementById("pass").value;
/*console.log("cnic : "  + user  + "pass: "  + password);
alert("cnic : "  + user  + "pass: "  + password);*/
      $.ajax
      ({
       type: "GET",
       url: "http://localhost:9999/share/verify",
       dataType: 'json',
       headers: {
         "Authorization": "Basic " + btoa(user + ":" + password)
       },
       success: function (){
         
       },
         complete: function(data, xhr, status, textStatus) {
          if(data.status == 200){
          /*var actor = data.responseJSON.data;*/
          sessionStorage.setItem('token', "Basic " + btoa(user + ":" + password));
          sessionStorage.setItem('cnic' , user);
            alert(user + "is successfully login to your account");
            window.location.assign('profile.html');
            
              return;
             }else{
             if(data.status == 401){
              alert("Credentials you entered were invalid for some reason. Please consult admin for verification Process");
              window.location.assign('login.html');
              return;
             }
             if(data.status == 500){
              alert("Internal Server Error");
              window.location.assign('login.html');
              return;
             } else{
              alert("Error: Enter Correct Username and Password");
              window.location.assign('login.html');
             }
         }
       }
      });


}

function getAuthHeader(){
      var token = sessionStorage.getItem('token');
      if(token == null){
      window.location.assign('login.html');
      }
      return token;
}



function getcnic()
{
  var cnic = sessionStorage.getItem('cnic');
  return cnic;
}



function Logout()
{
  sessionStorage.removeItem('token');
  sessionStorage.clear();
  window.location.assign('login.html');
}