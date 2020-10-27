/**
 *
 */
$(document).ready(

	function () {

		// yui calendar初期設定
		yuiCalendar();

		// full calendar初期設定
		fullCalendar();

		// 各イベントの関連付け
		settingEvent();

		// スケジュールリストのスーパーテーブル化
//		superScheduleTable();

		$("#textTodo").css({"width":$("#textInfo").innerWidth()});

		if($("#todoDisp").css("display") != "none"){
			$("#todoTable").css({"height":$("#todoTable").innerHeight() + $("#rightT").innerHeight() - $("#leftTable").innerHeight()});
		}else{
			$("#todoAllTable").css({"height":$("#todoAllTable").innerHeight() + $("#rightT").innerHeight() - $("#leftTable").innerHeight()});
		}

		$("#calAddHeight").css({"height": $("#rightT").innerHeight()-$("#aaa").innerHeight()});
	}
);

/**
 * 登録
 */
function newScheduleEntry (strDate,endDate,strTime,endTime,title ,category,alertKbn,actionKbn ,loop,meetingPerson,meetingKokyakuCd,todoInfo){

	if(document.getElementById("changeCalendar").value == "month" ) {

		document.getElementById("today").value = clearTime(new Date());
	}
	// ToDo登録フラグ
	$("#eventToDoFlg").val(todoInfo);
	// 全日フラグ
	$("#allDay").val( $("#allDayFlg").attr("checked"));
	// 開始日付
	$("#eventStartDate").val(strDate);
	// 終了日付
	$("#eventEndDate").val(endDate);
	// 開始時間
	if(strTime != "--:--"){
		$("#eventStart").val(strTime);
	}else{
		$("#eventStart").val("00:00");
	}
	// 終了時間
	if(endTime != "--:--"){
		$("#eventEnd").val(endTime);
	}else{
		$("#eventEnd").val("01:00");
	}
	// 内容
	$("#eventTitle").val(title);
	// カテゴリー
	$("#eventCategory").val(category);
	// アラート区分
	document.getElementById("eventAlertKbn").value = alertKbn;
	// 行動区分
	document.getElementById("eventActionKbn").value = actionKbn;
	// 繰り返し
	if(loop == ""){
		$("#loop").val(0);
	}else{
		$("#loop").val(loop);
	}
	// 会う人
	$("#eventMeetingKokyakuCd").val( meetingKokyakuCd );

	if(meetingPerson != ""){
		if(meetingPerson != "[object Object]"){
			$("#eventMeetingPerson").val(meetingPerson);
		}else{
			$("#eventMeetingPerson").val("");
		}
	}
	// 登録ボタンクリック
	$("#doInsertSchedule").click();
}

/**
 * 更新
 */
function updateSchedule(id,strDate,endDate,strTime,endTime,title ,category,alertKbn,actionKbn ,meetingKokyakuCd,meetingPerson,unityCd,allDay,loop){

	if(document.getElementById("changeCalendar").value == "month" ) {
		document.getElementById("today").value = clearTime(new Date());
	}
	// 全日フラグ
	if(allDay != null){
		if(allDay == true){
			$("#allDay").val("true");
		}else{
			$("#allDay").val("false");
		}
	}
	if(allDay == null ){
		$("#allDay").val( $("#allDayFlg").attr("checked"));
	}
	// 開始日付
	$("#eventStartDate").val(strDate);
	// 終了日付
	$("#eventEndDate").val(endDate);
	// 開始日付
	if(strTime != "--:--"){
		$("#eventStart").val(strTime);
	}else{
		$("#eventStart").val("00:00");
	}
	// 終了日付
	if(endTime != "--:--"){
		$("#eventEnd").val(endTime);
	}else{
		$("#eventEnd").val("01:00");
	}
	// 繰り返しの変更があるか
	if( loop != $("#loopDefo").val() ){
		// 変更有
		$("#loopChangeFlg").val(true);
		if(loop == ""){
			$("#loop").val(0);
		}else{
			$("#loop").val(loop);
			$("#eventUnityCd").val(unityCd);
			$("input[name=unityKbn]").attr({"checked":"true"});
		}
	}else{
		// 変更なし
		$("#loopChangeFlg").val(false);
		// 繰り返し
		if(loop == ""){
			$("#loop").val(0);
		}else{
			$("#loop").val(loop);
			$("#eventUnityCd").val(unityCd);
			$("input[name=unityKbn]").attr({"checked":"true"});
		}
	}
	// 内容
	$("#eventTitle").val(title);
	// カテゴリー
	$("#eventCategory").val(category);
	// アラート区分
	document.getElementById("eventAlertKbn").value = alertKbn;
	// 行動区分
	document.getElementById("eventActionKbn").value = actionKbn;
	// スケジュールID
	$("#eventId").val(id);
	// 会う人
	document.getElementById("eventMeetingKokyakuCd").value = meetingKokyakuCd;
	if(meetingPerson != ""){
		if(meetingPerson != "[object Object]"){
			$("#eventMeetingPerson").val(meetingPerson);
		}else{
			$("#eventMeetingPerson").val("");
		}
	}
	// 関連イベント
	if( $("input[name=unityKbn]").attr("checked")){
		$("#eventUnityCd").val(unityCd);
	}else{
		$("#eventUnityCd").val(null);
	}
	// 更新ボタンクリック
	$("#doUpdateSchedule").click();
}


/**
 * イベントの変更・削除処理
 */
