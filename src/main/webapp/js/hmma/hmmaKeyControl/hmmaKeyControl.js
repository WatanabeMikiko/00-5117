/**
Enterキー、F5（更新）キー、BS（戻り）キーなど、サーバーに大きな負担をかける元となるキーを
JavaScriptで無効にします。無効となるキーは

※Esc（表示の中断）
※F5キー（再読み込み）
※F11キー（全画面表示）
※Ctrl+R（再読み込み）
※Ctrl+N（ウィンドウを開く）
※Ctrl+T（タブを開く）
※Altキー
※Enterキー
※BackSpace（後退キー）textarea内では有効
※Shiftキーtextarea内では有効 


＊補足＊
・どこでも　Tab、Shift、Space　キーは使用可能。
　（スペースキーでボタンを押す場合、連打の心配はありません）
・Ａタグ（例：google）の上ではＥｎｔｅｒキー使用可能。
・Textエリア内からEnterを押してSubmitを押す場合にも、押しっぱなしによる連打は効かず、一回のみ可
　（わかりにくくてすみません＾＾；）
・ボタンを押す時はクリックorスペースキーでお願いします。Enterは効きません」
**/

/**
 * 10/05/27 ootsubo 現在の制御状態  ○→有効 ×→無効
 * 
 * Esc（表示の中断）
 * 　×IE
 * 　○FF
 * 　×Safari
 * 　○Chrome
 * 
 * F5キー（再読み込み）
 * 　×IE
 * 　×FF
 * 　○Safari (Safariの場合、[戻る]実行時はキャッシュの表示ではなく元ページへのリダイレクトとなるので、F5が生きててもどっちみち関係ない。)
 * 　×Chrome
 * 
 * F11キー（全画面表示）
 * 　○IE
 * 　○FF
 * 　×Safari (端から無効)
 * 　○Chrome
 * 
 * Ctrl+R（再読み込み）
 * 　×IE
 * 　×FF
 * 　×Safari
 * 　×Chrome
 * 
 * Ctrl+N（ウィンドウを開く）
 * 10/07/30 要望により有効化。
 * 　×IE
 * 　×FF
 * 　×Safari
 * 　○Chrome
 * 	 ↓
 * 　○IE
 * 　○FF
 * 　○Safari
 * 　○Chrome
 * 
 * Ctrl+T（タブを開く）
 * 　○IE
 * 　○FF
 * 　○Safari
 * 　○Chrome
 * 
 * Altキー
 * 　○IE
 * 　○FF
 * 　○Safari
 * 　×Chrome
 * 
 * Enterキー text,textarea内・aタグ上では有効
 * 　×IE
 * 　×FF
 * 　×Safari
 * 　×Chrome
 * 
 * BackSpace（後退キー）text,textarea内では有効
 * 10/07/28 要望により有効化。
 * 　×IE
 * 　×FF
 * 　×Safari
 * 　×Chrome
 * 	 ↓
 * 　○IE
 * 　○FF
 * 　○Safari
 * 　○Chrome
 * 
 * Shiftキー text,textarea内では有効 
 * 　×IE
 * 　×FF
 * 　×Safari
 * 　×Chrome
*/

function checkBrowser(e){
	if(document.all) {
		return "IE";
	} else if(document.getElementById) {
		return "Firefox";
	} else if(document.layers) {
		return  "Safari";
	}
}

function keyCode(e){
	switch(checkBrowser(e)) {
		case "IE":
			return  e.keyCode;
			break;
		case "Firefox":
			return (e.keyCode)? e.keyCode: e.charCode;
			break;
		case "Safari":
			return  e.which;
			break;
	}
}

function srcElement(e){
	switch(checkBrowser(e)) {
		case "IE":
			return  e.srcElement;
			break;
		case "Firefox":
		case "Safari":
			return e.target;
			break;
	}
}

function kdown(e) {
	var msg ="";
	var flg = 1;
	e = e || window.event;
	var se = srcElement(e);
	var kc = keyCode(e);
	switch(se.tagName){
		case "INPUT" :
			if(se.type != "text" && se.type != "password" && kc!=9 && kc!=16 && kc!=32){
				return false;
			}else{
				flg=0;
			}
			break;
		case "TEXTAREA" :
			flg = 0;
			break;
		case "SELECT" :
			flg = 0;
			break;
		case "A" :
			flg = 2;
			break;
	}
	switch(kc){
//		case 8 :
//			msg = "BS";
//			break;
		case 13 :
			if(e.ctrlKey){
				msg = "Ctrl+Enter";
			}else if(e.shiftKey){
				msg = "Shift+Enter";
			}else{
				msg = "Enter";
				break;
			}
			break;
		case 27 :
			msg = "Esc";
			break;
//		case 78 :
//			if(e.ctrlKey){
//				msg = "Ctrl+N";
//			}
//			break;
		case 82 :
			if(e.ctrlKey){
				msg = "Ctrl+R";
			}
			break;
//		case 84 :
//			if(e.ctrlKey){
//				msg = "Ctrl+T";
//			}
//			break;
		case 116 :
			msg = "F5";
			break;
//		case 122 :
//			msg = "F11";
//			break;
	}
	if(e.altKey){
		msg = "Alt";
	}
	if (flg == 0 ){
		switch(msg){
			case "BS" :
				msg = "";
				break;
			case "Enter" :
			case "Ctrl+Enter" :
			case "Shift+Enter" :
				msg = "";
				break;
		}
	} else if (flg == 2 && msg == "Enter") {
		msg = "";
	}
	if(msg != ""){
		switch(checkBrowser(e)) {
			case "IE":
				e.keyCode=0;
				return false;
				break;
			case "Firefox":
			case "Safari":
				e.preventDefault();
//				e.stopPropagation();
				break;
		}
	}else{
		return true;
	}
}

function click(e){
	var flg = 1;
	var e = e || window.event;
	var se = srcElement(e);
//	alert("button:"+e.button+" keyCtrl:"+e.ctrlKey +" shiftKey:"+e.shiftKey);
	if( se == null ) {
		return;
	}
	switch(se.tagName){
		case "INPUT" :
			flg = 0;
			break;
		case "TEXTAREA" :
			flg = 0;
			break;
		case "SELECT" :
			flg = 0;
			break;
		case "A" :
			flg = 2;
			break;
	}
	if (flg==2) {
		switch(checkBrowser(e)) {
			case "IE":
				if(e.button==1 && (e.ctrlKey || e.shiftKey)) {
					return false;
				}
				break;
			case "Firefox":
			case "Safari":
				if(e.button==0 && (e.ctrlKey || e.shiftKey)) {
					e.preventDefault();
//					e.stopPropagation();
				}
				break;
		}
	}
}

window.document.onkeydown=kdown;
window.document.onclick=click;
window.document.onmousedown=click;
