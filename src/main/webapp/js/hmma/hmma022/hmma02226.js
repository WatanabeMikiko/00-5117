/**
 * スーパーテーブル
 */
window.onload = function(){

	if($("#isTenpo").text() == ""){
		return ;
	}

	var varFixedCols = 3;
	if($("#doHmma02229999AuthFlg").val() == "false"){
		varFixedCols = 2;
	}

	var height = document.getElementById("ggcaTable").clientHeight;
	new superTable("ggcaTable", {
		fixedCols : varFixedCols,
		headerRows : 3,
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
			height -= (document.getElementById("mainContainer").offsetHeight - document.getElementById("ggcaContainer").offsetHeight);

			//650ピクセルを下回る場合、650ピクセルか表の高さ+20の小さい方を指定する
			if(height < 500){
				if(document.getElementById("ggcaTable").offsetHeight < 480){
					height = document.getElementById("ggcaTable").offsetHeight + 20;
				}else{
					height = 500;
				}
			}

			//containerの高さをピクセル指定で設定する
			document.getElementById("ggcaContainer").style.height = height + "px";

			//containerの幅をピクセル指定で設定する（mainContainerの幅を設定）
			document.getElementById("ggcaContainer").style.width = document.getElementById("mainContainer").offsetWidth + "px";

		}
	});

	if(document.getElementById("graphViewFlg").value == "true"){
		callHmma02226Graph();
		document.getElementById("graphViewFlg").value = "false";
	}
}

/**
 * グラフウインドウの呼び出し
 */
function callHmma02226Graph(){

	var analyzeSta = document.getElementById('analyzeStaPara').value;
  var analyzeEnd = document.getElementById('analyzeEndPara').value;
	//店舗グループ
  var schTenpoGroup = document.getElementById('schTenpoGroup').value;

	var w		=800;
	var h		=700;
	var winName = "";
	var Width   = "width="   + w;
	var Height  = ",height=" + h;
	var Left    = ",left="   + ((screen.width - w) / 2);
	var Top     = ",top="    + ((screen.height- h) / 2);
	var Option = "status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,";
	var features = Option + Width + Height + Left + Top;
	winName = window.open("../hmma022/hmma02226Graph.html?analyzeSta=" + analyzeSta + "&analyzeEnd=" + analyzeEnd + "&schTenpoGroup=" + schTenpoGroup,winName,features);
	if (window.focus) {
		winName.focus();
	}
}