function change(event){
	// カテゴリーの選択
	document.getElementById("category").value = event.category;
	if(event.allDay){
		$("#allDayFlg").attr("checked","true");
	}
	// 全日フラグのチェックで
	allDayCheck();
	// ToDo登録チェックを非表示
	$("#toDoInfo").css("display","none");

	//ダイアログ表示
	var $dialogContent = $("#event_edit_container");
	$("#unit").css("display","inline");
	var year = (navigator.userAgent.indexOf("MSIE") != -1) == false ? event.start.getYear() + 1900 : event.start.getYear();
	var date = year + "/" + (event.start.getMonth()+1) + "/" + event.start.getDate();
	var endY = (navigator.userAgent.indexOf("MSIE") != -1) == false ? event.end.getYear() + 1900 : event.end.getYear();
	var dateEnd = endY + "/" + (event.end.getMonth()+1) + "/" + event.end.getDate();
	$dialogContent.find("input[name='schStartDate']").val(date);
	$dialogContent.find("input[name='schEndDate']").val(dateEnd);

	if(event.alertKbn ==true){
		$("input[name='alertKbn']").attr({checked:"checked"});
	}else{
		$("input[name='alertKbn']").attr({checked:""});
	}
	$("#title").text(event.title);

	if(event.meetingKokyakuCd != ""){
		$("#schMeetingKbnInput").val("1");
		$("#schMeetingPersonSelected").val(event.kyaName);
		$("#schMeetingPersonSelected").css("display","inline");
		$("#schMeetingKokyakuSelectCd").val(event.meetingKokyakuCd);
	}
	if(event.meetingPerson != "" ){
		$("#schMeetingKbnInput").val("2");
		$("#schMeetingPersonInput").val(event.meetingPerson);
		$("#schMeetingPersonInput").css("display","inline");
	}

	$("#allDayFlg").click(function(){
		allDayCheck();
	});
	// ダイアログ表示（モダル型）
	dialog($dialogContent,event)
}


/**
 * 登録処理
 */
function newEvent(event){

	// 日付入力ピッカー
	settingJqueryDatePicker();

	var sMin = event.getMinutes();
	if(sMin<10){
		sMin = "0" + event.getMinutes();
	}

	$("#title").val("");
	$("#schStaHourInput").val("--");
	$("#schStaMinuteInput").val("--");
	$("#schEndHourInput").val("--");
	$("#schEndMinuteInput").val("--");
	$("#allDayFlg").attr({checked:""});
	allDayCheck();
	combo();

	var strTime = event.getHours() + ":" + sMin;
	var endTime = ((sMin + 15) == 60 ? event.getHours() + 1 : event.getHours()) + ":" + ((sMin + 15) == 60 ? "00" :(new Number(sMin + 15)) );
	var year = (navigator.userAgent.indexOf("MSIE") != -1) == false ? event.getYear() + 1900 : event.getYear();
	var date = year + "/" + (event.getMonth()+1) + "/" + event.getDate();
 	var $dialogContent = $("#event_edit_container");

	$("#unit").css("display","none");

	$("#allDayFlg").click(function(){
		allDayCheck();
	});

	$("#toDoInfo").css("display","inline");

	$dialogContent.find("input[name='schStartDate']").val(date);
	$dialogContent.find("input[name='schEndDate']").val(date);

	var meetingPerson = $dialogContent.find("input[name='schMeetingPersonSelected']");

	var meetingKokyakuCd = null ;

	$dialogContent.dialog({
	  title: "新規登録",
	  close: function() {
			cancelEvent();
	  	$dialogContent.dialog("destroy");
	    $dialogContent.hide();
    },
	  buttons: {
	  	"キャンセル" : function() {
				$dialogContent.dialog("close");
	    },
	    "登録" : function() {
				var titleField = $("#title");
				var alertKbnField = $("input[name='alertKbn']").attr("checked");
				var actionField = $("select#actionKbn").val();
				var strHour = $("input.dhx_combo_input").get(0).value
					+ ":"
					+ $("input.dhx_combo_input").get(1).value;
				var endHour = $("input.dhx_combo_input").get(2).value
					+ ":"
					+ $("input.dhx_combo_input").get(3).value;

				var strDate = 	$dialogContent.find("input[name='schStartDate']").val();
				var endDate = 	$dialogContent.find("input[name='schEndDate']").val();

				if( $("#schMeetingPersonSelected").css("display") == "none") {
					if( $("#schMeetingPersonInput").val() != "[object Object]"){
						meetingPerson = $("#schMeetingPersonInput").val();
					}else{
						 meetingPerson = "";
					}
				}else{
					if( $("#schMeetingPersonSelected").val() != "[object Object]"){
						meetingKokyakuCd = $("#schMeetingKokyakuSelectCd").val();
					}else{
						meetingKokyakuCd = "";
					}
				}
				var loop = document.getElementById("loopKbn").value;

				var todoInfo = $("input[name='cheToDo']").attr("checked");
				// エラー判断
				var erros;
				erros = erro(strDate,endDate,titleField);
				if(erros != false){
					//inseert文
					newScheduleEntry(
						strDate,
						endDate,
						strHour,
						endHour,
						titleField.val(),
						document.getElementById("category").value,
						alertKbnField,
						actionField,
						loop ,
						meetingPerson,
						meetingKokyakuCd,
						todoInfo);
					$dialogContent.dialog("close");
				}
	  	}
		}
	}).show();

}

/**
 * 日付選択時処理
 * args："yyyy,MM,dd"
 */
function checkDate( type, args, obj ) {
	// 該当日付のToDoリストを取得
	if($("#isScheduleListFlg").text() == ""){
		selectDate(args);
	}
	if($("#isNotScheduleListFlg").text() == ""){
		selectFullDate(args);
	}

	return;
}

/**
 *
 */
