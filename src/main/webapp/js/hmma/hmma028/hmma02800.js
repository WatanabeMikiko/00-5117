
var scrollbarTop = null;
var clickFlag = false;
var dragFlag = false;
var ajaxFlag = false;

$(document).ready(function(){

	if($("#isTenpo").text() == ""){
		return ;
	}
	// 日付入力Datepickerの設定
	$('#openDateDatepicker').datepicker({
		defaultDate:document.getElementById("openDate").value,
		dateFormat:'yy/mm/dd',
		showMonthAfterYear:true,
		dayNamesMin : ['日','月','火','水','木','金','土'],
		monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月'],
		beforeShowDay:function(date){
			return [true,"day" + date.getDate()];
		},
		onChangeMonthYear:function(year,month,inst){
			//パラメータ設定
			var p = {
				"ajaxSchTenpoGroup":document.getElementById("schTenpoGroup").value,
				"ajaxOpenDateYear":year,
				"ajaxOpenDateMonth":month
			};
			//サーバロジックをコール（祝日）
			Kumu.Ajax.executeTeedaAjax(hmma_hmma028_hmma02800Page_ajaxGetPublicHoliday, p);
			//サーバロジックをコール（定休日・店休日）
			Kumu.Ajax.executeTeedaAjax(hmma_hmma028_hmma02800Page_ajaxGetHoliday, p);
			//サーバロジックをコール（予約日）
			Kumu.Ajax.executeTeedaAjax(hmma_hmma028_hmma02800Page_ajaxGetReservationDate, p);
			//サーバロジックをコール（予約メモ登録日）
			Kumu.Ajax.executeTeedaAjax(hmma_hmma028_hmma02800Page_ajaxGetReservationMemoDate, p);
		},
		onSelect:function(date) {
			document.getElementById("openDate").value = date;
			//カレンダー選択時はスクロールリセット
			$("#scrollWindowTop").val(0);
			$("#scrollReserveNoteLeft").val(0);
			$("#scrollResetFlg").val(true);
			document.getElementById("doCreate").click();
		}
	});

	//初期表示分
	var openDate = new Date(document.getElementById("openDate").value);
	var year = openDate.getYear();
	if(year < 1900)year += 1900;
	var p = {
		"ajaxSchTenpoGroup":document.getElementById("schTenpoGroup").value,
		"ajaxOpenDateYear":year,
		"ajaxOpenDateMonth":openDate.getMonth() + 1
	};
	//サーバロジックをコール（祝日）
	Kumu.Ajax.executeTeedaAjax(hmma_hmma028_hmma02800Page_ajaxGetPublicHoliday, p);
	//サーバロジックをコール（定休日・店休日）
	Kumu.Ajax.executeTeedaAjax(hmma_hmma028_hmma02800Page_ajaxGetHoliday, p);
	//サーバロジックをコール（予約日）
	Kumu.Ajax.executeTeedaAjax(hmma_hmma028_hmma02800Page_ajaxGetReservationDate, p);
	//サーバロジックをコール（予約メモ登録日）
	Kumu.Ajax.executeTeedaAjax(hmma_hmma028_hmma02800Page_ajaxGetReservationMemoDate, p);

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
	function hmma_hmma028_hmma02800Page_ajaxGetReservationDate(res){
		//予約日一覧から予約日の色を変える
		for(var index=0;index < res.length;index++){
			$("td.day"+res[index]).get(0).className += " calendarCheck";
		}
	}
	//Ajaxレスポンス（予約メモ登録日）
	function hmma_hmma028_hmma02800Page_ajaxGetReservationMemoDate(res){
		//予約日一覧から予約日の色を変える
		for(var index=0;index < res.length;index++){
			$("td.day"+res[index]).get(0).className += " calendarMemo";
		}
	}

	//縦スクロール位置初期位置設定
	if(scrollbarTop == null){
		scrollbarTop = $("#scrollbarContainer").position().top;
	}
	//縦スクロール位置復元
	$(window).scrollTop($("#scrollWindowTop").val());
	//初期表示位置設定
	if($("#scrollResetFlg").val() == "true"){
		$("#scrollResetFlg").val(false);
		var nowTime = $.exDate();
		var startTime = $.exDate($("#startTime").val(),"yyyy/mm/dd hh:mi");
		var endTime = $.exDate($("#endTime").val(),"yyyy/mm/dd hh:mi");
		if(startTime <= nowTime && nowTime < endTime){
			var move = ($("#reserveNote").width() - $("#reserveContainer").width());
			//表示開始の時間を求める（ミリ秒）
			var dispTime = $.exDate();
			dispTime = dispTime - 7200000;//2時間のミリ秒 2h*60m*60s*1000ms=7200000ms
			//表示開始のピクセル数を求める
			var dispPx = Math.round((dispTime - startTime) * 104 / 3600000);//1時間のミリ秒 60m*60s*1000ms=3600000ms
			//表示開始位置のスクロールバーの値を求める
			var dispVal = Math.round(dispPx * 1000 / move);
			//0～1000の範囲を超えている場合丸める
			if(dispVal < 0){
				dispVal = 0;
			}
			if(dispVal > 1000){
				dispVal = 1000;
			}
			$("#scrollReserveNoteValue").val(dispVal);
		}else{
			$("#scrollReserveNoteValue").val(0);
		}
	}

	//予約詳細で変更された予約開始時間までスクロール
	if ($("#update_reservationStartTime").val() != "") {

		var startTime = $.exDate($("#startTime").val(),"yyyy/mm/dd hh:mi");
		var endTime = $.exDate($("#endTime").val(),"yyyy/mm/dd hh:mi");
    //表示開始の時間を求める（ミリ秒）
    var dispTime = $.exDate($("#openDate").val()+" "+$("#update_reservationStartTime").val(), "yyyy/mm/dd hh:mi");

		if(startTime <= dispTime && dispTime < endTime){
	    var move = ($("#reserveNote").width() - $("#reserveContainer").width());
      dispTime = dispTime - 7200000;//2時間のミリ秒 2h*60m*60s*1000ms=7200000ms
      //表示開始のピクセル数を求める
      var dispPx = Math.round((dispTime - startTime) * 104 / 3600000);//1時間のミリ秒 60m*60s*1000ms=3600000ms
      //表示開始位置のスクロールバーの値を求める
      var dispVal = Math.round(dispPx * 1000 / move);
      //0～1000の範囲を超えている場合丸める
      if(dispVal < 0){
      	dispVal = 0;
      }
      if(dispVal > 1000){
      	dispVal = 1000;
      }
      $("#scrollReserveNoteValue").val(dispVal);
		} else {
			$("#scrollReserveNoteValue").val(0);
		}
		$("#update_reservationStartTime").val("");
	}


	//横スクロール位置復元
	var move = ($("#reserveNote").width() - $("#reserveContainer").width());
	if(move > 0){
		var dispLeft = Math.round($("#scrollReserveNoteValue").val() * move / 1000);
		$("#reserveNote").css("left", "-" + dispLeft + "px");
		$("#timeBarModTable").css("left", "-" + dispLeft + "px");
	}else{
		$("#reserveNote").css("left", "0px");
		$("#timeBarModTable").css("left", "0px");
	}

	//スクロールバー
	$("#scrollbar").slider({
		min: 0,
		max: 1000,
		value: $("#scrollReserveNoteValue").val(),
		slide: function( event, ui ) {
			$("#scrollReserveNoteValue").val(ui.value);
			var move = ($("#reserveNote").width() - $("#reserveContainer").width());
			if(move > 0){
				var dispLeft = Math.round(ui.value * move / 1000);
				$("#reserveNote").css("left", "-" + dispLeft + "px");
				$("#timeBarModTable").css("left", "-" + dispLeft + "px");
			}else{
				$("#reserveNote").css("left", "0px");
				$("#timeBarModTable").css("left", "0px");
			}
		}
	});
	setTimeout(function(){
		$("#scrollbar").find("a").removeAttr("href");
	}, 1000);
	sizeScrollbar();
	windowScroll();

	//現在時間の棒
	var nowTimeFunction = function(){
		var nowTime = $.exDate();
		var startTime = $.exDate($("#startTime").val(),"yyyy/mm/dd hh:mi");
		var endTime = $.exDate($("#endTime").val(),"yyyy/mm/dd hh:mi");
		if(startTime <= nowTime && nowTime <= endTime){
			var nowTimePx = Math.round((nowTime - startTime) * 104 / 3600000);//1時間のミリ秒 60m*60s*1000ms=3600000ms
			$("#nowTimeCursor").css("left",(nowTimePx - 3) + "px");
			$("#nowTimeBorder").css("left",(nowTimePx - 1) + "px");
			$("#nowTime").css("display","");
		}else{
			$("#nowTime").css("display","none");
		}
	}
	nowTimeFunction();
	$("#nowTime").everyTime(10000,"clockTimer",nowTimeFunction);//10秒間隔で更新

	//予約表の表示
	$("#reservationTable").css("visibility","visible");

	$("#dragReservationName").val("");
//	$("#dropTimeFrameId").val("");

	//予約ボタンのドラッグ有効
	$(".draggableClass092ejf2").draggable({containment: "#dragArea",
    start : function (event , ui){

    	dragFlag = true;

//        $("#onDragFlg").val("true");

       	//ドラック前の位置
        $("#preTopPx").val($(this).css("top"));
        $("#preLeftPx").val($(this).css("left"));
        var pName = $(this).attr("name");
        if (pName.indexOf("waitingCancelReservationItems") != -1) {
            // キャンセル待ち予約をドラッグした場合:削除ボタンを消去
            var pIndex = pName.substring(pName.indexOf(":")+1, pName.lenght);
            var btnName = "waitingCancelReservationDeleteButton:" + pIndex;
            document.getElementsByName(btnName)[0].style.display = "none";
        }
    } ,
//    drag : function (event , ui) {

        //console.log(ui.position.top);
        //console.log(ui.position.left);
//    } ,
    stop : function (event , ui){
        //console.log("drag stop");

        //console.log(ui.position.top);
        //console.log(ui.position.left);
        //console.log(event , ui);

     		$("#onDragPositionTop").val(ui.position.top);
     		$("#onDragPositionLeft").val(ui.position.left);

				//ドラッグした予約のname属性
        $("#dragReservationName").val($(this).attr("name"));

        if ($("#dropTimeFrameId").val() == "") {
        		alert("予約の変更に失敗しました。再度、実行してください。");
        		//ドラッグ位置を無効にして再描画
            $('#onDragTantouReservationIndex').val("");
            $('#onDragReservationIndex').val("");
            $('#onDragNotSetReservationIndex').val("");
            $('#onDragPositionTop').val("");
            $('#onDragPositionLeft').val("");
        		$('#doCreate').click();

        } else {
	        dragStopAlert();
        }
    },
    distance:20
	});

	$("a[id=reservation]").bind({
		"touchstart mousedown":function(e){
			clickFlag = true;
		},
		"touchend mouseup":function(e){
			if(clickFlag && !dragFlag && !ajaxFlag){
				$(this).find("#reservationButton").click();
			}
			clickFlag = false;
			dragFlag = false;
		}
	});

	$("a[id=notSetReservation]").bind({
		"touchstart mousedown":function(e){
			clickFlag = true;
		},
		"touchend mouseup":function(e){
			if(clickFlag && !dragFlag && !ajaxFlag){
				$(this).find("#notSetReservationButton").click();
			}
			clickFlag = false;
			dragFlag = false;
		}
	});

	$(".timelyDiv").droppable({
    accept : ".draggableClass092ejf2" , // 受け入れる要素を指定
    drop : function(event , ui){ // ドロップされた時に動きます

        //console.log("drop");

        //ドロップした位置の時間枠のid属性（WEB予約枠か否かの判断で使用）
        $("#dropTimeFrameId").val($(this).attr("id"));
        //dragStopAlert();
    }
  });

	// キャンセル待ち予約の削除ボタンクリック時の動作
	$(".waitingCancelReserveBoxDeleteButton").click(function() {
		if (window.confirm("このキャンセル待ちを削除しますか？")) {
			var pName = $(this).attr("name");
			var pIndex = pName.substring(pName.indexOf(":")+1, pName.lenght);
			$('#waitingCancelReservationDeleteIndex').val(pIndex);
			$('#doDeleteWaitingCancelReservation').click();
		}
	});

  //過去担当者の予約
	if ("true" == $("#invalidDragFlg").val()) {
		alert("過去担当者への移動はできません。");
		$("#invalidDragFlg").val("false");
		//ドラッグ位置を無効にして再描画
    $('#onDragTantouReservationIndex').val("");
    $('#onDragReservationIndex').val("");
    $('#onDragNotSetReservationIndex').val("");
    $('#onDragPositionTop').val("");
    $('#onDragPositionLeft').val("");
		$('#doCreate').click();
  }

	//メイン担当の移動不可メッセージ表示
	if ("true" == $("#msgPost00808UpdateDorg3").val()) {
		alert("メイン施術者を未設定に移動することは出来ません。\nメイン施術者を変更してから再度移動を行って下さい。");
		$("#msgPost00808UpdateDorg3").val("false");
		//ドラッグ位置を無効にして再描画
    $('#onDragTantouReservationIndex').val("");
    $('#onDragReservationIndex').val("");
    $('#onDragNotSetReservationIndex').val("");
    $('#onDragPositionTop').val("");
    $('#onDragPositionLeft').val("");
		$('#doCreate').click();
	}

	if ("true" == $("#alertMessageFlg").val()) {
		window.alert($("#alertMessage").val());

		$("#alertMessageFlg").val("false");
		$("#alertMessage").val("");
		//ドラッグ位置を無効にして再描画
    $('#onDragTantouReservationIndex').val("");
    $('#onDragReservationIndex').val("");
    $('#onDragNotSetReservationIndex').val("");
    $('#onDragPositionTop').val("");
    $('#onDragPositionLeft').val("");
		$('#doCreate').click();
	}

	if ("true" == $("#displayConfirmFlg").val()) {

		//キャンセル
		if(!confirmReservation()) {
			//ドラッグ位置を無効にして再描画
    	$('#onDragTantouReservationIndex').val("");
    	$('#onDragReservationIndex').val("");
    	$('#onDragNotSetReservationIndex').val("");
    	$('#onDragPositionTop').val("");
    	$('#onDragPositionLeft').val("");
			$('#doCreate').click();
		} else {
		//OK
			//再度、更新
			$('#doDragStop').click();
		}
	} else {
		//ドラッグ位置の初期化
		$('#onDragTantouReservationIndex').val("");
		$('#onDragReservationIndex').val("");
   	$('#onDragNotSetReservationIndex').val("");
		$('#onDragPositionTop').val("");
		$('#onDragPositionLeft').val("");
	}

});

