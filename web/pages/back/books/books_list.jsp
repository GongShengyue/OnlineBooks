<%@ taglib prefix="c" uri="http://www.ylcto.cn/c" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
    <%
        String path = request.getContextPath();
        String basePath = request.getScheme() + "://"
                + request.getServerName() + ":" + request.getServerPort()
                + path + "/";
    %>
    <meta charset="utf-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <base href="<%=basePath%>">
    <title>YF图书管理系统</title>
    <link href="assets/css/bootstrap.css" rel="stylesheet" />
    <link href="assets/css/font-awesome.css" rel="stylesheet" />
    <link href="assets/css/basic.css" rel="stylesheet" />
    <link href="assets/css/custom.css" rel="stylesheet" />
    <link href='http://fonts.googleapis.com/css?family=Open+Sans' rel='stylesheet' type='text/css' />
</head>
<body>
<div id="wrapper">
    <jsp:include page="/pages/back/header.jsp"></jsp:include>
    ${allbooks}
    <!-- 此处编写内容  -->
    <div id="page-wrapper">
        <div id="page-inner">
            <c:if test="${allBooks != null}">
            <form id="deleteForm" action="<%=basePath%>pages/back/books/BooksServlet/remove" method="post">
                <input type="hidden" name="ids" id="deleteIds">
            </form>
            <div class="col-md-12">
                <button type="button" class="btn btn-danger" onclick="deleteBooks()">
                    <i class="fa fa-trash-o"></i> 批量删除
                </button>
                <hr>
            </div>
            <table class="table table-border">
                <tr>
                    <th><input type="checkbox" id="selectAll" onclick="toggleSelectAll()"></th>
                    <th>编号</th>
                    <th>分类名称</th>
                    <th>管理员</th>
                    <th>图书名称</th>
                    <th>创建日期</th>
                    <th>状态</th>
                    <th>操作</th>
                </tr>
                <c:forEach items="${allBooks}" var="books">
                   <tr>
                       <td><input type="checkbox" class="bookCheckbox" value="${books.bid}"></td>
                       <td>${books.bid}</td>
                       <td>${books.item.name}</td>
                       <td>${books.admin.aid}</td>
                       <td>${books.name}</td>
                       <td>${books.credate}</td>
                       <td>
                           <c:if test="${books.status ==1}">
                               <span class="label label-success">上架</span>
                           </c:if>
                           <c:if test="${books.status ==0}">
                               <span class="label label-danger">下架</span>
                           </c:if>
                       </td>
                       <td>
                           <a href="<%=basePath%>pages/back/books/BooksServlet/updatePro?bid=${books.bid}" class="btn btn-xs btn-info">
                               <i class="fa fa-edit"></i> 编辑
                           </a>
                           <button type="button" class="btn btn-xs btn-danger" onclick="deleteSingleBook(${books.bid})">
                               <i class="fa fa-trash-o"></i> 删除
                           </button>
                       </td>
                   </tr>
                </c:forEach>
            </table>
                <div class="col-md-5 col-md-offset-3">
                    <jsp:include page="/pages/split_bar.jsp"></jsp:include>
                </div>
            </c:if>
        </div>
    </div>
</div>


<jsp:include page="/pages/back/footer.jsp"></jsp:include>
<script src="assets/js/jquery-1.10.2.js"></script>
<script src="assets/js/bootstrap.js"></script>
<script src="assets/js/jquery.metisMenu.js"></script>
<script src="assets/js/custom.js"></script>

<script type="text/javascript" src="validate/js/jquery-1.11.3.min.js"></script>
<script type="text/javascript" src="validate/js/jquery.validate.min.js"></script>
<script type="text/javascript" src="validate/js/jquery.metadata.js"></script>
<script type="text/javascript" src="validate/js/additional-methods.min.js"></script>
<script type="text/javascript" src="validate/js/Message_zh_CN.js"></script>
<script type="text/javascript" src="validate/member_insert.js"></script>
<script type="text/javascript">
    function toggleSelectAll() {
        var selectAll = document.getElementById("selectAll");
        var checkboxes = document.getElementsByClassName("bookCheckbox");
        for(var i=0;i<checkboxes.length;i++){
            checkboxes[i].checked = selectAll.checked;
        }
    }

    function getSelectedIds() {
        var checkboxes = document.getElementsByClassName("bookCheckbox");
        var ids = [];
        for(var i=0;i<checkboxes.length;i++){
            if(checkboxes[i].checked){
                ids.push(checkboxes[i].value);
            }
        }
        return ids.join(",");
    }

    function deleteBooks() {
        var ids = getSelectedIds();
        if(ids == ""){
            alert("请至少选择一条要删除的数据！");
            return;
        }
        if(confirm("确定要删除选中的图书吗？")){
            document.getElementById("deleteIds").value = ids;
            document.getElementById("deleteForm").submit();
        }
    }

    function deleteSingleBook(bid) {
        if(confirm("确定要删除该图书吗？")){
            document.getElementById("deleteIds").value = bid;
            document.getElementById("deleteForm").submit();
        }
    }
</script>
</body>
</html>