function yuiCalendar(){
	var dateRange = {
		pagedate:document.getElementById("selMonth").value,
		selected:document.getElementById("selDate").value,
		maxdate:document.getElementById("selMaxDate").value};
	var calObj = new YAHOO.widget.Calendar("calObj","calendarContainer", dateRange);

	// 「月」「曜日」ラベルを日本語表示にする
	calObj.cfg.setProperty("MONTHS_SHORT", ["1月", "2月", "3月", "4月", "5月", "6月", "7月", "8月", "9月", "10月", "11月", "12月"]);
	calObj.cfg.setProperty("MONTHS_LONG", ["1月", "2月", "3月", "4月", "5月", "6月", "7月", "8月", "9月", "10月", "11月", "12月"]);
	calObj.cfg.setProperty("WEEKDAYS_1CHAR", ["日", "月", "火", "水", "木", "金", "土"]);
	calObj.cfg.setProperty("WEEKDAYS_SHORT", ["日", "月", "火", "水", "木", "金", "土"]);
	calObj.cfg.setProperty("WEEKDAYS_MEDIUM",["日", "月", "火", "水", "木", "金", "土"]);
	calObj.cfg.setProperty("WEEKDAYS_LONG", ["日曜日", "月曜日", "火曜日", "水曜日", "木曜日", "金曜日", "土曜日"]);
	// 「年/月」ラベルを日本語表示にする
	calObj.cfg.setProperty("MY_LABEL_YEAR_POSITION", 1);
	calObj.cfg.setProperty("MY_LABEL_MONTH_POSITION", 2);
	calObj.cfg.setProperty("MY_LABEL_YEAR_SUFFIX", "年");
	calObj.cfg.setProperty("MY_LABEL_MONTH_SUFFIX", "");
	 // 日付のフォーマットを 'yyyy/mm/dd' 'yyyy/mm' にする
	calObj.cfg.setProperty("MY_YEAR_POSITION", 1);
	calObj.cfg.setProperty("MY_MONTH_POSITION", 2);
	calObj.cfg.setProperty("MDY_YEAR_POSITION", 1);
	calObj.cfg.setProperty("MDY_MONTH_POSITION", 2);
	calObj.cfg.setProperty("MDY_DAY_POSITION", 3);

	// 日付選択時のイベントをイベントハンドラと関連付け
	calObj.selectEvent.subscribe( checkDate, calObj, true );

	// 描画
	calObj.render();
}

/**
 * fullカレンダー表示
 */
function fullCalendar(){
	/**
	 * スケジュール
	 */
	var items = new Array();

	var cnt = 0;
	var listCount = document.getElementById('listCount').value;
	for(var i = 0; i < listCount;i++){
		// 表示フラグがtrueのときスケジュール表示
		if( $("input[name='includeChildBody:hmma05200Form:resItems:" + i + ":schCategoryDispFlg']").val() !=null ){
			if( $("input[name='includeChildBody:hmma05200Form:resItems:" + i + ":schCategoryDispFlg']").val() == 'true'){
				var flg = document.getElementById('includeChildBody:hmma05200Form:resItems:' + i + ':allDayFlg').value;
				if(flg == "false"){
					flg = "";
				}
				items[cnt] =
					{
					"id":new Number(
										document.getElementById('includeChildBody:hmma05200Form:resItems:' + i + ':schScheduleCd').value),
      				"start":new Date(
      									document.getElementById('includeChildBody:hmma05200Form:resItems:' + i + ':schStartDate').value + " " +
										document.getElementById('includeChildBody:hmma05200Form:resItems:' + i + ':schStartTimeStr').value),
	    			"end":new Date(
	    								document.getElementById('includeChildBody:hmma05200Form:resItems:' + i + ':schEndDate').value + " " +
										document.getElementById('includeChildBody:hmma05200Form:resItems:' + i + ':schEndTimeStr').value),
					"title":			document.getElementById('includeChildBody:hmma05200Form:resItems:' + i + ':schText').value,
					"category": 		document.getElementById('includeChildBody:hmma05200Form:resItems:' + i + ':categoryCd').value,
					"color":			document.getElementById('includeChildBody:hmma05200Form:resItems:' + i + ':schCategoryColor').value,
					"alertKbn":			document.getElementById('includeChildBody:hmma05200Form:resItems:' + i + ':schAlertKbn').value,
					"actionKbn":		document.getElementById('includeChildBody:hmma05200Form:resItems:' + i + ':schActionKbn').value,
					"meetingKokyakuCd": document.getElementById('includeChildBody:hmma05200Form:resItems:' + i + ':schMeetingKokyakuCd').value,
					"meetingPerson":	document.getElementById('includeChildBody:hmma05200Form:resItems:' + i + ':schMeetingPerson').value,
					"kyaName":			document.getElementById('includeChildBody:hmma05200Form:resItems:' + i + ':kyaName').value,
					"unityCd":			document.getElementById('includeChildBody:hmma05200Form:resItems:' + i + ':schUnityCd').value,
					"otherUserFlg":		document.getElementById('includeChildBody:hmma05200Form:resItems:' + i + ':otherUserFlg').value,
					allDay:flg
				};
				cnt++;
			}
		}
	}
	$("#calendar").fullCalendar({
		//初期表示
		defaultView: document.getElementById("changeCalendar").value,
		firstDay: document.getElementById("sswStartWeek").value,
		// イベントクリック時
		eventClick: function(event) {
			// イベント内容変更メソッド（更新・削除）
			change(event);
			return false;
		},
		header: {
			left: "prev,next today",
			center: "title",
			right: "month,agendaWeek,agendaDay"
		},
		editable: true,
		eventMove:function(event){alert("!");return false;},
		events:items,

		daysCnt:document.getElementById("daysCnt").value
	});
}

/**
 * 選択日付以降の予定をリスト表示
 */
function selectDate(args){

	document.getElementById("today").value = args;

	document.getElementById("doRelodeSchedule").click();
}

/**
 * 今日から選択日付までの日数を求めてカレンダーを選択日付の日表示にする。
 */
function selectFullDate(args){

	document.getElementById("changeCalendar").value = "agendaDay";

	document.getElementById("today").value = args;

	var date = new Date(document.getElementById("today").value.replace(",","/").replace(",","/"));

	var minTime = 86400000;//一日（ミリ秒）

	var daysCnt = (date - clearTime(new Date()) ) / minTime;

	document.getElementById("daysCnt").value = daysCnt;

	document.getElementById("listSelected").value = true;

	$("#doRelodeSchedule").click();
}


/**
 * 時間を０時にする
 */
function clearTime(d) {
	d.setHours(0);
	d.setMinutes(0);
	d.setSeconds(0);
	d.setMilliseconds(0);
	return d;
}


/**
 * 各イベントの関連付け
 */
