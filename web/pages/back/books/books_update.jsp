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

    <div id="page-wrapper">
        <div id="page-inner">
            <div class="col-md-12">
                <div class="col-md-6 col-md-offset-4">
                    <h1 class="h1">编辑图书信息</h1>
                </div>
                <div class="col-md-12">
                    <hr>
                </div>
            </div>
            <c:if test="${books != null}">
            <form action="<%=basePath%>pages/back/books/BooksServlet/update" method="post" class="form-horizontal" id="updateForm">
                <input type="hidden" name="bid" value="${books.bid}">
                <div class="form-group">
                    <label for="name" class="col-md-3 control-label">图书名称</label>
                    <div class="col-md-6">
                        <input type="text" name="name" id="name" class="form-control input-sm" value="${books.name}">
                    </div>
                </div>

                <c:if test="${allAdmins != null}">
                    <div class="form-group">
                        <label for="aid" class="col-md-3 control-label">管理员ID</label>
                        <div class="col-md-6">
                            <select class="form-control" id="aid" name="aid">
                                <c:forEach items="${allAdmins}" var="admin">
                                    <option value="${admin.aid}" <c:if test="${admin.aid == books.admin.aid}">selected</c:if>>${admin.aid}</option>
                                </c:forEach>
                            </select>
                        </div>
                    </div>
                </c:if>

                <c:if test="${allItems != null}">
                    <div class="form-group">
                        <label for="iid" class="col-md-3 control-label">分类名称</label>
                        <div class="col-md-6">
                            <select class="form-control" id="iid" name="iid">
                                <c:forEach items="${allItems}" var="item">
                                    <option value="${item.iid}" <c:if test="${item.iid == books.item.iid}">selected</c:if>>${item.name}</option>
                                </c:forEach>
                            </select>
                        </div>
                    </div>
                </c:if>

                <div class="form-group">
                    <label for="status" class="col-md-3 control-label">图书状态</label>
                    <div class="col-md-6">
                        <select class="form-control" id="status" name="status">
                            <option value="1" <c:if test="${books.status == 1}">selected</c:if>>上架</option>
                            <option value="0" <c:if test="${books.status == 0}">selected</c:if>>下架</option>
                        </select>
                    </div>
                </div>

                <div class="form-group">
                    <label for="note" class="col-md-3 control-label">内容简介</label>
                    <div class="col-md-6">
                        <textarea name="note" id="note" class="form-control">${books.note}</textarea>
                    </div>
                </div>

                <div class="form-group">
                    <div class="col-md-5 col-md-offset-3">
                        <button type="submit" class="btn btn-success">提交修改</button>
                        <button type="reset" class="btn btn-default">重置</button>
                        <a href="<%=basePath%>pages/back/books/BooksServlet/listSplit" class="btn btn-default">返回列表</a>
                    </div>
                </div>
            </form>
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
</body>
</html>
