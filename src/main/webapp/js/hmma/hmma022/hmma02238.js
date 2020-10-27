//テスト送信時の確認
var afmTestSendConfirm = function(methodId) {
  if (window.confirm('指定アドレスにテスト送信してよろしいですか？')){
 		linkSubmit(methodId);
  } else {
  	return false;
  }
}

//テスト送信先参照画面
function openTenpoRef()
{
 // 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにてhmma02900を参照する。
	html = '<a id="close" style="display:none;">close</a><iframe width="700px" height="500px" src="../hmma022/hmma02248.html" frameborder="0"/>';
	$("#afterFollowMailTestRecieverModal").html( html );

	// 送信先履歴一覧モーダル設定
	$('#afterFollowMailTestRecieverModal').lightbox_me({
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
function callBackAfterFollowMailTestRecieverModal(sAddress) {

	$("#sendTestMadd").val(sAddress);
	$('#close').click()
}