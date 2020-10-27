
/**
 * ニュースレターテンプレート詳細画面
 * @param nltNo :  
 */
function callHmma02626(nltNo) {
  var w		=800;
	var h		=600;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;

	winName = window.open('../hmma026/hmma02626.html?newwindow=true&nltNo=' + nltNo,winName,features);
	if (window.focus) {
		winName.focus();
	}

}

/**
 * 選択したテンプレートで本文画面へ
 */
function gotoHmma02606( nltNo, btnId ) {
	
	document.getElementById( 'nltNo-30' ).value = nltNo;
	linkSubmit( btnId );
}

/**
 * 選択したテンプレートで詳細画面へ
 */
function gotoHmma02626( nltNo, btnId ) {

	document.getElementById( 'nltNo-30' ).value = nltNo;
	linkSubmit( btnId );
}
