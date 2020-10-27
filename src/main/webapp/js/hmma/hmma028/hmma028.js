
function initDateTimePicker() {
	// 日付入力Datepickerの設定
	$('#reservationDate').datepicker({
		showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"予約日",
			dateFormat: 'yy/mm/dd',
			showMonthAfterYear: true,
			dayNamesMin:['日','月','火','水','木','金','土'],
			monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月']
	});

	// 開始時間
	$('select#startHour').selectToUISlider({labels:0,tooltip:true,sliderOptions:{change:function(e,ui){getReservStart();}}}).hide();
	// 開始 分
	$('select#startMinutes').selectToUISlider({labels:0,tooltip:true,sliderOptions:{change:function(e,ui){getReservStart();}}}).hide();

	// 終了時間
	$('select#endHour').selectToUISlider({labels:0,tooltip:true,sliderOptions:{change:function(e,ui){getReservEnd();}}}).hide();
	// 終了 分
	$('select#endMinutes').selectToUISlider({labels:0,tooltip:true,sliderOptions:{change:function(e,ui){getReservEnd();}}}).hide();

	//fix color
	fixToolTipColor();

	timeColorCheck( $('#startHour').val() , ".hm028StartM" );
	timeColorCheck( $('#endHour').val() , ".hm028EndM" );
}


//purely for theme-switching demo... ignore this unless you're using a theme switcher
//quick function for tooltip color match
function fixToolTipColor(){
	//grab the bg color from the tooltip content - set top border of pointer to same
	$('.ui-tooltip-pointer-down-inner').each(function(){
		var bWidth = $('.ui-tooltip-pointer-down-inner').css('borderTopWidth');
		var bColor = $(this).parents('.ui-slider-tooltip').css('backgroundColor');
		$(this).css('border-top', bWidth+' solid '+bColor);
	});
}

function getReservStart(){
	var hour =$('#startHour').val();
	var minutes =$('#startMinutes').val();
	var outStr = hour+':'+minutes;
	jQuery('#reservationStartTime').val(outStr).change();
	timeColorCheck(hour , ".hm028StartM");
}

function getReservEnd(){
	var hour =$('#endHour').val();
	var minutes =$('#endMinutes').val();
	var outStr = hour+':'+minutes;
	jQuery('#reservationEndTime').val(outStr).change();
	timeColorCheck(hour , ".hm028EndM");
}

/*
timeColorCheck
h=Hour , type=Class Name
*/
function timeColorCheck( h, type ){
	$(type + ' .reserveTimeColor li').removeClass("style_1 style_2 style_3 style_4");
	switch ( h ) {
		case "00":$(type + ' .reserveTimeColor li').addClass("style_1");break;case "01":$(type + ' .reserveTimeColor li').addClass("style_1");break;case "02":$(type + ' .reserveTimeColor li').addClass("style_1");break;case "03":$(type + ' .reserveTimeColor li').addClass("style_1");break;case "04":$(type + ' .reserveTimeColor li').addClass("style_1");break;case "05":$(type + ' .reserveTimeColor li').addClass("style_1");break;case "06":$(type + ' .reserveTimeColor li').addClass("style_2");break;case "07":$(type + ' .reserveTimeColor li').addClass("style_2");break;case "08":$(type + ' .reserveTimeColor li').addClass("style_2");break;case "09":$(type + ' .reserveTimeColor li').addClass("style_2");break;case "10":$(type + ' .reserveTimeColor li').addClass("style_2");break;case "11":$(type + ' .reserveTimeColor li').addClass("style_2");break;case "12":$(type + ' .reserveTimeColor li').addClass("style_3");break;case "13":$(type + ' .reserveTimeColor li').addClass("style_3");break;case "14":$(type + ' .reserveTimeColor li').addClass("style_3");break;case "15":$(type + ' .reserveTimeColor li').addClass("style_3");break;case "16":$(type + ' .reserveTimeColor li').addClass("style_3");break;case "17":$(type + ' .reserveTimeColor li').addClass("style_3");break;case "18":$(type + ' .reserveTimeColor li').addClass("style_4");break;case "19":$(type + ' .reserveTimeColor li').addClass("style_4");break;case "20":$(type + ' .reserveTimeColor li').addClass("style_4");break;case "21":$(type + ' .reserveTimeColor li').addClass("style_4");break;case "22":$(type + ' .reserveTimeColor li').addClass("style_4");break;case "23":$(type + ' .reserveTimeColor li').addClass("style_4");break;
	}
}

