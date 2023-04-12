$(document).ready(function(){
	checkOptionGoods()

	if ($("#insuranceFlag").text() == "0") {
		$("#insuranceFlag").text("可");
	} else {
		$("#insuranceFlag").text("不可");
	}

	if ($("#usageFrequency").text() == 0) {
		$("#usageFrequency").text("無制限");
	} else {
		let str = $("#usageFrequency").text();
		$("#usageFrequency").text(str + "回");
	}
});

/**
 * 商品金額一覧ウインドウの呼び出し
 */
var callHmma02616 = function(goodsId, tenpoGroup) {

	var w		=900;
	var h		=480;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	winName =
		window.open('../hmma026/hmma02616.html' +
			'?newwindow=true' +
			'&goodsId=' + goodsId +
			'&schTenpoGroup=' + tenpoGroup,
			winName,features);
	if (window.focus) {
		winName.focus();
	}

}
function checkOptionGoods(){
	
	if ($("#optionCheck").size()==0) return;
	
	var dispStr = "none";
	var dispBol = true

	if(document.getElementById("optionCheck").checked==true){
		dispStr = "";
		dispBol = false;

	}
	document.getElementById("taiouGoodsOpen").style.display = dispStr;
	var Tbe = document.getElementById("taiouGoodsTable");
	Tr = Tbe.getElementsByTagName("tr");
	for(i=0; i<Tr.length; i++){
		Tr[i].style.display = dispStr;
	}
}


