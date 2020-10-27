
// jQuery拡張(propメソッドがなかったので、必要な機能を有したpropを追加。)
$.fn.prop = function(name, value) {
	if (value == null) {
		return $(this).attr(name) != null && $(this).attr(name) != "";
	}
	if (value == true) {
		$(this).attr(name, "true");
	}
	else {
		$(this).removeAttr(name);
	}
	return $(this);
}

//シフトパターン追加画面
$(document).ready(function() {

	// submit時のdisabled未送信対策（onsubmitは効かないのでonclickで設定）
	$("input[type=submit]").click(function() {
		var form = $(this).closest("form");
		$("input[type=text][disabled], select[disabled]").each(function() {
			var h = $(this).clone().prop("disabled", false).hide().get(0).outerHTML;
			form.append(h);
		});
		$("input[type=radio][disabled]:checked, input[type=checkbox][disabled]:checked").each(function() {
			var h = $(this).clone().prop("disabled", false).prop("checked", true).hide().get(0).outerHTML;
			form.append(h);
		});
	});

	settingJqueryYmPicker();

	// 日付指定 or 特定曜日設定 切替
  $('input[name=includeChildBody:hmma090B0Form:daySetting]:radio').change(function() {
		linkSubmit('doChangeHuhDayWeekFlg');
  });

  //設定方法（日付指定 or 特定曜日設定）の変更により入力項目の可否を切り替える
  changeHuhDayWeekFlg();

	$("[name=hmma090B0Form:maisyu]").change(function() {
		if ($("[name=hmma090B0Form:maisyu]").prop("checked")) {
			$("#dai1, #dai2, #dai3, #dai4, #dai5, #dai6").prop("checked", false);
		}
		//setDisplay();
	});

	$("#dai1, #dai2, #dai3, #dai4, #dai5, #dai6").change(function() {
		var checkedCnt = $("#dai1:checked, #dai2:checked, #dai3:checked, #dai4:checked, #dai5:checked, #dai6:checked").size();
		if (checkedCnt > 0) {
			$("[name=hmma090B0Form:maisyu]").prop("checked", false);
		}
		else {
			$("[name=hmma090B0Form:maisyu]").prop("checked", true);
		}
		//setDisplay();
	});

	//setDisplay();


	//ダイアログ（設定済みの日付が選択されてます）
	openHmma09086ShiftPatternDialog('hmma090B0');


});

function settingJqueryYmPicker() {

    $('#startDate').datepicker({
    		showOn: 'button',
    			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
    			buttonImageOnly: true,
    			buttonText:"開始日付",
    			dateFormat: 'yy/mm/dd',
    			showMonthAfterYear: true,
    			dayNamesMin:['日','月','火','水','木','金','土'],
    			monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月']
    });
    $('#endDate').datepicker({
    		showOn: 'button',
    			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
    			buttonImageOnly: true,
    			buttonText:"終了日付",
    			dateFormat: 'yy/mm/dd',
    			showMonthAfterYear: true,
    			dayNamesMin:['日','月','火','水','木','金','土'],
    			monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月']
    });

}

function addClick(){
	if (confirm("追加してよろしいですか？")) {
		$("#doInsert").click();
	}
}

//毎週ラジオのクリア
function clearMaisyu() {

	$("input[name=includeChildBody:hmma090B0Form:maisyu]:radio").val(['false']);

}

//第1-6のクリア
function clearWeekNum() {

	$("#dai1").attr("checked",false);
	$("#dai2").attr("checked",false);
	$("#dai3").attr("checked",false);
	$("#dai4").attr("checked",false);
	$("#dai5").attr("checked",false);
	$("#dai6").attr("checked",false);
}

