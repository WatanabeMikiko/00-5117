//購読メルマガ参照画面
function openMailmagazine()
{
	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにて該当のページを参照する。
	src = "../hmma017/hmma01795.html?kokyakuCd=" + $("#kokyakuCd-30").val();
	html = '<a id="closeRegMailMagazine" style="display:none;">close</a><iframe width="400px" height="500px" src="' + src + '" frameborder="0"/>';
	$("#regMailMagazineModal").html( html );

	// モーダル設定
	$('#regMailMagazineModal').lightbox_me({
        centered : true,
        overlaySpeed : 0,
        lightboxSpeed : 0,
        closeSelector : "#closeRegMailMagazine",
        closeClick : false
    });
}

//メルマガ配信履歴参照画面
function openMailmagazineHistory()
{

	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにて該当のページを参照する。
	src = "../hmma017/hmma01798.html?pageId=hmma01796&kokyakuCd=" + $("#kokyakuCd-30").val();
	html = '<a id="close" style="display:none;">close</a><iframe width="820px" height="590px" src="' + src + '" frameborder="0"/>';
	$("#kokyakuDetailModal").html( html );

	// モーダル設定
	$('#kokyakuDetailModal').lightbox_me({
        centered : true,
        overlaySpeed : 0,
        lightboxSpeed : 0,
        closeSelector : "#close",
        closeClick : false
    });
}

//カルテ確認・編集画面
function openKaruteDialog(){


	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにて該当のページを参照する。
	src = "../hmma017/hmma01798.html?pageId=hmma01799&kokyakuCd=" + $("#kokyakuCd-30").val();
	html = '<a id="close" style="display:none;">close</a><iframe width="820px" height="590px" src="' + src + '" frameborder="0"/>';
	$("#kokyakuDetailModal").html( html );

	// モーダル設定
	$('#kokyakuDetailModal').lightbox_me({
        centered : true,
        overlaySpeed : 0,
        lightboxSpeed : 0,
        closeSelector : "#close",
        closeClick : false
    });
}

//カルテ画像確認画面
function openKaruteImageDialog(idx){

	var filename = null;
	var upl = "0";
	switch(idx) {
	case 1:
		filename = $("#karteImageFileName1").val();
		if("true" == $("#uplKarteImageFileFlg1").val()) upl = "1";
		break;
	case 2:
		filename = $("#karteImageFileName2").val();
		if("true" == $("#uplKarteImageFileFlg2").val()) upl = "1";
		break;
	case 3:
		filename = $("#karteImageFileName3").val();
		if("true" == $("#uplKarteImageFileFlg3").val()) upl = "1";
		break;
	case 4:
		filename = $("#karteImageFileName4").val();
		if("true" == $("#uplKarteImageFileFlg4").val()) upl = "1";
		break;
	case 5:
		filename = $("#karteImageFileName5").val();
		if("true" == $("#uplKarteImageFileFlg5").val()) upl = "1";
		break;
	case 6:
		filename = $("#karteImageFileName6").val();
		if("true" == $("#uplKarteImageFileFlg6").val()) upl = "1";
		break;
	default:
		return;
	}

	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにて該当のページを参照する。
	src = "../hmma017/hmma017A6.html?pageId=hmma017A7&kokyakuCd=" + $("#kokyakuCd-30").val() + "&filename=" + filename + "&upl=" + upl;
	html = '<a id="close" style="display:none;">close</a><iframe width="820px" height="590px" src="' + src + '" frameborder="0"/>';
	$("#kokyakuDetailModal").html( html );

	// モーダル設定
	$('#kokyakuDetailModal').lightbox_me({
        centered : true,
        overlaySpeed : 0,
        lightboxSpeed : 0,
        closeSelector : "#close",
        closeClick : false
    });
}


//マイレージ詳細画面
function openMileageDetail(idx){
	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにて該当のページを参照する。
	src = "../hmma017/hmma01798.html?pageId=hmma017B4&kyaMileageNo=" + idx;
	html = '<a id="closeMileageDetail" style="display:none;">close</a><iframe width="1100px" height="180px" src="' + src + '" frameborder="0"/>';
	$("#mileageDetailModal").html( html );

	// モーダル設定
	$('#mileageDetailModal').lightbox_me({
      centered : true,
      overlaySpeed : 0,
      lightboxSpeed : 0,
      closeSelector : "#closeMileageDetail",
      closeClick : false
  });
}

/**
 * モーダル処理後のcallback関数
 */
function callBackKokyakuDetailDialog() {

	linkSubmit("doMoveSelfPage");
}

/**
 * セルフ属性登録
 */
function selfRegistration(){
	if($("#liveMembersRegisterFlag-1").val() == "false"){
		if(confirm($("#selfRegistrationOfficeName").val() + "で登録します。よろしいですか？")){
			window.open($("#selfRegistrationUrl").val());
			location.href = $("#jumpHmma00000").attr("href");
		}
	}else{
		window.alert("すでにLive Members登録があるため、セルフ属性登録はご利用頂けません。");
	}
}