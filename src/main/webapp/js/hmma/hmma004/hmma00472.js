/**
 * HTMLコードの変更
 */
var chgHtmlcode = function(){
		
		var linktextstr = document.getElementById("linktextstr").value;
		if (linktextstr == "") {
			linktextstr = "メルマガ登録はこちら";
		}
		var empMailReglinktextstr = document.getElementById("empMailReglinktextstr").value;
		if (empMailReglinktextstr == "") {
			empMailReglinktextstr = "メルマガ登録はこちら";
		}
		var empMailQuitlinktextstr = document.getElementById("empMailQuitlinktextstr").value;
		if (empMailQuitlinktextstr == "") {
			empMailQuitlinktextstr = "メルマガ解除はこちら";
		}
		
		document.getElementById("htmlCodeTxt1").value = 
			'<iframe frameborder="0" width="100%" height="100%" src="' + 
			document.getElementById("formMgUrl").value +
			'"></iframe>';
		document.getElementById("htmlCodeTxt2").value =
			'<a href="' + 
			 document.getElementById("pcMgUrl").value +
			 '" target="_blank">' + linktextstr + '</a>';
		document.getElementById("htmlCodeTxt3").value = 
			'<a href="' + 
			 document.getElementById("moMgUrl").value +
			 '" target="_blank">' + linktextstr + '</a>';
		document.getElementById("htmlCodeTxt4").value = 
			'<a href="' + 
			 document.getElementById("emptMgUrl").value +
			 '">' + empMailReglinktextstr + '</a>';
		document.getElementById("htmlCodeTxt5").value = 
			'<a href="' + 
			 document.getElementById("emptDelMgUrl").value +
			 '">' + empMailQuitlinktextstr + '</a>';
}

/**
 * HTMLコードをクリップボードにコピー
 */
var copyClipHtmlCd = function(textId){
	
	clipboardData.setData("Text", document.getElementById(textId).value);
	return false;	//何もしない。
}
