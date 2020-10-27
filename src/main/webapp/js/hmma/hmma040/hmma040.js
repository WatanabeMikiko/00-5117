//ページ遷移
function movePage040( appId, btnId, page, clkPrevFlg, clkNextFlg, clkLastFlg, lastPageNum ){
	document.getElementById( 'page' + appId ).value = page;
	document.getElementById( 'clkPrevFlg' + appId ).value = clkPrevFlg;
	document.getElementById( 'clkNextFlg' + appId ).value = clkNextFlg;
	document.getElementById( 'clkLastFlg' + appId ).value = clkLastFlg;
	document.getElementById( 'lastPageNum' + appId ).value = lastPageNum;
	document.getElementById(btnId).click();
}

/**
 * 購入商品ウインドウの呼び出し
 */
var callHmma04001 = function(ecstOfficeCd, ecstNo) {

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
		window.open('../hmma040/hmma04001.html' +
			'?newwindow=true' +
			'&ecstOfficeCd=' + ecstOfficeCd +
			'&ecstNo=' + ecstNo,
			winName,features);
	if (window.focus) {
		winName.focus();
	}

}

/**
 * 顧客ウインドウの呼び出し
 */
var callHmma04002 = function(ecstOfficeCd, ecstNo, ecstKokyakuCd) {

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
		window.open('../hmma040/hmma04002.html' +
			'?newwindow=true' +
			'&ecstOfficeCd=' + ecstOfficeCd +
			'&ecstNo=' + ecstNo,
			winName,features);
	if (window.focus) {
		winName.focus();
	}

}

/**
 *	ステータスの更新
 */
var updEcstStatus = function(atag, companyCd, officeCd, ecstNo, ecstMethodCd, ecstStatus, idx, userId) {

  //ボタンが無効なら終了
  if (atag.href.indexOf("#disEnable") != -1) {
  	return;
  }

	//確認メッセージ
	if (ecstStatus == '1') {
  	if (window.confirm('状態を【未決済】に変更します。よろしいですか？') == false) {
  		return false;
  	}
	}	else if (ecstStatus == '2') {

  	if (window.confirm('状態を【決済済み】に変更します。よろしいですか？') == false) {
  		return false;
  	}
	}	else if (ecstStatus == '3') {

  	if (window.confirm('状態を【未入金】に変更します。よろしいですか？') == false) {
  		return false;
  	}
	}	else if (ecstStatus == '4') {

  	if (window.confirm('状態を【入金済み】に変更します。よろしいですか？') == false) {
  		return false;
  	}
	}	else if (ecstStatus == '5') {

  	if (window.confirm('状態を【配送完了】に変更します。よろしいですか？') == false) {
  		return false;
  	}
	}	else if (ecstStatus == '') {

  	if (window.confirm('売上に計上します。よろしいですか？') == false) {
  		return false;
  	}
	}

	//Ajaxレスポンス
	function hmma_hmma040_hmma04000Page_ajaxUpdEcstStatus(res){

		if(true == res){
			//当該ボタンを無効
			atag.href = "#disEnable";

			//未決済（未入金）に変更
			if (ecstStatus == '1' || ecstStatus == '3') {

					//決済済みを有効
           document.getElementsByName("statusCreditComplete").item(idx).href = "#enable";

					//未決済のクラス
           document.getElementsByName("statusCreditUnpaid").item(idx).className = "btnSwitch_now";
					//決済済みのクラス
           document.getElementsByName("statusCreditComplete").item(idx).className = "btnSwitch";

			//決済済み（入金済み）に変更
			} else if (ecstStatus == '2' || ecstStatus == '4') {
					//未決済を有効
           document.getElementsByName("statusCreditUnpaid").item(idx).href = "#enable";

					//決済済みのクラス
           document.getElementsByName("statusCreditComplete").item(idx).className = "btnSwitch_now";
					//未決済のクラス
           document.getElementsByName("statusCreditUnpaid").item(idx).className = "btnSwitch";

			//配送完了に更新
			} else if (ecstStatus == '5') {

					//配送完了のクラス
           document.getElementsByName("statusDeliveryComplete").item(idx).className = "btnSwitch_now";

			//売上計上に更新
			} else if (ecstStatus == '') {

					//売上計上のクラス
           document.getElementsByName("statusSalesAccountComplete").item(idx).className = "btnSwitch_now";

					//行の色
          if (document.getElementsByName("ecSalesTemporaryRow").item(idx).className == "even") {
          	document.getElementsByName("ecSalesTemporaryRow").item(idx).className = "deliverRowOK";
          } else {
          	document.getElementsByName("ecSalesTemporaryRow").item(idx).className = "deliverRowOK_alt";
          }

          //取消チェックを無効
          var delChkId = "includeChildBody:hmma04000Form:ecSalesTemporaryDtoItems:"+idx+":delflg";
          name ="includeChildBody:hmma04000Form:ecSalesTemporaryDtoItems:"+idx+":delflg";
          $("input:checkbox[name='"+name+"']").removeAttr('checked');
          document.getElementById(delChkId).disabled = true;

			}
		}
	}

	//パラメータ設定
  var p = {"ajaxCompanyCd":companyCd, "ajaxOfficeCd":officeCd, "ajaxEcstNo":ecstNo, "ajaxEcstMethodCd":ecstMethodCd, "ajaxEcstStatus":ecstStatus, "ajaxUserId":userId};
  //サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax(hmma_hmma040_hmma04000Page_ajaxUpdEcstStatus, p);
}

