
// 店舗リスト選択時処理
var changeMontjly = function(myform){
	document.getElementById('selectOffice').value = document.getElementById('office').value;
	document.getElementById('doChangeOffice').click();
}

function openTenpoGroupDialog(groupFlg,formName){

	// callback関数で参照する為、グローバル変数に格納。
	formNamePub = formName;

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
	changeCondition( formNamePub );
}

// 検索条件選択時処理
function changeCondition(myform) {
	document.getElementById('listSelected').value = true;
	document.getElementById('doChangeOffice').click();
}