function settingEvent() {


	// 会う人入力区分コンボボックスのchangeイベント
	$('#schMeetingKbnInput').change(
		function() {

			var selValue = $('#schMeetingKbnInput').val();

			if( 1 == selValue ) {

				if( navigator.appName == "Microsoft Internet Explorer" || navigator.userAgent.indexOf( "MSIE" ) != -1 ) {
					var ret = showModalDialog('./hmma05207.html', '', 'dialogHeight:840px;dialogWidth:1040px');
				} else {
					showModalDialog('./hmma05207.html', '', 'dialogHeight:840px;dialogWidth:1040px');
					var ret = window.returnValue;
					window.returnValue = null;
				}

				if(ret != null){
					var strs = ret.split(',');

					$('#schMeetingKokyakuSelectCd').val( strs[0] );
					$('#schMeetingPersonSelected').val( strs[1] );
					$('#schMeetingPersonSelected').css( "display", "" );
					$('#schMeetingPersonInput').css( "display", "none" );
				}
			} else if( 2 == selValue ) {
				$('#schMeetingPersonInput').val( "" );
				$('#schMeetingPersonInput').css( "display", "" );
				$('#schMeetingPersonSelected').css( "display", "none" );

			} else {

				$('#schMeetingPersonInput').css( "display", "none" );
				$('#schMeetingPersonSelected').css( "display", "none" );
			}
		}
	)
	$('#loopKbn').change(
		function(){
			if($('#loopKbn').val() != ""){
				if($('#loopKbn').val() != "4"){
					$('#mesDispYear').css( "display" ,"none");
					$('#mesDisp').css( "display" ,"");
				}else{
					$('#mesDispYear').css( "display" ,"");
					$('#mesDisp').css( "display" ,"none");
				}
			}else{
				$('#mesDispYear').css( "display" ,"none");
				$('#mesDisp').css( "display" ,"none");
			}

		}
	)
}


/**
 * 日付時刻の入力オブジェクトの設定
 */
function settingJqueryDatePicker() {

	// 日付入力Datepickerの設定
  $('#startDate').datepicker({
	  	showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"開始日付",
      dateFormat: 'yy/mm/dd',
      showMonthAfterYear: true,
      monthNames: ['年１月', '年２月', '年３月', '年４月', '年５月', '年６月', '年７月', '年８月', '年９月', '年１０月', '年１１月', '年１２月']
  });
  $('#endDate').datepicker({
		  showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"終了日付",
			dateFormat: 'yy/mm/dd',
      showMonthAfterYear: true,
      monthNames: ['年１月', '年２月', '年３月', '年４月', '年５月', '年６月', '年７月', '年８月', '年９月', '年１０月', '年１１月', '年１２月']
  });
}


/**
 * コンボボックスのイベント
 */
function combo(event){
	// 変更のときは時間を先頭に追加
	if(null != event){
		var stHouer = event.start.getHours();
		if(stHouer < 10)			stHouer = "0" + stHouer;
		var stMin = event.start.getMinutes();
		if(stMin < 10)			stMin = "0" + stMin;
		var edHouer = event.end.getHours();
		if(edHouer < 10)			edHouer = "0" + edHouer;
		var edMin = event.end.getMinutes();
		if(edMin < 10)			edMin = "0" + edMin;
		// 先頭に追加
		$('#schStaHourInput').prepend(0,$('<option>').attr({ value: stHouer }).text( stHouer ));
		$('#schStaMinuteInput').prepend(0,$('<option>').attr({ value: stMin }).text( stMin ));
		$('#schEndHourInput').prepend(0,$('<option>').attr({ value: edHouer }).text( edHouer ));
		$('#schEndMinuteInput').prepend(0,$('<option>').attr({ value: edMin }).text( edMin ));

		$('#schStaHourInput').val( stHouer );
		$('#schStaMinuteInput').val( stMin );
		$('#schEndHourInput').val( edHouer );
		$('#schEndMinuteInput').val( edMin );
	}
	// 時間入力コンボボックスの設定
	// コンボボックスに変換
	window.dhx_globalImgPath="../../../img/jquery/dhtmlxCombo/";
	dhtmlXComboFromSelect("schStaHourInput");
	dhtmlXComboFromSelect("schStaMinuteInput");
	dhtmlXComboFromSelect("schEndHourInput");
	dhtmlXComboFromSelect("schEndMinuteInput");
	// テキストボックスからフォーカスが離れたときイベント
	$(".dhx_combo_input").blur(
		function(){
			var strHour = $("input.dhx_combo_input").get(0).value;
			var strMin = $("input.dhx_combo_input").get(1).value;
			var endHour = $("input.dhx_combo_input").get(2).value;
			var endMin = $("input.dhx_combo_input").get(3).value;

			blurEvent(strHour,strMin,endHour,endMin);
		}
	);
	// リストをクリックしたときイベント
	$(".dhx_combo_list").click(

		function(){
			if( $("input.dhx_combo_input").get(0) == null) {
				return;
			}
			var strHour = $("input.dhx_combo_input").get(0).value;
			var strMin = $("input.dhx_combo_input").get(1).value;
			var endHour = $("input.dhx_combo_input").get(2).value;
			var endMin = $("input.dhx_combo_input").get(3).value;

			blurEvent(strHour,strMin,endHour,endMin);
		}
	);
}


/**
 * カレンダー内ボタンクリック時イベント
 */
function clickButton(buttonName ){

	$("#listSelected").val("false");

	//次ボタン押したとき
	if(buttonName == "next"){

		var num = new Number( $("#daysCnt").val());
		$("#daysCnt").val( num + new Number( 1 ));
		$("#listSelected").val("true");
		$("#doRelodeSchedule").click();
	}
	//前ボタン押したとき
	if(buttonName == "prev"){

		$("#daysCnt").val( $("#daysCnt").val() - 1);
		$("#listSelected").val("true");
		$("#doRelodeSchedule").click();
	}
	//今日ボタン押したとき
	if(buttonName == "today"){

		$("#daysCnt").val(0);
		$("#listSelected").val("true");
		$("#doRelodeSchedule").click();
	}
	//週ボタン押したとき
	if(buttonName == "agendaWeek" ){

		$("#changeCalendar").val("agendaWeek");
		$("#daysCnt").val( 0);
		$("#doRelodeScheduleChangeCal").click();
	}
	//日ボタン押したとき
	if(buttonName == "agendaDay" ){

		$("#changeCalendar").val("agendaDay");
		$("#daysCnt").val(0);
		$("#doRelodeScheduleChangeCal").click();
	}
	//月ボタン押したとき
	if(buttonName == "month" ){

		$("#changeCalendar").val("month");
		$("#daysCnt").val( 0 );
		$("#doRelodeScheduleChangeCal").click();
	}

}
/**
 * 開始時間が終了時間より小さい場合、終了日付に一日プラスする
 */
