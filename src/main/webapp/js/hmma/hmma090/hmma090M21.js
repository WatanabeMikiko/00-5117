
$(document).ready(function(){

	//編集権限無し
	if ($("#lMServiceFuncEdit").val() != "true") {

		$("#edit_div").addClass("non_admin");
		$("input[type='checkbox']").attr("disabled", "true" );
		$("input[type='radio']").attr("disabled", "true" );
		$("input[type='text']").attr("disabled", "true" );
		$("input[type='file']").attr("disabled", "true" );
		$("input[type='submit']").attr('display', 'true');
		$("textarea").attr("disabled", "true" );

		$("#doOnceFinishSaveLink").css('display', 'none');
		$("#doMainImageUpLoadDisplay").css('display', 'none');
		$("#doEyecatchImageUpLoadLink").css('display', 'none');
		$("#doSubImgDeleteLink").css('display', 'none');
		$("#doMainImageDeleteLink").css('display', 'none');

	}
  });

function mapPreview(){
	$("#mapPreview").html($(syoukaiMapUrl).val());
	location.href="#modal04";
}