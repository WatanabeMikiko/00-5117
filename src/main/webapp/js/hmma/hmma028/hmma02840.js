// 2019/5/13 added(start) 以前hmma028.js内にあったものだが、
// 商品一覧等のフレーム情報が不要のため、hmma028.jsより必要のもののみ取得

//画面切替
function displaySwitch(){
	if($("#reservationDispFlg").val() == "true"){
		$("#reservationTitle").css("display","");
		$("#viewReserve").css("display","");

		$("#karteTitle").css("display","none");
		$("#viewKarute").css("display","none");
	}else{
		$("#reservationTitle").css("display","none");
		$("#viewReserve").css("display","none");

		$("#karteTitle").css("display","");
		$("#viewKarute").css("display","");
	}
}

function initDateTimePicker() {
	// 日付入力Datepickerの設定
	$('#multiReservationDate').datepicker({
		// showOn: 'button',
		showOn: 'focus',
		// showOnFocus: false,	// test 2019/5/29
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"予約日",
			dateFormat: 'yy/mm/dd',
			showMonthAfterYear: true,
			dayNamesMin:['日','月','火','水','木','金','土'],
			monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月']
	});

	//fix color
	fixToolTipColor();

}


//purely for theme-switching demo... ignore this unless you're using a theme switcher
//quick function for tooltip color match
function fixToolTipColor(){
	//grab the bg color from the tooltip content - set top border of pointer to same
	$('.ui-tooltip-pointer-down-inner').each(function(){
		var bWidth = $('.ui-tooltip-pointer-down-inner').css('borderTopWidth');
		var bColor = $(this).parents('.ui-slider-tooltip').css('backgroundColor');
		$(this).css('border-top', bWidth+' solid '+bColor);
	});
}


// 2019/5/13 added(end)




// 2019/5/17 移動（グローバル扱いにしたい）
// 2019/4/24 追加（複数日付格納配列）******
var dates = new Array();

// 2019/5/2 カレンダー表示日付（グローバル）
var g_date;

// 2019/6/3 選択件数
var g_sel_reserve_cnt = 0;
var g_sel_reserve_max_cnt = 10;		// 数値は事前設定

// 2019/6/7
var g_first_flg = true;

var g_time_diff = 0;

// 2019/5/29
function delOneLine(dateString){
	var rowNo = -1;
	var i = 0;

	var chkOneDay = "";
	var chkReserveDay = "";
	var del_row = -1;
	for(i = 0 ; i < $('#reserveday_table tr').length; i++){	// 2019/6/6 <= から < に変更
		chkOneDay = $('#reserveday_table tr').eq(i).find('td').eq(0).find('span').eq(0).text();
		if(chkOneDay == dateString){
			// 同一日付でかつ
			chkReserveDay = $('#reserveday_table tr').eq(i).find('td').eq(1).html();
			if(chkReserveDay != "予約済み"){
				// 削除実施
				del_row = i;
			}
		}
	}

	if(del_row >= 0){
		// 削除対象
		$('#reserveday_table tr').eq(del_row).remove();

		// 件数表示
		g_sel_reserve_cnt--;
		if(g_sel_reserve_cnt < 0){
			g_sel_reserve_cnt = 0;
		}
		prtReserveCnt(g_sel_reserve_max_cnt - g_sel_reserve_cnt);
	}
}


function prtReserveCnt(cnt_num){
	var w = $('.more').eq(0).find('span').eq(0).text();
	console.log("prtReserveCnt w=" + w);

	$('.more').eq(0).find('span').eq(0).text(cnt_num);
}


