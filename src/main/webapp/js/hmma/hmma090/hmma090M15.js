function openTenpoGroupDialog(groupFlg, idex, shortNameFlg) {

	// callback関数で参照する為、グローバル変数に格納。
	idexPub = idex;

	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにてhmma02900を参照する。
	html = '<a id="close" style="display:none;">close</a><iframe width="944px" height="660px" src="../hmma029/hmma02900.html?groupFlg='
			+ groupFlg
			+ '&shortNameFlg='
			+ shortNameFlg
			+ '&newwindow=true" frameborder="0"/>';
	$("#tenpoGroupModal").html(html);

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
function openInsTenpoGroupDialog(groupFlg) {

	// callback関数で参照する為、グローバル変数に格納。
	idexPub = null;

	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにてhmma02900を参照する。
	html = '<a id="close" style="display:none;">close</a><iframe width="944px" height="660px" src="../hmma029/hmma02900.html?groupFlg='
			+ groupFlg + '&newwindow=true" frameborder="0"/>';
	$("#tenpoGroupModal").html(html);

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
 *
 * @param tenpoGroupNo
 * @param tenpoGroupKbn
 * @param tenpoGroupClass
 * @param tenpoGroupName
 */
function callBackTenpoGroupDialog(tenpoGroupNo, tenpoGroupKbn, tenpoGroupClass,
		tenpoGroupName) {

	if (idexPub == null) {

		$("#insTenpoGroup").val(tenpoGroupNo);
		$("#selectInsTenpoGroupName").html(tenpoGroupName);

	} else {

		$(
				"#includeChildBody\\:hmma090M15Form\\:rankUpPatientCardItems\\:"
						+ idexPub + "\\:tenpoGroupNo").val(tenpoGroupNo);

		$(
				"#includeChildBody\\:hmma090M15Form\\:rankUpPatientCardItems\\:"
						+ idexPub + "\\:tenpoGroupNameDisp").html(
				tenpoGroupName);

	}

	$("#close").click();

}

/**
 * ランクアップ診察券プレビューウインドウの呼び出し
 */
var callHmml02090 = function(root, companyCd, prcImgUrl) {
	var w = 425;
	var h = 270;
	var winName = "";
	var Width = "width=" + w;
	var Height = ",height=" + h;
	var Left = ",left=" + ((screen.width - w) / 2);
	var Top = ",top=" + ((screen.height - h) / 2);
	var Option = "status=0,scrollbars=0,resizable=1,toolbar=0,menubar=0,location=0,";
	var features = Option + Width + Height + Left + Top;
	var winName = window.open(root + "view/hmml/hmml020/hmml02090.html"
			+ "?newwindow=true&companyCd=" + companyCd
			+ "&patientRegistrationCardImgUrl=" + prcImgUrl, winName, features);
	if (window.focus) {
		winName.focus();
	}
}