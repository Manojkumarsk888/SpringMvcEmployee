<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>

<!DOCTYPE html>
<html>

<head>
<meta charset="ISO-8859-1">
<title>Edit Employee</title>

<link rel="stylesheet"
    href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.1/dist/css/bootstrap.min.css">

<script
    src="https://cdn.jsdelivr.net/npm/jquery@3.5.1/dist/jquery.min.js"></script>

<script
    src="https://cdn.jsdelivr.net/npm/bootstrap@4.6.1/dist/js/bootstrap.bundle.min.js"></script>
</head>

<body>

<div class="container">

    <div class="card">

        <div class="card-header bg-primary text-white text-center">
            <h3>EDIT EMPLOYEE DETAILS</h3>
        </div>

        <div class="card-body">

            <form action="/employee/update" method="post">

                <!-- Hidden field to keep ID -->
                <input type="hidden" name="empId" value="${emp.empId}" />

                <div class="form-group">
                    <label>Employee Name</label>
                    <input type="text" name="empName"
                           class="form-control"
                           value="${emp.empName}" />
                </div>

                <div class="form-group">
                    <label>Salary</label>
                    <input type="number" name="empSal"
                           class="form-control"
                           value="${emp.empSal}" />
                </div>

                <div class="form-group">
                    <label>Department</label>
                    <input type="text" name="empDept"
                           class="form-control"
                           value="${emp.empDept}" />
                </div>


                <button type="submit" class="btn btn-success">
                    Update Employee
                </button>

                <a href="${pageContext.request.contextPath}/employee/all"
                   class="btn btn-secondary">
                   Cancel
                </a>

            </form>

        </div>

        <div class="card-footer bg-info text-white text-center">
            <h4>${message}</h4>
        </div>

    </div>

</div>

</body>
</html>