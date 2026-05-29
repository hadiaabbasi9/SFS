<!DOCTYPE html>
<html>
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <script type="text/javascript" src= "auth.js"></script>
  <script src="https://code.jquery.com/jquery-3.3.1.min.js"></script>
  <title>Admin Dashboard</title>  
  <meta content="width=device-width, initial-scale=1, maximum-scale=1, user-scalable=no" name="viewport">  
  <link rel="stylesheet" href="bower_components/bootstrap/dist/css/bootstrap.min.css">  
  <link rel="stylesheet" href="bower_components/font-awesome/css/font-awesome.min.css">  
  <link rel="stylesheet" href="bower_components/Ionicons/css/ionicons.min.css">  
  <link rel="stylesheet" href="dist/css/AdminLTE.min.css">
  <link rel="stylesheet" href="dist/css/skins/_all-skins.min.css">  
  <link rel="stylesheet" href="bower_components/jvectormap/jquery-jvectormap.css">  
  <link rel="stylesheet" href="bower_components/bootstrap-datepicker/dist/css/bootstrap-datepicker.min.css">  
  <link rel="stylesheet" href="bower_components/bootstrap-daterangepicker/daterangepicker.css"> 
  <link rel="stylesheet" href="plugins/bootstrap-wysihtml5/bootstrap3-wysihtml5.min.css">
  <link rel="stylesheet" href="https://fonts.googleapis.com/css?family=Source+Sans+Pro:300,400,600,700,300italic,400italic,600italic">
  <script type="text/javascript" src="jss/view.js"></script>

  <style type="text/css">
   
   #grad1 {
  height: 300px;
  background-color: red; 
  background-image: linear-gradient(white,#85adad); 
}
</style>
</head>
<body class="hold-transition skin-blue sidebar-mini"  >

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
              <span class="hidden-xs" id="cnic">Admin</span>
            </a>
            <ul class="dropdown-menu">
              <li class="user-header">
                <img src="img/user.png" class="img-circle" alt="User Image">
                    <p id="namee"Adimin></p>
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

        <div class="user-panel">
        <div class="pull-left image">
          <img src="img/user.png" class="img-circle" alt="User Image">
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
          <a href="admin_dashboard.php">
            <i class="fa fa-dashboard"></i> <span>Dashboard</span>
           
          </a>
        </li>
		
		<!--Uploading file-->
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
        
        <!--client information-->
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
    <section class="content">
      <!-- Small boxes (Stat box) -->

     <div class="row">
         <center>
		  <div class="col-lg-3 col-xs-6">
     
          <!-- small box -->
          <div class="small-box " style="background-image:url('img/b.jpg')">
            <div class="inner">
               <br>
              <a href="admin_dashboard.php" style="color:white"><p>Dashboard</p></a>
            </div>
            <span class="small-box-footer">More info <i class="fa fa-arrow-circle-right"></i></span>
          </div>
        </div>
		
        <!-- ./col -->
        <div class="col-lg-3 col-xs-6">
          <!-- small box -->
          <div class="small-box " style="background-image:url('img/b.jpg')">
            <div class="inner">
               <br>

              <a href="Upload.php" style="color:white"><p>Upload Files</p></a>
            </div>
            
            <span class="small-box-footer">More info <i class="fa fa-arrow-circle-right"></i></span>
          </div>
       </div>

        <div class="col-lg-3 col-xs-6">
         
          <div class="small-box " style="background-image:url('img/b.jpg')">
            <div class="inner">
			 <br>
              <a href="viewclients" style="color:white"><p>View Clients </p></a>
            </div>
            
            <span class="small-box-footer">More info <i class="fa fa-arrow-circle-right"></i></span>
          </div>
        </div>
        
        <div class="col-lg-3 col-xs-6" >
          
          <div class="small-box " style="background-image:url('img/b.jpg')">
            <div class="inner">
              <br>
              <a href="viewhistory.php" style="color:white"><p>View History</p></a>
            </div>
            
            <span class="small-box-footer">More info <i class="fa fa-arrow-circle-right"></i></span>
          </div>
        </div>

          
    </div>  

     <center>     
		
          <div class="box box-solid "  style="height:200px;width:45%;margin-top:6%;background-image:url('img/b.jpg');color:white">
            <p style="font-size: 34px;padding-top:5%">
					Document<br>
					Sharing <br>Application
			
			
			</p>
          </div>   
      
    </section>
    </center>
  </div>

  <!-- /.content-wrapper -->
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
<!-- ./wrapper -->
</div>
<!-- jQuery 3 -->
<script src="bower_components/jquery/dist/jquery.min.js"></script>
<!-- jQuery UI 1.11.4 -->
<script src="bower_components/jquery-ui/jquery-ui.min.js"></script>
<!-- Resolve conflict in jQuery UI tooltip with Bootstrap tooltip -->

<script>
  $.widget.bridge('uibutton', $.ui.button);
</script>

<script src="bower_components/bootstrap/dist/js/bootstrap.min.js"></script>

<script src="bower_components/raphael/raphael.min.js"></script>
<script src="bower_components/morris.js/morris.min.js"></script>
<script src="bower_components/jquery-sparkline/dist/jquery.sparkline.min.js"></script>
<script src="plugins/jvectormap/jquery-jvectormap-1.2.2.min.js"></script>
<script src="plugins/jvectormap/jquery-jvectormap-world-mill-en.js"></script>
<script src="bower_components/jquery-knob/dist/jquery.knob.min.js"></script>
<script src="bower_components/moment/min/moment.min.js"></script>
<script src="bower_components/bootstrap-daterangepicker/daterangepicker.js"></script>
<script src="bower_components/bootstrap-datepicker/dist/js/bootstrap-datepicker.min.js"></script>
<script src="plugins/bootstrap-wysihtml5/bootstrap3-wysihtml5.all.min.js"></script>
<script src="bower_components/jquery-slimscroll/jquery.slimscroll.min.js"></script>
<script src="bower_components/fastclick/lib/fastclick.js"></script>
<script src="dist/js/adminlte.min.js"></script>
<script src="dist/js/pages/dashboard.js"></script>
<script src="dist/js/demo.js"></script>
</body>
</html>