function blurEvent(strHour,strMin,endHour,endMin){

	if(strHour != "--"){

		if(endHour == "--" ){

			var end = new Number(strHour) + 1;
			if(end >= new Number( 24 ) ){
				end = end - new Number(24);
				var date = new Date($("#endDate").val());
				var year =  (navigator.userAgent.indexOf("MSIE") != -1) == false ? date.getYear() + 1900 : date.getYear();
				date = year +"/"+ (date.getMonth()+1) +"/"+(date.getDate() + 1);
//				$("#endDate").val(date);
			}
			if(end < 10 )	end = "0" + end;

			if(strMin == "--" ){

				if(endMin == "--" ){

					$("input.dhx_combo_input").get(1).value = "00";
					$("input.dhx_combo_input").get(2).value = end ;
					$("input.dhx_combo_input").get(3).value = "00";
				}
			}
		}
	}
	if(strMin != "--"){

		if(endMin == "--"){

			if(endHour == "--" ){

				if(strHour == "--" ){

					$("input.dhx_combo_input").get(0).value = "00";
					$("input.dhx_combo_input").get(2).value = "01";
					$("input.dhx_combo_input").get(3).value = strMin;
				}
			}
		}
	}
	if(endHour != "--"){

		if(strHour == "--"){

			var str = new Number(endHour) - 1;
			if(str >= 24){

				str = str - 24;
			}
			if(str < 10 ){

				str = "0" + str;
			}
			if(endMin == "--" ){

				if(strMin == "--" ){

					$("input.dhx_combo_input").get(0).value = str ;
					$("input.dhx_combo_input").get(1).value = "00";
					$("input.dhx_combo_input").get(3).value = "00";
				}
			}
		}
	}
	if(endMin != "--"){

		if(strMin == "--"){

			if(endHour == "--" ){

				if(strHour == "--" ){

					$("input.dhx_combo_input").get(0).value = "00";
					$("input.dhx_combo_input").get(1).value = endMin;
					$("input.dhx_combo_input").get(2).value = "01";
				}
			}
		}
	}

	if(strHour != "--" && endHour != "--"){

		var strT = strHour + strMin;
		var endT = endHour + endMin;

		if(strT > endT || strT == endT ){

			var fullDate = new Date(new Date( $("#endDate").val()).getTime() + 86400000);
			var date = fullDate.getFullYear() + "/" + ( fullDate.getMonth() + 1 ) + "/" + fullDate.getDate();
			var minTime = new Date( $("#startDate").val()).getTime()
			var timeSa = fullDate.getTime() - minTime  ;
			if(timeSa == 86400000){

//				$("#endDate").val(date);
			}
		}
	}

}

/**
 * 時間入力項目を出すか判断
 */
function allDayCheck(){
	if( $("#allDayFlg").attr("checked")){

		$("#strTime").css("display","none");
		$("#endTime").css("display","none");
	}else{

		$("#strTime").css("display","inline");
		$("#endTime").css("display","inline");
	}
}
/**
 *
 */
function clickDoHmma05205 (num){
	document.getElementById("includeChildBody:hmma05200Form:scheduleCategoryItems:" + num + ":doHmma05205").click();
}

/**
 * エラーチェックメソッド
 */
