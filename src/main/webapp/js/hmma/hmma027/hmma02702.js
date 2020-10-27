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
function rowColumnSum( objIndex,soggItems,soggIndex,objItems ) {
	
	var syohinG = soggItems;
	var dateG = objItems;
	var rowIndex = objIndex;
	var columnIndex = soggIndex;
	var rowSumTotal=0;
	var columnSumTotal=0;
	var allTotal=0;
	var body1 = "includeChildBody:hmma02702Form:objItems:";
	var body2 = ":soggItems:";
	var body3 = ":objectivesProceeds";
	
	var body4 = "includeChildBody:hmma02702Form:totalItems:";
	
	for(i=0;i<syohinG;i++){
		
		if((document.getElementById(body1 + rowIndex + body2 + i + body3).value)!=""){
			
			rowSumTotal = 
				rowSumTotal +
				parseInt(document.getElementById(body1 + rowIndex + body2 + i + body3).value.replace(/,/g,""));
		}

	}
	
	for(j=0;j<dateG;j++){
		
		if((document.getElementById(body1 + j +":holidayFlg").value=="false")){
		
			if((document.getElementById(body1 + j + body2 + columnIndex + body3).value)!=""){
			
				columnSumTotal = 
					columnSumTotal +
					parseInt(document.getElementById(body1 + j + body2 + columnIndex + body3).value.replace(/,/g,""));
			}
		}
	}
	document.getElementById(body4 + columnIndex + ":totalObjectivesProceeds-1").value = columnSumTotal;
	
	document.getElementById(body1 + rowIndex + ":objectivesTotal-1").value = rowSumTotal;
	if (rowSumTotal > 0) {
		document.getElementById(body1 + rowIndex + ":objectivesTotal").innerHTML = moneyFormat(rowSumTotal);
		document.getElementsByName("objectivesTotalYen")[rowIndex].style.display = "";
	} else {
		document.getElementById(body1 + rowIndex + ":objectivesTotal").innerHTML = "";
		document.getElementsByName("objectivesTotalYen")[rowIndex].style.display = "none";
	}
	
	if(columnSumTotal > 0) {
		document.getElementById(body4 + columnIndex + ":totalObjectivesProceeds").innerHTML = moneyFormat(columnSumTotal);
		document.getElementsByName("totalObjectivesProceedsYen")[columnIndex].style.display = "";
	} else {
		document.getElementById(body4 + columnIndex + ":totalObjectivesProceeds").innerHTML = "";
		document.getElementsByName("totalObjectivesProceedsYen")[columnIndex].style.display = "none";
	}
	
	for(k=0;k<syohinG;k++){
		
		if((document.getElementById(body4 + k + ":totalObjectivesProceeds").innerHTML)!=""){

			allTotal =
				allTotal +
				parseInt(document.getElementById(body4 + k + ":totalObjectivesProceeds").innerHTML.replace(/,/g,""));
		}
			
	}
	
	document.getElementById("totalObjectivesTotal-1").value = allTotal;
	if (allTotal > 0) {
		document.getElementById("totalObjectivesTotal").innerHTML = moneyFormat(allTotal);
		document.getElementById("totalObjectivesTotalYen").style.display = "";
	} else {
		document.getElementById("totalObjectivesTotal").innerHTML = "";
		document.getElementById("totalObjectivesTotalYen").style.display = "none";
	}
	
	document.getElementById("moveAlertFlg").value = true;
	document.getElementById(body1 + rowIndex + body2 + columnIndex + ":updateFlg").value = true;
	
	var totalObjectivesTotal = document.getElementById("totalObjectivesTotal").innerHTML.replace(/,/g,"");
	if(totalObjectivesTotal>99999999){
		window.alert("合計金額は100,000,000円未満になるように設定してください。");
		var obj = document.getElementById(body1 + rowIndex + body2 + columnIndex + body3);
		obj.value = "";
		rowColumnSum( objIndex,soggItems,soggIndex,objItems );
		setTimeout(function(){obj.focus();},100);
	}

}
