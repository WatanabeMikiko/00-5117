
$(document).ready(function(){


		//一括 金額の税区分可否（画面表示）
    if ($('#ikkatuDisplayServicePriceFlg').is(':checked')) {
    	$("[name$='ikkatuLmGoodsDispTaxKbn_ope']").removeAttr("disabled");
    	$("[name=ikkatuLmGoodsDispTaxKbn_opeTitle]").removeClass("disabled");
    } else {
    	$("[name$='ikkatuLmGoodsDispTaxKbn_ope']").attr("disabled", "true" );
    	$("[name=ikkatuLmGoodsDispTaxKbn_opeTitle]").addClass("disabled");

			//税区分の初期値
    	$('#ikkatuLmGoodsDispTaxKbn1_ope').val([$('#ikkatuLmGoodsDispTaxKbn').val()]);
    }

		//一括 金額の税区分可否
    $('#ikkatuDisplayServicePriceFlg').change(function(){

    	if ($(this).is(':checked')) {
    		$("[name$='ikkatuLmGoodsDispTaxKbn_ope']").removeAttr("disabled");
    		$("[name=ikkatuLmGoodsDispTaxKbn_opeTitle]").removeClass("disabled");
    	} else {
    		$("[name$='ikkatuLmGoodsDispTaxKbn_ope']").attr("disabled", "true" );
    		$("[name=ikkatuLmGoodsDispTaxKbn_opeTitle]").addClass("disabled");
    	}
    });

		//一括 税区分の値保持
    $("[name$=':ikkatuLmGoodsDispTaxKbn_ope']").change(function(){
    	$("#ikkatuLmGoodsDispTaxKbn").val($(this).val());
    });

		//一括ボタン押下
    $("#ikkatuButton").bind("click",function(){

    	//一括金額が「表示する」なら店舗ごとの「税区分」を有効にする
    	if ($("#ikkatuDisplayServicePriceFlg").is(':checked')) {
    		$("[name$=lmGoodsDispTaxKbn_ope]").removeAttr("disabled");
    		$("[name$=lmGoodsDispTaxKbnTitle_ope]").removeClass("disabled");
    	}

			//一括反映
    	$("[name$='kaiinPageReservationFlag']").val([$('input[name="includeChildBody:hmma090M5Form:ikkatuKaiinPageReservationFlag"]:checked').val()]);
    	$("[name$='displayServicePriceFlg']").val([$('input[name="includeChildBody:hmma090M5Form:ikkatuDisplayServicePriceFlg"]:checked').val()]);
    	$("[name$='lmGoodsDispTaxKbn_ope']").val([$('input[name="includeChildBody:hmma090M5Form:ikkatuLmGoodsDispTaxKbn"]').val()]);
    	$("[name$='lmGoodsDispTaxKbn']").val([$('input[name="includeChildBody:hmma090M5Form:ikkatuLmGoodsDispTaxKbn"]').val()]);
    	$("[name$='displayServiceTimeFlg']").val([$('input[name="includeChildBody:hmma090M5Form:ikkatuDisplayServiceTimeFlg"]:checked').val()]);
    	$("[name$='requiredKokyakuTel']").val([$('input[name="includeChildBody:hmma090M5Form:ikkatuRequiredKokyakuTel"]:checked').val()]);
    	$("[name$='possibleCount']").val([$('input[name="includeChildBody:hmma090M5Form:ikkatuPossibleCount"]').val()]);
    	$("[name$='psmReservationImpossibleOnTime']").val([$('input[name="includeChildBody:hmma090M5Form:ikkatuPsmReservationImpossibleOnTime"]').val()]);
    	$("[name$='cancelLimitTimeHour']").val([$('input[name="includeChildBody:hmma090M5Form:ikkatuCancelLimitTimeHour"]').val()]);
    	$("[name$='mailTenpoNameKbn']").val([$('select[name="includeChildBody:hmma090M5Form:ikkatuMailTenpoNameKbn"]').val()]);
    	$("[name$='autoStaffAssignFlg']").val([$('input[name="includeChildBody:hmma090M5Form:ikkatuAutoStaffAssignFlg"]:checked').val()]);
    	$("[name$='displayHistoryPriceFlg']").val([$('input[name="includeChildBody:hmma090M5Form:ikkatuDisplayHistoryPriceFlg"]:checked').val()]);

    	if ($("#newformDisp").val() == "true") {
			$("[name$='newReservationFormFlgCol']").val([$('input[name="includeChildBody:hmma090M5Form:ikkatuNewReservationFormFlg"]:checked').val()]);
			$("[name$='topLoginFlg']").val([$('input[name="includeChildBody:hmma090M5Form:ikkatuTopLoginFlg"]:checked').val()]);
    	}

    	//一括金額が「表示しない」なら店舗ごとの「税区分」を無効にする
    	if (!$("#ikkatuDisplayServicePriceFlg").is(':checked')) {
    		$("[name$=lmGoodsDispTaxKbn_ope]").attr("disabled", "true" );
    		$("[name$=lmGoodsDispTaxKbnTitle_ope]").addClass("disabled");
    	}

    });


		//店舗ごと 金額の税区分可否
    $("[id$=':displayServicePriceFlg']").change(function(){

    	var lmGoodsDispTaxKbn_ope_name = $(this).attr("name").replace("displayServicePriceFlg", "lmGoodsDispTaxKbn_ope");
    	var lmGoodsDispTaxKbnTitle_ope_name = $(this).attr("name").replace("displayServicePriceFlg", "lmGoodsDispTaxKbnTitle_ope");

    	if ($(this).is(':checked')) {
    		$('input[name="'+lmGoodsDispTaxKbn_ope_name+'"]').removeAttr("disabled");
    		$('input[name="'+lmGoodsDispTaxKbnTitle_ope_name+'"]').removeClass("disabled");
    	} else {
    		$('input[name="'+lmGoodsDispTaxKbn_ope_name+'"]').attr("disabled", "true" );
    		$('input[name="'+lmGoodsDispTaxKbnTitle_ope_name+'"]').addClass("disabled");
    	}
    });

		//店舗ごと 税区分の値保持
    $("[name$=':lmGoodsDispTaxKbn_ope']").change(function(){
    	var lmGoodsDispTaxKbn_name = $(this).attr("name").replace("lmGoodsDispTaxKbn_ope", "lmGoodsDispTaxKbn");
    	$('input[name="'+lmGoodsDispTaxKbn_name+'"]').val($(this).val());
    });

		//編集権限無し
		if ($("#lMServiceFuncEdit").val() != "true") {

			$("#edit_div").addClass("non_admin");
			$("input[type='radio']").attr("disabled", "true" );
			$("input[type='checkbox']").attr("disabled", "true" );
			$("input[type='text']").attr("disabled", "true" );
			$("input[type='text']").attr("disabled", "true" );
			$("select").attr("disabled", "true" );

			$("#isIkkatuAble").css('display', 'none');
			$("#doUpdateLink").css('display', 'none');

		}

});
