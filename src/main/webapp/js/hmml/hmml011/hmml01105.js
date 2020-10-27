$(document).ready(function(){
	$("#kyaTelInputArea").val($("#kyaTel1").val());
	$("#kyaMTelInputArea").val($("#kyaMTel1").val());
});

function setInputItems(){
	$("#kyaTel1").val($("#kyaTelInputArea").val());
	$("#kyaMTel1").val($("#kyaMTelInputArea").val());
}
