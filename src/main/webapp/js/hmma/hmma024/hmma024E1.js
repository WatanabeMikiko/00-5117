/**
 * 削除処理
 */
function linkDelRow( posSystemManageIndex ){
	var str1 = "includeChildBody:hmma024E1Form:posSystemManageItems:";
	var index=posSystemManageIndex;

	document.getElementById(str1+index+":doDelete").click();
}