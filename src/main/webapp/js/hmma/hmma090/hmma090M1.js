
$(document).ready(function(){


		//編集権限無し
		if ($("#lMServiceFuncEdit").val() != "true") {

			//$("#edit_div").addClass("non_admin");
			$("input[type='radio']").attr("disabled", "true" );
			$("input[type='checkbox']").attr("disabled", "true" );
			$("input[type='text']").attr("disabled", "true" );
			$("input[type='text']").attr("disabled", "true" );
			$("select").attr("disabled", "true" );

			$("#doUpdateLink").css('display', 'none');

		}

});
