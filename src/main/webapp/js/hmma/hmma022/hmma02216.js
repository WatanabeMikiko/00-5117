window.onload = function() {

	if($("#isTenpo").text() == ""){
		return ;
	}

	var mySt = new superTable("couponListTable", {
		fixedCols : 2,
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

/**
 * クーポン別 クーポン返信期間グラフウインドウの呼び出し
 * @param selDateDsp :
 */
function callHmma02216GraphCoupon(couponNo,pctTitle) {

  var analyzeSta = document.getElementById('analyzeStaPara').value;
  var analyzeEnd = document.getElementById('analyzeEndPara').value;
  //var analyzeDataItems = document.getElementById('analyzeDataItems').value;
  //店舗グループ
  var schTenpoGroup = document.getElementById('schTenpoGroup').value;

  var w		=800;
	var h		=600;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma022/hmma02216Graph.html?newwindow=true&graphCouponMode=true&couponNo=' + couponNo + '&analyzeSta=' + analyzeSta + '&analyzeEnd=' + analyzeEnd + '&couponTitle=' + encodeURL(pctTitle) + '&schTenpoGroup=' + schTenpoGroup,winName,features);
	if (window.focus) {
		winName.focus();
	}

}

/**
 * 利用者種別別 クーポン返信期間グラフウインドウの呼び出し
 * @param selDateDsp :
 */
function callHmma02216GraphConsumer(consumerKbn) {

  var analyzeSta = document.getElementById('analyzeStaPara').value;
  var analyzeEnd = document.getElementById('analyzeEndPara').value;
  //var analyzeDataItems = document.getElementById('analyzeDataItems').value;
  //店舗グループ
  var schTenpoGroup = document.getElementById('schTenpoGroup').value;

  var w		=800;
	var h		=600;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma022/hmma02216Graph.html?newwindow=true&graphCouponMode=false&consumerKbn=' + consumerKbn + '&analyzeSta=' + analyzeSta + '&analyzeEnd=' + analyzeEnd + '&schTenpoGroup=' + schTenpoGroup,winName,features);
	if (window.focus) {
		winName.focus();
	}

}

//URL Encode (UTF-8)
function encodeURL(str) {
  var character = '';
  var unicode   = '';
  var string    = '';
  var i         = 0;

  for (i = 0; i < str.length; i++) {
    character = str.charAt(i);
    unicode   = str.charCodeAt(i);

    if (character == ' ') {
      string += '+';
    } else {
      if (unicode == 0x2a || unicode == 0x2d || unicode == 0x2e || unicode == 0x5f || ((unicode >= 0x30) && (unicode <= 0x39)) || ((unicode >= 0x41) && (unicode <= 0x5a)) || ((unicode >= 0x61) && (unicode <= 0x7a))) {
        string = string + character;
      } else {
        if ((unicode >= 0x0) && (unicode <= 0x7f)) {
          character   = '0' + unicode.toString(16);
          string += '%' + character.substr(character.length - 2);
        } else if (unicode > 0x1fffff) {
          string += '%' + (oxf0 + ((unicode & 0x1c0000) >> 18)).toString(16);
          string += '%' + (0x80 + ((unicode & 0x3f000) >> 12)).toString(16);
          string += '%' + (0x80 + ((unicode & 0xfc0) >> 6)).toString(16);
          string += '%' + (0x80 + (unicode & 0x3f)).toString(16);
        } else if (unicode > 0x7ff) {
          string += '%' + (0xe0 + ((unicode & 0xf000) >> 12)).toString(16);
          string += '%' + (0x80 + ((unicode & 0xfc0) >> 6)).toString(16);
          string += '%' + (0x80 + (unicode & 0x3f)).toString(16);
        } else {
          string += '%' + (0xc0 + ((unicode & 0x7c0) >> 6)).toString(16);
          string += '%' + (0x80 + (unicode & 0x3f)).toString(16);
        }
      }
    }
  }

  return string;
}
