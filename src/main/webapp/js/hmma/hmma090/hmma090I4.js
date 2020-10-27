window.onload = function() {


		//編集権限無し
		if ($("#lMServiceFuncEdit").val() != "true") {

			$("textarea").attr("disabled", "true" );

			$("#doUpdateLink").css('display', 'none');

		}

}
