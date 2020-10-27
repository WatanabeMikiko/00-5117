
$(document).ready(function(){
	$("#kyaMailAddressInputArea").val($("#kyaMailAddress").val());

	$("#kyaMailAddressInputArea").keyup(function(){
		if($(this).val() == ""){
			$("#makKbnRequired").css("display","none");
		}else{
			$("#makKbnRequired").css("display","inline");
		}
	});

	$("#kyaMailAddressInputArea").keyup();

});

function setInputItems(){
	$("#kyaMailAddress").val($("#kyaMailAddressInputArea").val());
}