function erro(strDate,endDate,titleField){
	var erros = true;
	var t0 = $("input.dhx_combo_input").get(0);		// 開始時間(時)
	var t1 = $("input.dhx_combo_input").get(1);		// 開始時間(分)
	var t2 = $("input.dhx_combo_input").get(2);		// 終了時間(時)
	var t3 = $("input.dhx_combo_input").get(3);		// 終了時間(分)

	var staDay = strDate.split("/");
	var endDay = endDate.split("/");

	strDate = staDay[0] + "/" + (new Number(staDay[1]) < 10 ? "0" +new Number(staDay[1]) :new Number(staDay[1]) )+ "/" + (new Number(staDay[2]) < 10 ? "0" +new Number(staDay[2]) :new Number(staDay[2]) );
	endDate = endDay[0] + "/" + (new Number(endDay[1]) < 10 ? "0" +new Number(endDay[1]) :new Number(endDay[1]) )+ "/" + (new Number(endDay[2]) < 10 ? "0" +new Number(endDay[2]) :new Number(endDay[2]) );
	// 同日で時間が同じ時エラー
	if(strDate == endDate){
		if(t0.value >= t2.value ){
			if((new Number(t3.value) - new Number(t1.value)) < new Number(1)){
				erros = false;
				$("#endTimeErros").html("[時間]開始時間は終了時間より後の時間を指定してください。");
				return erros;
			}
		}
	}

	// 内容の必須チェック
	if(hm_validator_required(titleField.val())==false){

		erros = false;
		$("#titleErros").html("値を入力してください(内容)");

		// 内容の文字数チェック
	}else if(hm_validator_length(titleField.text(),2000) == false){

		erros = false;
		$("#titleErros").html("[内容]入力できる文字数（2,000文字）を超えています。");
	}

	// 開始日付の必須チェック
	if(hm_validator_required( strDate ) == false){

		erros = false;
		$("#startDateErros").html("値を入力してください(開始日付)");
	}else{

		if(datecheck(strDate) == false){

			erros = false;
			$("#startDateErros").html("開始日付：値(" + strDate + ")は日付に変換できません。");
		}else{

			$("#startDateErros").text("");
		}
	}

	// 終了日付の必須チェック
	if(hm_validator_required( endDate ) == false){

		erros = false;
		$("#endDateErros").html("値を入力してください(終了日付)");
	}else{
		if(datecheck(endDate) == false){

			erros = false;
			$("#endDateErros").html("終了日付：値(" + endDate + ")は日付に変換できません。");
		}else{

			$("#endDateErros").text("");
		}
	}

	// 日付の大小チェック
	if(new Date(strDate) > new Date(endDate)){

		erros = false;
		$("#endDateErros").html("日付：開始日付が終了日付より後になっています。");
	}

	// 全日フラグがチェックされていない時、時間のエラーチェック
	if( $("#allDayFlg").attr("checked") == false){

		if( t0.value == "--"){

			erros = false;
			$("#startTimeErros").html("値を入力してください(開始時間)");
		}else{

			if( t1.value == "--"){

				erros = false;
				$("#startTimeErros").html("値を入力してください(開始時間)");
			}else{
				if(hm_validator_isNumeric(t0.value)==false){
					erros = false;
					$("#startTimeErros").html("開始時間(時)：値(" + t0.value + ")は時間に変換できません。");
				}else{
					if(hm_validator_isNumeric(t1.value)==false){

						erros = false;
						$("#startTimeErros").html("開始時間(分)：値(" + t1.value + ")は時間に変換できません。");
					}else{
						if(hm_validator_isNumericSize(t0.value,0,24) == false){

							erros = false;
							$("#startTimeErros").html("開始時間(時)：値(" + t0.value + ")は0～24までです。");
						}else{
							if(hm_validator_isNumericSize(t1.value,0,60) == false){

								erros = false;
								$("#startTimeErros").html("開始時間(分)：値(" + t1.value + ")は0～60までです。");
							}else{
								$("#startTimeErros").text("");

							}
						}
					}
				}
			}
		}

		if( t2.value == "--"){

			erros = false;
			$("#endTimeErros").html("値を入力してください(終了時間)");
		}else{

			if( t3.value == "--"){

				erros = false;
				$("#endTimeErros").html("値を入力してください(終了時間)");
			}else{
				if(hm_validator_isNumeric(t2.value)==false){

					erros = false;
					$("#endTimeErros").html("終了時間(時)：値(" + t2.value + ")は時間に変換できません。");
				}else{
					if(hm_validator_isNumeric(t3.value)==false){

						erros = false;
						$("#endTimeErros").html("終了時間(分)：値(" + t3.value + ")は時間に変換できません。");
					}else{
						if(hm_validator_isNumericSize(t2.value,0,24) == false){

							erros = false;
							$("#endTimeErros").html("終了時間(時)：値(" + t2.value + ")は0～24までです。");
						}else{
							if(hm_validator_isNumericSize(t3.value,0,60) == false){

								erros = false;
								$("#endTimeErros").html("終了時間(分)：値(" + t3.value + ")は0～60までです。");
							}else{
								$("#endTimeErros").text("");
							}
						}
					}
				}
			}
		}
	}
	// カテゴリーのエラーチェック
	if( hm_validator_required( $("#category").val() ) == false ){
		erros = false;
		$("#categoryErros").html("カテゴリーを登録してください。");
	}else{
		$("#categoryErros").text("");
	}

	// 会う人(入力)の文字数チェック
	if( hm_validator_length( $("#schMeetingPersonInput").val() , 100 ) == false){
		erros = false;
		$("#meetingErros").html("[会う人]入力できる文字数（100文字）を超えています。");
	}else{
		$("#meetingErros").text("");
	}
	return erros;
}

/**
 * 他人フラグがtrueのときスケジュールの変更ができないように、
 * ダイアログの表示を編集不可にする。
 */
function otherFlg(flg){
	if(flg == "true" ){
		$("#startDate").attr( {disabled:"true" });
		$("#endDate").attr( {disabled:"true" });
		$("#schStaHourInput").attr( {disabled:"true" });
		$("#schStaMinuteInput").attr( {disabled:"true" });
		$("#schEndHourInput").attr( {disabled:"true" });
		$("#schEndMinuteInput").attr( {disabled:"true" });
		$("#title").attr( {disabled:"true" });
		$("#actionKbn").attr( {disabled:"true" });
		$("#category").attr( {disabled:"true" });
		$("#schMeetingKbnInput").attr( {disabled:"true" });
		$("#schMeetingPersonInput").attr( {disabled:"true" });
		$("input[name='unityKbn']").attr( {disabled:"true" });
		$("#loopKbn").attr( {disabled:"true" });
		$("#allDayFlg").attr( {disabled:"true" });
		$("input[name='alertKbn']").attr( {disabled:"true" });
	}
}
/**
 * 他人フラグがfalseのときスケジュールの変更ができるように、
 * ダイアログの表示を編集可にする。
 */
function myFlg(flg){
	if(flg == "false" ){
		$("#startDate").attr( {disabled:"" });
		$("#endDate").attr( {disabled:"" });
		$("#title").attr( {disabled:"" });
		$("#actionKbn").attr( {disabled:"" });
		$("#category").attr( {disabled:"" });
		$("#schMeetingKbnInput").attr( {disabled:"" });
		$("#schMeetingPersonInput").attr( {disabled:"" });
		$("input[name='unityKbn']").attr( {disabled:"" });
		$("#loopKbn").attr( {disabled:"" });
		$("#allDayFlg").attr( {disabled:"" });
		$("input[name='alertKbn']").attr( {disabled:"" });
	}
}

 /**
  * ダイアログの表示（変更）
  */
