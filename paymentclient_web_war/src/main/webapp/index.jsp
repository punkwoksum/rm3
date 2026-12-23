<%@ page language="java" contentType="text/html;charset=utf-8" %>
<html>
<%
  response.setHeader("Pragma", "no-cache");
  response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
  response.setDateHeader("Expires", 0);
%>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8"> 
<title>Index Page of Payment Client Sample</title>
</head>
<body>
 
Index Page of Payment Client Sample
<ol>
  <li><a href="onlinepayment/sample/start.jsf">Online Payment Sample Page</a></li>
  <li><a href="paymentconfigenquiry/sample/enqform.jsf">Sample Payment Method Availability Status Enquiry Form</a></li>
  <li><a href="statusenquiry/sample/enqform.jsf">Sample Payment Status Enquiry Form</a></li>
  <li><a href="schedulejob/schedule.jsf">Schedule/Un-schedule Payment Client Schedule Job</a></li>
  <li><a href="paymentmethodselection/sample/enqform.jsf">Sample Payment Method Selection Page</a></li>
  <li><a href="statushistory/sample/enqform.jsf">Sample Payment Status History Form</a></li>
  <li><a href="mobilepayment/sample/start.jsf">Digital Wallet Payment Sample Page </a></li>

</ol> 		
</body>
</html>
