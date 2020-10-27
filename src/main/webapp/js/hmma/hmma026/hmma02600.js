window.onload = function() {
	if($("#isTenpo").text() == ""){
		return ;
	}
	//自動マーケティング期間を入力用から登録用にコピー
	document.getElementById("psmAutoMarketingPFromForReg").value = document.getElementById("psmAutoMarketingPFrom").value;
	document.getElementById("psmAutoMarketingPToForReg").value = document.getElementById("psmAutoMarketingPTo").value;

}
