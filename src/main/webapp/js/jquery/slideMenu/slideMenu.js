//=============================
//関数：サイドメニュー
//=============================
function setSideMenu() {
// ■ページ読込み完了時
	//パネルの初期設定のwidthを取得しておく
	var panel_DefW = $("#slide_panel").width();
	//メニュの表示幅（クリックできる範囲）
	var btn_DefW = 20;
	//パネルの横幅をボタンの横幅だけにしておく
	$('#slide_panel').width(btn_DefW);

	$('.menu_off').click(function() {
		//$('#panel').toggle('slow');
		//ボタンの横幅よりも、パネル全体の横幅が広い時＝開いてる時
		if($("#slide_panel").width() > btn_DefW){
			//横幅=ボタンの横幅 へアニメーション
			w = btn_DefW;
		}else{
			//横幅=初期値 へアニメーション
			w = panel_DefW;
		}
		$("#slide_panel").animate({
			width: w
		}, "slow",
		function(){
			//アニメーションが終わってclass変更
			$('.menu_off').toggleClass('active');
		});
	});
}