$(document).ready(function(){
	displaySwitch();

	initDateTimePicker();

	// 現状の時間差取得
	// var dt_st = new Date(dateString + ' ' + st + ':00');
	var dt_st = new Date('2019/04/01 ' + $("#multiReservationStartTime").val() + ':00');
	var dt_ed = new Date('2019/04/01 ' + $("#multiReservationEndTime").text() + ':00');

	console.log("dt_st = " + dt_st.getTime());
	console.log("dt_ed = " + dt_ed.getTime());

	g_time_diff = dt_ed.getTime() - dt_st.getTime();

	console.log("g_time_diff = " + g_time_diff);

	// 時刻関連
	var reservationUnitTime = parseInt($("#multiReservationUnitTime").val());			// 予約時間単位取得
	console.log("reservationUnitTime = " + reservationUnitTime);
	$(".inputText.time").timepickerCustomize(reservationUnitTime,true);		// 時間単位内

	//エラーフラグ初期化
	$("#alertMessageFlg").val("false");

	//残り件数初期化 2019/7/11
	prtReserveCnt(g_sel_reserve_max_cnt);

	// 2019/5/14 コメント化
	//特定機材設定ボタン切替
	// disableDoSpecificEquipmentUseTime($('#specificEquipmentUseFlg').val())

	// 2019/5/1 デバッグフラグ
	var dbg_flg = false;
	var dbg_flg_2 = false;
	var dbg_flg_3 = false;	// 一覧
	var dbg_flg_4 = false;	// 取得日確認
	var dbg_flg_5 = false;	// date表示

	// 2019/5/1 日付グローバル
	var g_day;

	// 2019/5/30 追加
	var g_last_day;
	var g_last_dateString;
	var g_del_flg = false;	// グローバル化に変更


	// 前回最終選択時の日付（複数予約実行でのエラー後）
	var work_last_dateString = $('#multiReservationLastDateString').val();
	console.log("work_last_dateString = :" + work_last_dateString + ":");
	if(work_last_dateString != null && work_last_dateString != ""){
		g_last_dateString = work_last_dateString;
		var dt = new Date(g_last_dateString);
		g_last_day = dt.getDate();
	}

	// 初回指定

	// 2019/7/30 updated
	// g_date = new Date('2019/04/01 00:00:00');
	g_date = '2019/04/01';

	// var workaa = $('#multiReservationDateTimeItems').val();
	var strResDT = $('#multiReservationDateTimeString').val();
	var strResDTcsv = "";
	var strResOneDT;
	console.log("ary_dt=" + strResDT);

	if(strResDT != null && strResDT != ""){
		strResDT = strResDT.replace('[', '');
		strResDT = strResDT.replace(']', '');
		strResDT = strResDT.replace(/(^\s+)|(\s+$)/g, "");	// 前後の空白文字一括削除
		strResDTcsv = strResDT.split(',');
	}

	if(strResDT != null && strResDT != "" && strResDTcsv.length > 0){
		console.log("ary_dt.length=" + strResDTcsv.length);

		var i;
		var j;
		for(i = 0 ; i < strResDTcsv.length ; i++){
			console.log("ary_dt[" + i + "]=" + strResDTcsv[i]);
			strResOneDT = strResDTcsv[i].split('-');
			if(strResOneDT.length > 0){
				for(j = 0 ; j < strResOneDT.length ; j++){
					console.log("ary_dt[" + i + "][" + j + "]=" + strResOneDT[j]);
				}

				addDateA(strResOneDT[0].replace(/(^\s+)|(\s+$)/g, ""),strResOneDT[1].replace(/(^\s+)|(\s+$)/g, ""),strResOneDT[2].replace(/(^\s+)|(\s+$)/g, ""));
			}
		}
	}

	// 2019/6/5(end)


	// 移動
	// 2019/6/7 (start)～(end) afterShowへ移動


	// 2019/5/17 移動（グローバル扱いにしたい）
	// 2019/4/24 追加（複数日付格納配列）******

	// 2019/5/30 追加(start)
	$.datepicker._updateDatepicker_original = $.datepicker._updateDatepicker;
	$.datepicker._updateDatepicker = function(inst) {
		$.datepicker._updateDatepicker_original(inst);
		var afterShow = this._get(inst, 'afterShow');
		if(afterShow){
			afterShow.apply((inst.input ? inst.input[0] : null));  // trigger custom callback
		}
	}
	// 2019/5/30 追加(end)

	// 2019/3/27 追加(start)

	// 日付入力Datepickerの設定
	// $('#openDateDatepicker').datepicker({
	$('#multiReservationDateDatepicker').datepicker({
		defaultDate:$("#multiReservationDate").val(),

		// defaultDate:document.getElementById("openDate").value,
		dateFormat:'yy/mm/dd',	// もともと
		// dateFormat:'yyyy/mm/dd',	// 2019/5/2 テスト エラー
		showMonthAfterYear:true,

		selectMultiple:true,

		dayNamesMin : ['日','月','火','水','木','金','土'],
		monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月'],


		beforeShowDay:function(date){
            var year = date.getFullYear();
            // months and days are inserted into the array in the form, e.g "01/01/2009", but here the format is "1/1/2009"
            var month = padNumber(date.getMonth() + 1);
            var day = padNumber(date.getDate());
            // This depends on the datepicker's date format
            // var dateString = month + "/" + day + "/" + year;
            var dateString = year + "/" + month + "/" + day;		// 2019/4/30 形式都合

        	if(dbg_flg_3) window.confirm('debug hmma02840.js beforeShowDay gotDate前 date：' + date);	// 表示試験

        	if(g_first_flg){
				console.log("beforeShowDay(0000)")
			}

			// 下記はもともと（１行のみ）
			return [true,"day" + date.getDate()];

		},
		onChangeMonthYear:function(year,month,inst){
			//パラメータ設定

			if(g_first_flg){
				console.log("onChangeMonthYear(0000)first")
			} else {
				console.log("onChangeMonthYear(0001)not first")
			}

			var pScnTenpoGroup = parent.parent.$("#schTenpoGroup").val();
			var pTantouId = $("#tantouId-100").val();
			var pListLimit = $("#multiReservationListLimit").val();
			var pListMonth = $("#multiReservationListMonth").val();

			console.log("schTenpoGroup value (01) value=" + pScnTenpoGroup);
			console.log("pTantouId value(01) value=" + pTantouId);
			console.log("pListLimit value(01) value=" + pListLimit);
			console.log("pListMonth value(01) value=" + pListMonth);

			p = {
					"ajaxSchTenpoGroup":pScnTenpoGroup,
					"ajaxOpenDateYear":year,
					"ajaxOpenDateMonth":month
				};

			pGetReservation = {
					"ajaxSchTenpoGroup":pScnTenpoGroup,
					"ajaxTantouId":pTantouId,
					"ajaxOpenDateYear":year,
					"ajaxOpenDateMonth":month,
					"ajaxListMonth":pListMonth,
					"ajaxListLimit":pListLimit
				};

            var dateString = year + "/" + month + "/01";		// 2019/5/6 日付追加

            // 2019/7/30
            // g_date = new Date(dateString + ' 00:00:00');
            g_date = dateString;

			// 下記は表示された
			if(dbg_flg) window.confirm('debug hmma02840.js 店舗グループ番号取得不可時' + pScnTenpoGroup);

			if(dbg_flg_5) window.confirm('debug hmma02840.js onChangeMonthYear g_date=' + g_date + ":dateString=" + dateString);

			//サーバロジックをコール（祝日）
			Kumu.Ajax.executeTeedaAjax(hmma_hmma028_hmma02800Page_ajaxGetPublicHoliday, p);
			//サーバロジックをコール（定休日・店休日）
			Kumu.Ajax.executeTeedaAjax(hmma_hmma028_hmma02800Page_ajaxGetHoliday, p);

			//サーバロジックをコール（予約日）
			// Kumu.Ajax.executeTeedaAjax(hmma_hmma028_hmma02800Page_ajaxGetReservationDate, p);
			Kumu.Ajax.executeTeedaAjax(hmma_hmma028_hmma02840Page_ajaxGetReservationDateThisMonth, pGetReservation);
			//サーバロジックをコール（予約メモ登録日）
			Kumu.Ajax.executeTeedaAjax(hmma_hmma028_hmma02800Page_ajaxGetReservationMemoDate, p);

			// 2019/8/13 added
			// getReservedList();
			// 2019/8/19 updated
			// Kumu.Ajax.executeTeedaAjax(hmma_hmma028_hmma02840Page_ajaxGetReservationFromThisMonth, p);
			Kumu.Ajax.executeTeedaAjax(hmma_hmma028_hmma02840Page_ajaxGetReservationFromThisMonth, pGetReservation);


		},
		onSelect:function(date, inst) {
			g_del_flg = addOrRemoveDate(date);	// 2019/4/24 追加, 5/29 変更

			// 下記はもともと
			document.getElementById("multiReservationDate").value = date;

			// 2019/4/29 added(start)
			// var dateString = date;

        	if(g_first_flg){
				console.log("onSelect(0000)")
			}

			var dt = new Date(date);

            var year = dt.getFullYear();
            // months and days are inserted into the array in the form, e.g "01/01/2009", but here the format is "1/1/2009"
            var month = padNumber(dt.getMonth() + 1);
            g_last_day = dt.getDate();
            var day = padNumber(g_last_day);

            // *************** 変更 2019/4/30
			g_last_dateString = getDateString(date);
			setLastDateString(g_last_dateString);

			// window.confirm('debug hmma02840.js 日付クリック時date=' + date + ':dateString=' + dateString + ':dt=' + dt);	// 表示試験

			var pScnTenpoGroup = parent.parent.$("#schTenpoGroup").val();
			var pTantouId = $("#tantouId-100").val();
			var pListLimit = $("#multiReservationListLimit").val();
			var pListMonth = $("#multiReservationListMonth").val();

			console.log("schTenpoGroup value (02) value=" + pScnTenpoGroup);
			console.log("pTantouId value(02) value=" + pTantouId);
			console.log("pListLimit value(02) value=" + pListLimit);
			console.log("pListMonth value(02) value=" + pListMonth);

			// 2019/4/29 added:onChangeMonthYearと同じ箇所(start)
			p = {
					"ajaxSchTenpoGroup":pScnTenpoGroup,
					"ajaxOpenDateYear":year,
					"ajaxOpenDateMonth":month	// 2019/5/6
				};

			pGetReservation = {
					"ajaxSchTenpoGroup":pScnTenpoGroup,
					"ajaxTantouId":pTantouId,
					"ajaxOpenDateYear":year,
					"ajaxOpenDateMonth":month,
					"ajaxListMonth":pListMonth,
					"ajaxListLimit":pListLimit
				};

			// 下記は表示された
			if(dbg_flg) window.confirm('debug hmma02840.js 店舗グループ番号取得不可時' + pScnTenpoGroup);

			// 2019/4/30 デバッグ追加
			// window.confirm('debug hmma02840.js フラグ=on時 day=16:' + $("td.day16").get(0).className + ':day=26:' + $("td.day26").get(0).className + ':');

			// 2019/4/29 added(end)

			//サーバロジックをコール（祝日）
			Kumu.Ajax.executeTeedaAjax(hmma_hmma028_hmma02800Page_ajaxGetPublicHoliday, p);
			//サーバロジックをコール（定休日・店休日）
			Kumu.Ajax.executeTeedaAjax(hmma_hmma028_hmma02800Page_ajaxGetHoliday, p);

			g_day = day;
			g_date = date;
			//サーバロジックをコール（予約日）
			// Kumu.Ajax.executeTeedaAjax(hmma_hmma028_hmma02800Page_ajaxGetReservationDate, p);
			Kumu.Ajax.executeTeedaAjax(hmma_hmma028_hmma02840Page_ajaxGetReservationDateThisMonth, pGetReservation);

			//サーバロジックをコール（予約メモ登録日）
			Kumu.Ajax.executeTeedaAjax(hmma_hmma028_hmma02800Page_ajaxGetReservationMemoDate, p);
			// 2019/4/29 added:onChangeMonthYearと同じ箇所(end)

			console.log("debug-onSelect end");
		},

		afterShow : function(inst){
			// 2019/5/29 テスト
			console.log("debug-test001 start");
			// 2019/5/29 追加(start)
			// 削除時にカーソルを削除

			if(g_first_flg){
				// 2019/6/7 (start)

				var openDate = new Date(document.getElementById("multiReservationDate").value);
				// var openDate = new Date(document.getElementById("openDate-100").value);
				var year = openDate.getYear();
				if(year < 1900)year += 1900;

				console.log("afterShow schTenpoGroup (0000) value=" + parent.parent.$("#schTenpoGroup").val());
				console.log("afterShow dates (0000) length=" + dates.length);

				var i;
				for(i = 0 ; i < dates.length ; i++){
					console.log("afterShow dates (0000) [" + i + "]=" + dates[i]);
				}

				var p = {
					// "ajaxSchTenpoGroup":document.getElementById("schTenpoGroup").value,
					"ajaxSchTenpoGroup":parent.parent.$("#schTenpoGroup").val(),
					"ajaxOpenDateYear":year,
					"ajaxOpenDateMonth":openDate.getMonth() + 1
				};

				var pTantouId = $("#tantouId-100").val();
				var pListLimit = $("#multiReservationListLimit").val();
				var pListMonth = $("#multiReservationListMonth").val();

				console.log("pTantouId afterShow value=" + pTantouId);

				var pGetReservation = {
						"ajaxSchTenpoGroup":parent.parent.$("#schTenpoGroup").val(),
						"ajaxTantouId":pTantouId,
						"ajaxOpenDateYear":year,
						"ajaxOpenDateMonth":openDate.getMonth() + 1,
						"ajaxListMonth":pListMonth,
						"ajaxListLimit":pListLimit
					};

				// 2019/5/6
				if(dbg_flg_4) window.confirm('debug reservationDate=' + openDate + ':');	// 表示試験

				//サーバロジックをコール（祝日）
				Kumu.Ajax.executeTeedaAjax(hmma_hmma028_hmma02800Page_ajaxGetPublicHoliday, p);
				//サーバロジックをコール（定休日・店休日）
				Kumu.Ajax.executeTeedaAjax(hmma_hmma028_hmma02800Page_ajaxGetHoliday, p);
				//サーバロジックをコール（予約日）
				// Kumu.Ajax.executeTeedaAjax(hmma_hmma028_hmma02800Page_ajaxGetReservationDate, p);
				Kumu.Ajax.executeTeedaAjax(hmma_hmma028_hmma02840Page_ajaxGetReservationDateThisMonth, pGetReservation);
				//サーバロジックをコール（予約メモ登録日）
				Kumu.Ajax.executeTeedaAjax(hmma_hmma028_hmma02800Page_ajaxGetReservationMemoDate, p);

				// 2019/6/7 (end)

				// 2019/8/13 added
				// getReservedList();
				// 2019/8/19 updated
				// Kumu.Ajax.executeTeedaAjax(hmma_hmma028_hmma02840Page_ajaxGetReservationFromThisMonth, p);
				Kumu.Ajax.executeTeedaAjax(hmma_hmma028_hmma02840Page_ajaxGetReservationFromThisMonth, pGetReservation);

				g_first_flg = false;
			}


			if(g_del_flg){
				// 100ms後
				// setTimeout( delSelect(day_a), 100 );
				console.log("debug-delflg-true start");
				delOneLine(g_last_dateString);
				delSelect(g_last_day);

				// 2019/6/25 add
				sortReserveList();

				g_del_flg = false;
			} else {
				delSelect(g_last_day);
			}
			// 2019/5/29 追加(end)
		}
	});



	// 2019/5/20
	function addOneLine(dateString, startTimeString, endTimeString){

		var insertParam = "'" + dateString + "','" + startTimeString + "','" + endTimeString + "'";

		var insertOneLine = '<tr><td colspan="1" rowspan="1"><span class="pr10">' + dateString + '</span><span>';
		insertOneLine += (startTimeString + '～' + endTimeString + '</span></td>');
		insertOneLine += ('<td colspan="1" rowspan="1"><a onclick="delReserveDate(' + insertParam + ');" ');
		insertOneLine += ('class="btn_s btn_2c_s" shape="rect">');
		insertOneLine += ('<img src="../../../img/hmma/icon/delete.png" /></a></td></tr>');

		$('#reserveday_table').append(insertOneLine);

		// 件数表示
		g_sel_reserve_cnt++;
		prtReserveCnt(g_sel_reserve_max_cnt - g_sel_reserve_cnt);

		// 一覧ソート（日時昇順）
		sortReserveList();

	}



	function addDateA(dateString, startTimeString, endTimeString){
		// 2019/6/6 日付部は文字列

		if (jQuery.inArray(dateString, dates) < 0)
	        dates.push(dateString);	// 2019/4/30 updated

		addOneLine(dateString, startTimeString, endTimeString);
	}


	// **** 2019/4/24 複数選択可能にするための設定(start) ****
	// 2019/4/24 追加メソッド
	// ※dates変数（配列）は最上位行

	function addDate(date) {
		// dateString 2019/4/30 追加
		var dateString = getDateString(date);

		// if (chkDateArray(date, dates) < 0)
		if (jQuery.inArray(date, dates) < 0)
	        dates.push(dateString);	// 2019/4/30 updated
	        // dates.push(date);

		var startTimeString = $("#multiReservationStartTime").val();
		var endTimeString = $("#multiReservationEndTime").text();		// 終了側はtextである

		addOneLine(dateString, startTimeString, endTimeString);
	}

	function removeDate(index) {

		dates.splice(index, 1);

	}

	function addOrRemoveDate(date) {
		// 削除フラグ 削除時はtrue
		var del_flg = false;

		// dateString 2019/4/30 追加
		var dateString = getDateString(date);

		// var index = jQuery.inArray(date, dates);
		var index = jQuery.inArray(dateString, dates);

		if(dbg_flg) window.confirm('debug addOrRemoveDate Array.isArray=' + Array.isArray(dates) + ':dateString=' + dateString + ':date=' + date + ':dates=' + dates + ':index=' + index + ':');	// 表示試験

		if (index >= 0){
	        removeDate(index);

	        // 2019/6 追加
	        // →削除
	        // sortReserveList();

	        del_flg = true;
		} else {

			if((g_sel_reserve_max_cnt - g_sel_reserve_cnt) > 0){
				addDate(dateString);	// 2019/4/30 updated
        		// addDate(date);
			} else {
				// 超過
				window.alert('予約数可能件数が超過しました。一度に登録可能件数は' + g_sel_reserve_max_cnt + '件までです。');
			}

		}

		return del_flg;
	}

	// **** 2019/4/24 複数選択可能にするための設定(end) ****


	//Ajaxレスポンス（祝日）
	function hmma_hmma028_hmma02800Page_ajaxGetPublicHoliday_notuse(res){
		//祝日一覧から祝日の色を変える
		for(var index=0;index < res.length;index++){
			$("td.day"+res[index]).get(0).className += " calendarPublicHoliday";
		}
	}
	//Ajaxレスポンス（定休日・店休日）
	function hmma_hmma028_hmma02800Page_ajaxGetHoliday_notuse(res){
		//祝日一覧から祝日の色を変える
		for(var index=0;index < res.length;index++){
			$("td.day"+res[index]).get(0).className += " calendarHoliday";

			// 2019/7/25 押下可能に戻す
			// 2019/7/20 added ボタン押下不可設定(start)
			// $("td.day"+res[index]).get(0).onclick = "";
			// 2019/7/20 added ボタン押下不可設定(end)
		}
	}
	//Ajaxレスポンス（予約日）
	function hmma_hmma028_hmma02800Page_ajaxGetReservationDate_notuse(res){

		// 2019/5/2 下記のように変更する
		// 2019/5/2 added(start)

        var i;
        var dateString;
        var gotDate;
        var flg = false;
        var day;

   		console.log("g_first_flg = " + g_first_flg);
		console.log("hmma_hmma028_hmma02800Page_ajaxGetReservationDate");

        for(i = 1 ; i <= 31 ; i++){
        	// 月全体について
        	day = padNumber(i);
    		dateString = getDateStringDayNum(g_date, i);
    		gotDate = jQuery.inArray(dateString, dates);

    		if(gotDate >= 0){
    			// 複数予約でチェックが入った箇所
    			// res.push(day);	// 2019/5/6 改造
    			res.push(i);
    			flg = true;
    		}
        }

        if(flg){
        	// ソートと重複排除
        	res.sort();
        	var res2 = res.filter(function (x, i, self) {
        							return self.indexOf(x) === i;
        						});
    		for(var index=0;index < res2.length;index++){
    			// 2019/7/20 added(start)
	        	// day = padNumber(res2[index]);
	    		dateString = getDateStringDayNum(g_date, res2[index]);
	    		gotDate = jQuery.inArray(dateString, dates);

    			// if(res2[index] == i){
        		if(gotDate >= 0){
    				// 選択中
    				$("td.day"+res2[index]).get(0).className += " calendarNowCheck";
        		} else {
    				// 選択済
    				$("td.day"+res2[index]).get(0).className += " calendarCheck";
    			}
    		}
        } else {
    		for(var index=0;index < res.length;index++){
    			$("td.day"+res[index]).get(0).className += " calendarCheck";
    		}
        }

	}

	// 2019/4/30 test
	// function getMultiReservation(day){	// 2019/5/1 下記へ変更
	function setMultiReservation_notuse(p_day){
		// window.confirm('debug getMultiReservation day=26');

		var day = padNumber(p_day);		// 2019/5/1 added（ここで２桁化必須）

		// $("td.day"+day).get(0).className += " calendarCheck";	// 該当日付の設定
		$("td.day"+day).get(0).className += " ui-datepicker-current-day";
	}


	//Ajaxレスポンス（予約メモ登録日）
	function hmma_hmma028_hmma02800Page_ajaxGetReservationMemoDate_notuse(res){
		//予約日一覧から予約日の色を変える
		for(var index=0;index < res.length;index++){
			$("td.day"+res[index]).get(0).className += " calendarMemo";
		}
	}

	// 2019/3/27 追加(end)


	// 2019/4/29 追加(start)

	// 2019/4/29 added
	// サーバロジックをコール（複数予約における予約日）
	// ※変数に格納して、設定と取得が可能であることを試験する。
	// Kumu.Ajax.executeTeedaAjax(hmma_hmma028_hmma02840Page_ajaxGetMultiReservationDate, p);

	// ※2019/6/3 未使用状態
	function hmma_hmma028_hmma02840Page_ajaxGetMultiReservationDate(test_res){
		// 複数予約日一覧より予約日の色を変える
		// ※従来の予約日一覧で予約日該当箇所は、従来通りのメソッドで反映され、このメソッドでは変更しない

		if(dbg_flg) window.confirm('debug hmma02840Page_ajaxGetMultiReservationDate test_res=' + test_res + ":");	// 表示試験

		if(test_res){
			// $("td.day"+res[index]).get(0).className += " calendarCheck";

			// 仮で戻り値が0より大きい場合に予約済扱いとする。
			$("td.day29").get(0).className += " calendarCheck";
		}

	}
	// 2019/4/29 追加(end)


});

