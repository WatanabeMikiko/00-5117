window.onload = function() {
	var mySt = new superTable("salesResultsTable", {
		fixedCols : 2,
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
			height -= (document.getElementById("mainContainer").offsetHeight - document.getElementById("salesResultsContainer").offsetHeight);
			
			//500ピクセルを下回る場合、500ピクセルか表の高さ+20の小さい方を指定する
			if(height < 500){
				if(document.getElementById("salesResultsTable").offsetHeight < 480){
					height = document.getElementById("salesResultsTable").offsetHeight + 20;
				}else{
					height = 500;
				}
			}
			
			//containerの高さをピクセル指定で設定する
			document.getElementById("salesResultsContainer").style.height = height + "px";
			
			//containerの幅をピクセル指定で設定する（mainContainerの幅を設定）
			document.getElementById("salesResultsContainer").style.width = document.getElementById("mainContainer").offsetWidth + "px";
		}
	});
	periodCalendarRefresh();
}

