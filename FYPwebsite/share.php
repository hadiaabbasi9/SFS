<!DOCTYPE html>
<html>
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  
  <title> Your Dashboard</title>  
  <script type="text/javascript" src ="auth.js"></script>
  <meta content="width=device-width, initial-scale=1, maximum-scale=1, user-scalable=no" name="viewport">  
  <link rel="stylesheet" href="bower_components/bootstrap/dist/css/bootstrap.min.css">  
  <link rel="stylesheet" href="bower_components/font-awesome/css/font-awesome.min.css">  
  <link rel="stylesheet" href="bower_components/Ionicons/css/ionicons.min.css">  
  <link rel="stylesheet" href="dist/css/AdminLTE.min.css">
  <link rel="stylesheet" href="dist/css/skins/_all-skins.min.css">  
  <link rel="stylesheet" href="bower_components/bootstrap-datepicker/dist/css/bootstrap-datepicker.min.css">  
  <link rel="stylesheet" href="bower_components/bootstrap-daterangepicker/daterangepicker.css"> 
  <link rel="stylesheet" href="plugins/bootstrap-wysihtml5/bootstrap3-wysihtml5.min.css">
  <link rel="stylesheet" href="https://fonts.googleapis.com/css?family=Source+Sans+Pro:300,400,600,700,300italic,400italic,600italic">
  <script src="https://code.jquery.com/jquery-3.3.1.min.js"></script>

<!-- Multiselect -->
 <script src="http://ajax.googleapis.com/ajax/libs/jquery/1.8.3/jquery.min.js" type="text/javascript"></script>
    <link href="http://cdnjs.cloudflare.com/ajax/libs/twitter-bootstrap/3.0.3/css/bootstrap.min.css" rel="stylesheet" type="text/css" />
    <script src="http://cdnjs.cloudflare.com/ajax/libs/twitter-bootstrap/3.0.3/js/bootstrap.min.js" type="text/javascript"></script>
    <link href="http://cdn.rawgit.com/davidstutz/bootstrap-multiselect/master/dist/css/bootstrap-multiselect.css" rel="stylesheet" type="text/css" />
    <script src="http://cdn.rawgit.com/davidstutz/bootstrap-multiselect/master/dist/js/bootstrap-multiselect.js" type="text/javascript"></script>
    <!-- ends -->


  <style type="text/css" href="csss/all.css"></style>
  <script type="text/javascript" src="jss/info.js"></script>
  <script type="text/javascript" src="js/jquery-1.11.3-jquery.min.js"></script>
  <script type="text/javascript" src="js/script.js"></script>
  <script type="text/javascript" src= "jss/share.js"></script>



  <style type="text/css">
   
   #grad1 {
  height: 300px;
  background-color: red; 
  background-image: linear-gradient(white,#85adad); 
}


</style>

</head>