// メインフォームの名称を取得する
function getFormName() {
	return '#hmma02840Form';
}



//PDFの表示
function printEnqPDF() {
	var pdfPrintFlg = document.getElementById('pdfPrintFlg').value;
	if (pdfPrintFlg == "true") {
		document.getElementById('pdfPrintFlg').value = false;
		var hmDataUrl = document.getElementById('hmDataUrl').value;
		var tmpFolder = document.getElementById('tmpFolder').value;
		window.open(hmDataUrl + "sales_total/" + tmpFolder);
	}
}

//施術履歴
function doHmma02805Click() {
	setRegistData();
	linkSubmit("doHmma02805");
}

//予約メモ
function doHmma02806ReservationClick() {
	setRegistData();
	linkSubmit("doHmma02806Reservation");
}

//施術メモ
function doHmma02806SalesClick() {
	setRegistData();
	linkSubmit("doHmma02806Sales");
}

//カルテ
function doHmma02806KokyakuClick() {
	setRegistData();
	linkSubmit("doHmma02806Kokyaku");
}

//電子カルテ for iOS
function doElectronicChartForIOSClick(){
	window.open($('#electronicChartURI').val());
}


// 2019/5/20 grobal functionに変更
function padNumber(number) {
    var ret = new String(number);
    if (ret.length == 1)
        ret = "0" + ret;
    return ret;
}