/**
 * ドラッグ位置をサーバに渡す
 */
function dragStopAlert() {

/*
	//ドラッグストップ、ドロップ両方の	イベント完了後に実行
	if ($("#dragReservationName").val() == "" || $("#dropTimeFrameId").val() == "") {
		return;
	}
*/
	var rName = $("#dragReservationName").val();

	// 予約不可フラグ初期化
	$("#impossibleReserveConfirmedFlg").val("false");

	//ヘルプ時間外確認済みフラグ初期化
	$("#confirmedHelpMessageFlg").val("false");
	$("#confirmedHelpOutTimeMessageFlg").val("false");

	// 指名無し予約で空きスタッフ無しフラグ初期化
	$("#noFreeStaffConfirmedFlg").val("false");
	// 全スタッフ予約対応数超過フラグ初期化
	$("#ngOverLimitAllConfirmedFlg").val("false");
	// 満席フラグ初期化
	$("#ngOverSeatConfirmedFlg").val("false");
	// 対応不可能商品フラグ初期化
	$("#ngServiceGoodsConfirmedFlg").val("false");
	// 特定機材フラグ初期化
	$("#equipmentConfirmedFlg").val("false");
	// 営業時間外フラグ初期化
	$("#offHourConfirmedFlg").val("false");

	//確認メッセージ表示フラグ初期化
	$("#displayConfirmFlg").val("false");

	//ダイアログメッセージ表示フラグオフ
	$("#alertMessageFlg").val("false");

	//予約ボタン
	rButton = $("a[name=" + rName + "]");

	//Ajaxレスポンス
	//担当者予約の場合、担当者一人と複数でアラートメッセージを変える
	function hmma_hmma028_hmma02800Page_ajaxReservationStaffCount(res){

		var msg;
		var not_move = false;

		//担当者が複数
		if (res > 1) {
			if ($("#endTimeBlock").val() == "true") {
				not_move = true;
			} else {
				//標準VIEW、商品部門別VIEW
				if ($("#viewKbn").val() != "2") {
					msg = "複数担当の予約を移動します。よろしいですか？";
				} else {
					//スタッフ別VIEW
					msg = "複数担当の予約を移動します。よろしいですか？\n\n" +
						"[施術スタッフの担当開始時間]、[特定機材の使用開始時間]\nは、" +
						"移動後の予約開始時間に変更されます。\n" +
						"それぞれの開始時間が予約開始時間と一致しない場合は\n移動後に修正してください。";
				}
			}
		} else {
		//担当者が一人
			msg = "予約を移動します。よろしいですか？";
		}

		// 終了時間が操作できない場合は複数のスタッフを保有する予約のドラッグは無効 (not_move = true)
		if (not_move) {
			window.alert("終了時間が操作できない場合は複数担当の予約を移動できません。");

			//ドラッグ前の位置に戻す
			rButton.css("top", $("#preTopPx").val());
			rButton.css("left", $("#preLeftPx").val());
			$('#onDragTantouReservationIndex').val("");
			$('#onDragReservationIndex').val("");
			$('#onDragNotSetReservationIndex').val("");
			$('#onDragPositionTop').val("");
			$('#onDragPositionLeft').val("");
			$("#dragReservationName").val("");
			$("#dropTimeFrameId").val("");
			return;
		}

		if (!window.confirm(msg)) {
			//ドラッグ前の位置に戻す
			rButton.css("top", $("#preTopPx").val());
			rButton.css("left", $("#preLeftPx").val());

    	$('#onDragTantouReservationIndex').val("");
    	$('#onDragReservationIndex').val("");
    	$('#onDragNotSetReservationIndex').val("");
    	$('#onDragPositionTop').val("");
    	$('#onDragPositionLeft').val("");

			$("#dragReservationName").val("");
			$("#dropTimeFrameId").val("");

			return;
		} else {
			$('#doDragStop').click();
		}
	}

  //担当者予約のドラッグ
  if (rName.indexOf("tantouReservationItems") != -1) {

    	//リストインデックス
    	var tantouReservationIndex = rName.substring(rName.indexOf(":")+1, rName.lenght);
    	tantouReservationIndex = tantouReservationIndex.substring(0, tantouReservationIndex.indexOf(":"));
    	var reservationIndex = rName.substring(rName.indexOf("reservationItems"), rName.lenght);
    	reservationIndex = reservationIndex.substring(reservationIndex.indexOf(":")+1, reservationIndex.indexOf(":("));

    	$("#onDragTantouReservationIndex").val(tantouReservationIndex);
    	$("#onDragReservationIndex").val(reservationIndex);

    	rName = rName.substring(rName.indexOf("(")+1, rName.indexOf(")"))
    	//会社コード
    	var companyCd = rName.substring(0, rName.indexOf(":"));
    	rName = rName.substring(rName.indexOf(":")+1, rName.lenght);
    	//店舗コード
    	var officeCd = rName.substring(0, rName.indexOf(":"));
    	rName = rName.substring(rName.indexOf(":")+1, rName.lenght);
    	//端末ID
    	var termId = rName.substring(0, rName.indexOf(":"));
    	rName = rName.substring(rName.indexOf(":")+1, rName.lenght);
    	//予約コード
    	var reservationCd = rName.substring(0, rName.lenght);

    	//パラメータ設定
    	//var p = {"ajaxCompanyCd":companyCd, "ajaxOfficeCd":officeCd, "ajaxTermId":termId, "ajaxReservationCd":reservationCd, timeout : 30, onTimeout : func2};
    	var p = {"ajaxCompanyCd":companyCd, "ajaxOfficeCd":officeCd, "ajaxTermId":termId, "ajaxReservationCd":reservationCd,
    			"onLoading" : function(){
    				ajaxFlag = true;
    				$(".draggableClass092ejf2").draggable("disable");
    			},
    			"onLoaded" : function(){
    				$(".draggableClass092ejf2").draggable("enable");
    				ajaxFlag = false;
    			}
    		};
    	//予約の担当者人数を取得
    	Kumu.Ajax.executeTeedaAjax(hmma_hmma028_hmma02800Page_ajaxReservationStaffCount, p);

  //担当者未設定予約のドラッグ
  } else if (rName.indexOf("notSetReservationItems") != -1) {

    	//リストインデックス
    	var notSetReservationIndex = rName.substring(rName.indexOf(":")+1, rName.lenght);

    	$("#onDragNotSetReservationIndex").val(notSetReservationIndex);

    	if (!window.confirm("予約を移動します。よろしいですか？")) {
    		//ドラッグ前の位置に戻す
    		rButton.css("top", $("#preTopPx").val());
    		rButton.css("left", $("#preLeftPx").val());

        $('#onDragTantouReservationIndex').val("");
        $('#onDragReservationIndex').val("");
        $('#onDragNotSetReservationIndex').val("");
        $('#onDragPositionTop').val("");
        $('#onDragPositionLeft').val("");

    		$("#dragReservationName").val("");
    		$("#dropTimeFrameId").val("");

    		return;
    	} else {
	    	$('#doDragStop').click();
    	}
  } else if (rName.indexOf("waitingCancelReservationItems") != -1) {
	  var wName = rName;
	  var wClassName = wName.substring(0, wName.indexOf(":"));
	  wName = wName.substring(wName.indexOf(":") + 1);
	  var waitingCancelReservationIndex = wName;

	  if (!window.confirm("この場所へキャンセル待ちを移動しますか？")) {
		  //ドラッグ前の位置に戻す
		  rButton.css("top", $("#preTopPx").val());
		  rButton.css("left", $("#preLeftPx").val());
		  $('#onDragTantouReservationIndex').val("");
		  $('#onDragReservationIndex').val("");
		  $('#onDragNotSetReservationIndex').val("");
		  $('#onDragPositionTop').val("");
		  $('#onDragPositionLeft').val("");

		  // 消去していた削除ボタンを復活させる
		  var btnName = "waitingCancelReservationDeleteButton:" + waitingCancelReservationIndex;
		  document.getElementsByName(btnName)[0].style.display = "";

		  return;
	  } else {
		  // 移動したキャンセル待ち予約の index を取得する
		  $('#onDragWaitingCancelReservationIndex').val(waitingCancelReservationIndex);

		  // ドラッグエリアの左上端の座標を取得する
		  var off = $('#dragArea').offset();
		  $('#dragAreaTop').val(off.top);
		  $('#dragAreaLeft').val(off.left);
		  $('#dragAreaWidth').val($("#dragArea").width());

		  $('#doDragStop').click();
	  }
	  return;
  } else {
		alert("予約の変更に失敗しました。再度、実行してください。" + rName);
		//ドラッグ位置を無効にして再描画
    $('#onDragTantouReservationIndex').val("");
    $('#onDragReservationIndex').val("");
    $('#onDragNotSetReservationIndex').val("");
    $('#onDragWaitingCancelReservationIndex').val("");
    $('#onDragPositionTop').val("");
    $('#onDragPositionLeft').val("");
		$('#doCreate').click();
  }
}

