/**
 * Live Members スマホアプリ連携
 */

/*
 * WEB→アプリ
 */

/**
 * ダイアログ表示
 */
function lmappShowDialog(title, text, btn1type, btn1name, btn2type, btn2name){
	location.href="livemembers-app://showDialog("+title+","+text+","+btn1type+","+btn1name+","+btn2type+","+btn2name;
	//if(window.confirm(title + "\n" + text + "\n\n" + btn1name + "→キャンセル\n" + btn2name + "→OK")){clickButton("32");}else{clickButton("31");}
}

/**
 * ホームに戻る
 */
function lmappBackHome(){
	location.href="livemembers-app://backHome(";
}


/*
 * アプリ→WEB
 */

/**
 * ボタンクリック
 */
function clickButton(buttonType){
	if(typeof lmappClickButton == "function"){
		lmappClickButton(buttonType);
	}
}


//以下マルチログイン対応で廃止

/*
 * WEB→アプリ（マルチログイン対応で廃止）
 */

/**
 * ログイン画面表示（マルチログイン対応で廃止）
 */
function lmappShowLogin(ofName,ofKname){
	location.href="livemembers-app://showLogin("+ofName+","+ofKname;
}

/**
 * ログアウト（マルチログイン対応で廃止）
 */
function lmappLogout(){
	location.href="livemembers-app://logout(";
}

/**
 * アプリ終了（マルチログイン対応で廃止）
 */
function lmappExitApplication(){
	location.href="livemembers-app://exitApplication(";
}

/**
 * パスワード変更（マルチログイン対応で廃止）
 */
function lmappChangeKyaPassword(kyaPass){
	location.href="livemembers-app://changeKyaPassword("+kyaPass;
}

/*
 * アプリ→WEB（マルチログイン対応で廃止）
 */

/**
 * ログイン終了（マルチログイン対応で廃止）
 */
function closeLogin(){
	if(typeof lmappCloseLogin == "function"){
		lmappCloseLogin();
	}
}

/**
 * ログアウト完了（マルチログイン対応で廃止）
 */
function doneLogout(){
	if(typeof lmappDoneLogout == "function"){
		lmappDoneLogout();
	}
}
