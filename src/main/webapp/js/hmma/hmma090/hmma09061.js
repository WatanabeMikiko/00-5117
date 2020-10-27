///**
// * 更新処理
// */
//function linkPosTermUpdRow( raitenIndex ){
//	var str1 = "includeChildBody:hmma09061Form:posTermItems:";
//	var index=raitenIndex;
//	
//	document.getElementById(str1+index+":doUpdate").click();
//}

/**
 * 削除処理
 */
function linkPosTermDelRow( raitenIndex ){
	var str1 = "includeChildBody:hmma09061Form:posTermNewItems:";
	var index=raitenIndex;
	
	document.getElementById(str1+index+":doDelete").click();
}


$(document).ready(
	function (){
		var ptCnt = $("#cPosTermCnt").val();
		var ptAllCnt = $("#ptAllCnt").val();
		if(ptCnt == ptAllCnt){
			$("#insBtn").removeClass("btn_13c");
			$("#insBtn").addClass("btn_13c_disabled");
		}
	}
);