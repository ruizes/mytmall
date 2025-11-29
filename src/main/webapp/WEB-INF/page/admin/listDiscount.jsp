<%--
  Created by IntelliJ IDEA.
  User: warframe
  Date: 2017/7/13
  Time: 19:45
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ include file="../include/adminHeader.jsp" %>
<%@ include file="../include/adminNav.jsp" %>

<!--显示折扣活动信息-->
<div class="listDiv">
    <!---面包树分类(breadcrumb)-->
    <ol class="breadcrumb">
        <li><a href="<%=request.getContextPath()%>/admin/discount/list.do">折扣活动管理</a></li>
        <li class="active">折扣活动列表</li>
    </ol>

    <c:choose>
        <c:when test="${error != null}">
            <h1><b>${error}</b></h1>
        </c:when>
        <c:otherwise>
            <!--显示折扣活动信息的表格-->
            <table class="table table-bordered table-hover table-striped table-condensed">
                <!--表头-->
                <thead>
                <tr class="listTableTH">
                    <th>ID</th>
                    <th>活动名称</th>
                    <th>折扣类型</th>
                    <th>折扣值</th>
                    <th>开始时间</th>
                    <th>结束时间</th>
                    <th>状态</th>
                    <th>关联商品</th>
                    <th>编辑</th>
                    <th>删除</th>
                </tr>
                </thead>
                <!--表内容-->
                <tbody>
                <!--动态生成的对应折扣活动信息-->
                <c:forEach items="${discounts}" var="discount">
                    <tr class="discountListTableContentTR" did="${discount.id}">
                        <td>${discount.id}</td>
                        <td>${discount.name}</td>
                        <td>
                            <c:choose>
                                <c:when test="${discount.type == 0}">百分比折扣</c:when>
                                <c:when test="${discount.type == 1}">固定金额折扣</c:when>
                            </c:choose>
                        </td>
                        <td>
                            <c:choose>
                                <c:when test="${discount.type == 0}">${discount.value}%</c:when>
                                <c:when test="${discount.type == 1}">￥${discount.value}</c:when>
                            </c:choose>
                        </td>
                        <td><fmt:formatDate value="${discount.startTime}" pattern="yyyy-MM-dd HH:mm:ss"/></td>
                        <td><fmt:formatDate value="${discount.endTime}" pattern="yyyy-MM-dd HH:mm:ss"/></td>
                        <td>
                            <c:choose>
                                <c:when test="${discount.status == 0}">未开始</c:when>
                                <c:when test="${discount.status == 1}">进行中</c:when>
                                <c:when test="${discount.status == 2}">已结束</c:when>
                            </c:choose>
                        </td>

                        <!--关联商品管理-->
                        <td><a href="listDiscountProducts.do?did=${discount.id}&pageNum=${page.pageNum}"><span class="glyphicon glyphicon-th-list"></span></a></td>

                        <!--preEdit,需要的值为did和当前页数pageNum-->
                        <td><a href="preEdit.do?did=${discount.id}&pageNum=${page.pageNum}"><span class="glyphicon glyphicon-edit"></span></a></td>
                        <!--使用ajax来实现折扣活动的删除-->
                        <td>
                            <button did="${discount.id}" class="deleteRecord"><span
                                    class="glyphicon glyphicon-trash"></span></button>
                        </td>

                    </tr>
                </c:forEach>


                </tbody>
            </table>


            <!--分页-->
            <%@ include file="../include/adminPage.jsp" %>
        </c:otherwise>
    </c:choose>

    <!--添加增加折扣活动的div，使用post方式将数据发送到服务器-->
    <div class="panel panel-warning addDiv">
        <div class="panel-heading">新增折扣活动</div>
        <div class="panel-body">
            <!--使用表单进行数据的上传(post方法)-->
            <form id="addForm" method="post" action="add.do">
                <input type="hidden" name="pageNum" value="${page.pageNum}">
                <!--对于要添加的字段进行表格化，美观简洁-->
                <table class="addTable">
                    <tbody style="text-align: left">
                    <tr>
                        <td width="102">活动名称</td>
                        <td><input type="text" id="name" name="name" class="form-control"></td>
                    </tr>
                    <tr>
                        <td>折扣类型</td>
                        <td>
                            <select id="type" name="type" class="form-control">
                                <option value="0">百分比折扣</option>
                                <option value="1">固定金额折扣</option>
                            </select>
                        </td>
                    </tr>
                    <tr>
                        <td>折扣值</td>
                        <td>
                            <input type="text" id="value" name="value" class="form-control">
                            <span id="valueUnit">%</span>
                        </td>
                    </tr>
                    <tr>
                        <td>开始时间</td>
                        <td><input type="datetime-local" id="startTime" name="startTime" class="form-control"></td>
                    </tr>
                    <tr>
                        <td>结束时间</td>
                        <td><input type="datetime-local" id="endTime" name="endTime" class="form-control"></td>
                    </tr>

                    <!--提交表单的按钮-->
                    <tr class="submitTR">
                        <!--两列并为一列-->
                        <td colspan="2">
                            <button type="submit" class="btn btn-success">提 交</button>
                        </td>
                    </tr>
                    </tbody>
                </table>
            </form>

        </div>

    </div>
</div>

<script>
    $(function () {

        // 动态更新折扣值单位
        $("#type").change(function () {
            var type = $(this).val();
            if (type == 0) {
                $("#valueUnit").text("%");
            } else {
                $("#valueUnit").text("￥");
            }
        });

        //点击删除按钮时触发的事件
        $("button.deleteRecord").click(function () {
            var did = $(this).attr("did");

            //使用jQuery封装后的ajax
            $.ajax({
                url: "ajaxDelete.do",
                data: "did=" + did,
                type: "GET",
                dataType: "json",
                success:function (data) {
                    $("tr.discountListTableContentTR[did="+ did + "]").remove();
                },
                error:function () {
                    alert("error:删除折扣活动出错！！！");
                }
            });

        });


        //提交之前进行格式的检验
        $("form#addForm").submit(function () {
            if (!checkEmpty("name", "活动名称")) {
                return false;
            }
            if (!checkNumber("value", "折扣值")) {
                return false;
            }
            if (!checkEmpty("startTime", "开始时间")) {
                return false;
            }
            if (!checkEmpty("endTime", "结束时间")) {
                return false;
            }

            return true;

        });


    })

</script>


<%@ include file="../include/adminFooter.jsp" %>