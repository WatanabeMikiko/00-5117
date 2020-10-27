

function delMcLimitDate(){
	document.getElementById("mcLimitDate").value = "";
}

/**
 * 削除処理
 */
function linkMcDelRow( mcIndex ){
	var str1 = "includeChildBody:hmma02614Form:mcItems:";
	var index=mcIndex;
	
	document.getElementById(str1+index+":doDelete").click();
}

/**
 * 削除処理
 */
function linkMcSelectRow( mcIndex ){
	var str1 = "includeChildBody:hmma02614Form:mcItems:";
	var index=mcIndex;
	
	document.getElementById(str1+index+":doHmma02631").click();
}

