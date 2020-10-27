/**
 * 売上区分タブ選択時の処理
 */
function selectSalesKbnTabFunction(selectTab){
	
	document.getElementById("selectSalesKbnTab02400").value = selectTab;
	
	linkSubmit("doSerchNormal");
	
}
