/**
 * 更新処理
 */
function linkRaitenUpdRow( raitenIndex ){
	var str1 = "includeChildBody:hmma09041Form:raitenItems:";
	var index=raitenIndex;
	
	document.getElementById(str1+index+":doUpdate").click();
}

/**
 * 削除処理
 */
function linkRaitenDelRow( raitenIndex ){
	var str1 = "includeChildBody:hmma09041Form:raitenItems:";
	var index=raitenIndex;
	
	document.getElementById(str1+index+":doDelete").click();
}