// 2019/8/13
// 2019/8/19 moved
function addReservedOneLine(dateString, startTimeString, endTimeString){


	var insertOneLine = '<tr><td colspan="1" rowspan="1"><span class="pr10">' + dateString + '</span><span>';
	insertOneLine += (startTimeString + '～' + endTimeString + '</span></td>');
	insertOneLine += ('<td colspan="1" rowspan="1" class="reserved">予約済み</td>');
	insertOneLine += ('</tr>');
	$('#reserveday_table').append(insertOneLine);

	// 挿入内容例
	// $('#reserveday_table').append('<tr><td colspan="1" rowspan="1"><span class="pr10">' + dateString + '</span><span>10:05～11:05</span></td><td colspan="1" rowspan="1" class="reserved">予約済み</td></tr>');

}


// 2019/8/20
function addOneLineA(dateString, startTimeString, endTimeString){
	// 予約

	var insertParam = "'" + dateString + "','" + startTimeString + "','" + endTimeString + "'";

	var insertOneLine = '<tr><td colspan="1" rowspan="1"><span class="pr10">' + dateString + '</span><span>';
	insertOneLine += (startTimeString + '～' + endTimeString + '</span></td>');
	insertOneLine += ('<td colspan="1" rowspan="1"><a onclick="delReserveDate(' + insertParam + ');" ');
	insertOneLine += ('class="btn_s btn_2c_s" shape="rect">');
	insertOneLine += ('<img src="../../../img/hmma/icon/delete.png" /></a></td></tr>');

	$('#reserveday_table').append(insertOneLine);
}