/**
 * 画面サイズ変更時に動作
 */
$(window).resize(function() {
	sizeScrollbar();
});

/**
 * 画面の縦スクロール時に動作
 */
$(window).scroll(function(){
	$("#scrollWindowTop").val($(window).scrollTop());
	windowScroll();
});

/**
 * スクロールバー初期化
 */
function sizeScrollbar() {

	//スクロールバー枠サイズ修正
	$("#scrollbarWrap").width(0);
	$("#scrollbarWrap").width($("#reserveContainer").width());

	//つまみの大きさ設定
	var move = $("#reserveNote").width() - $("#reserveContainer").width();
	var handleSize = 0;
	if(move > 0){
		handleSize = Math.round($("#reserveContainer").width() - (move * $("#reserveContainer").width() / $("#reserveNote").width())) - 2;
	}else{
		handleSize = $("#reserveContainer").width() - 2;
	}
	$("#scrollbar").find( ".ui-slider-handle" ).css({
		"width": handleSize,
		"margin-left": -handleSize / 2 - 1
	});

	//スクロールバー稼動部分サイズ修正
	var scWidth = Math.round($("#reserveContainer").width() - handleSize) - 2;
	if(scWidth < 0){
		scWidth = 0;
	}
	$("#scrollbar").width(scWidth);

	//表示位置補正
	if(move > 0){
		var dispLeft = Math.round($("#scrollReserveNoteValue").val() * move / 1000);
		$("#reserveNote").css("left", "-" + dispLeft + "px");
		$("#timeBarModTable").css("left", "-" + dispLeft + "px");
	}else{
		$("#reserveNote").css("left", "0px");
		$("#timeBarModTable").css("left", "0px");
	}

}

