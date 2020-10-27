$(document).ready(function(){

	if (!$('#eventYYYYMM').is(':disabled')) {
		$('#eventYYYYMM').ympicker({
			showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"開始月",
			monthNames: ['1月','2月','3月','4月','5月','6月','7月','8月','9月','10月','11月','12月'],
			monthNamesShort: ['1月','2月','3月','4月','5月','6月','7月','8月','9月','10月','11月','12月'],
			dateFormat: 'yy/mm',
		});
	
	
		$(".group_checkbox").click(function(){
			//チーム入力で対象店舗が選択されていれば、反映ボタン有効
			addEventTeamBtnStatus();
		});
	
		//チーム入力で対象店舗が選択されていれば、反映ボタン有効
		addEventTeamBtnStatus();
	
		//チーム作成 選択タブ
		if ($("#teamTab").val() == "1") {
			$(".groupstab").click();
		} else {
			$(".shopstab").click();
		}
	}

});


var addEventTeamBtnStatus = function(){
	//チーム入力で対象店舗が選択されていれば、反映ボタン有効
	if ($(".group_checkbox:checked").size() > 0) {
		$(".add_event_team").removeClass("disabled");
	} else {

		$(".add_event_team").addClass("disabled");
	}
}

//チームを追加ボタン
var addEventTeam = function(btn){

	if (!$(".add_event_team").hasClass('disabled')) {
		linkSubmit(btn);
	}
}

