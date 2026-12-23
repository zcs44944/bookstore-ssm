<%@ page language="java" pageEncoding="UTF-8"%>
<script type="text/javascript" src="${pageContext.request.contextPath}/client/js/jquery-3.4.0.js" ></script>
<HTML>
<HEAD>
<meta http-equiv="Content-Language" content="zh-cn">
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<LINK href="${pageContext.request.contextPath}/admin/css/Style.css"
	type="text/css" rel="stylesheet">
	<script type="text/javascript">

		function checkForm(){

			var title = $("#title");
			var details = $("#details");
			var msg = "";
			if ($.trim(title.val()) == ""){
				msg = "公告标题不能为空！";
				title.focus();
			}else if ($.trim(details.val()) == ""){
				msg = "公告内容不能为空！";
				details.focus();
			}
			if (msg != ""){
				alert(msg);
				return false;
			}
			document.getElementById("Form1").submit();
		}

	</script>

</HEAD>

<body>
	<form id="Form1" name="Form1" action="${pageContext.request.contextPath}/admin/notice/addNotice.do"
		method="post">
		&nbsp;
		<table cellSpacing="1" cellPadding="5" width="100%" align="center"
			bgColor="#eeeeee" style="border: 1px solid #8ba7e3" border="0">
			<tr>
				<td class="ta_01" align="center" bgColor="#afd1f3" colSpan="4"
					height="26"><strong>添加公告</strong>
				</td>
			</tr>
			<tr>
				<td align="center" bgColor="#f5fafe" class="ta_01">公告标题：</td>
				<td class="ta_01" bgColor="#ffffff" colSpan="3">
					<input type="text" name="title" id="title" class="bg" maxlength="10"/>
				</td>id
			</tr>
			<tr>
				<td class="ta_01" align="center" bgColor="#f5fafe">公告内容：</td>
				<td class="ta_01" bgColor="#ffffff" colSpan="3">
					<textarea name="details" id="details" cols="30" rows="3" style="WIDTH: 96%"></textarea>
				</td>
			</tr>id
			<tr>
				<td align="center" colSpan="4" class="sep1">
					<img src="${pageContext.request.contextPath}/admin/images/shim.gif">
				</td>
			</tr>

			<tr>
				<td class="ta_01" style="WIDTH: 100%" align="center"
					bgColor="#f5fafe" colSpan="4">
					<input type="button" class="button_ok" value="确定" onclick="checkForm();">
					<font face="宋体">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</font>
					<input type="reset" value="重置" class="button_cancel">
					<font face="宋体">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</font> 
					<input class="button_ok" type="button" onclick="history.go(-1)" value="返回" />
					<span id="Label1">
					</span>
				</td>
			</tr>
		</table>
	</form>
</body>
</HTML>