/* ********************************************************************
* Stuff Class
*
* 左のスタッフリストのボタン
* sID = Stuff id, sIcon = icon, sCate = Stuff Category, sName = Stuff Name
*
**********************************************************************/
var Stuff = function( sID, sIcon, sCate, sName, nominateFlg, selectedPowerFlg,
 			reservationStartTime, reservationEndTime, startTime, endTime, sliderInTDLeft, sliderInTDWidth, itemIdx ) {
	//Constructor
	this.sswitch = true;			//追加したかのスイッチ trueで追加できる状態
	this.sID = sID.replace("\.", "-DOT-");
	this.sIcon = sIcon;
	this.sCate = sCate;			//職種
	this.sName = sName;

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

	//Create HTML
	this.createdRow = '\
	<tr>\
		<td class="nowrap">\
			<div id="stuffBtn' + this.sID  + '" class="' + this.sIcon  + '">\
				<p class="stuffClass">' + this.sCate  + '&nbsp;</p>\
				<h3>' + this.sName  + '</h3>\
			</div>\
		</td>\
	</tr>\
	';

	//Htmlに内容を書き出す
	$("#stuffList").append(this.createdRow);

	var me = this;

	//クリックイベントを生成
  $("#stuffBtn"+this.sID).click(function () {
  	if ( me.sswitch ) {

			me.stuffTimeRow.setNominateFlg($("#reservationNominateFlg").val());

    	//一人目の追加ならば、このスタッフがメインスタッフになる
    	if ($('[name=selectedPowerFlg]').length == 0) {
				me.stuffTimeRow.setSelectedPowerFlg("true");
    	} else {
				me.stuffTimeRow.setSelectedPowerFlg("false");
    	}

			//予約時間入力項目の生成
    	me.stuffTimeRow.addChild();

    	//横スクロール位置復元
    	var move = ($("#reserveNote").width() - $("#reserveContainer").width());
    	if(move > 0){
    		var dispLeft = Math.round($("#scrollReserveNoteValue").val() * move / 1000);
    		$("#stuffRow .sliderInTD").css("left", "-" + dispLeft + "px");
    	}else{
    		$("#stuffRow .sliderInTD").css("left", "0px");
    	}

		}
  	me.sswitch = false;
	});

	//右側の時間行を内部生成
	this.stuffTimeRow = new StuffTimeRow( this.sID,this.sIcon,this.sCate,this.sName, this, this.nominateFlg, this.selectedPowerFlg,
					this.reservationStartTime, this.reservationEndTime, this.startTime, this.endTime, this.sliderInTDLeft, this.sliderInTDWidth, this.itemIdx );
};

//予約時間入力項目の生成（onclickで実行するものと同じ）
Stuff.prototype.createReservationInput = function() {

	this.stuffTimeRow.addChild();

	//横スクロール位置復元
	var move = ($("#reserveNote").width() - $("#reserveContainer").width());
	if(move > 0){
		var dispLeft = Math.round($("#scrollReserveNoteValue").val() * move / 1000);
		$("#stuffRow .sliderInTD").css("left", "-" + dispLeft + "px");
	}else{
		$("#stuffRow .sliderInTD").css("left", "0px");
	}

	this.sswitch = false;
}