/**
 * 予約登録時の確認
 * @returns {Boolean}
 */
function confirmReservation() {
	if($("#reserveMessage").val()){
		if (!window.confirm($("#reserveMessage").val())) {
			$('#displayConfirmFlg').val("false");
			return false;
		}
		$("#reserveMessage").val("");
		$('#impossibleReserveConfirmedFlg').val("true");
	}

	if($("#reserveHelpConfirmMessage").val()){
		if (!window.confirm($("#reserveHelpConfirmMessage").val())) {
			$('#displayConfirmFlg').val("false");
			return false;
		}
		$("#reserveHelpConfirmMessage").val("");
		$('#confirmedHelpMessageFlg').val("true");
	}

	if($("#reserveHelpOutTimeConfirmMessage").val()){
		if (!window.confirm($("#reserveHelpOutTimeConfirmMessage").val())) {
			$('#displayConfirmFlg').val("false");
			return false;
		}
		$("#reserveHelpOutTimeConfirmMessage").val("");
		$('#confirmedHelpOutTimeMessageFlg').val("true");
	}

	//指名無し予約で空きスタッフ無しチェック
	if($("#noFreeStaffConfirmMessage").val()){
		if (!window.confirm($("#noFreeStaffConfirmMessage").val())) {
			$('#displayConfirmFlg').val("false");
			return false;
		} else {
			$('#noFreeStaffConfirmedFlg').val("true");
			$("#noFreeStaffConfirmMessage").val("");
		}
	}

	//全スタッフ予約対応数超過チェック
	if($("#ngOverLimitAllConfirmMessage").val()){
		if (!window.confirm($("#ngOverLimitAllConfirmMessage").val())) {
			$('#displayConfirmFlg').val("false");
			return false;
		} else {
			$('#ngOverLimitAllConfirmedFlg').val("true");
			$("#ngOverLimitAllConfirmMessage").val("");
		}
	}

	//満席チェック
	if($("#ngOverSeatConfirmMessage").val()){
		if (!window.confirm($("#ngOverSeatConfirmMessage").val())) {
			$('#displayConfirmFlg').val("false");
			return false;
		} else {
			$('#ngOverSeatConfirmedFlg').val("true");
			$("#ngOverSeatConfirmMessage").val("");
		}
	}

	//対応不可能商品
	if($("#ngServiceGoodsConfirmMessage").val()){
		if (!window.confirm($("#ngServiceGoodsConfirmMessage").val())) {
			$('#displayConfirmFlg').val("false");
			return false;
		} else {
			$('#ngServiceGoodsConfirmedFlg').val("true");
			$("#ngServiceGoodsConfirmMessage").val("");
		}
	}

	//特定機材
	if($("#equipmentConfirmMessage").val()){
		if (!window.confirm($("#equipmentConfirmMessage").val())) {
			$('#displayConfirmFlg').val("false");
			return false;
		} else {
			$('#equipmentConfirmedFlg').val("true");
			$("#equipmentConfirmMessage").val("");
		}
	}

	//営業時間外
	if($("#offHourConfirmMessage").val()){
		if (!window.confirm($("#offHourConfirmMessage").val())) {
			$('#displayConfirmFlg').val("false");
			return false;
		} else {
			$('#offHourConfirmedFlg').val("true");
			$("#offHourConfirmMessage").val("");
		}
	}

	//最低施術間隔
	if($("#medicalIntervalConfirmMessage").val()){
		if (!window.confirm($("#medicalIntervalConfirmMessage").val())) {
			$('#displayConfirmFlg').val("false");
			return false;
		} else {
			$('#medicalIntervalConfirmedFlg').val("true");
			$("#medicalIntervalConfirmMessage").val("");
		}
	}

	return true;
}

//担当選択
function selectTantou() {
	setRegistData();
	linkSubmit('doSelectTantou');
}

// 商品工程担当選択
function selectGoodsTantou() {
	setRegistData();
	linkSubmit('doSelectGoodsTantou');
}

// 特定機材使用時間設定
function specificEquipmentUseTime() {
	setRegistData();
	linkSubmit('doSpecificEquipmentUseTime');
}

