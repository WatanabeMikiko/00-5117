
$("#ikkatuButton").ready(function(){
	$("#ikkatuButton").bind("click",function(){

		//自動発行
		$("#posSystemManageItems").find("select[name$=receiptKbn]").val([$("input:radio[name=ikkatuReceiptChangeKbn]:checked").val()]);
		//出力タイプ
		if ($("input:radio[name=ikkatu_receipt_output_type]:checked")[0]) {
			$("#posSystemManageItems").find("select[name$=psmReceiptOutputType]").val([$("input:radio[name=ikkatu_receipt_output_type]:checked").val()]);
		}

	});
});

