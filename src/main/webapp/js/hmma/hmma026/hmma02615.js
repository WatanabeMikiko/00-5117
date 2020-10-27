/**
 * ニュースレター署名を受取る
 */
var returnGoods = function(gdsGoodsId) {
	
	parent.callBackGoodsListModal(gdsGoodsId);

}

/**
 * モーダルクローズ処理
 */
function closeModal() {

	parent.$('#close').click();
}

/**
 * 商品金額一覧ウインドウの呼び出し
 */
var callHmma02616 = function(goodsId, tenpoGroup) {
	
	var w		=900;
	var h		=480;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	winName = 
		window.open('../hmma026/hmma02616.html' + 
			'?newwindow=true' + 
			'&goodsId=' + goodsId + 
			'&schTenpoGroup=' + tenpoGroup,
			winName,features);
	if (window.focus) {
		winName.focus();
	}

}

/**
 * 商品金額一覧ウインドウの呼び出し
 */
var callHmma02410 = function(goodsId, tenpoGroup) {

	var w		=900;
	var h		=480;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	winName =
		window.open('../hmma024/hmma02410.html' +
			'?newwindow=true' +
			'&goodsId=' + goodsId +
			'&tenpoGroup=' + tenpoGroup,
			winName,features);
	if (window.focus) {
		winName.focus();
	}

}

//ページ遷移
function movePage026( 
	appId, btnId, page, clkPrevBlockFlg, clkPrevFlg, 
	clkNextFlg, clkNextBlockFlg, clkLastFlg, lastPageNum ){
	
	document.getElementById( 'page' + appId ).value = page;
	document.getElementById( 'clkPrevBlockFlg' + appId ).value = clkPrevBlockFlg;
	document.getElementById( 'clkPrevFlg' + appId ).value = clkPrevFlg;
	document.getElementById( 'clkNextFlg' + appId ).value = clkNextFlg;
	document.getElementById( 'clkNextBlockFlg' + appId ).value = clkNextBlockFlg;
	document.getElementById( 'clkLastFlg' + appId ).value = clkLastFlg;
	document.getElementById( 'lastPageNum' + appId ).value = lastPageNum;
	document.getElementById(btnId).click();
}

function linkPage( pageIndex ) {
	
	var index = pageIndex;
	var str1 = "hmma02615Form:pageLimit02615Items:";
	
	document.getElementById( str1+index+":doSelectPageLimit" ).click();
}