/**
 * 画面縦スクロール時の処理
 */
function windowScroll(){
	if($(window).scrollTop() > scrollbarTop){
		$("#scrollbarContainer").addClass("displaytop");
		$("#timeBarMod").removeClass("timeBarNone");
		$("#timeBarMod").addClass("timeBarActive");
	}
	else{
		$("#scrollbarContainer").removeClass("displaytop");
		$("#timeBarMod").removeClass("timeBarActive");
		$("#timeBarMod").addClass("timeBarNone");
	}
}

/**
 * 店舗グループ選択ウィンドウを開く
 */
function openTenpoGroupDialog(groupFlg,btnId){

	// 他のモーダルの内容を破棄する。
	$("#reservationModal").html("");

	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにてhmma02900を参照する。
	html = '<a id="close" style="display:none;">close</a><iframe width="944px" height="660px" src="../hmma029/hmma02900.html?groupFlg=' + groupFlg + '&newwindow=true" frameborder="0"/>';
	$("#tenpoGroupModal").html( html );

	// 店舗グループ選択モーダル設定
	$('#tenpoGroupModal').lightbox_me({
        centered : true,
        overlaySpeed : 0,
        lightboxSpeed : 0,
        closeSelector : "#close",
        closeClick : false
    });

}

/**
 * 店舗グループ選択モーダル処理後のcallback関数
 * @param tenpoGroupNo
 * @param tenpoGroupKbn
 * @param tenpoGroupClass
 * @param tenpoGroupName
 */
