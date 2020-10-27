//カレンダー
$(document).ready(function(){


	//編集権限無し
	if ($("#lMServiceFuncEdit").val() != "true") {

		$("#touroku_div").css('display', 'none');
		$(".delete_func").css('display', 'none');

	}


});