//設定方法（日付指定 or 特定曜日設定）の変更により入力項目の可否を切り替える
function changeHuhDayWeekFlg() {

		//日付指定
  	if ($('input[name=includeChildBody:hmma090B0Form:daySetting]:checked').val() === 'true') {

    	$("#startDate").attr('disabled', 'disabled');
    	$("#startDate").addClass("disabled");
			$("#startDate").datepicker( "option", "showOn", "off");
    	$("#endDate").attr('disabled', 'disabled');
    	$("#endDate").addClass("disabled");
			$("#endDate").datepicker( "option", "showOn", "off");
    	$("#label-startEndDateSpan").addClass("disabled");

    	$("#nichiyou").attr('disabled', 'disabled');
    	$("#nichiyou").addClass("disabled");
    	$("#label-nichiyou").addClass("disabled");

    	$("#getsuyou").attr('disabled', 'disabled');
    	$("#getsuyou").addClass("disabled");
    	$("#label-getsuyou").addClass("disabled");

    	$("#kayou").attr('disabled', 'disabled');
    	$("#kayou").addClass("disabled");
    	$("#label-kayou").addClass("disabled");

    	$("#suiyou").attr('disabled', 'disabled');
    	$("#suiyou").addClass("disabled");
    	$("#label-suiyou").addClass("disabled");

    	$("#mokuyou").attr('disabled', 'disabled');
    	$("#mokuyou").addClass("disabled");
    	$("#label-mokuyou").addClass("disabled");

    	$("#kinyou").attr('disabled', 'disabled');
    	$("#kinyou").addClass("disabled");
    	$("#label-kinyou").addClass("disabled");

    	$("#doyou").attr('disabled', 'disabled');
    	$("#doyou").addClass("disabled");
    	$("#label-doyou").addClass("disabled");

    	$("input[name=includeChildBody:hmma090B0Form:maisyu]:radio").attr('disabled', 'disabled');
    	$("input[name=includeChildBody:hmma090B0Form:maisyu]:radio").addClass("disabled");
    	$("#label-maisyu").addClass("disabled");

    	$("#dai1").attr('disabled', 'disabled');
    	$("#dai1").addClass("disabled");
    	$("#label-dai1").addClass("disabled");

    	$("#dai2").attr('disabled', 'disabled');
    	$("#dai2").addClass("disabled");
    	$("#label-dai2").addClass("disabled");

    	$("#dai3").attr('disabled', 'disabled');
    	$("#dai3").addClass("disabled");
    	$("#label-dai3").addClass("disabled");

    	$("#dai4").attr('disabled', 'disabled');
    	$("#dai4").addClass("disabled");
    	$("#label-dai4").addClass("disabled");

    	$("#dai5").attr('disabled', 'disabled');
    	$("#dai5").addClass("disabled");
    	$("#label-dai5").addClass("disabled");

    	$("#dai6").attr('disabled', 'disabled');
    	$("#dai6").addClass("disabled");
    	$("#label-dai6").addClass("disabled");


    } else {
   	//特定曜日設定

    	$("#startDate").removeAttr('disabled');
			$("#startDate").removeClass("disabled");
			$("#startDate").datepicker( "option", "showOn","button");
    	$("#endDate").removeAttr('disabled');
			$("#endDate").removeClass("disabled");
			$("#endDate").datepicker( "option", "showOn","button");
    	$("#label-startEndDateSpan").removeClass("disabled");

    	$("#nichiyou").removeAttr('disabled');
			$("#nichiyou").removeClass("disabled");
			$("#label-nichiyou").removeClass("disabled");

    	$("#getsuyou").removeAttr('disabled');
			$("#getsuyou").removeClass("disabled");
			$("#label-getsuyou").removeClass("disabled");

    	$("#kayou").removeAttr('disabled');
			$("#kayou").removeClass("disabled");
			$("#label-kayou").removeClass("disabled");

    	$("#suiyou").removeAttr('disabled');
			$("#suiyou").removeClass("disabled");
			$("#label-suiyou").removeClass("disabled");

    	$("#mokuyou").removeAttr('disabled');
			$("#mokuyou").removeClass("disabled");
			$("#label-mokuyou").removeClass("disabled");

    	$("#kinyou").removeAttr('disabled');
			$("#kinyou").removeClass("disabled");
			$("#label-kinyou").removeClass("disabled");

    	$("#doyou").removeAttr('disabled');
			$("#doyou").removeClass("disabled");
			$("#label-doyou").removeClass("disabled");

    	$("input[name=includeChildBody:hmma090B0Form:maisyu]:radio").removeAttr('disabled');
			$("input[name=includeChildBody:hmma090B0Form:maisyu]:radio").removeClass("disabled");
			$("#label-maisyu").removeClass("disabled");

    	$("#dai1").removeAttr('disabled');
			$("#dai1").removeClass("disabled");
			$("#label-dai1").removeClass("disabled");

    	$("#dai2").removeAttr('disabled');
			$("#dai2").removeClass("disabled");
			$("#label-dai2").removeClass("disabled");

    	$("#dai3").removeAttr('disabled');
			$("#dai3").removeClass("disabled");
			$("#label-dai3").removeClass("disabled");

    	$("#dai4").removeAttr('disabled');
			$("#dai4").removeClass("disabled");
			$("#label-dai4").removeClass("disabled");

    	$("#dai5").removeAttr('disabled');
			$("#dai5").removeClass("disabled");
			$("#label-dai5").removeClass("disabled");

    	$("#dai6").removeAttr('disabled');
			$("#dai6").removeClass("disabled");
			$("#label-dai6").removeClass("disabled");
    }
}

/**
 * シフトパターン追加ダイアログ起動
 * @param target
 */
function openHmma09086ShiftPatternDialog(invoker){

	if($("#overwriteCheckFlg").val() == "true"){

		html = '<a id="close" style="display:none;">close</a><iframe width="400px" height="220px" src="../hmma090/hmma09086Dialog10.html?invoker=' + invoker + '" frameborder="0" />';
		$("#delModal").html( html );

		// 店舗グループ選択モーダル設定
		$('#delModal').lightbox_me({
			centered		: true,
			overlaySpeed	: 0,
			lightboxSpeed	: 0,
			closeSelector	: "#close",
			closeClick		: false
		});
	}
}


/**
 * シフトパターン追加ダイアログcallback関数
 */
function callBackShiftPatternDialog(authUserId) {

	linkSubmit( "doInsert" );
	closeTodoModal();
	parent.$('#close').click();
}

