/*
 * ウインドウオンロード
 */
window.onload = function() {
	
	var fn = 'hmma02406Form';
	var goodsTbl = document.getElementById('goodsTbl');	
	
	for(var idx=0; idx < goodsTbl.rows.length-1; idx++) {
		
	 	var preId = getPreId(fn, idx);
	 	
		//商品金額設定
		gddPriceInputFlgCheck(fn, idx);
	}
}
