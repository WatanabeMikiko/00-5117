
$("#ikkatuButton").ready(function(){
	$("#ikkatuButton").bind("click",function(){

		//自動発行
		$("#posSystemManageItems").find("select[name$=psmReceiptNameKbn]").val([$("input:radio[name=ikkatuPsmReceiptNameKbn]:checked").val()]);

	});
});