function callBackTenpoGroupDialog(tenpoGroupNo,tenpoGroupKbn,tenpoGroupClass,tenpoGroupName) {

	$("#schTenpoGroup").val(tenpoGroupNo);
	$("#scrollWindowTop").val(0);
	$("#scrollReserveNoteLeft").val(0);
	$("#scrollResetFlg").val(true);

	parent.$('#doChangeTenpo').click();
}

/**
 * 予約管理ダイアログ（会員一覧）を開く
 */
function openKaiinDialog(reservationDialogKbn,officeCd,haUserId,haUserName,openDate,selectTime,reservationFrameKbn){

	// 他のモーダルの内容を破棄する。
	$("#tenpoGroupModal").html("");

	$("#scrollWindowTop").val($(window).scrollTop());
	$("#scrollReserveNoteLeft").val(parseInt($("#reserveNote").css("left").replace("px","")));
	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにてhmma02801を参照する。
	var src = "";
	if($("#ctiTelNo").val() == null || $("#ctiTelNo").val() == ""){
		src = "./hmma02801.html?reservationDialogKbn=" + reservationDialogKbn
		+ "&officeCd=" + officeCd + "&haUserId=" + encodeURI(haUserId) + "&haUserName=" + encodeURI(haUserName)
		+ "&openDate=" + encodeURI(openDate) + "&selectTime=" + encodeURI(selectTime)
		+ "&tentativeFlg=false"
		+ "&reservationFrameKbn=" + reservationFrameKbn
		+ "&staffViewStartDate=" + encodeURI($("#openDate").val())
		+ "&viewKbn=" + $("#viewKbn").val();
	}else{
		if($("#ctiKokyakuCd").val() == null || $("#ctiKokyakuCd").val() == ""){
			src = "./hmma02803.html?reservationDialogKbn=" + reservationDialogKbn
			+ "&officeCd=" + officeCd + "&haUserId=" + encodeURI(haUserId) + "&haUserName=" + encodeURI(haUserName)
			+ "&openDate=" + encodeURI(openDate) + "&selectTime=" + encodeURI(selectTime)
			+ "&tentativeFlg=false"
			+ "&reservationFrameKbn=" + reservationFrameKbn
			+ "&kyaTel=" + $("#ctiTelNo").val()
    	+ "&staffViewStartDate=" + encodeURI($("#openDate").val())
			+ "&viewKbn=" + $("#viewKbn").val();
		}else{
			if($("#ctiKokyakuCd").val().split(",").length > 1){
				src = "./hmma02802.html?reservationDialogKbn=" + reservationDialogKbn
				+ "&officeCd=" + officeCd + "&haUserId=" + encodeURI(haUserId) + "&haUserName=" + encodeURI(haUserName)
				+ "&openDate=" + encodeURI(openDate) + "&selectTime=" + encodeURI(selectTime)
				+ "&tentativeFlg=false"
				+ "&reservationFrameKbn=" + reservationFrameKbn
				+ "&schKyaTel=" + $("#ctiTelNo").val()
	    	+ "&staffViewStartDate=" + encodeURI($("#openDate").val())
				+ "&viewKbn=" + $("#viewKbn").val();
			}else{
				src = "./hmma02804.html?reservationDialogKbn=" + reservationDialogKbn
				+ "&officeCd=" + officeCd + "&haUserId=" + encodeURI(haUserId) + "&haUserName=" + encodeURI(haUserName)
				+ "&openDate=" + encodeURI(openDate) + "&selectTime=" + encodeURI(selectTime)
				+ "&tentativeFlg=false"
				+ "&reservationFrameKbn=" + reservationFrameKbn
				+ "&kokyakuCd=" + $("#ctiKokyakuCd").val()
	    	+ "&staffViewStartDate=" + encodeURI($("#openDate").val())
				+ "&viewKbn=" + $("#viewKbn").val();
			}
		}
	}
	html = '<a id="close" style="display:none;">close</a><iframe width="926px" height="615px" src="' + src + '" frameborder="0" scrolling="no"/>';
	$("#reservationModal").html( html );



        console.log(src);

	// 予約モーダル設定
	$('#reservationModal').lightbox_me({
        centered : true,
        overlaySpeed : 0,
        lightboxSpeed : 0,
        closeSelector : "#close",
        closeClick : false
    });
}