function dialog($dialogContent,event){

	// 他人フラグがfalseのとき編集可能
	if(event.otherUserFlg != "true"){

		// セレクトをコンボボックスに変換
		combo(event);

		// 日付入力ピッカー
		settingJqueryDatePicker();

		// ダイアログの編集不可解除
		myFlg(event.otherUserFlg);

		loopValSelect(event.unityCd);


		var titleField;
		// ダイアログを表示
		$dialogContent.dialog({
	    title: "選択 - " + event.title,
	    close: function() {
	      $dialogContent.dialog("destroy");
	    	$dialogContent.hide();
				cancelEvent();
	    },
	    buttons: {
	      "キャンセル" : function() {			// なにもせずにダイアログを閉じる
	    	cancelEvent();
	      	$dialogContent.dialog("close");
      },
	      "削除" : function() {

	        //DBからイベント削除
	        if( $("input[name=unityKbn]").attr("checked")){
	        	$("#eventUnityCd").val(event.unityCd)
	        }else{
	        	$("#eventId").val( event.id );
	        }

	        // カレンダーの日付設定
	   			if( $("#changeCalendar").val() == "month" ) {
						$("#today").val( clearTime(new Date()));
					}

					// ダイアログを閉じる
	      	$dialogContent.dialog("close");

	      	// 削除ボタンクリック
	      	$("#doDeleteSchedule").click();
	      },
	      "変更" : function() {

	      	// 開始時間
					var strHour = $("input.dhx_combo_input").get(0).value
						+ ":"
						+ $("input.dhx_combo_input").get(1).value;

					// 終了時間
					var endHour = $("input.dhx_combo_input").get(2).value
						+ ":"
						+ $("input.dhx_combo_input").get(3).value;
					// 内容
					titleField = $("#title");

					// 開始日付
					var strDate = 	$dialogContent.find("input[name='schStartDate']").val();

					// 終了日付
					var endDate = 	$dialogContent.find("input[name='schEndDate']").val();

					// 会う人
					var meetingPerson = $dialogContent.find("input[name='schMeetingPersonSelected']").val(event.meetingPerson);
					var meetingKokyakuCd = $dialogContent.find("input[name='schMeetingPersonInput']");
					// 会う人区分
					if( $("#schMeetingPersonSelected").css("display") == "none") {

						if( $("#schMeetingPersonInput").val() != "[object Object]"){

							if( $("#schMeetingPersonInput").val() != ""){

								meetingPerson = $("#schMeetingPersonInput").val();
							}
						}else{

							 meetingPerson = "";
						}
						meetingKokyakuCd = "";
					}else{

						if( $("#schMeetingKokyakuSelectCd").val() != "[object Object]"){

							meetingKokyakuCd = $("#schMeetingKokyakuSelectCd").val();
						}else{

							meetingKokyakuCd = "";
						}
					}
					// 繰り返し区分
					var loop = document.getElementById("loopKbn").value;

					// アラート区分
					var alertKbnField = $("input[name='alertKbn']").attr("checked");

					// 行動区分
					var actionField = $dialogContent.find("select[name='actionKbn']");

					// エラー判断
					var erros;
					erros = erro(strDate,endDate,titleField);

					// エラーがなければダイアログを閉じて更新
					if(erros != false){
						$("#eventTitle").val(titleField.val());
						$dialogContent.dialog("close");
						//アップデート文
						updateSchedule(
								event.id,
								strDate,
								endDate,
								strHour,
								endHour,
								$("#eventTitle").val(),
								$("#category").val(),
								alertKbnField,
								actionField.text(),
								meetingKokyakuCd,
								meetingPerson,
								event.unityCd,
								null,
								loop);
					}
	      		}
	  		}
		}).show();

	// 他人フラグがtrueのときは編集不可＆ボタンはキャンセルだけ表示。
	}else{
		// ダイアログ編集不可
		otherFlg(event.otherUserFlg);
		var stHouer = event.start.getHours();
		if(stHouer < 10)			stHouer = "0" + stHouer;
		var stMin = event.start.getMinutes();
		if(stMin < 10)			stMin = "0" + stMin;
		var edHouer = event.end.getHours();
		if(edHouer < 10)			edHouer = "0" + edHouer;
		var edMin = event.end.getMinutes();
		if(edMin < 10)			edMin = "0" + edMin;

		$('#schStaHourInput').val( stHouer );
		$('#schStaMinuteInput').val( stMin );
		$('#schEndHourInput').val( edHouer );
		$('#schEndMinuteInput').val( edMin );

		$("#schStartDate").attr({readonly:"true"});
		$("#schEndDate").attr({readonly:"true"});
		$dialogContent.dialog({
	    title: "照会 - " + event.title,
	    close: function() {
	      $dialogContent.dialog("destroy");
	    	$dialogContent.hide();
      },
	    buttons: {
	      "キャンセル" : function() {
					// ダイアログの編集不可解除
					myFlg("false");
	      	$dialogContent.dialog("close");
	      }
	    }
		}).show();
	}
}
/**
 * コンボボックスを壊してselectタグを作り直す
 * ダイアログパラメータの初期化
 */
function cancelEvent(){

	/* コンボボックス破壊＆selectタグ生成 */
	function hmma_hmma052_hmma05200Page_ajaxChangeTarget( res ) {
		// 開始時間(時)
		var startHourDom = document.getElementById( 'startHourDom' );
		if( null != startHourDom.firstChild ){
			startHourDom.removeChild( startHourDom.firstChild );
		 	var selectElementTime = document.createElement( "select" );
		 	selectElementTime.id = 'schStaHourInput';
		 	selectElementTime.style.width = "60px";
		 	var rescnt = res.drtTaskTimeHourInputList.length;
	    for(var i = 0; i < rescnt; i++){
	    	selectElementTime.options[i] = new Option(res.drtTaskTimeHourInputList[i].label,res.drtTaskTimeHourInputList[i].value)
	    }
		 	startHourDom.appendChild( selectElementTime );
		}
		// 開始時間(分)
		var startMinuteDom = document.getElementById( 'startMinuteDom' );
		if( null != startMinuteDom.firstChild ){
			startMinuteDom.removeChild( startMinuteDom.firstChild );
		 	var selectElementTime = document.createElement( "select" );
		 	selectElementTime.id = 'schStaMinuteInput';
		 	selectElementTime.style.width = "60px";
	    var rescnt = res.drtTaskTimeMinuteInputList.length;
	    for(var i = 0; i < rescnt; i++){
	    	selectElementTime.options[i] = new Option(res.drtTaskTimeMinuteInputList[i].label,res.drtTaskTimeMinuteInputList[i].value)
	    }
		  startMinuteDom.appendChild( selectElementTime );
		}
		// 終了時間(時)
		var endHourDom = document.getElementById( 'endHourDom' );
		if( null != endHourDom.firstChild ){
			endHourDom.removeChild( endHourDom.firstChild );
		 	var selectElementTime = document.createElement( "select" );
		 	selectElementTime.id = 'schEndHourInput';
		 	selectElementTime.style.width = "60px";
		 	var rescnt = res.drtTaskTimeHourInputList.length;
	    for(var i = 0; i < rescnt; i++){
	    	selectElementTime.options[i] = new Option(res.drtTaskTimeHourInputList[i].label,res.drtTaskTimeHourInputList[i].value)
	    }
		  endHourDom.appendChild( selectElementTime );
		}
		// 終了時間(分)
		var endMinuteDom = document.getElementById( 'endMinuteDom' );
		if( null != endMinuteDom.firstChild ){
			endMinuteDom.removeChild( endMinuteDom.firstChild );
		 	var selectElementTime = document.createElement( "select" );
		 	selectElementTime.id = 'schEndMinuteInput';
		 	selectElementTime.style.width = "60px";
	    var rescnt = res.drtTaskTimeMinuteInputList.length;
	    for(var i = 0; i < rescnt; i++){
	    	selectElementTime.options[i] = new Option(res.drtTaskTimeMinuteInputList[i].label,res.drtTaskTimeMinuteInputList[i].value)
	    }
		  endMinuteDom.appendChild( selectElementTime );
		}
	}
	// パラメータ設定
	var param ;
  // サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax( hmma_hmma052_hmma05200Page_ajaxChangeTarget, param );


  /* ダイアログ内パラメータの初期化 */
	// エラーの中
	$("#startTimeErros").html("");
	$("#endTimeErros").html("");
	$("#startDateErros").html("");
	$("#endDateErros").html("");
	$("#titleErros").html("");
	$("#categoryErros").html("");
	// エラー以外
	$("#title").text("");
	$("#schMeetingPersonSelected").val("");
	$("#schMeetingPersonInput").val("");
	$("#schMeetingKokyakuSelectCd").val("");
	$("#schMeetingKbnInput").val("");
	$("#schMeetingPersonInput").css("display","none");
	$("#schMeetingPersonSelected").css("display","none");
	$("#loopKbn").val("");
	$("#mesDisp").css("display","none");
	// iframe
	$(".dhx_combo_list").css({display:"none"});
	$(".dhx_combo_list").remove();
}
/**
 * 日付チェック
 * :日付に変換できなかったらエラー
 */
