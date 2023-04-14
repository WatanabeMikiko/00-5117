/* ********************************************************************
* EquipmentTimeRow Class
*
* 右側の時間行
* sID = Stuff id, sCate = 商品名, sName = 特定機材名
*
**********************************************************************/
var EquipmentTimeRow = function( sID, sCate, sName, rseDeleteFlag,
		reservationStartTime, reservationEndTime, startTime, endTime, sliderInTDLeft, sliderInTDWidth, salesRoundNo, ctdName, smmftRoundNo, smmfgName ) {
	//Constructor
	this.sID = sID.replace("\.", "-DOT-");
	this.sCate = sCate;
	this.sName = sName;
	this.sliderLeftName = "value"+this.sID+"A";
	this.sliderRightName = "value"+this.sID+"B";

	//今回は使用しないフラグ
	this.rseDeleteFlag = rseDeleteFlag;
	//予約開始時間
	this.reservationStartTime = reservationStartTime;
	//予約終了時間
	this.reservationEndTime = reservationEndTime;
	//予約可能開始日時
	this.startTime = startTime;
	//予約可能終了日時
	this.endTime = endTime;
	//日付の開始位置
	this.sliderInTDLeft = sliderInTDLeft;
	//日付の表示サイズ
	this.sliderInTDWidth = sliderInTDWidth;

	//コースチケット施術回数
	this.salesRoundNo = salesRoundNo;
	//コースチケット施術名称
	this.ctdName = ctdName;
	
	//月額料金チケットの施術回数
	this.smmftRoundNo = smmftRoundNo;
	//月会費チケット施術名
	this.smmfgName = smmfgName;
};

/* *****************************************
* Methods
****************************************** */

EquipmentTimeRow.prototype.addChild = function()
{
	var rseDeleteFlagChecked;
	//「今回は使用しない」フラグ
	if (this.rseDeleteFlag == "true") {
		rseDeleteFlagChecked = "checked";
	} else {
		rseDeleteFlagChecked = "";
	}

	//Create HTML
	this.createdRow ='\
	<tr id="tr' + this.sID + '" class="stuffRow"> \
		<td class="tdStuffInfo borderShadowRight"> \
			<p>' + this.sCate + '&nbsp;</p> \
			';

	//コースチケット施術名称
	if (this.salesRoundNo && this.ctdName) {
		this.createdRow +='<p>' + this.salesRoundNo + ':' + this.ctdName + '&nbsp;</p> \
			';
	}

	//月会費チケット 施術名
	if (this.smmftRoundNo && this.smmfgName) {
		this.createdRow += '<p>' + this.smmftRoundNo + ':' + this.smmfgName + '&nbsp;</p> \
			';
	}

	this.createdRow +=
			'<p class="icoEquipment">' + this.sName + '</p>\
			<hr/>\
			<label><p><input type="checkbox" value="true" id="ch' + this.sID + '"' + rseDeleteFlagChecked + '/>今回は使用しない</p></label>\
		</td>\
		<td class="tdSliderContainer borderShadowRight">\
			<div id="sliderContainer' + this.sID + '" class="sliderContainer">\
				<!-- sliderInTDを動かす。widthは時間の長さに応じて可変 -->\
				<!-- 15min = 26px , 30min = 52px , 60min = 104px -->\
				<div class="sliderInTD" style="left:' + this.sliderInTDLeft + '; width:' + this.sliderInTDWidth + '; "><!-- この場合 7:00~18:00なので、合計11時間 x 104px = 1144px -->\
					<fieldset>\
						<select name="' + this.sliderLeftName + '" id="' + this.sliderLeftName + '" class="kamehameha">' + getSliderSelectOption(this.reservationStartTime) + '</select>\
						<select name="' + this.sliderRightName + '" id="' + this.sliderRightName + '" class="kamehameha">' + getSliderSelectOption(this.reservationEndTime) + '</select>\
					</fieldset>\
				</div>\
			</div>\
		</td>\
	</tr>\
	';

	//Htmlに内容を書き出す
	$("#stuffRow").append(this.createdRow);

	//「今回は使用しない」の場合は時間スライダー非表示
	if ($("#ch"+ this.sID).attr('checked')) {
			$("#sliderContainer"+this.sID).addClass("kamehameha");
	}

	//スライダーを生成
	$("select#"+ this.sliderLeftName +", select#" + this.sliderRightName).selectToUISlider();

	var me = this;
	//「今回は使用しない」のクリック
  $("#ch"+ me.sID ).click(function () {

    	if ($("#ch"+ me.sID).attr('checked')) {
    		//非表示
				$("#sliderContainer"+me.sID).addClass("kamehameha");
    	} else {
    		//表示
				$("#sliderContainer"+me.sID).removeClass("kamehameha");
    	}

	});

}

//スライダーの値を返す。元ねたは画面上部に出ている営業時間
var getSliderSelectOption = function(selectedVal) {

	var ret = "";
	var timely;
	var timelytemsCnt = Number($('#timelytemsCnt').val());
	for (i = 0; i < timelytemsCnt; i++) {
			//00分の値
    	timely = $('#hmma02821Form\\:timelyItems-3\\:' + i + '\\:timely').val();

    	//00分
			ret += getOptionTag(selectedVal, timely, "00");
    	//05分
			ret += getOptionTag(selectedVal, timely, "05");
    	//10分
			ret += getOptionTag(selectedVal, timely, "10");
    	//15分
			ret += getOptionTag(selectedVal, timely, "15");
    	//20分
			ret += getOptionTag(selectedVal, timely, "20");
    	//25分
			ret += getOptionTag(selectedVal, timely, "25");
    	//30分
			ret += getOptionTag(selectedVal, timely, "30");
    	//35分
			ret += getOptionTag(selectedVal, timely, "35");
    	//40分
			ret += getOptionTag(selectedVal, timely, "40");
    	//45分
			ret += getOptionTag(selectedVal, timely, "45");
    	//50分
			ret += getOptionTag(selectedVal, timely, "50");
    	//55分
			ret += getOptionTag(selectedVal, timely, "55");
	}

	//選択できる範囲は営業時間の表示より15分多い
	var lastTime = Number(timely.substring(0, timely.indexOf(":")))+1;
	//00分
		ret += getOptionTag(selectedVal, lastTime + ":00", "00");

	return ret;

}

//selectのoptionタグ
var getOptionTag = function(selectedVal, timely, min) {
	var ret = "";

	if (selectedVal == timely.replace(":00", ":" + min)) {
		ret += '<option value="' + timely.replace(":00", ":" + min) + '" selected="selected">' + timely.replace(":00", ":" + min) + '</option>';
	} else {
		ret += '<option value="' + timely.replace(":00", ":" + min) + '">' + timely.replace(":00", ":" + min) + '</option>';
	}

	return ret;
}