//2019/5/20 grobal functionに変更 kumu関連(test) -------------------------------------------------------- (start)

// 2019/7/25 「_NotUse」付与部は使用しないメソッド（試験後、削除予定）

//Ajaxレスポンス（祝日）
function hmma_hmma028_hmma02800Page_ajaxGetPublicHoliday(res){
	//祝日一覧から祝日の色を変える
	for(var index=0;index < res.length;index++){
		$("td.day"+res[index]).get(0).className += " calendarPublicHoliday";
	}
}
//Ajaxレスポンス（定休日・店休日）
function hmma_hmma028_hmma02800Page_ajaxGetHoliday(res){
	//祝日一覧から祝日の色を変える
	for(var index=0;index < res.length;index++){
		$("td.day"+res[index]).get(0).className += " calendarHoliday";
	}
}
//Ajaxレスポンス（予約日）
function hmma_hmma028_hmma02840Page_ajaxGetReservationDateThisMonth(res){

	// 2019/5/2 下記のように変更する
	// 2019/5/2 added(start)

    var i;
    var dateString;
    var gotDate;
    var flg = false;
    var day;

		console.log("g_first_flg = " + g_first_flg);
	console.log("hmma_hmma028_hmma02840Page_ajaxGetReservationDateThisMonth");

    for(i = 1 ; i <= 31 ; i++){
    	// 月全体について
    	day = padNumber(i);
		dateString = getDateStringDayNum(g_date, i);
		gotDate = jQuery.inArray(dateString, dates);

		if(gotDate >= 0){
			// 複数予約でチェックが入った箇所
			// res.push(day);	// 2019/5/6 改造
			res.push(i);
			flg = true;
		}
    }

    if(flg){
    	// ソートと重複排除
    	res.sort();
    	var res2 = res.filter(function (x, i, self) {
    							return self.indexOf(x) === i;
    						});
		for(var index=0;index < res2.length;index++){
			// 2019/7/20 added(start)
        	// day = padNumber(res2[index]);
    		dateString = getDateStringDayNum(g_date, res2[index]);
    		gotDate = jQuery.inArray(dateString, dates);

			// if(res2[index] == i){
    		if(gotDate >= 0){
				// 選択中
				$("td.day"+res2[index]).get(0).className += " calendarNowCheck";
    		} else {
				// 選択済
				$("td.day"+res2[index]).get(0).className += " calendarCheck";
			}
		}
    } else {
		for(var index=0;index < res.length;index++){
			$("td.day"+res[index]).get(0).className += " calendarCheck";
		}
    }

}

