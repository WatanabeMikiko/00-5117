/**
 * アドレスバーを隠す
 */
window.onload = function() {
	window.scrollBy(0, -1);
}

window.onscroll = function() {
	alert("scroll!!");
}

/**
 * ページ遷移
 */
function movePage001( appId, btnId, clkPrevFlg, clkNextFlg ){
	document.getElementById( 'clkPrevFlg' + appId ).value = clkPrevFlg;
	document.getElementById( 'clkNextFlg' + appId ).value = clkNextFlg;
	document.getElementById(btnId).click();
}

/**
 * 注文商品文字列から数量を取得する。
 */
function getOrderFormStringAmount(){
	
	var dlgGoodsId = document.getElementById("dlgGoodsId").value;
	
	var ofdList = getOrderFormDetails();
	
	for ( var i = 0; i < ofdList.length; i++ ) {
		if (ofdList[i][0] == dlgGoodsId) {
			return ofdList[i][2];
		}
	}
	return 1;
}

/**
 * 注文商品文字列に数量を設定する。
 */
function setOrderFormStringAmount(){
	
	var dlgGoodsId = document.getElementById("dlgGoodsId").value;
	var dlgGoodsName = document.getElementById("dlgGoodsName").value;
	var dlgAmount = document.getElementById("dlgAmount").value;
	
	var ofdList = getOrderFormDetails();
	var newFlg = true;
	
	for ( var i = 0; i < ofdList.length; i++ ) {
		if (ofdList[i][0] == dlgGoodsId) {
			ofdList[i][2] = dlgAmount
			newFlg = false;
			break;
		}
	}
	
	if (newFlg) {
		ofdList[ofdList.length] = [dlgGoodsId,dlgGoodsName,dlgAmount];
	}
	
	orderFormDetails = setOrderFormDetails(ofdList);
}

/**
 * 注文商品文を配列にする。
 */
function getOrderFormDetails(){
	var ofdList = document.getElementById("orderFormString").value.split(",");
	var ofds = new Array();
	
	if ( ofdList[0] == "" ) {
		return ofds;
	}
	
	for ( var i = 0; i < ofdList.length; i++ ) {
		ofds[ofds.length]= ofdList[i].split(":");
	}
	
	return ofds;
}

/**
 * 注文商品を文字列にする。
 */
function setOrderFormDetails( ofdList ){
	var orderFormDetails ="";
	
	for ( var i = 0; i < ofdList.length; i++ ) {
		if ( i != 0 ) {
			orderFormDetails += ",";
		}		
		for ( var j = 0; j < ofdList[i].length; j++ ) {
			if (j != 0) {
				orderFormDetails += ":";
			}
			orderFormDetails += ofdList[i][j];
		}
	}
	
	document.getElementById("orderFormString").value = orderFormDetails;
}

/**
 * 注文商品文字列に数量を設定する。
 */
function delOrderFormString(){
	
	var dlgGoodsId = document.getElementById("dlgGoodsId").value;
	
	var ofdList = getOrderFormDetails();
	var ofdListNew = new Array();
	var idx = 0;
	for ( var i = 0; i < ofdList.length; i++ ) {
		if (ofdList[i][0] == dlgGoodsId) {
			continue;
		}
		ofdListNew[idx] = ofdList[i];
		idx++;
	}
		
	orderFormDetails = setOrderFormDetails(ofdListNew);
}
