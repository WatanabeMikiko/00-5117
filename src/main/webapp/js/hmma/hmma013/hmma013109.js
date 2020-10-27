/**
 * HTMLコードの変更
 */
var chgHtmlcode = function(){
		
		
		var selOpenType = document.getElementById("enqOpenType-30").value;
		var linkText = document.getElementById("linktext-30").value;
		
		if (linkText == "") {
			linkText = "アンケートはこちら";
		}
		document.getElementById("htmlCodeTxt1").value = 
			'<iframe frameborder="0" width="100%" height="100%" src="' + 
			document.getElementById("formEnqUrl-30").value +
			'"></iframe>';
		document.getElementById("htmlCodeTxt2").value =
			'<a href="' + 
			 document.getElementById("pcEnqUrl-30").value +
			 '" target="_blank">' + linkText + '</a>';
		document.getElementById("htmlCodeTxt3").value = 
			'<a href="' + 
			 document.getElementById("moEnqUrl-30").value +
			 '" target="_blank">' + linkText + '</a>';
}

/**
 * HTMLコードをクリップボードにコピー
 */
var copyClipHtmlCd = function(textId){
	
	clipboardData.setData("Text", document.getElementById(textId).value);
	return false;	//何もしない。
}
