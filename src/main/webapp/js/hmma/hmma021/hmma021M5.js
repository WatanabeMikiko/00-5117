$(document).ready(function(){
	settingJqueryYmPicker();
	if($("#salesDailySummaryDtaskProcessing").val() == "false"){
		var mySt = new superTable("jissekiTable", {
			fixedCols : 1,
			headerRows : 2,
			onStart : function () {
				//高さ設定
				var height;
				//画面の高さ取得
				if(window.innerHeight){
					height = window.innerHeight;
				}else if(document.documentElement && document.documentElement.clientHeight){
					height = document.documentElement.clientHeight;
				}else if(document.body && document.body.clientHeight){
					height = document.body.clientHeight;
				}

				//ヘッダーと表以外の高さを引く（表はデフォルトで高さ0となっているためmainContainerの高さを引けばよい）
				height -= (document.getElementById("mainContainer").offsetHeight - document.getElementById("jissekiContainer").offsetHeight);

				//500ピクセルを下回る場合、500ピクセルか表の高さ+20の小さい方を指定する
				if(height < 500){
					if(document.getElementById("jissekiTable").offsetHeight < 480){
						height = document.getElementById("jissekiTable").offsetHeight + 20;
					}else{
						height = 500;
					}
				}

				//containerの高さをピクセル指定で設定する
				document.getElementById("jissekiContainer").style.height = height + "px";

				//containerの幅をピクセル指定で設定する（mainContainerの幅を設定）
				document.getElementById("jissekiContainer").style.width = document.getElementById("mainContainer").offsetWidth + "px";

			}
		});
	}
});

function settingJqueryYmPicker() {
	$('#analyzeSta').ympicker({
		showOn: 'button',
		buttonImage: '../../../img/jquery/datepicker/calendar.gif',
		buttonImageOnly: true,
		buttonText:"開始月",
		monthNames: ['1月','2月','3月','4月','5月','6月','7月','8月','9月','10月','11月','12月'],
		monthNamesShort: ['1月','2月','3月','4月','5月','6月','7月','8月','9月','10月','11月','12月'],
		dateFormat: 'yy/mm',
	});
	$('#analyzeEnd').ympicker({
		showOn: 'button',
		buttonImage: '../../../img/jquery/datepicker/calendar.gif',
		buttonImageOnly: true,
		buttonText:"終了月",
		monthNames: ['1月','2月','3月','4月','5月','6月','7月','8月','9月','10月','11月','12月'],
		monthNamesShort: ['1月','2月','3月','4月','5月','6月','7月','8月','9月','10月','11月','12月'],
		dateFormat: 'yy/mm',
	});
}

function outputSubmit() {
	$("#monthSelected").val(true);
	$("form[id^='hmma021']").get(0).submit();
}
