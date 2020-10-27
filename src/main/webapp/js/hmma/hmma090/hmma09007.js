$(document).ready(function(){

	//編集権限無し
	if ($("#lMServiceFuncEdit").val() != "true") {

		$(".delete_func").css('display', 'none');
		$("input[type='text']").attr("disabled", "true" );
	}

});
