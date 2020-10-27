//テンプレート適用時の確認
var applyTemplateConfirm = function(methodId) {
  if (window.confirm('テンプレートを適用してよろしいですか？')){
 		linkSubmit(methodId);
  } else {
  	return false;
  }
}

//添付解除時の確認
var cancelImageConfirm = function() {
  return window.confirm('画像添付を解除してよろしいですか？');
}
//配信登録時の確認
var smgRegistConfirm = function(methodId) {
  if (window.confirm('この内容で配信登録してよろしいですか？')){
	  linkSubmit(methodId);
  } else {
  	return false;
  }
}
//削除時の確認
var smgDeleteConfirm = function(methodId) {

  if (window.confirm('削除します。よろしいですか？')){
	  linkSubmit(methodId);
  } else {
  	return false;
  }
}
//テスト送信時の確認
var smgTestSendConfirm = function(methodId) {
  if (window.confirm('指定アドレスにテスト送信してよろしいですか？')){
 		linkSubmit(methodId);
  } else {
  	return false;
  }
}
//配信情報変更時の確認
var smgUpdateConfirm = function(methodId) {
  if (window.confirm('この内容で配信情報を更新してよろしいですか？')) {
 		linkSubmit(methodId);
  } else {
  	return false;
  }
}
//送信エラー宛先への再送時の確認
var reSendConfirm = function(methodId) {
  if (window.confirm('送信エラー宛先へメルマガを再送してよろしいですか？\n即時配信となります')) {
 		linkSubmit(methodId);
  } else {
  	return false;
  }
}

/**
 * リンククリックでサブミット動作させる
 */
function linkSubmit( btnId ) {
	document.getElementById( btnId ).click();
}

//ページ遷移
function movePage005( appId, btnId, page, clkPrevFlg, clkNextFlg ){
	document.getElementById( 'page' + appId ).value = page;
	document.getElementById( 'clkPrevFlg' + appId ).value = clkPrevFlg;
	document.getElementById( 'clkNextFlg' + appId ).value = clkNextFlg;

	document.getElementById(btnId).click();
}

/**
 * 選択したテンプレートの詳細画面へ
 */
function gotoHmma00525( mgtNo ) {

	document.getElementById( 'mgtNoPd-30' ).value = mgtNo;
	linkSubmit( 'doHmma00525' );
}

/**
 * 選択したテンプレートでメルマガ本文画面へ
 */
function gotoHmma00512( mgtNo ) {

	document.getElementById( 'mgtNoPd-30' ).value = mgtNo;
	linkSubmit( 'doHmma00512' );
}

/**
 * 選択したテンプレートの詳細画面へ
 */
function gotoHmma00527( mgtNo ) {

	document.getElementById( 'mgtNoPd-30' ).value = mgtNo;
	linkSubmit( 'doHmma00527' );
}

/**
 * 選択したテンプレートを反映
 */
function gotoHmma00504( mgtNo ) {

	document.getElementById( 'mgtNoPd-30' ).value = mgtNo;
	linkSubmit( 'doHmma00504' );
}

//メルマガ送信者参照画面
function openTenpoRef()
{
    
    // 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにてhmma02900を参照する。
	html = '<a id="close" style="display:none;">close</a><iframe width="700px" height="500px" src="../hmma005/hmma00524.html" frameborder="0"/>';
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


/**
 * 商品選択画面
 */
function openGoods(){
	
	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにて対象のページを参照する。
	html = '<a id="close" style="display:none;">close</a><iframe width="900px" height="600px" src="../hmma026/hmma02615.html?newwindow=true" frameborder="0"/>';
	$("#goodsListModal").html( html );

	// 送信先履歴一覧モーダル設定
	$('#goodsListModal').lightbox_me({
        centered : true,
        overlaySpeed : 0,
        lightboxSpeed : 0,
        closeSelector : "#close",
        closeClick : false
    });
}

/**
 * モーダル処理後のcallback関数
 */
function callBackGoodsListModal(gdsGoodsId) {
	
	$("#schGoodsId").val(gdsGoodsId);
	$('#doSelectGoods').click();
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
 * 商品選択解除
 */
function cancelGoods() {
	
	$("#schGoodsId").val(null);
	$('#doSelectGoods').click();
}