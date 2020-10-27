//$(document).ready(function(){
//		// 時間ピッカー
//	$(":input[id*=workingHours]").clockpick({
//		"starthour":0,
//		"endhour":8,
//		"military":true,
//		"showminites":true,
//		"minutedivisions":4,
//		"layout":"Horizontal"
//	});
//
//});


$(document).ready(function(){

	jQuery(function($){
		$(".good_group_color_picker").spectrum({
			preferredFormat: "hex",
			showInput: true,
			allowEmpty: true,
			chooseText: "OK",
			cancelText: "キャンセル",
		});
	});

});

/**
 * 店舗グループ選択ウィンドウを開く
 */
function openInsTenpoGroupDialog(groupFlg){

	// callback関数で参照する為、グローバル変数に格納。
	idexPub = null;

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
 * 店舗グループ選択ウィンドウを開く
 */
function openTenpoGroupDialog(groupFlg,idex,shortNameFlg){

	// callback関数で参照する為、グローバル変数に格納。
	idexPub = idex;

	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにてhmma02900を参照する。
	html = '<a id="close" style="display:none;">close</a><iframe width="944px" height="660px" src="../hmma029/hmma02900.html?groupFlg=' + groupFlg + '&shortNameFlg=' + shortNameFlg + '&newwindow=true" frameborder="0"/>';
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

	if( idexPub == null ) {

		$("#insTenpoGroup").val( tenpoGroupNo );
		$("#selectInsTenpoGroupName").html( tenpoGroupName );

	} else {

		$("#includeChildBody\\:hmma02420Form\\:syohinGItems\\:"+idexPub+"\\:tenpoGroupNo").val( tenpoGroupNo );
		$("#includeChildBody\\:hmma02420Form\\:syohinGItems\\:"+idexPub+"\\:tenpoGroupNameDisp").html( tenpoGroupName );

	}

	$("#close").click();

}

//更新時の確認
function updateConfirm02420(){

	var trData = jQuery('#sgtbody tr');
	var maxSize = trData.size() - 2;
	for(var idx=0; idx < maxSize; idx++) {
		var tenpoGroupNo =document.getElementById('includeChildBody:hmma02420Form:syohinGItems:'+idx+':tenpoGroupNo').value;
		var tenpoGroupNoTemp =document.getElementById('includeChildBody:hmma02420Form:syohinGItems:'+idx+':tenpoGroupNoTemp').value;

		if(tenpoGroupNo != tenpoGroupNoTemp){
			if (window.confirm('所属を変更すると商品グループ内の商品の所属も変更されます。\n更新してよろしいですか？')) {
				return window.confirm('所属を変更すると設定した店舗グループに含まれない店舗では\n変更した商品グループの商品が表示されなくなります。\n本当に更新してよろしいですか？');
			}
			return false;
		}
	}
	return window.confirm('更新します。よろしいですか？');
}
