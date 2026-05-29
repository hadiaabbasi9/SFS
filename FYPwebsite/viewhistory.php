<!DOCTYPE html>
<html>
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <title>View history</title>
  <script src="https://code.jquery.com/jquery-3.3.1.min.js"></script>
  <!-- Tell the browser to be responsive to screen width -->
  <meta content="width=device-width, initial-scale=1, maximum-scale=1, user-scalable=no" name="viewport">
  <script type="text/javascript" src= "auth.js"></script>
  <!-- Bootstrap 3.3.7 -->
  <link rel="stylesheet" href="bower_components/bootstrap/dist/css/bootstrap.min.css">
  <!-- Font Awesome -->
  <link rel="stylesheet" href="bower_components/font-awesome/css/font-awesome.min.css">
  <!-- Ionicons -->
  <link rel="stylesheet" href="bower_components/Ionicons/css/ionicons.min.css">
  <!-- DataTables -->
  <link rel="stylesheet" href="bower_components/datatables.net-bs/css/dataTables.bootstrap.min.css">
  <!-- Theme style -->
  <link rel="stylesheet" href="dist/css/AdminLTE.min.css">
  <link rel="stylesheet" href="dist/css/skins/_all-skins.min.css">
  <link rel="stylesheet" type="text/css" href="csss/all.css">
   <script type="text/javascript" src="jss/view.js"></script>
  <script type="text/javascript" src="jss/info.js"></script>

  
  <link rel="stylesheet"
        href="https://fonts.googleapis.com/css?family=Source+Sans+Pro:300,400,600,700,300italic,400italic,600italic">
        
  <script type="text/javascript" src="jss/viewdoc.js"></script>
       

<style type="text/css">
   
   #grad1 {
  height: 55px;
  background-color: red; 
  background-image: linear-gradient(white,#85adad); 
}

</style>
</head>
<body class="hold-transition skin-blue sidebar-mini" onload="viewAllDocuments();">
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
                  <a href="profile.html" class="btn btn-default btn-flat">Dashboard</a>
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
          <a href="profile.html">
            <i class="fa fa-dashboard"></i> <span>Dashboard</span>
           
          </a>
        </li>
    
    <!--Uploading File-->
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
        
        <!--Client information-->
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


  <!-- Content Wrapper. Contains page content -->
  <div class="content-wrapper">
    <!-- Content Header (Page header) -->
    <section class="content-header"id="grad1">
      <h1>        
        <small></small>
      </h1>
      <ol class="breadcrumb">
        <li><a href="admin_dashboard.php"><i class="fa fa-dashboard"></i> Home</a></li>       
      </ol>
    </section>

    <!-- Main content -->
    <section class="content"  style="margin-top:-14px">
      <div class="row">
        <div class="col-xs-14">
          <div class="box box-success">
            <div class="box-header">
              <center><h3 class="box-title" style="padding-top: 7px;font-size: 25px"><b>Inbox</b></h3></center>
            </div>
            <!-- /.box-header -->
            <div class="box-body">
              <table id="example1" class="table table-bordered table-striped">
              
              </table>
            </div>
            <!-- /.box-body -->
          </div>
          <!-- /.box -->
        </div>
        <!-- /.col -->
      </div>
      <!-- /.row -->
    </section>
    <!-- /.content -->
  </div>
  <!-- /.content-wrapper -->
  <footer class="main-footer">
    <div class="pull-right hidden-xs">
      
    </div>
    <center>
    <strong>Copyright &copy; 2016-2020 admindashboard</strong> All rights
    reserved.
  </center>
  </footer>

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
<script src="bower_components/datatables.net/js/jquery.dataTables.min.js"></script>
<script src="bower_components/datatables.net-bs/js/dataTables.bootstrap.min.js"></script>
<script src="bower_components/jquery-slimscroll/jquery.slimscroll.min.js"></script>
<script src="bower_components/fastclick/lib/fastclick.js"></script>
<script src="dist/js/adminlte.min.js"></script>
<script src="dist/js/demo.js"></script>
<script>
  $(function () {
    $('#example1').DataTable()
    $('#example2').DataTable({
      'paging'      : true,
      'lengthChange': false,
      'searching'   : false,
      'ordering'    : true,
      'info'        : true,
      'autoWidth'   : false
    })
  })
</script>
</body>
</html>
