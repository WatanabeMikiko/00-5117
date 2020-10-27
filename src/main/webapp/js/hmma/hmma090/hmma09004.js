
$(document).ready(function(){

	//期限切れ間近のお知らせの可否（追加用）
    $('#memberRankLimitFlgIns').change(function(){
    	disabledmemberRankNoticeDayIns($(this));
    });

	//期限切れ間近のお知らせの可否（追加用）
    $("[id$=':memberRankLimitFlg']").change(function(){
    	disabledmemberRankNoticeDay($(this));
    });


    //期限切れ間近のお知らせの可否（追加用）初期表示
    disabledmemberRankNoticeDayIns($('#memberRankLimitFlgIns'));

	//期限切れ間近のお知らせの可否（一覧用）初期表示
	$("[id$=':memberRankLimitFlg']").each(function(i){
    	disabledmemberRankNoticeDay($(this));
	});


	//編集権限無し
	if ($("#lMServiceFuncEdit").val() != "true") {

		$("#edit_div").addClass("non_admin");
		$("input[type='radio']").attr("disabled", "true" );
		$("input[type='checkbox']").attr("disabled", "true" );
		$("input[type='text']").attr("disabled", "true" );
		$("input[type='text']").attr("disabled", "true" );
		$("select").attr("disabled", "true" );

		$("#rank_insert").css('display', 'none');
		$("#doUpdateLink").css('display', 'none');

	}


});

//期限切れ間近のお知らせの可否（追加用）
function disabledmemberRankNoticeDayIns(obj){

	if (obj.is(':checked')) {
		$("[name$='memberRankNoticeDayIns']").removeAttr("disabled");
		$("[name=memberRankNoticeDayIns_title]").removeClass("disabled");
	} else {
		$("[name$='memberRankNoticeDayIns']").attr("disabled", "true" );
		$("[name=memberRankNoticeDayIns_title]").addClass("disabled");
		$("[name$='memberRankNoticeDayIns']").val("");
	}
}

//期限切れ間近のお知らせの可否（一覧用）
function disabledmemberRankNoticeDay(obj){

	var memberRankNoticeDay_name = obj.attr("name").replace("memberRankLimitFlg", "memberRankNoticeDay");
	var memberRankNoticeDay_title_name = obj.attr("name").replace("memberRankLimitFlg", "memberRankNoticeDay_title");

	if (obj.is(':checked')) {
		$('input[name="'+memberRankNoticeDay_name+'"]').removeAttr("disabled");
		$('input[name="'+memberRankNoticeDay_name+'"]').removeClass("disabled");
		$('input[name="'+memberRankNoticeDay_title_name+'"]').removeClass("disabled");
	} else {
		$('input[name="'+memberRankNoticeDay_name+'"]').attr("disabled", "true" );
		$('input[name="'+memberRankNoticeDay_name+'"]').addClass("disabled");
		$('input[name="'+memberRankNoticeDay_title_name+'"]').addClass("disabled");
		$('input[name="'+memberRankNoticeDay_name+'"]').val("");
	}
}