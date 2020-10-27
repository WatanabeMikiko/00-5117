//公開終了日時更新の確認
var updCloseDatetimeConfirm = function() {
  return window.confirm('公開終了日時を更新してよろしいですか？');
}
//配信登録時の確認
var senqRegistConfirm = function(methodId) {
  if (window.confirm('この内容で配信登録してよろしいですか？')){
 		linkSubmit(methodId);
  } else {
  	return false;
  }
}
//テスト送信時の確認
var senqTestSendConfirm = function(methodId) {
  if (window.confirm('指定アドレスにテスト送信してよろしいですか？')){
 		linkSubmit(methodId);
  } else {
  	return false;
  }
}
//配信情報変更時の確認
var senqUpdateConfirm = function() {
  return window.confirm('この内容で配信情報を更新してよろしいですか？');
}
//送信エラー宛先への再送時の確認
var reSendConfirm = function() {
  return window.confirm('送信エラー宛先へアンケート通知メールを再送してよろしいですか？\n即時配信となります');
}
//アンケート回答時の確認
var replyConfirm = function() {
  return window.confirm('この内容で回答してよろしいですか？');
}
//テスト送信時の確認
var smgTestSendConfirm = function(methodId) {
  if (window.confirm('指定アドレスにテスト送信してよろしいですか？')){
 		linkSubmit(methodId);
  } else {
  	return false;
  }
}

/**
 * 選択したテンプレートの詳細画面へ
 */
function gotoHmma01313( senqtNo ) {

	document.getElementById( 'senqtNoPd-30' ).value = senqtNo;
	linkSubmit( 'doHmma01313' );
}

/**
 * 選択したテンプレートの詳細画面へ
 */
function gotoHmma01395( senqtNo ) {

	document.getElementById( 'senqtNoPd-30' ).value = senqtNo;
	linkSubmit( 'doHmma01395' );
}


/**
 * リンククリックでサブミット動作させる
 */
function linkSubmit( btnId ) {
	document.getElementById( btnId ).click();
}

//削除時の確認
var senqDeleteConfirm = function(methodId) {

  if (window.confirm('削除します。よろしいですか？')){
	  linkSubmit(methodId);
  } else {
  	return false;
  }
}
//ページ遷移
function movePage013( appId, btnId, page, clkPrevFlg, clkNextFlg){
	document.getElementById( 'page' + appId ).value = page;
	document.getElementById( 'clkPrevFlg' + appId ).value = clkPrevFlg;
	document.getElementById( 'clkNextFlg' + appId ).value = clkNextFlg;
	document.getElementById(btnId).click();
}
//メルマガ送信者参照画面
function openTenpoRef()
{
	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにてhmma02900を参照する。
	html = '<a id="close" style="display:none;">close</a><iframe width="700px" height="500px" src="../hmma013/hmma013125.html" frameborder="0"/>';
	$("#mailRecieverModal").html( html );

	// 送信先履歴一覧モーダル設定
	$('#mailRecieverModal').lightbox_me({
        centered : true,
        overlaySpeed : 0,
        lightboxSpeed : 0,
        closeSelector : "#close",
        closeClick : false
    });
}

/**
 * 送信先履歴一覧モーダル処理後のcallback関数
 */
function callBackMailReciverModal(sAddress) {

	$("#sendTestMadd").val(sAddress);
	$('#close').click()
}

//テキスト/HTMLボタンクリックイベント
function clickTextorHtml( btnId ) {
	if (btnId == "enqtTxtFormatButton1") {
		document.getElementById("enqtTxtFormatButton1").className = "btn_open btn_open6Stay fleft";
		document.getElementById("enqtTxtFormatButton2").className = "btn_open btn_open6 fleft";
		document.getElementById("enqtTxtFormat1").click();
	} else {
		document.getElementById("enqtTxtFormatButton1").className = "btn_open btn_open6 fleft";
		document.getElementById("enqtTxtFormatButton2").className = "btn_open btn_open6Stay fleft";
		document.getElementById("enqtTxtFormat2").click();
	}
}

/**
 * モーダルクローズ処理
 */
function closeModal() {
	parent.$('#close').click();
}

/**
 * テンプレート選択時の処理
 */
function selCourpon() {

	parent.callBackCourponTemplateModal();
	parent.$('#close').click();
}