<body class="hold-transition skin-blue sidebar-mini" >
<div class="wrapper">
  <header class="main-header" style="background-color: #222d32">
   
    <a href="" class="logo">
      <span class="logo-mini" ><b>D</b>A</span>
      <span class="logo-lg"><b>Document</b>Sharing Application</span>
    </a>
    <nav class="navbar navbar-static-top">
      <a href="#" class="sidebar-toggle" data-toggle="push-menu" role="button">
        <span class="sr-only">Toggle navigation</span>
      </a>

      <div class="navbar-custom-menu">
        <ul class="nav navbar-nav">
          <li class="dropdown user user-menu">
            <a href="#" class="dropdown-toggle" data-toggle="dropdown">
              <img src="img/user.png" class="user-image" alt="User Image">
              <span class="hidden-xs" id="cnic" style="padding-left:50px"></span>
            </a>
            <ul class="dropdown-menu">
              <li class="user-header">
                <img src="img/user.png" class="img-circle" alt="User Image">
                    <p id="namee">Admin</p>
                    <center><p id ="cnicc">Dashboard</p></center>
              </li>

              <li class="user-footer">
                <div class="pull-left">
                  <a href="admin_dashboard.php" class="btn btn-default btn-flat">Dashboard</a>
                </div>
                 <div class="pull-left" style="padding-left:15px">
                  <a href="profile.html" class="btn btn-default btn-flat">Profile</a>
                </div>
                <div class="pull-right">
                  <a onclick="Logout();" class="btn btn-default btn-flat">Sign out</a>
                </div>
              </li>
            </ul>
          </li>

          
          <li>
            <a href="#" data-toggle="control-sidebar"><i class="fa fa-gears"></i></a>
          </li>
        </ul>
      </div>
    </nav>
  </header>
  
  <aside class="main-sidebar" style="background-image:url('img/b.jpg')" >
    <section class="sidebar" > 

        <div class="user-panel" style="margin-top: 20px">
        <div class="pull-left image">
          <img src="img/user.png" class="img-circle" alt="User Image" >
        </div>
         <div class="pull-left"  id="info" style="color:white;padding-left:10%;display: block;" >
          <p id="name" >Admin</p>
          <p id="pc"></p>
          <a href="#"><i class="fa fa-circle text-success"></i> Online</a>
        </div>
        
      </div>
      <form action="#" method="get" class="sidebar-form">
        <div class="input-group">
          <input type="text" name="q" class="form-control" placeholder="Search...">
          <span class="input-group-btn">
                <button type="submit" name="search" id="search-btn" class="btn btn-flat"><i class="fa fa-search"></i>
                </button>
              </span>
        </div>
      </form>
     

      <ul class="sidebar-menu" data-widget="tree">
        <li class="header">MAIN NAVIGATION</li>
        <li>
          <a href="profile.html">
            <i class="fa fa-dashboard"></i> <span>Dashboard</span>
           
          </a>
        </li>
    
    <!--uploading file Creation-->
        <li class="treeview">
          <a href="#">
            <i class="fa fa-files-o"></i>
            <span>File</span>
          </a>
          <ul class="treeview-menu">
            <li><a href="Upload.php"><i class="fa fa-circle-o"></i> Upload File</a></li>
            <li><a href="viewhistory.php"><i class="fa fa-circle-o"></i> View File </a></li>
          </ul>
        </li>
        

        <li class="treeview">
          <a href="#">
            <i class="fa fa-files-o"></i>
            <span>Share</span>
          </a>
          <ul class="treeview-menu">
            <li><a href="share.php"><i class="fa fa-circle-o"></i> Share File</a></li>    
          </ul>
        </li>
        
        <!--Clients information-->
    <li class="treeview">
          <a href="#">
            <i class="fa fa-files-o"></i>
            <span>Client Center</span>
          </a>
          <ul class="treeview-menu">
            <li><a href="viewclients.php"><i class="fa fa-circle-o"></i> View Clients </a></li>
          </ul>
        </li>
      </ul>
    </section>
  </aside>

  
  <div class="content-wrapper" id="grad1">
    
    <section class="content-header">
      <h2 id="code"></h2>
      <ol class="breadcrumb">
      <li><a href="admin_dashboard.php"><i class="fa fa-dashboard"></i> Home</a></li>
      <li class="active">Dashboard</li>
      </ol>
    </section>


    <!-- Main content -->
  
    <section class="content" style="margin-left:300px;margin-top:8%;width:auto">
  
      <div class="row">
        <!-- left column -->
        <div class="col-md-6">
          
      <center>
          <div class="box box-success"  style="height:300px;width:500px;">
            <div class="box-header with-border">
             <center> <h3 class="box-title"><b>Share a File</b></h3></center>
            </div>
            
            <form role="form" method="post" action="" method="post" enctype="multipart/form-data">
              <div class="box-body" style="height:150px">

                <div class="form-group" style="margin-top:6%;"> 
                  
                  <select  class="form-control" id="doc" name="doc" required ="required" style="width:73%">
                  </select>
                
                </div>
                <div class="form-group" style="margin-top:6%;"> 
                  
                 <select id="recip" multiple="multiple" required ="required" style="width:73%" >
                 

                  </select>

                  
                </div>

                </div>
               <div class="box-footer" >
                <center>
               <input type="submit" value ="Share" id ="btnSave" class="btn btn-success btn-lg" style ="font-size:16px;width:90px;margin-top: 3%;text-align: center" >
               <input type="reset"  value="Clear" class="btn btn-danger btn-lg" style ="font-size:16px;width:70px;margin-top: 3%" >
               </center>
               <div id="err"></div>
              </div>
            </form>
          </div>
        </center>

    </section>
    <!-- /.content -->
  </div>
 <footer class="main-footer">
    <center>
    <strong>Copyright &copy; 2016-2020 admindashboard</strong> All rights
    reserved.
  </center>
  </footer>

  <!-- Control Sidebar -->
  <aside class="control-sidebar control-sidebar-dark" style="display: none;">
    <!-- Create the tabs -->
    <ul class="nav nav-tabs nav-justified control-sidebar-tabs">
      <li><a href="#control-sidebar-home-tab" data-toggle="tab"><i class="fa fa-home"></i></a></li>
      <li><a href="#control-sidebar-settings-tab" data-toggle="tab"><i class="fa fa-gears"></i></a></li>
    </ul>
    <!-- Tab panes -->
    <div class="tab-content">
      <!-- Home tab content -->
      <div class="tab-pane" id="control-sidebar-home-tab">
        <h3 class="control-sidebar-heading">Activities</h3>
        <ul class="control-sidebar-menu">
          <li>
            <a href="javascript:void(0)">
              <i class="menu-icon fa fa-birthday-cake bg-red"></i>

              <div class="menu-info">
                <h4 class="control-sidebar-subheading">Birthday</h4>

                <p id="dob"></p>
              </div>
            </a>
          </li>
          <li>
            <a href="javascript:void(0)">
              <i class="menu-icon fa fa-user bg-yellow"></i>

              <div class="menu-info">
                <h4 class="control-sidebar-subheading">Phone</h4>

                <p id="phone"></p>
              </div>
            </a>
          </li>
          <li>
            <a href="javascript:void(0)">
              <i class="menu-icon fa fa-envelope-o bg-light-blue"></i>

              <div class="menu-info">
                <h4 class="control-sidebar-subheading">Email</h4>

                <p id="email"></p>
              </div>
            </a>
          </li>
         
        </ul>
      </div>
    </div>
  </aside>
  
  <div class="control-sidebar-bg"></div>
</div>


<script src="bower_components/jquery/dist/jquery.min.js"></script>
<script src="bower_components/bootstrap/dist/js/bootstrap.min.js"></script>
<script src="bower_components/fastclick/lib/fastclick.js"></script>
<script src="dist/js/adminlte.min.js"></script>
<script src="dist/js/demo.js"></script>
<script type="text/javascript" src="jss/Info.js"></script>


<script type="text/javascript">
       

        $(function () {
            $('#recip').multiselect({
                includeSelectAllOption: true,
                numberDisplayed: 1,
                nonSelectedText:'Select Clients You Want to Share Documents with: '

            });
        });



        $('#btnSave').click(function () {
            
            //var message = $('#doc').val();
            var country = $("#doc option:selected");
            var message = "";
            country.each( function () {
             // alert($(this).text()+ ";");
                message = $(this).text();
            });

            alert("message: " + message);

            var recip = $("#recip option:selected");
            var msg= "";
            recip.each( function () {
                msg += $(this).text() + ";";
            });

            //alert("Here is SSelected Documents: " + message + "\n" + "Selected Clients: " + msg);
            shareFile(message, msg);
            
            $('#recipp').val(msg);

            document.href= "share.php";
        });

        
    </script>
</body>

</html>
