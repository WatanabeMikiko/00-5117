
window.onload = function() {
		//確認用ＰＤＦ表示フラグがtrueの時、falseを設定しＰＤＦの表示
		if(document.getElementById("pdfViewFlg").value == 'true'){
			document.getElementById("pdfViewFlg").value = 'false';
			window.open("hmma09047.html");
		}

		if($('#isTaxIncluded').val() =="true"){

			$('#taxIncluded').attr('checked',true);

		}else{
			$('#taxExcluded').attr('checked',true);
		}

		$('input[type=radio][name=taxInclusion]').change(function() {
			$('#isTaxIncluded').val(this.value);
		});
}
