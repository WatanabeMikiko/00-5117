//初期化
window.onload = function(){
    $('#processRoundTable').tableDnD({
    	onDragClass:"customDragClass"
    });


		if($("#mdKbn1").is(":checked")) {
			$("#preMdKbn").val("1");
		} else {
			$("#preMdKbn").val("2");
		}
}
function dataSetLinkSubmit() {

	var maxRowLength = $("#processRoundItems tr").length + 1;

	for(var i = 1;i < maxRowLength;i++) {
		$('#processRoundItems tr:nth-child('+i+') td:nth-child(1) input').val(i);
	}

	linkSubmit('doSetValue');

	return true;
}
function changeMoneyDivision() {

	//値に変更が無ければ処理しない
	if($("#mdKbn1").is(":checked")) {
		if ("1" == $("#preMdKbn").val()) {
			return;
		}
	} else {
		if ("2" == $("#preMdKbn").val()) {
			return;
		}
	}

	var moneyId = "input[id^='includeChildBody:hmma02406cForm:processRoundItems:'][id$=':money']";
	var divisionId = "input[id^='includeChildBody:hmma02406cForm:processRoundItems:'][id$=':division']";
	if(confirm("金額分配率がクリアされますがよろしいですか？")){
		if($("#mdKbn1").is(":checked")) {
			$("div[id='inputMoney']").css("display","inline");
			$("div[id='inputDivision']").css("display","none");
		} else {
			$("div[id='inputMoney']").css("display","none");
			$("div[id='inputDivision']").css("display","inline");
		}
		$(moneyId).val("");
		$(divisionId).val("");
	} else {

		//キャンセルしたらラジオを戻す
		if($("#mdKbn1").is(":checked")) {
			if ("2" == $("#preMdKbn").val()) {
				$('#mdKbn2').attr('checked', 'checked');
			}
		} else {
			if ("1" == $("#preMdKbn").val()) {
				$('#mdKbn1').attr('checked', 'checked');
			}
		}
	}

	if($("#mdKbn1").is(":checked")) {
		$("#preMdKbn").val("1");
	} else {
		$("#preMdKbn").val("2");
	}
}

function checkNum(numstr) {
	console.log(numstr);
	if(numstr!=null && isNaN(Number(numstr.value))) {
		alert("数値のみ入力可能です。");
		elem.focus();
	}
}
