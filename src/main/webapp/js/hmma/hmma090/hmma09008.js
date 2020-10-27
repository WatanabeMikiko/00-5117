window.onload = function() {


		//編集権限無し
		if ($("#lMServiceFuncEdit").val() != "true") {

			$("textarea").attr("disabled", "true" );

			$("#doUpdateLink").css('display', 'none');

			$("input[type='text']").attr("disabled", "true" );
			$("input[type='radio']").attr("disabled", "true" );
			$("input[type='checkbox']").attr("disabled", "true" );
			$("select").attr("disabled", "true" );

			$(".delete_func").css('display', 'none');
		}

}