/**
 * 予約ダイアログを開く（2019/5追加）
 */
function openYoyakuDialog(reservationDialogKbn,officeCd,haUserId,haUserName,openDate,selectTime,reservationFrameKbn,kokyakuCd){
	src = "./hmma02804.html?reservationDialogKbn=" + reservationDialogKbn
	+ "&officeCd=" + officeCd + "&haUserId=" + encodeURI(haUserId) + "&haUserName=" + encodeURI(haUserName)
	+ "&openDate=" + encodeURI(openDate) + "&selectTime=" + encodeURI(selectTime)
	+ "&tentativeFlg=false"
	+ "&reservationFrameKbn=" + reservationFrameKbn
	// + "&kokyakuCd=" + $("#ctiKokyakuCd").val()
	// + "&kokyakuCd=" + $("#kokyakuCd-100").val()
	+ "&kokyakuCd=" + kokyakuCd
+ "&staffViewStartDate=" + encodeURI($("#openDate").val())
	+ "&viewKbn=" + $("#viewKbn").val();

	html = '<a id="close" style="display:none;">close</a><iframe width="926px" height="615px" src="' + src + '" frameborder="0" scrolling="no"/>';
	$("#reservationModal").html( html );

	console.log(src);

	// 予約モーダル設定
	$('#reservationModal').lightbox_me({
        centered : true,
        overlaySpeed : 0,
        lightboxSpeed : 0,
        closeSelector : "#close",
        closeClick : false
    });
}




