/**
 * 削除処理
 */
function linkDelRow( raitenIndex ){
	var str1 = "includeChildBody:hmma090E1Form:raitenItems:";
	var index=raitenIndex;

	document.getElementById(str1+index+":doDelete").click();
}

