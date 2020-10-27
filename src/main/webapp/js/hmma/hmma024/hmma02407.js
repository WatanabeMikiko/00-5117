/*
 * ウインドウオンロード
 */
window.onload = function() {
	
	var fn = 'hmma02407Form';
	var goodsTbl = document.getElementById('goodsTbl');	
	
	for(var idx=0; idx < goodsTbl.rows.length-1; idx++) {
		
	 	var preId = getPreId(fn, idx);
	 	
		//ポイント設定
		if(document.getElementById(preId + 'gddPointKbn0').checked == true){
			pk0Click(fn, idx);
		}else if(document.getElementById(preId + 'gddPointKbn1').checked == true){
			pk1Click(fn, idx);
//		}else if(document.getElementById(preId + 'gddPointKbn2').checked == true){
//			pk2Click(fn, idx);
		}			
	}
}
