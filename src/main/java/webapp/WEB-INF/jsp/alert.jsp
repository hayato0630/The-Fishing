<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%
//String url = (String)session.getAttribute("url");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Alert Message</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/Alert.css">
</head>
<body>
<h1>ポップアップメッセージ</h1>
   
   <div id="overlay"></div>
   <div id="popup">
   	<p><strong class="popup-title">警告</strong></p>
   	<p class="popup-message">偽のサイトにアクセスしようとしています</p>
   	
   	<div class="button-container">
   		<button class="popup-button open" onclick="handleConfirm(true)">開く</button>
   		<button class="popup-button cancel" onclick="handleConfirm(false)">キャンセル</button>
   	</div>
   </div>
   
   <script>
   window.onload = function() {
      document.getElementById("popup").style.display = "block";
      document.getElementById("overlay").style.display = "block";
   }
      function handleConfirm(answer) {
          console.log("選択：",answer);
          document.getElementById("popup").style.display = "none";
          document.getElementById("overlay").style.display = "none";

          if(answer){
              //↓url
              window.open("https://www.youtube.com/?app=desktop&hl=ja", "_blank");
          } else {
        	  //function closeAndReloadParent() {
        		    // 親ウィンドウのページを再読み込みする
        		//    window.opener.location.reload();
        		    // ポップアップ自身を閉じる
        		  //  window.close();
        	  //}
          }
      }
   </script>

</body>
</html>