/**
 * 予約管理ダイアログ（予約編集）を開く
 */
function openReservationDialog(reservationDialogKbn,officeCd,termId,reservationCd,haUserId,haUserName,frameWebRegFlg,frameMissMatch){

//	//ドラッグ時のonClickは無効
//	if ("true" == $("#onDragFlg").val()) {
//		$("#onDragFlg").val("false")
//		return;
//	}

	// 他のモーダルの内容を破棄する。
	$("#tenpoGroupModal").html("");

	$("#scrollWindowTop").val($(window).scrollTop());
	$("#scrollReserveNoteLeft").val(parseInt($("#reserveNote").css("left").replace("px","")));
	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにてhmma02801を参照する。
	src = "./hmma02801.html?reservationDialogKbn=" + reservationDialogKbn + "&officeCd="
		+ officeCd + "&termId=" + encodeURI(termId) + "&reservationCd=" + reservationCd
		+ "&haUserId=" + encodeURI(haUserId) + "&haUserName=" + encodeURI(haUserName)
		+ "&tentativeFlg=false"
		+ "&frameWebRegFlg="+frameWebRegFlg
		+ "&frameMissMatch="+frameMissMatch
   	+ "&staffViewStartDate=" + encodeURI($("#openDate").val())
		+ "&viewKbn=" + $("#viewKbn").val();
	html = '<a id="close" style="display:none;">close</a><iframe width="926px" height="615px" src="' + src + '" frameborder="0" scrolling="no"/>';
	$("#reservationModal").html( html );

	// 予約モーダル設定
	$('#reservationModal').lightbox_me({
        centered : true,
        overlaySpeed : 0,
        lightboxSpeed : 0,
        closeSelector : "#close",
        closeClick : false
    });
}

