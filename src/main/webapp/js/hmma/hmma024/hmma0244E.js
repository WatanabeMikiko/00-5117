//選択店舗リスト
var selectedShopList  = [];

window.onload=function(){
	//confirm()による自画面遷移を判別 true:自画面遷移
	if($('#confirmFlag').val() === 'true'){
		var shopList = document.getElementsByClassName('selectShop');
		var tenpoGroupNoList = document.getElementsByClassName('tenpoGroupNo');
		var selectedShopList= [];
		for(var i=0, len=shopList.length;i<len;i++){
			var tenpoGroupNo;
			if(shopList[i].checked){
				tenpoGroupNo = tenpoGroupNoList[i].value;
				selectedShopList.push(tenpoGroupNo);
			}
		}
		var selectedShopStr = selectedShopList.toString();
		parent.callBackOpenShopSelectDialog(selectedShopStr);
	}
}


/**
 * モーダルクローズ処理
 */
function closeModal() {
	if(('sessionStorage' in window) && (window.sessionStorage !== null)) {
		//セッションストレージ使用可能
		window.sessionStorage.removeItem('selected_goods_list')
	}
	parent.$('#close').click();
}


function confirm(){
	var shopList = document.getElementsByClassName("selectShop");
	//自画面遷移を判別するためにフラグ立て
	$('#confirmFlag').val('true');
	//チェック保持のため自画面遷移
	$('#doMoveSelfPage').click();
}
