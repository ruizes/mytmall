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

<!--显示折扣活动关联商品信息-->
<div class="listDiv">
    <!---面包树分类(breadcrumb)-->
    <ol class="breadcrumb">
        <li><a href="<%=request.getContextPath()%>/admin/discount/list.do">折扣活动管理</a></li>
        <li><a href="<%=request.getContextPath()%>/admin/discount/list.do">折扣活动列表</a></li>
        <li class="active">${discount.name} - 关联商品</li>
    </ol>

    <c:choose>
        <c:when test="${error != null}">
            <h1><b>${error}</b></h1>
        </c:when>
        <c:otherwise>
            <!--显示关联商品信息的表格-->
            <table class="table table-bordered table-hover table-striped table-condensed">
                <!--表头-->
                <thead>
                <tr class="listTableTH">
                    <th>ID</th>
                    <th width="300px">产品名称</th>
                    <th width="400px">产品小标题</th>
                    <th>原价格</th>
                    <th>优惠价格</th>
                    <th>操作</th>
                </tr>
                </thead>
                <!--表内容-->
                <tbody>
                <!--动态生成的对应产品信息-->
                <c:forEach items="${products}" var="product">
                    <tr class="discountProductListTableContentTR" pid="${product.id}" did="${discount.id}">
                        <td>${product.id}</td>
                        <td>${product.name}</td>
                        <td>${product.subTitle}</td>
                        <td>￥${product.originalPrice}</td>
                        <td>￥${product.promotePrice}</td>

                        <!--取消关联按钮-->
                        <td>
                            <button pid="${product.id}" did="${discount.id}" class="removeAssociation"><span
                                    class="glyphicon glyphicon-remove"></span> 取消关联</button>
                        </td>

                    </tr>
                </c:forEach>


                </tbody>
            </table>

            <!--添加关联产品的div-->
            <div class="panel panel-warning addDiv">
                <div class="panel-heading">关联产品</div>
                <div class="panel-body">
                    <form id="associateForm" method="post" action="associateProducts.do">
                        <input type="hidden" name="did" value="${discount.id}">
                        <table class="addTable">
                            <tbody style="text-align: left">
                            <tr>
                                <td width="102">选择产品</td>
                                <td>
                                    <select id="productIds" name="productIds" class="form-control" multiple>
                                        <!-- TODO: Add option for all products not currently associated with this discount -->
                                        <option value="1">产品1</option>
                                        <option value="2">产品2</option>
                                        <option value="3">产品3</option>
                                    </select>
                                </td>
                            </tr>

                            <!--提交表单的按钮-->
                            <tr class="submitTR">
                                <!--两列并为一列-->
                                <td colspan="2">
                                    <button type="submit" class="btn btn-success">关联产品</button>
                                </td>
                            </tr>
                            </tbody>
                        </table>
                    </form>
                </div>
            </div>
        </c:otherwise>
    </c:choose>
</div>

<script>
    $(function () {

        //点击取消关联按钮时触发的事件
        $("button.removeAssociation").click(function () {
            var pid = $(this).attr("pid");
            var did = $(this).attr("did");

            //使用jQuery封装后的ajax
            $.ajax({
                url: "removeAssociation.do",
                data: {"pid": pid, "did": did},
                type: "POST",
                dataType: "json",
                success:function (data) {
                    $("tr.discountProductListTableContentTR[pid="+ pid + "][did=" + did + "]").remove();
                },
                error:function () {
                    alert("error:取消关联出错！！！");
                }
            });

        });


    })

</script>


<%@ include file="../include/adminFooter.jsp" %>