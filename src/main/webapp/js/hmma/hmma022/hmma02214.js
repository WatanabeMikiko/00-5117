window.onload = function() {
	if($("#isTenpo").text() == ""){
		return ;
	}

	var mySt = new superTable("couponListTable", {
		fixedCols : 1,
		headerRows : 4,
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

			//containerの幅をピクセル指定で設定する（mainContainerの幅を設定）
			document.getElementById("couponListContainer").style.width = document.getElementById("mainContainer").offsetWidth + "px";

			//ヘッダーと表以外の高さを引く（表はデフォルトで高さ0となっているためmainContainerの高さを引けばよい）
			height -= (document.getElementById("mainContainer").offsetHeight - document.getElementById("couponListContainer").offsetHeight);

			//500ピクセルを下回る場合、500ピクセルか表の高さ+20の小さい方を指定する
			if(height < 500){
				if(document.getElementById("couponListTable").offsetHeight < 480){
					height = document.getElementById("couponListTable").offsetHeight + 20;
				}else{
					height = 500;
				}
			}

			//containerの高さをピクセル指定で設定する
			document.getElementById("couponListContainer").style.height = height + "px";

		}
	});
}

//クーポン詳細画面
function openCoupon(clIndex){

	window.open("hmma02220.html?clIndex=" + clIndex,'クーポン詳細','width=500,height=430,menubar=no,toolbar=no,location=no,status=no,resizable=no,scrollbars=no');

}
