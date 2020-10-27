/**
 * 
 */
$(document).ready(	
		function (){
			var flg = $("#closeFlg").val();
			
			if(flg == "true"){
				
				$("#mailSenderAdd").val(null);
				$("#carbonCopyAdd").val(null);
				$("#brankCarbonCopyAdd").val(null);
				$("#sendSubject").val(null);
				$("#smdBodyText").val(null);
				$("#smdBodyHtml").val(null);
				window.close();
			}
			// 画面表示
			if($("#bodyTypePara").val() == "1"){
				$("#inputTextDisp").css("display","");
				$("#inputHtmlDisp").css("display","none");
				
				$("#bodyTypeTextDisp").css("display","");
				$("#bodyTypeHtmlDisp").css("display","none");
				
			}else{
				$("#inputTextDisp").css("display","none");
				$("#inputHtmlDisp").css("display","");

				$("#bodyTypeTextDisp").css("display","none");
				$("#bodyTypeHtmlDisp").css("display","");

			}
			
		}
);

