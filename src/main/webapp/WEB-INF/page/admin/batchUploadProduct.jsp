<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ include file="../include/adminHeader.jsp" %>
<%@ include file="../include/adminNav.jsp" %>

<!--批量上传产品信息-->
<div class="listDiv">
    <!---面包树分类(breadcrumb)-->
    <ol class="breadcrumb">
        <li><a href="<%=request.getContextPath()%>/admin/category/admin_category_list.do">所有分类</a></li>
        <li class="active">批量上传产品</li>
    </ol>

    <!--批量上传产品的表单-->
    <div class="panel panel-warning addDiv">
        <div class="panel-heading">批量上传产品</div>
        <div class="panel-body">
            <form id="batchUploadForm" method="post" action="<%=request.getContextPath()%>/admin/product/admin_product_batchUpload.do" enctype="multipart/form-data">
                <table class="addTable">
                    <tbody style="text-align: left">
                    <tr>
                        <td>选择Excel文件</td>
                        <td><input type="file" name="file" id="excelFile" accept=".xls,.xlsx" required></td>
                    </tr>
                    <tr>
                        <td>Excel格式说明</td>
                        <td>
                            <p>请按照以下格式准备Excel文件:</p>
                            <ul>
                                <li>第一行(标题行): 分类ID,商品名称,副标题,原始价格,优惠价格,库存</li>
                                <li>第二行及以后: 对应的数据</li>
                                <li>示例: <br>1,iPhone 12,苹果手机,6999,5999,100<br>2,华为Mate 40,华为手机,5999,4999,200</li>
                            </ul>
                        </td>
                    </tr>
                    <tr class="submitTR">
                        <td colspan="2">
                            <button type="submit" class="btn btn-success">上传文件</button>
                        </td>
                    </tr>
                    </tbody>
                </table>
            </form>
        </div>
    </div>

    <!--上传结果提示-->
    <div id="uploadResult" style="display: none; margin-top: 20px; padding: 15px; border-radius: 5px;"></div>
</div>

<script>
    $(function () {
        // 批量上传表单提交处理
        $("form#batchUploadForm").submit(function (e) {
            e.preventDefault(); // 阻止默认表单提交
            
            var formData = new FormData(this);
            var file = $("#excelFile").get(0).files[0];
            
            if (!file) {
                showResult("error", "请选择要上传的Excel文件");
                return false;
            }
            
            // 验证文件格式
            var fileName = file.name;
            var fileExtension = fileName.substring(fileName.lastIndexOf(".") + 1).toLowerCase();
            if (fileExtension !== "xls" && fileExtension !== "xlsx") {
                showResult("error", "请选择有效的Excel文件(.xls或.xlsx)");
                return false;
            }
            
            // 显示加载中
            showResult("loading", "正在上传...");
            
            // 使用AJAX上传文件
            $.ajax({
                url: $(this).attr("action"),
                type: "POST",
                data: formData,
                processData: false,
                contentType: false,
                success: function (data) {
                    if (data.status === "success") {
                        showResult("success", data.message);
                        // 清空文件选择
                        $("#excelFile").val("");
                    } else {
                        showResult("error", data.message);
                    }
                },
                error: function () {
                    showResult("error", "上传失败，请重试");
                }
            });
            
            return false;
        });
        
        // 显示上传结果
        function showResult(type, message) {
            var resultDiv = $("#uploadResult");
            resultDiv.show();
            
            if (type === "success") {
                resultDiv.removeClass("alert alert-danger alert-warning").addClass("alert alert-success");
            } else if (type === "error") {
                resultDiv.removeClass("alert alert-success alert-warning").addClass("alert alert-danger");
            } else if (type === "loading") {
                resultDiv.removeClass("alert alert-success alert-danger").addClass("alert alert-warning");
            }
            
            resultDiv.html(message);
        }
    });
</script>

<%@ include file="../include/adminFooter.jsp" %>