/**
 * 仮予約管理ダイアログ（会員一覧）を開く
 */
function openTentativeKaiinDialog(officeCd,termId, haUserId,haUserName,reservationCd,openDate,selectTime){

	// 他のモーダルの内容を破棄する。
	$("#tenpoGroupModal").html("");

	$("#scrollWindowTop").val($(window).scrollTop());
	$("#scrollReserveNoteLeft").val(parseInt($("#reserveNote").css("left").replace("px","")));
	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにてhmma02801を参照する。
	src = "./hmma02801.html?"
	+ "officeCd=" + officeCd + "&haUserId=" + encodeURI(haUserId) + "&haUserName=" + encodeURI(haUserName)
	+ "&termId=" + encodeURI(termId)
	+ "&reservationCd=" + reservationCd
	+ "&openDate=" + encodeURI(openDate) + "&selectTime=" + encodeURI(selectTime)
	+ "&tentativeFlg=true"
 	+ "&staffViewStartDate=" + encodeURI($("#openDate").val())
	+ "&viewKbn=" + $("#viewKbn").val();
	html = '<a id="close" style="display:none;">close</a><iframe width="926px" height="615px" src="' + src + '" frameborder="0" scrolling="no"/>';
	$("#reservationModal").html( html );

	// 予約モーダル設定
	$('#reservationModal').lightbox_me({
        centered : true,
        overlaySpeed : 0,
        lightboxSpeed : 0,
        closeSelector : "#close",
        closeClick : false
    });
}


(function(){
if ((navigator.userAgent.indexOf('Android') > 0 && navigator.userAgent.indexOf('Mobile') > 0) || navigator.userAgent.indexOf('iPod') > 0 || (navigator.userAgent.indexOf('iPhone') > 0 && navigator.userAgent.indexOf('iPad') == -1)) {
	//スマホ（iPhone,iPod touch,Android）の場合
	document.write('<link type="text/css" rel="stylesheet" href="../../../css/hmma/hm028/hm028-sp.css"/>');
}else if(navigator.userAgent.indexOf('Android') > 0){
	//Androidタブレットの場合
}else if(navigator.userAgent.indexOf('iPad') > 0){
	//iPadの場合
	document.write('<link type="text/css" rel="stylesheet" href="../../../css/hmma/hm028/hm028-sp.css"/>');
}else{
	//その他
}
})();

/**
 * 予約メモ保存
 */
function reservationMemoSave(){

	if($("#reservationMemoText").val().length > 1000){
		$("#reservationMemoMessage").html("文字数制限を超えています。<br/>1000文字以内で入力して下さい。<br/>（現在" + $("#reservationMemoText").val().length + "文字）");
		$("#reservationMemoMessage").css("display","");
		return;
	}

	//パラメータ設定
	var p = {
		"reservationMemoCompanyCd":$("#reservationMemoCompanyCd").val(),
		"reservationMemoOfficeCd":$("#reservationMemoOfficeCd").val(),
		"reservationMemoReservationDate":$("#reservationMemoReservationDate").val(),
		"reservationMemoText":encodeURI($("#reservationMemoText").val()),
		"reservationMemoHaUserId":$("#reservationMemoHaUserId").val()
	};

	//サーバロジックをコール
	Kumu.Ajax.executeTeedaAjax(hmma_hmma028_hmma02800Page_ajaxSetReservationMemo, p);

	//Ajaxレスポンス
	function hmma_hmma028_hmma02800Page_ajaxSetReservationMemo(res){
		if(res){
			$("#reservationMemoMessage").html("メモを保存しました。");
			$("#reservationMemoMessage").css("display","");
			setTimeout(function(){$("#reservationMemoMessage").css("display","none");},1500);
		}
	}

}

