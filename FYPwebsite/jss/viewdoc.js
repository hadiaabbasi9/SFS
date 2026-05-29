var  token = getcnic();
cnic = token;

function upload(){
  if (confirm("Press OK to Upload File!")) {
    window.location.assign('viewhistory.php');
  } else {
    window.location.assign('Upload.php');
  }
}
/*function uploadDoc()
{
         $.ajax({
          url: 'http://localhost:18998/v1/document',
          dataType: 'json',
          type: 'post',
          contentType: 'application/json',
          //data: JSON.stringify(eInfo),
          processData: false,
          success: function( data, textStatus, jqXHR ){
            alert("Yes");
                
            if(jqXHR.status == 200 ){
              alert("Your File has been uploaded "); 
              window.location.assign("viewhistory.php");
            } else{
              alert('Fail, problems when registering election !'); 
              window.location.assign("Upload.php");

            }
          },
          error: function( jqXhr, textStatus,  errorThrown ){
            alert( jqXhr.responseJSON.message);
              window.location.assign("Upload.php");

          }
      });
    }
*/

function viewAllDocuments()
{
	//cnic ='abdul';
  var myToken = sessionStorage.getItem('token')

  own = myToken.split(' ')[1].split('&');
	var url='http://localhost:18998/v1/find/'+ own;
      $.get(url, function(response, status){

        var html = '\
                        <thead>\
                            <tr>\
                                <th> <center>S.no </center></th>\
                                 <th><center>Id(did)</center></th>\
                                <th><center>Owner</center></th>\
                                <th><center>Location</center></th>\
                                <th><center>URL</center></th>\
                                <th><center>uploaded Date</center></th>\
                                <th><center>Description</center></th>\
                                <th><center>Download File</center></th>\
                            </tr>\
                        </thead>\
                        <tbody>';


                for(var i=0;i<response.length;i++){
                    
                                html+= '<tr style="margin-top: 20%" >\
                                <td><center>' + (i+1)+ '</center></td>\
                                <td ><center>' +response[i].did + '</center></td>\
                                <td ><center>' +response[i].owner + '</center></td>\
                                <td ><center>' +response[i].location + '</center></td>\
                                <td ><center>' +response[i].url + '</center></td>\
                                <td ><center>' +response[i].uploadedDate + '</center></td>\
                                <td><center>' + response[i].description+'</center></td>';
            
                                 html+=  '<td ><center><input  id="'+response[i].url+'" name="'+response[i].location+'" class="btn btn-danger" onclick="Downlaod(this)" type="submit" value ="Download" /></center></td>';
                                /*else{
                               html+=  '<td style="font-size:30px;color:green"><center> &#10004;</center></td>';
                               }  */              
                            html+='</tr>';
                }
                html += '</tbody>';
                html+='<tfoot>\
              <tr>\
                                <tr>\
                                <th> <center>S.no </center></th>\
                                 <th><center>Id(did)</center></th>\
                                <th><center>Owner</center></th>\
                                <th><center>Location</center></th>\
                                <th><center>URL</center></th>\
                                <th><center>uploaded Date</center></th>\
                                <th><center>Description</center></th>\
                                <th><center>Download File</center></th>\
                            </tr>\
                </tfoot>';
                $('#example1').empty().html(html);
               
            });

}

function Downlaod(did){
  alert(did.id);
  fetch(did.id)//'http://localhost:18998/v1/download/' + did.id)
  .then(resp => resp.blob())
  .then(blob => {

  const url = window.URL.createObjectURL(blob);
  const a = document.createElement('a');
  var req = new XMLHttpRequest();
  a.style.display = 'none';
  a.href = url;
  // the filename you want
  var tempName = did.name;
  if(tempName.endsWith(".enc")){
        a.download = tempName.substring(0, tempName.length-4);
  } else{
    a.download =tempName;//did.name;
  }
  document.body.appendChild(a);
  a.click();
  window.URL.revokeObjectURL(url);
  alert('your file has downloaded!'); // or you know, something with better UX...

})

.catch(() => alert('oh no!there is problem in downloading file'));
}