// 2019/4/30 test
// function getMultiReservation(day){	// 2019/5/1 下記へ変更
function setMultiReservation(p_day){
	// window.confirm('debug getMultiReservation day=26');

	var day = padNumber(p_day);		// 2019/5/1 added（ここで２桁化必須）

	// $("td.day"+day).get(0).className += " calendarCheck";	// 該当日付の設定
	$("td.day"+day).get(0).className += " calendarNowCheck";	// 該当日付の設定 2019/7/23 test
}


//Ajaxレスポンス（予約メモ登録日）
function hmma_hmma028_hmma02800Page_ajaxGetReservationMemoDate(res){
	//予約日一覧から予約日の色を変える
	for(var index=0;index < res.length;index++){
		$("td.day"+res[index]).get(0).className += " calendarMemo";
	}
}


//2019/5/20 grobal functionに変更 kumu関連(test) -------------------------------------------------------- (end)


//Ajaxレスポンス（既存の予約日取得）
function hmma_hmma028_hmma02840Page_ajaxGetReservationFromThisMonth(res){
	// 戻り値（日時）が存在する場合、データを挿入する
	// 一覧より右の一覧データ全削除
	$('#reserveday_table').html('');

	if(res != null && res.length > 0){
		console.log("ajaxGetReservationFromThisMonth res.length=" + res.length);

		for(i = 0 ; i < res.length ; i++){
			worka = res[i].split('-');
			if(worka.length > 2){
				addReservedOneLine(worka[0], worka[1], worka[2]);
			}
		}
	}

	list_str = $('#multiReservationDateTimeString').val();
	reserveList = list_str.split(',');

	for(i = 0 ; i < reserveList.length ; i++){
		worka = reserveList[i].split('-');
		if(worka.length > 2){
			addOneLineA(worka[0], worka[1], worka[2]);
		}
	}

	// 一覧ソート（日時昇順）
	sortReserveList();

}




// 2019/6/25 grobal functionに変更(start)



