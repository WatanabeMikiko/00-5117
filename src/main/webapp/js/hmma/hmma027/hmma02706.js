

/**
 * 前月分目標をコピーするボタン確認メッセージ
 */
function copyCheck(){
		if(window.confirm("前年分の値をコピーしますか？")){
			//OKが選択された場合
			document.getElementById("doPrevYearCopy").click();
		}else{
			//キャンセルが選択された場合
		}
}

/**
 * 合計金額表示
 */
function totalSum( objItems,objIndex ) {
	
	var dateG = objItems;
	var index = objIndex;
	var allTotal=0;
	var body1 = "includeChildBody:hmma02706Form:objItems:";
	var body3 = ":objectivesTotal";
		
	for(j=0;j<dateG;j++){
		
			if((document.getElementById(body1 + j + body3).value)!=""){
			
				allTotal = 
					allTotal +
					parseInt(document.getElementById(body1 + j + body3).value.replace(/,/g,""));
			}
	}

	document.getElementById("totalObjectivesTotal").innerHTML = moneyFormat(allTotal);
	document.getElementById("totalObjectivesTotal-1").value = allTotal;
	
	document.getElementById("moveAlertFlg").value = true;
}

/**
 * 合計金額表示(担当者別)
 */
function totalSumHaUser( objItems,somsIndex ) {
	
	var dateG = objItems;
	var index = somsIndex;
	var allTotal=0;
	var body1 = "includeChildBody:hmma02706Form:objItems:";
	var body2 = ":salesObjectivesMonthlyStaffItems:";
	var body3 = ":objectivesProceeds";
	var body4 = "includeChildBody:hmma02706Form:totalObjectivesTotalHaUserItems:";
	var body5 = ":objectivesProceeds-1"
		
	for(j=0;j<dateG;j++){
		
			if((document.getElementById(body1 + j + body2 + index + body3).value)!=""){
			
				allTotal = 
					allTotal +
					parseInt(document.getElementById(body1 + j + body2 + index + body3).value.replace(/,/g,""));
			}
	}

	document.getElementById(body4 + index + body5).innerHTML = moneyFormat(allTotal);
	document.getElementById("moveAlertFlg").value = true;
}
