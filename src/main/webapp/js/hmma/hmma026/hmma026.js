
//ページ遷移
function movePage026( appId, btnId, page, clkPrevFlg, clkNextFlg, clkLastFlg, lastPageNum ){
	document.getElementById( 'page' + appId ).value = page;
	document.getElementById( 'clkPrevFlg' + appId ).value = clkPrevFlg;
	document.getElementById( 'clkNextFlg' + appId ).value = clkNextFlg;
	document.getElementById( 'clkLastFlg' + appId ).value = clkLastFlg;
	document.getElementById( 'lastPageNum' + appId ).value = lastPageNum;

	document.getElementById(btnId).click();
}

/**
 * 選択したテンプレートで本文画面へ
 */
function moveSelectedValue( nltNo, btnId ) {

	document.getElementById( 'nltNo-30' ).value = nltNo;
	linkSubmit( btnId );
}

//情報変更時の確認
var nlUpdateConfirm = function(methodId) {
  if (window.confirm('この内容で配信情報を更新してよろしいですか？')) {
 		linkSubmit(methodId);
  } else {
  	return false;
  }
}
//テスト送信時の確認
var nlTestSendConfirm = function(methodId) {
  if (window.confirm('指定アドレスにテスト送信してよろしいですか？')){
 		linkSubmit(methodId);
  } else {
  	return false;
  }
}

//メルマガ送信者参照画面
function openTenpoRef()
{
    
 // 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにてhmma02900を参照する。
	html = '<a id="close" style="display:none;">close</a><iframe width="700px" height="600px" src="../hmma026/hmma02627.html" frameborder="0"/>';
	$("#newsLetterTestRecieverModal").html( html );

	// 送信先履歴一覧モーダル設定
	$('#newsLetterTestRecieverModal').lightbox_me({
        centered : true,
        overlaySpeed : 0,
        lightboxSpeed : 0,
        closeSelector : "#close",
        closeClick : false
    });
}

/**
 * テスト送信先参照画面モーダル処理後のcallback関数
 */
function callBackNewsLetterMailTestRecieverModal(sAddress) {

	$("#sendTestMadd").val(sAddress);
	$('#close').click()
}

//削除時の確認
var nlDeleteConfirm = function(methodId) {

  if (window.confirm('削除します。よろしいですか？')){
	  linkSubmit(methodId);
  } else {
  	return false;
  }
}

/**
 * 店舗グループ選択ウィンドウを開く
 */
function openTenpoGroupDialog(groupFlg,btnId){

	// callback関数で参照する為、グローバル変数に格納。
	btnIdPub = btnId;

	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにてhmma02900を参照する。
	html = '<a id="close" style="display:none;">close</a><iframe width="944px" height="660px" src="../hmma029/hmma02900.html?groupFlg=' + groupFlg + '&newwindow=true" frameborder="0"/>';
	$("#tenpoGroupModal").html( html );

	// 店舗グループ選択モーダル設定
	$('#tenpoGroupModal').lightbox_me({
        centered : true,
        overlaySpeed : 0,
        lightboxSpeed : 0,
        closeSelector : "#close",
        closeClick : false
    });

}

/**
 * 店舗グループ選択モーダル処理後のcallback関数
 * @param tenpoGroupNo
 * @param tenpoGroupKbn
 * @param tenpoGroupClass
 * @param tenpoGroupName
 */
function callBackTenpoGroupDialog(tenpoGroupNo,tenpoGroupKbn,tenpoGroupClass,tenpoGroupName) {

	$("#schTenpoGroup").val( tenpoGroupNo );

	if( $("#" + btnIdPub).size() > 0 ) {
		$("#" + btnIdPub).click();
	} else {
		$("#close").click();
	}

}
