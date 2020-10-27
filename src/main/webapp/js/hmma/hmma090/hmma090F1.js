/**
 * 削除処理
 */
function linkPosTermDelRow( raitenIndex ){
	var str1 = "includeChildBody:hmma090F1Form:tabletTermNewItems:";
	var index=raitenIndex;

	document.getElementById(str1+index+":doDelete").click();
}

$(document).ready(
	function (){
		var ptCnt = $("#cPosTermCnt").val();
		var ptAllCnt = $("#ptAllCnt").val();
	}
);