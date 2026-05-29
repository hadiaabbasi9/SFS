var token = getcnic();
cnic = token;
console.log("Token : " + cnic);

    var url='http://localhost:9999/share/'+ cnic;

      $.get(url,function(data, status){      

        $('#cnic').empty().html(data.cnic);
         $('#cnicc').empty().html(data.cnic);
        $('#name').empty().html(data.firstName +  " " +data.lastName );
        $('#namee').empty().html(data.firstName +  " " +data.lastName);
        $('#phone').empty().html(data.contact_no);
        $('#age').empty().html(data.age);
        $('#gender').empty().html(data.gender);
        $('#email').empty().html(data.email); 
        $('#fn').empty().html(data.fatherName); 
        $('#cnnic').val(data.cnic);

 });

    