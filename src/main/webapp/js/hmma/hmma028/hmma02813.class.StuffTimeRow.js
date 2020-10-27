/* ********************************************************************
* StuffTimeRow Class
*
* 右側の時間行
* sID = Stuff id, sIcon = icon, sCate = Stuff Category, sName = Stuff Name
*
**********************************************************************/
var StuffTimeRow = function( sID, sIcon, sCate, sName, sMe, nominateFlg, selectedPowerFlg,
		reservationStartTime, reservationEndTime, startTime, endTime, sliderInTDLeft, sliderInTDWidth, itemIdx ) {
	//Constructor
	this.sMe = sMe;
	this.sID = sID.replace("\.", "-DOT-");
	this.sIcon = sIcon.slice(0, sIcon.length-2);
	this.sCate = sCate;
	this.sName = sName;
	this.sliderLeftName = "value"+this.sID+"A";
	this.sliderRightName = "value"+this.sID+"B";

	//顧客施術担当
	this.selectedPowerFlg = selectedPowerFlg;
	//指名
	this.nominateFlg = nominateFlg;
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
	//担当者itemsのインデックス
	this.itemIdx = itemIdx;
};

/* *****************************************
* Methods
****************************************** */

//顧客施術担当の設定
StuffTimeRow.prototype.setSelectedPowerFlg = function(selectedPowerFlg) {
	this.selectedPowerFlg = selectedPowerFlg;
}

//指名の設定
StuffTimeRow.prototype.setNominateFlg = function(nominateFlg) {
	this.nominateFlg = nominateFlg;
}

StuffTimeRow.prototype.addChild = function()
{
	var nominateFlgChecked;
	//指名（nullでもチェック付ける）
	if (this.nominateFlg == "true") {
		nominateFlgChecked = "checked";
	} else {
		nominateFlgChecked = "";
	}

	var selectedPowerFlgChecked;
	//指名（nullでもチェック付ける）
	if (this.selectedPowerFlg == "true") {
		selectedPowerFlgChecked = "checked";
	} else {
		selectedPowerFlgChecked = "";
	}

	//Create HTML
	this.createdRow ='\
	<tr id="tr' + this.sID + '" class="stuffRow"> \
		<td class="tdStuffInfo borderShadowRight"> \
			<p class="stuffClass ' + this.sIcon + '">' + this.sCate + '&nbsp;</p> \
			<h3>' + this.sName + '</h3>\
			<p class="time">' + this.reservationStartTime + '~' + this.reservationEndTime + '</p>\
			<label><p><input type="radio" value="true" name="selectedPowerFlg" id="chp' + this.sID + '"' + selectedPowerFlgChecked + '/>メイン</p></label>\
			<label><p><input type="checkbox" value="true" id="ch' + this.sID + '"' + nominateFlgChecked + '/>指名</p></label>\
		</td>\
		<td class="tdSliderContainer borderShadowRight">\
			<div class="sliderContainer">\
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
		<td class="tdStuffCloseField">\
			<a id="removeChildtr' + this.sID + '">x</a>\
		</td>\
	</tr>\
	';

	//Htmlに内容を書き出す
	$("#stuffRow").append(this.createdRow);

	//スライダーを生成
	$("select#"+ this.sliderLeftName +", select#" + this.sliderRightName).selectToUISlider();

	//削除ボタンを生成
	var me = this;
  	$("#removeChildtr"+ me.sID ).click(function () {

    	//メインスタッフ
    	var chpFlg;
     	if ($("#chp"+me.sID).attr('checked')) {
     		chpFlg = true;
     	} else {
     		chpFlg = false;
     	}

			$("#tr" + me.sID ).remove();
  		me.sMe.sswitch = true;

			//メインスタッフの削除なら先頭スタッフをメインにする
  		if (chpFlg && $('[name=selectedPowerFlg]').length > 0) {
  			document.getElementsByName("selectedPowerFlg")[0].checked = true;
  		}

	});

	//メインのクリック
  $("#chp"+ me.sID ).click(function () {

			$('[name=selectedPowerFlg]').attr('checked', false);
    	$("#chp"+me.sID).attr('checked', true);
    	me.selectedPowerFlg = "true"

	});

}

//スライダーの値を返す。元ねたは画面上部に出ている営業時間
var getSliderSelectOption = function(selectedVal) {

	var ret = "";
	var timely;
	var timelytemsCnt = Number($('#timelytemsCnt').val());
	for (i = 0; i < timelytemsCnt; i++) {
			//00分の値
    	timely = $('#hmma02813Form\\:timelyItems-3\\:' + i + '\\:timely').val();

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
