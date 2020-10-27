/**
 * 前月分目標をコピーするボタン確認メッセージ
 */
function copyCheck(){
		if(window.confirm("前月分の値をコピーしますか？")){
			//OKが選択された場合
			document.getElementById("doPrevMonthCopy").click();
		}else{
			//キャンセルが選択された場合
		}
}

/**
 * 合計金額表示
 */
function totalSum( objItems,objIndex ) {

	var dateG = objItems;
	var allTotal=0;
	var index = objIndex;
	var body1 = "includeChildBody:hmma02704Form:objItems:";
	var body3 = ":objectivesTotal";

	for(j=0;j<dateG;j++){

		if((document.getElementById(body1 + j +":holidayFlg").value=="false")){
			if((document.getElementById(body1 + j + body3).value)!=""){

				allTotal =
					allTotal +
					parseInt(document.getElementById(body1 + j + body3).value.replace(/,/g,""));
			}
		}
	}

	document.getElementById("totalObjectivesTotal").innerHTML = moneyFormat(allTotal);
	document.getElementById("totalObjectivesTotal-1").value = allTotal;

	document.getElementById("moveAlertFlg").value = true;

	var totalObjectivesTotal = document.getElementById("totalObjectivesTotal").innerHTML.replace(/,/g,"");
	if(totalObjectivesTotal>99999999){
		window.alert("合計金額は100,000,000円未満になるように設定してください。");
		var obj = document.getElementById(body1 + index + body3);
		obj.value = "";
		totalSum( objItems,objIndex );
		setTimeout(function(){obj.focus();},100);
	}
}

/**
 * コースチケット目標合計金額表示
 */
function totalCourseTicketsSum( objItems,objIndex ) {

	var dateG = objItems;
	var allTotal=0;
	var index = objIndex;
	var body1 = "includeChildBody:hmma02704Form:objItems:";
	var body3 = ":courseTicketsObjectivesTotal";

	for(j=0;j<dateG;j++){

		if((document.getElementById(body1 + j +":holidayFlg").value=="false")){
			if((document.getElementById(body1 + j + body3).value)!=""){

				allTotal =
					allTotal +
					parseInt(document.getElementById(body1 + j + body3).value.replace(/,/g,""));
			}
		}
	}

	document.getElementById("totalCourseTicketsTotal").innerHTML = moneyFormat(allTotal);
	document.getElementById("totalCourseTicketsTotal-1").value = allTotal;

	document.getElementById("moveAlertFlg").value = true;

	var totalObjectivesTotal = document.getElementById("totalCourseTicketsTotal").innerHTML.replace(/,/g,"");
	if(totalObjectivesTotal>99999999){
		window.alert("合計金額は100,000,000円未満になるように設定してください。");
		var obj = document.getElementById(body1 + index + body3);
		obj.value = "";
		totalSum( objItems,objIndex );
		setTimeout(function(){obj.focus();},100);
	}
}

/**
 * 売上目標が入力されていた場合、保存を確認してから遷移
 */
function linkSubmitSaveAlert2( btnId ){

	document.getElementById( "objSaveFlag" ).value = false;

	if (document.getElementById('moveAlertFlg').value == "true") {
		if(window.confirm("売上目標が入力されています。保存しますか？")){
			//OKが選択された場合
			document.getElementById( "objSaveFlag" ).value = true;

			checkTotalObjectivesTotal();
		}
	}
	document.getElementById( btnId ).click();
}

/**
 * 保存確認
 */
function saveConfirm2(obj){

	var flg = window.confirm(obj + "を保存します。よろしいですか？");

	if (flg) checkTotalObjectivesTotal();

	return flg;
}

/**
 * 前月分目標をコピーするボタン確認メッセージ
 */
function checkTotalObjectivesTotal(){

	var totalObjectivesTotal = Number(document.getElementById("totalObjectivesTotal-1").value);
	var totalObjectivesTotalBackup = Number(document.getElementById("totalObjectivesTotalBackup").value);

	if (totalObjectivesTotal < totalObjectivesTotalBackup) {
		if(window.confirm("当初入力の月別目標予算を下回っています。\n月別目標を更新しますか？\n\n日別目標のみ更新する場合はキャンセルを選択してください。\nその場合、月別目標金額と日別目標合計金額は一致しなくなります。")){
			//OKが選択された場合
			document.getElementById("updateSomFlag").value = true;
		}else{
			//キャンセルが選択された場合
			document.getElementById("updateSomFlag").value = false;
		}
	}
	if (totalObjectivesTotal > totalObjectivesTotalBackup) {
		if(window.confirm("当初入力の月別目標予算を上回っています。\n月別目標を更新しますか？\n\n日別目標のみ更新する場合はキャンセルを選択してください。\nその場合、月別目標金額と日別目標合計金額は一致しなくなります。")){
			//OKが選択された場合
			document.getElementById("updateSomFlag").value = true;
		}else{
			//キャンセルが選択された場合
			document.getElementById("updateSomFlag").value = false;
		}
	}
}
