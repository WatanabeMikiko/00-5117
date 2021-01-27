function linkDiscountTicketDelRow( discountTicketDtoIndex ){
 	var str1 = "includeChildBody:hmma09102Form:discountTicketDtoItems:";
 	var index=discountTicketDtoIndex;

 	document.getElementById(str1+index+":doDelete").click();
}

//　新規追加部 割引内容(割引区分)ラジオボタン切り替え時の項目制御
function changeDiscountTicketKbn(){
	if(document.getElementById("discountTicketKbn1ForIns").checked){
		document.getElementById("discountTicketPriceForIns").disabled = false;
		document.getElementById("discountTicketPercentForIns").disabled = true;
		document.getElementById("discountTicketPercentForIns").value = null;

	}else if(document.getElementById("discountTicketKbn2ForIns").checked){
		document.getElementById("discountTicketPriceForIns").disabled = true;
		document.getElementById("discountTicketPriceForIns").value = null;
		document.getElementById("discountTicketPercentForIns").disabled = false;
	}else{
		document.getElementById("discountTicketPriceForIns").disabled = true;
		document.getElementById("discountTicketPriceForIns").value = null;
		document.getElementById("discountTicketPercentForIns").disabled = true;
		document.getElementById("discountTicketPercentForIns").value = null;
	}
}

//　新規追加部 割引内容(割引範囲)セレクトボタン切り替え時の項目制御
function changeDiscountTicketSyu(){
	if (document.getElementById("discountTicketSyuForIns").value == "2") {
		document.getElementById("discountTicketUsePointForIns").disabled = true;
		document.getElementById("discountTicketUsePointForIns").value = null;
	} else {
		document.getElementById("discountTicketUsePointForIns").disabled = false;
	}
}
