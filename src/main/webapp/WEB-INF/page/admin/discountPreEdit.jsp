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

<!--编辑折扣活动信息-->
<div class="listDiv">
    <!---面包树分类(breadcrumb)-->
    <ol class="breadcrumb">
        <li><a href="<%=request.getContextPath()%>/admin/discount/list.do">折扣活动管理</a></li>
        <li class="active">编辑折扣活动</li>
    </ol>

    <c:choose>
        <c:when test="${error != null}">
            <h1><b>${error}</b></h1>
        </c:when>
        <c:otherwise>
            <!--编辑折扣活动信息的表单-->
            <form id="editForm" method="post" action="edit.do">
                <input type="hidden" name="pageNum" value="${page.pageNum}">
                <input type="hidden" name="id" value="${discount.id}">
                <!--对于要编辑的字段进行表格化，美观简洁-->
                <table class="addTable">
                    <tbody style="text-align: left">
                    <tr>
                        <td width="102">活动名称</td>
                        <td><input type="text" id="name" name="name" class="form-control" value="${discount.name}"></td>
                    </tr>
                    <tr>
                        <td>折扣类型</td>
                        <td>
                            <select id="type" name="type" class="form-control">
                                <option value="0" ${discount.type == 0 ? 'selected' : ''}>百分比折扣</option>
                                <option value="1" ${discount.type == 1 ? 'selected' : ''}>固定金额折扣</option>
                            </select>
                        </td>
                    </tr>
                    <tr>
                        <td>折扣值</td>
                        <td>
                            <input type="text" id="value" name="value" class="form-control" value="${discount.value}">
                            <span id="valueUnit">${discount.type == 0 ? '%' : '￥'}</span>
                        </td>
                    </tr>
                    <tr>
                        <td>开始时间</td>
                        <td><input type="datetime-local" id="startTime" name="startTime" class="form-control" value="${discount.startTime}"></td>
                    </tr>
                    <tr>
                        <td>结束时间</td>
                        <td><input type="datetime-local" id="endTime" name="endTime" class="form-control" value="${discount.endTime}"></td>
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
        </c:otherwise>
    </c:choose>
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

        //提交之前进行格式的检验
        $("form#editForm").submit(function () {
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