function sortReserveList(){
	// ソート処理
	// $("#reserveday_table tr:contains('" + dateString + "')").remove();

	test = $("#reserveday_table tr").sort(function(a,b) {
		// 昇順
		if($('#reserveday_table tr').eq(a.rowIndex).find('td').eq(0).text() > $('#reserveday_table tr').eq(b.rowIndex).find('td').eq(0).text()){
			return 1;
		} else {
			return -1;
		}
	});

	var i = 0;
	var ii = 0;
	var i_max = 0;

	// $("#reserveday_table tr").sort();
	var i_max = test.length;

	console.log("sortReservationList:imax=" + i_max);

	for(i = 0 ; i < i_max; i++){
		console.log(test[i]);
	}

	$('#reserveday_table').append(test);

	// 日時確認とカンマ区切りで設定
	var list_str = "";
	var twa = "";
	var twb = "";
	var twb1 = "";
	var twb2 = "";
	var first_flg = true;
	var s_chk = "";

	for(i = 0 ; i < i_max; i++){

		s_chk = $('#reserveday_table tr').eq(i).find('td').eq(1).html();
		if(s_chk != "予約済み"){
			// 選択日

			twa = $('#reserveday_table tr').eq(i).find('td').eq(0).find('span').eq(0).text();	// 日付

			twb = $('#reserveday_table tr').eq(i).find('td').eq(0).find('span').eq(1).text();	// 時刻
			twc = twb.split('～');
			console.log("w[" + i + "]=" + twa + "," + twb + "," + twc[0] + "," + twc[1]);

			if(first_flg){
				first_flg = false;
			} else {
				list_str += ","
			}

			list_str += (twa + "-" + twc[0] + "-" + twc[1]);

		}
	}

	// 2019/6/25 log
	console.log("multiReservationDateTimeString sorted=" + list_str);

	$('#multiReservationDateTimeString').val(list_str);
}

//2019/6/25 grobal functionに変更(end)




//2019/5/20 grobal functionに変更
// **** 2019/4/30 日付文字列変換メソッド
// そのまま配列代入すると、比較文字列が失敗するため、文字列変換する
function getDateString(date){
	var dt = new Date(date);

    var year = dt.getFullYear();
    // months and days are inserted into the array in the form, e.g "01/01/2009", but here the format is "1/1/2009"
    var month = padNumber(dt.getMonth() + 1);
    var day = padNumber(dt.getDate());
    // This depends on the datepicker's date format
    // var dateString = month + "/" + day + "/" + year;
    var retDateString = year + "/" + month + "/" + day;

	return retDateString;
}


//2019/5/20 grobal functionに変更
// **** 2019/4/30 日付文字列変換メソッド
// そのまま配列代入すると、比較文字列が失敗するため、文字列変換する
function getDateStringDayNum(date, day_num){
	var dt = new Date(date);

    var year = dt.getFullYear();
    // months and days are inserted into the array in the form, e.g "01/01/2009", but here the format is "1/1/2009"
    var month = padNumber(dt.getMonth() + 1);
    var day = padNumber(day_num);
    // This depends on the datepicker's date format
    // var dateString = month + "/" + day + "/" + year;
    var retDateString = year + "/" + month + "/" + day;

	return retDateString;
}



function delSelect(date_num){
	// 削除時にカーソルを削除
	// $("td.day3").find(".ui-state-active").removeClass("ui-state-active");
	// window.confirm('debug hmma02840.js 変更 date_num=' + date_num);	// 表示試験

	console.log("debug-delSelect start date_num=" + date_num);

	// 2019/7/31 検出試験
	var resulta = $("td.day"+date_num).get(0);
	console.log("debug-delSelect resulta=" + resulta );
	if(typeof resulta === "undefined"){
		console.log("debug-delSelect null resulta=" + resulta );
	} else {
		var result = $("td.day"+date_num).get(0).className;
		console.log("debug-delSelect calendarNowCheck result=" + result );
		console.log("debug-delSelect calendarNowCheck find=" + $("td.day"+date_num).get(0).className.indexOf("calendarNowCheck") );
	}

	// 下記２行は不要かも
	// $("td.day" + date_num).get(0).className = $("td.day" + date_num).get(0).className.replace(" calendarCheck", " ");	// 該当日付の設定（下記に変更）

	// 2019/7/31 updated
	// $("td.day" + date_num).removeClass("calendarCheck");	// 該当日付の設定
	var i;
	// 重複のcalendarNowCheckクラス削除
	for(i = 0 ; i < 10 ; i++){
		$("td.day" + date_num).removeClass("calendarNowCheck");	// 該当日付の設定
	}

	// $("td.day" + date_num).get(0).className = $("td.day" + date_num).get(0).className.replace(" ui-datepicker-current-day", " ");	// 該当日付の設定（下記に変更）
	$("td.day" + date_num).removeClass("ui-datepicker-current-day");	// 該当日付の設定

	// 必要
	$("td.day" + date_num).find(".ui-state-active").removeClass("ui-state-active");

	console.log("debug-delSelect end date_num=" + date_num);

}



// 2019/9/6 不要箇所削除(１行CSV形式)
function delCsvCol(strOneLine, strDelWord){
	// 削除結果
	var strRet = '';

	if(strOneLine == '' || strOneLine == null){
		return strRet;
	}

	var strDeletedOneWord = strOneLine.replace(strDelWord, "");
	var strDeletedDoubleCamma = strDeletedOneWord.replace(",,", ",")

	// 先頭１文字目が「,」の場合は１文字目のみ
	var strChkFirst = strDeletedDoubleCamma.slice(0, 1);
	if(strChkFirst == ','){
		strDeletedDoubleCamma = strDeletedDoubleCamma.slice(1);
	}

	// 末尾１文字が「,」の場合は末尾１文字を削除
	var strChkLast = strDeletedDoubleCamma.slice(-1);
	if(strChkLast == ','){
		strDeletedDoubleCamma = strDeletedDoubleCamma.slice(0, -1);
	}

	strRet = strDeletedDoubleCamma;

	console.log("delCsvCol-Return=" + strRet);
	return strRet;
}



