
window.onload=function(){
	//選択商品リストを読み込む
	getGoodsListData();
	arrayConvertGoodsList();
}

//選択商品リスト
var selectedGoodsList= [];

/**
 * 選択商品削除
 */
var deleteBtn = function(e) {
	e.parentElement.remove();
}

/**
 * 商品選択リストに追加
 */
var returnGoods = function(gdsGoodsName) {
	// ul要素の取得
	var parElem = document.getElementById('selectedGoodsBody');
	//以下、リスト子要素の作成
    var liElem = document.createElement('li')
    var spanElem = document.createElement('span')
    liElem.classList.add('selectGoods');
    //spanElem.id = 'selectedGoods';
    spanElem.setAttribute('className','selectedGoods');
    spanElem.innerText = gdsGoodsName;
    liElem.appendChild(spanElem);
    parElem.appendChild(liElem);
    spanElem.insertAdjacentHTML('afterend','<a id="doDeleteGoods" class="btnDelete" onclick="deleteBtn(this)"></a>');
}

/**
 * 選択商品リストを配列に変換する
 */
var goodsListConvertArray = function(){
	//選択商品リスト初期化
	selectedGoodsList = [];
	var goodsList = document.getElementById("selectedGoodsBody").getElementsByTagName("li");
	console.log('log1' , goodsList);
	for(var i=0, len=goodsList.length;i<len;i++){
		var goodsName = goodsList[i].innerText;
		console.log('log2' , goodsName);
		selectedGoodsList.push(goodsName);
	}
}

/**
 * 配列を選択商品リストに展開する
 */
var arrayConvertGoodsList = function(){
	for(var i=0,len=selectedGoodsList.length;i<len;i++){
		var goodsName = selectedGoodsList[i];
		console.log('log2' , goodsName);
		returnGoods(goodsName);		//func 商品選択リストに追加
	}
}

/**
 * jsonに変換してストレージ保存する
 */
var setGoodsListData = function(){
	var simpleDataJSON = JSON.stringify(selectedGoodsList);
	console.log(simpleDataJSON);
	if(('sessionStorage' in window) && (window.sessionStorage !== null)) {
		//使用可能
		window.sessionStorage.setItem('selected_goods_list', simpleDataJSON);
	}
}

/**
 * ストレージからjsonを受け取り変換する
 */
var getGoodsListData = function(){
	if(('sessionStorage' in window) && (window.sessionStorage !== null)) {
		//セッションストレージ使用可能
		selectedGoodsList = JSON.parse(window.sessionStorage.getItem('selected_goods_list'));
		console.log(selectedGoodsList);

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

/**
 * 商品金額一覧ウインドウの呼び出し
 */
var callHmma02616 = function(goodsId, tenpoGroup) {

	var w		=900;
	var h		=480;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	winName =
		window.open('../hmma026/hmma02616.html' +
			'?newwindow=true' +
			'&goodsId=' + goodsId +
			'&schTenpoGroup=' + tenpoGroup +
			'&dispGdsCostOnly=true',
			winName,features);
	if (window.focus) {
		winName.focus();
	}

}

/**
 * 商品金額一覧ウインドウの呼び出し
 */
var callHmma02410 = function(goodsId, tenpoGroup) {

	var w		=900;
	var h		=480;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	winName =
		window.open('../hmma024/hmma02410.html' +
			'?newwindow=true' +
			'&goodsId=' + goodsId +
			'&tenpoGroup=' + tenpoGroup +
			'&dispGdsCostOnly=true',
			winName,features);
	if (window.focus) {
		winName.focus();
	}

}

//ページ遷移
function movePage024(
	appId, btnId, page, clkPrevBlockFlg, clkPrevFlg,
	clkNextFlg, clkNextBlockFlg, clkLastFlg, lastPageNum ){

	goodsListConvertArray(); //選択商品リストを配列変換
	setGoodsListData(); //セッションストレージに保存

	document.getElementById( 'page' + appId ).value = page;
	document.getElementById( 'clkPrevBlockFlg' + appId ).value = clkPrevBlockFlg;
	document.getElementById( 'clkPrevFlg' + appId ).value = clkPrevFlg;
	document.getElementById( 'clkNextFlg' + appId ).value = clkNextFlg;
	document.getElementById( 'clkNextBlockFlg' + appId ).value = clkNextBlockFlg;
	document.getElementById( 'clkLastFlg' + appId ).value = clkLastFlg;
	document.getElementById( 'lastPageNum' + appId ).value = lastPageNum;
	document.getElementById(btnId).click();
}

function linkPage( pageIndex ) {

	var index = pageIndex;
	var str1 = "hmma0244CForm:pageLimit0244CItems:";

	goodsListConvertArray(); //選択商品リストを配列変換
	setGoodsListData(); //セッションストレージに保存

	document.getElementById( str1+index+":doSelectPageLimit" ).click();
}

function goodsSerch(){

	goodsListConvertArray(); //選択商品リストを配列変換
	setGoodsListData(); //セッションストレージに保存

	document.getElementById('doSerchByMultiple').click();

}

function multiplSelectGoods(){
	goodsListConvertArray();
	if(selectedGoodsList.length > 0){
		var goodsNameSt = selectedGoodsList.toString();
		parent.callBackGoodsListSerchDialog(goodsNameSt);
	} else {
		parent.$('#close').click();
	}
}