// 商品工程担当設定ボタン切替
function disableDoSelectGoodsTantou(flg) {
	if (flg) {
		$('#doSelectGoodsTantouLink').attr('class', 'btn_s btn_5c_s_disabled')
		$('#doSelectGoodsTantou').attr('disabled', true)
	} else {
		$('#doSelectGoodsTantouLink').attr('class', 'btn_s btn_5c_s')
		$('#doSelectGoodsTantou').attr('disabled', false)
	}
}

// コースチケット選択
function selectCourseTicket() {
	setRegistData();
	linkSubmit('doHmma02814');
}

/**
 * 予約するサービスデータを設定する
 * @param frmName
 * @returns {Boolean}
 * このメソッドを使用するときはgetFormName()を必ず設定してください。
 */
function setRegistData() {

	var frm = $(getFormName());

	// 既存のデータを削除
	frm.find('#goodsIdItems').remove();
	frm.find('#groupIdItems').remove();
	frm.find('#goodsNameItems').remove();

	var goodsTable = $('#selectFrame').contents().find('#goodsTable').find('#goodsBody').get(0);
	var rowMax = goodsTable.children.length;

	if (rowMax == null) {
    	$('#goodsIdItemsCnt').val(0);
	} else {
    	$('#goodsIdItemsCnt').val(rowMax);
	}

	if(0 >= rowMax) {
		return true;	// サービス未定
	}
	for(var i=0; i < rowMax ; i++) {
		var goodsId = goodsTable.children[i].children[0].children[0].rows[0].id;
		frm.append('<input type="hidden" id="goodsIdItems" name="goodsIdItems" value="'+ goodsId +'">');

		var groupId = goodsTable.children[i].getElementsByTagName("input").item(0).value;
		frm.append('<input type="hidden" id="groupIdItems" name="groupIdItems" value="'+ groupId +'">');

		var goodsName = goodsTable.children[i].getElementsByTagName("input").item(1).value;
		frm.append('<input type="hidden" id="goodsNameItems" name="goodsNameItems" value="'+ goodsName +'">');
	}

	return true;
}

//カルテ選択
function selectKarte(){
	$("#reservationDispFlg").val(false);
	displaySwitch();
}

//Ajaxレスポンス
function hmma_hmma028_hmma02804Page_ajaxRegistKarte(response) {

	// responseにはAjaxによるレスポンスが格納されています
	if("OK" == response) {
		$("#originalKyaKarte").val($("#kyaKarte").val());
		$("#dispKyaKarte").text($("#kyaKarte").val());

	} else {
		alert("更新に失敗しました。");
	}

	$("#reservationDispFlg").val(true);
	displaySwitch();
}

//予約選択
function selectReservation(){
	if($("#doKarteEditFlg").val() == "true" && $("#kyaKarte").val() != $("#originalKyaKarte").val()) {

		if(window.confirm("内容が編集されています。\n内容を上書きしてよろしいですか？")){

			// 最大文字数チェック
			var charLength = $("#kyaKarte").val().length;
			if(3000 < charLength) {
				alert("カルテの最大文字数を超えています。\n文字数を3000文字以下にしてください。");
				return;
			}

			// Ajax パラメータ設定
			var ajaxParam = {
				"ajaxKarte":$("#kyaKarte").val(),
				"ajaxKokyakuCd":$("#kokyakuCd-100").val()
			};
			// サーバロジックをコール
			Kumu.Ajax.executeTeedaAjax(hmma_hmma028_hmma02804Page_ajaxRegistKarte, ajaxParam);

		} else {
			$("#kyaKarte").val($("#originalKyaKarte").val());
			$("#reservationDispFlg").val(true);
			displaySwitch();
		}
	} else {
		$("#reservationDispFlg").val(true);
		displaySwitch();
	}
}

//画面切替
function displaySwitch(){
	if($("#reservationDispFlg").val() == "true"){
		$("#reservationTitle").css("display","");
		$("#viewReserve").css("display","");

		$("#karteTitle").css("display","none");
		$("#viewKarute").css("display","none");
	}else{
		$("#reservationTitle").css("display","none");
		$("#viewReserve").css("display","none");

		$("#karteTitle").css("display","");
		$("#viewKarute").css("display","");
	}
}


function changeKarte() {
	$("#karteButton").removeClass("kamehameha");
}