// **** 2019/5/20 test added
function funcDelReserveDate(reserveDate, reserveStartTime, reserveEndTime){

	// 予約日一覧の削除ボタン押下時

	var w = "";
	w = reserveDate + "," + reserveStartTime + "～" + reserveEndTime;
	console.log("click-line-ReserveDateTime=" + w);

	// 2019/5/17 日付一覧より削除
	var index = jQuery.inArray(reserveDate, dates);	// 2019/4/30 updated
	console.log("click-line-ReserveDateTime-index=" + index);

	// 2019/7/29 added 削除フラグ設定
	g_del_flg = true;

	if (index >= 0){
		dates.splice(index, 1);
	}

	// var dateString = "2019/04/03";
	var dt = new Date(reserveDate + ' 00:00:00');
	var date = new Date(reserveDate + ' 00:00:00');

	var year = dt.getFullYear();
	// months and days are inserted into the array in the form, e.g "01/01/2009", but here the format is "1/1/2009"
	var month = padNumber(dt.getMonth() + 1);
	var day = dt.getDate();


	// 2019/7/30 updated
	// var chk_dt = new Date(g_date + ' 00:00:00');
	var chk_dt = new Date(g_date);

	var chk_year = chk_dt.getFullYear();
	var chk_month = padNumber(chk_dt.getMonth() + 1);

	// 一覧より削除
	delOneLine(reserveDate);

	// 2019/9/6 選択肢一覧より削除 (start)
	var strDelWord = reserveDate + '-' + reserveStartTime + '-' +  reserveEndTime;
	var strOneLine = $('#multiReservationDateTimeString').val();

	var strReserveList = delCsvCol(strOneLine, strDelWord);
	$('#multiReservationDateTimeString').val(strReserveList);
	// 2019/9/6 選択肢一覧より削除 (end)

	if(year == chk_year && month == chk_month){

		g_last_dateString = reserveDate;
		setLastDateString(g_last_dateString);

		g_last_day = day;

		// カレンダー年月と同一であればカレンダー内削除処理を実施

		var dt = new Date(date);

        var year = dt.getFullYear();
        // months and days are inserted into the array in the form, e.g "01/01/2009", but here the format is "1/1/2009"
        var month = padNumber(dt.getMonth() + 1);
        g_last_day = dt.getDate();
        var day = padNumber(g_last_day);

        g_last_dateString = getDateString(date);
		setLastDateString(g_last_dateString);

		// window.confirm('debug hmma02840.js 日付クリック時date=' + date + ':dateString=' + dateString + ':dt=' + dt);	// 表示試験

		var pScnTenpoGroup = parent.parent.$("#schTenpoGroup").val();
		var pTantouId = $("#tantouId-100").val();
		var pListLimit = $("#multiReservationListLimit").val();
		var pListMonth = $("#multiReservationListMonth").val();

		console.log("schTenpoGroup value (02) value=" + pScnTenpoGroup);
		console.log("pTantouId value (02) value=" + pTantouId);
		console.log("pListLimit value (02) value=" + pListLimit);
		console.log("pListMonth value (02) value=" + pListMonth);

		// 2019/4/29 added:onChangeMonthYearと同じ箇所(start)
		p = {
				"ajaxSchTenpoGroup":pScnTenpoGroup,
				"ajaxOpenDateYear":year,
				"ajaxOpenDateMonth":month	// 2019/5/6
			};

		pGetReservation = {
				"ajaxSchTenpoGroup":pScnTenpoGroup,
				"ajaxTantouId":pTantouId,
				"ajaxOpenDateYear":year,
				"ajaxOpenDateMonth":month,
				"ajaxListMonth":pListMonth,
				"ajaxListLimit":pListLimit
			};

		// 2019/4/29 added(end)

		//サーバロジックをコール（祝日）
		Kumu.Ajax.executeTeedaAjax(hmma_hmma028_hmma02800Page_ajaxGetPublicHoliday, p);
		//サーバロジックをコール（定休日・店休日）
		Kumu.Ajax.executeTeedaAjax(hmma_hmma028_hmma02800Page_ajaxGetHoliday, p);

		g_day = day;	// 2019/5/1 test add
		g_date = date;	// 2019/5/2 test add

		//サーバロジックをコール（予約日）
		// Kumu.Ajax.executeTeedaAjax(hmma_hmma028_hmma02800Page_ajaxGetReservationDate, p);
		Kumu.Ajax.executeTeedaAjax(hmma_hmma028_hmma02840Page_ajaxGetReservationDateThisMonth, pGetReservation);

		//サーバロジックをコール（予約メモ登録日）
		Kumu.Ajax.executeTeedaAjax(hmma_hmma028_hmma02800Page_ajaxGetReservationMemoDate, p);

		console.log("click-line-ReserveDateTime year and month true");
		delOneLine(g_last_dateString);

		delSelect(g_last_day);

		console.log("click-line-ReserveDateTime year and month end");

		// 2019/6/25 add
		sortReserveList();

		// 2019/7/29 確認用
		var dateString = "";
		dateString = getDateStringDayNum(g_date, 1);
	}
}


function setLastDateString(strLastDateTime){
	$('#multiReservationLastDateString').val(strLastDateTime);
}


function setEndTime(){
	// 複数予約表示直後の時間差を終了時刻に指定する

	if($("#multiReservationStartTime").val() == null || $("#multiReservationStartTime").val() == ""){
		$("#multiReservationStartTime").val("00:00");
	}

	var dt_st = new Date('2019/04/01 ' + $("#multiReservationStartTime").val() + ':00');
	dt_st = Date.parse(dt_st);
	var dt_ed = new Date(dt_st + g_time_diff);

	var str_ed = padNumber(dt_ed.getHours()) + ":" + padNumber(dt_ed.getMinutes());

	$("#multiReservationEndTime").text(str_ed);

	// 予備を作成（上記の値が消去される場合があるため）
	$("#oldMultiReservationEndTime").val(str_ed);
}
