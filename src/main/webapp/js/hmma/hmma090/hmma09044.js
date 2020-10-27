/**
 *	テキストの初期化
 */
var clickSystemHakoukigen = function(myRadio) {
	

	//システム無期限のとき入力項目が空欄になり選択不可能
	if (myRadio.value != 1) {
		document.getElementById('psmPointUseTermFrom').value = "";
		document.getElementById('psmPointUseTermFrom').disabled = true;
	}else{
		document.getElementById('psmPointUseTermFrom').disabled = false;
	}
	
	if (myRadio.value != 1){
		document.getElementById('psmPointUseTermTo').value = "";		document.getElementById('psmPointUseTermTo').disabled = true;
	}else{
		document.getElementById('psmPointUseTermTo').disabled = false;
	}
	
	
}



