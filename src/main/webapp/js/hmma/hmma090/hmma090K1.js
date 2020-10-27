$(document).ready(function(){

	$("#ksrsKyaAddCdRequired").change(function(){
		if($(this).prop("checked")){
			$("#ksrsKyaAddress1Required").prop("disabled", false);
			$("#ksrsKyaAddress1Required + label").removeClass("disabled");
		}else{
			$("#ksrsKyaAddress1Required").prop("checked", false);
			$("#ksrsKyaAddress1Required").prop("disabled", true);
			$("#ksrsKyaAddress1Required + label").addClass("disabled");
		}
		$("#ksrsKyaAddress1Required").change();
	});

	$("#ksrsKyaAddress1Required").change(function(){
		if($(this).prop("checked")){
			if(!$("#ksrsKyaAddCdRequired").prop("checked")){
				$(this).prop("checked", false);
			}
			$("#ksrsKyaAddress2Required").prop("disabled", false);
			$("#ksrsKyaAddress2Required + label").removeClass("disabled");
		}else{
			$("#ksrsKyaAddress2Required").prop("checked", false);
			$("#ksrsKyaAddress2Required").prop("disabled", true);
			$("#ksrsKyaAddress2Required + label").addClass("disabled");
		}
		$("#ksrsKyaAddress2Required").change();
	});

	$("#ksrsKyaAddress2Required").change(function(){
		if($(this).prop("checked")){
			if(!$("#ksrsKyaAddress1Required").prop("checked")){
				$(this).prop("checked", false);
			}
			$("#ksrsKyaAddress3Required").prop("disabled", false);
			$("#ksrsKyaAddress3Required + label").removeClass("disabled");
		}else{
			$("#ksrsKyaAddress3Required").prop("checked", false);
			$("#ksrsKyaAddress3Required").prop("disabled", true);
			$("#ksrsKyaAddress3Required + label").addClass("disabled");
		}
		$("#ksrsKyaAddress3Required").change();
	});

	$("#ksrsKyaAddress3Required").change(function(){
		if($(this).prop("checked")){
			if(!$("#ksrsKyaAddress2Required").prop("checked")){
				$(this).prop("checked", false);
			}
		}
	});

	$("#ksrsKyaAddCdRequired").change();

});