function datecheck(date){

	if(new Date(date) == "NaN"){

		return false;
	}else if(new Date(date) == "Invalid Date"){

		return false;
	}else{

		return true;
	}
}


/**
 * 更新ajax
 */
function updMoveSchedule(strTime,endTime,id,allDay){

	// ajax起動
	function hmma_hmma052_hmma05200Page_ajaxScheduleUpdMove( res ){}
	// 開始日時分解
	var strYear = strTime.getYear();
	var strMonth = strTime.getMonth();
	var strDate = strTime.getDate();
	var strHours = strTime.getHours();
	var strMin = strTime.getMinutes();

	// 終了日時分解
	var endYear = endTime.getYear();
	var endMonth = endTime.getMonth();
	var endDate = endTime.getDate();
	var endHours = endTime.getHours();
	var endMin = endTime.getMinutes();

	// 零埋め
	strMin = strMin >= 10 ? strMin : "0" + strMin ;
	endMin = endMin >= 10 ? endMin : "0" + endMin ;

	if((navigator.userAgent.indexOf("MSIE") != -1) == false){
		strYear += 1900;
		endYear += 1900;
	}
	// 開始時間
	var str = strHours + ":" + strMin  + ":00";
	// 終了時間
	var end = endHours + ":" + endMin  + ":00";
	// 開始日付
	strMonth = strMonth >= 10 ? (new Number(strMonth) + 1) : "0" + (new Number(strMonth) + 1);
	var startDate = strYear + "/" + strMonth + "/" + strDate;
	// 終了日付
	endMonth = endMonth >= 10 ? (new Number(endMonth) + 1) : "0" + (new Number(endMonth) + 1);
	var endDate = endYear + "/" + endMonth + "/" + endDate;
	// パラメータ
	var p = {"eventEnd":end,"eventStart":str,"eventStartDate":startDate,"eventEndDate":endDate,"eventId":id,"allDay":allDay};
	// ajax命令
	Kumu.Ajax.executeTeedaAjax( hmma_hmma052_hmma05200Page_ajaxScheduleUpdMove, p );
}

/**
 * 繰り返し項目の初期値(変更ダイアログのみ)
 * @author shimajiri;2010/10/06
 */
function loopValSelect(eventUnityCd){
	// ajax起動
	function hmma_hmma052_hmma05200Page_ajaxSelectLoopSchedule( res ){

		$("#loopKbn").val(res);
		$("#loopDefo").val(res);
	}

	// パラメータ
	var p = {"eventUnityCd":eventUnityCd};
	// ajax命令
	Kumu.Ajax.executeTeedaAjax( hmma_hmma052_hmma05200Page_ajaxSelectLoopSchedule, p );
}


//function superScheduleTable() {
//window.onload = function() {
//	if(document.getElementById("scheduleTable") == null){
//		return;
//	}
//	var mySt = new superTable("scheduleTable", {
//		cssSkin : "sDefault",
//		fixedCols : 0,
//		headerRows : 1,
//		onStart : function () {
////			//高さ設定
////			var height;
////			//画面の高さ取得
////			if(window.innerHeight != null){
////				height = window.innerHeight;
////			}else if(document.documentElement != null && document.documentElement.clientHeight != null){
////				height = document.documentElement.clientHeight;
////			}else if(document.body != null && document.body.clientHeight != null){
////				height = document.body.clientHeight;
////			}
//
////			//ヘッダーと表以外の高さを引く（表はデフォルトで高さ0となっているためmainContainerの高さを引けばよい）
////			var hei = (document.getElementById("mainContainer").offsetHeight - document.getElementById("scheduleContainer").offsetHeight);
////			//containerの高さをピクセル指定で設定する
////			if(height > hei){
////			}else{
////				document.getElementById("scheduleContainer").style.height = hei  + "px";
////			}
////				document.getElementById("scheduleContainer").style.height = 450 + "px";
//
//			//幅設定　mainContainerの幅を設定
////			var width = document.getElementById("mainContainer").offsetWidth;
//
//			//containerの幅をピクセル指定で設定する
////			document.getElementById("scheduleContainer").style.width = 850 + "px";
//
//		}
//	});
//}
