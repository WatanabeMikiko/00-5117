

//顧客企業詳細画面表示処理
function doHmma00012(myform,hmma00012kokyakuCd) {
	document.getElementById('kigyouDataFlg').value = true;
	document.getElementById('hmma00012kokyakuCd').value = hmma00012kokyakuCd;
	document.getElementById(myform).submit()
}

/**
 * リンククリックでサブミット動作させる
 */
function linkSubmit( btnId ) {
	document.getElementById( btnId ).click();
}

//ページ遷移
function movePage017( appId, btnId, page, clkPrevFlg, clkNextFlg, clkLastFlg, lastPageNum ){
	document.getElementById( 'page' + appId ).value = page;
	document.getElementById( 'clkPrevFlg' + appId ).value = clkPrevFlg;
	document.getElementById( 'clkNextFlg' + appId ).value = clkNextFlg;
	document.getElementById( 'clkLastFlg' + appId ).value = clkLastFlg;
	document.getElementById( 'lastPageNum' + appId ).value = lastPageNum;
	document.getElementById(btnId).click();
}

function salesImportAuthority(inputValue) {
	//Ajaxレスポンス
	function hmma_hmma017_hmma01700Page_ajaxChkAuthorityPassword(res){
		if(true == res){
			document.getElementById("salesImportAuth").value = inputValue;
			linkSubmit('doHmma01787');
		} else {
			inValidAuth();
		}
	}
	if (inputValue != null && inputValue != "") {
		//パラメータ設定
		  var p = {"chkAuthority":inputValue};
		  //サーバロジックをコール
		  Kumu.Ajax.executeTeedaAjax(hmma_hmma017_hmma01700Page_ajaxChkAuthorityPassword, p);
	}
}

function inValidAuth() {
	jAlert('認証に失敗しました。', '認証コード確認（入力）');
}

function showPrompt() {
	jPrompt('売上げデータインポート認証コード:', '', '認証コード確認（入力）', function(r) {
		if( r ) salesImportAuthority(r);
	});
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

/**
 * 商品選択解除
 */
function cancelGoods() {

	$("#schGoodsId").val(null);
	$('#doSelectGoods').click();
}

/**
 * リンクボタンの無効、有効
 */
var disabledLinkButton = function(id, flg) {

	//無効
	if (flg) {
		$("#" + id).attr("disabled", "disabled");
		$("#" + id).addClass("disabled");
	} else {
	//有効
		$("#" + id).removeAttr("disabled");
		$("#" + id).removeClass("disabled");
	}
}

//削除時の確認
function deleteKokyakuConfirm(){
  return window.confirm("削除します。よろしいですか？\n削除した顧客は復元できません。");
}

//ビューティーラッシュ add 2020/12/21 start
/**
 * Open customer list pop-up window
 * @returns
 */
function openKokyakuList(){

	// 他のモーダルの内容を破棄する。
	$("#ticketsGoodsListModal").html("");

	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにて対象のページを参照する。
	html = '<a id="close" style="display:none;">close</a><iframe width="900px" height="600px" src="../hmma000/hmma00013.html?newwindow=true" frameborder="0"/>';

	$("#kokyakuListModal").html( html );

	// モーダル設定
	$('#kokyakuListModal').lightbox_me({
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
function callBackKokyakuListModal(kokyakuCd, kokyakuName, kaiinNo, publicKaiinNo) {

	if(0 < $("#kokyakuCd-30").size() && $("#kokyakuCd-30").val() == kokyakuCd ){
		alert("同一顧客は選択できません。");


	}else if(0 < $("#shokaisyaCd").size()){
		$("#shokaisyaCd").val(kokyakuCd);
		$("#shokaisyaName").val(kokyakuName);


		$('#close').click()
	}


}
//ビューティーラッシュ add 2020/12/21 end

//ビューティーラッシュ add 2021/03/03 start
function resetShokaisya(){
	$("#shokaisyaCd").val('');
	$("#shokaisyaName").val('');
}
//ビューティーラッシュ add 2021/03/03 end