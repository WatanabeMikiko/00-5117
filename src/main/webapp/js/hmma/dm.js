//入力用紙サイズに対する画面での表示倍率
var wakuRate = 3;
//画面に対する用紙枠の表示位置
//この値を変えた場合は
///hm/src/main/java/jp/co/groony/hm/HmConst.java
//に記述している値も同じ値で変更すること。
var paperPosX = 197;
var paperPosY = 128;
//移動単位
var gridPoint = 1;

//上記値が消えることがあるので再設定用
function constInitialize(){
	wakuRate = 3;
	paperPosX = 197;
	paperPosY = 128;
	gridPoint = 1;
}

//用紙枠の幅
var wakuX;
var wakuY;

//各項目の表示位置
var ateAddPX;
var ateAddPY;
var atePX;
var atePY;
var sashiAddPX;
var sashiAddPY;
var sashiPX;
var sashiPY;
var kounouPX;
var kounouPY;
var postPX;
var postPY;
var sashiPostPX;
var sashiPostPY;

//登録時の確認
function setPrintForm(updateFlg){

	constInitialize();

	if (document.getElementById("hmma00808Form") != null) {
		var dummyWaku = document.createElement("div");
		dummyWaku.id = "waku";
		document.getElementById("hmma00808Form").appendChild(dummyWaku);
		document.getElementById("dummyWakuFlag").value = "true";
	}else if(document.getElementById("hmma00802Form") != null && document.getElementById("waku") == null){
		var dummyWaku = document.createElement("div");
		dummyWaku.id = "waku";
		document.getElementById("hmma00802Form").appendChild(dummyWaku);
		document.getElementById("dummyWakuFlag").value = "true";
	}else if(document.getElementById("hmma00823Form") != null){
		var dummyWaku = document.createElement("div");
		dummyWaku.id = "waku";
		document.getElementById("hmma00823Form").appendChild(dummyWaku);
		document.getElementById("dummyWakuFlag").value = "true";
	}else{
		document.getElementById("dummyWakuFlag").value = "false";
	}

		//外枠の座標が取れれば設定
    var pos = YAHOO.util.Dom.getXY("waku");
    if (pos[0] != 0 && pos[1] != 0) {
        paperPosX = pos[0];
        paperPosY = pos[1]-5;
    }

    document.getElementById("paperPosX").value = paperPosX;
    document.getElementById("paperPosY").value = paperPosY;

		/*
		//Safari (Mac OSX用ブラウザ)の場合(位置調整)
		if(navigator.userAgent.indexOf("Safari")!=-1){
				paperPosY -= 30;
			//firefoxの場合(位置調整)
   	} else if(navigator.userAgent.indexOf("Gecko")!=-1){
				paperPosY -= 20;
		}
		*/

		//郵便番号枠、宛先枠などの画像を初期化
		initImage();
		//各項目の初期表示位置を設定するフラグ
		if (document.getElementById("setXYFlg").value == "false") {
			updateFlg = false;
		}
		if (document.getElementById("setXYFlg").value == "true") {
			updateFlg = true;
		}
		//各項目の座標が設定されていない場合は初期表示
		if (updateFlg == false) {
			if (document.getElementById("putKouX").value == "0.0" || document.getElementById("putKouY").value == "0.0"
	        		|| document.getElementById("putAddNoX").value == "0.0" || document.getElementById("putAddNoY").value == "0.0"
	        		|| document.getElementById("putAtesakiX").value == "0.0" || document.getElementById("putAtesakiY").value == "0.0"
	        		|| document.getElementById("putAtesakiAddX").value == "0.0" || document.getElementById("putAtesakiAddY").value == "0.0"
	        		|| document.getElementById("putSashiX").value == "0.0" || document.getElementById("putSashiY").value == "0.0"
	        		|| document.getElementById("putSashiAddX").value == "0.0" || document.getElementById("putSashiAddY").value == "0.0") {
				updateFlg = false;
			}
		}

		// 印刷の向き
		var putPrintDestFlg = document.getElementById("putPrintDest").value;
		// テキストの向き
		var putTextDestFlg = document.getElementById("putTextDest").value;
		// 郵便番号枠の有無
		var putAddWakuFlg = String(document.getElementById("putAddWaku").value);
		// 切手スペースの有無
		var putPostSpFlg = document.getElementById("putPostSp").value;
		// 宛先の有無
		var putAtesakiFlg = document.getElementById("putAtesaki").value;
		// 差出人の有無
		var putSashiFlg = document.getElementById("putSashi").value;

		//宛名シールフラグ
		//宛名シール表面：１、宛名シール裏面：２、それ以外：０
		//（この場合は差出人、郵便番号枠、後納マークは出力しない
		var sheeruKbn = 0;
		if (document.getElementById("pRegType1") != null && document.getElementById("pRegType1").value == "3") {
//			//表面
//			if (document.getElementById("hmma00802Form") != null) {
//				sheeruKbn = 1;
//			} else {
//			//裏面
				sheeruKbn = 2;
//			}
		}

		/**********************
		/*印刷の向き
		***********************/
		//印刷の向き縦
		if (putPrintDestFlg == "true") {
			wakuY = document.getElementById("putFormY").value;
			wakuX = document.getElementById("putFormX").value;
		} else {
		//印刷の向き横
			wakuY = document.getElementById("putFormX").value;
			wakuX = document.getElementById("putFormY").value;
		}
		//用紙枠に合わせた宛先、差出人の表示倍率
		var rateX = 1;
		var rateY = 1;
		//テキストの向き縦
		if (putTextDestFlg == "true") {
    		rateX = wakuX / 360;
    		rateY = wakuY / 360;
		} else {
		//テキストの向き横
    		rateX = wakuX / 350;
    		rateY = wakuY / 410;
		}


		//用紙枠のサイズ設定
		//印刷の向き縦（比率を変えないと縦の場合に縦長になる）
		if (putPrintDestFlg == "true") {
			/*
    		YAHOO.util.Dom.setStyle("waku", "width", wakuX*wakuRate*1.05);
    		YAHOO.util.Dom.setStyle("waku", "height", wakuY*wakuRate*0.95);
    		rateX = rateX*1.05;
    		rateY = rateY*0.95;
    	*/
    		YAHOO.util.Dom.setStyle("waku", "width", wakuX*wakuRate+"px");
    		YAHOO.util.Dom.setStyle("waku", "height", wakuY*wakuRate+"px");
		}	else {
		//印刷の向き横
    		YAHOO.util.Dom.setStyle("waku", "width", wakuX*wakuRate+"px");
    		YAHOO.util.Dom.setStyle("waku", "height", wakuY*wakuRate+"px");
		}

		/**********************
		/*テキストの向き
		***********************/
		//縦

		if (putTextDestFlg == "true") {
    		document.getElementById("ateId").width = 180*rateX;
        document.getElementById("ateId").height = 680*rateY;
        document.getElementById("ateId").style.position="absolute";
        document.getElementById("ateAddId").width = 250*rateX;
        document.getElementById("ateAddId").height = 780*rateY;
        document.getElementById("ateAddId").style.position="absolute";
        document.getElementById("sashiId").width = 135*rateX;
        document.getElementById("sashiId").height = 290*rateY;
        document.getElementById("sashiId").style.position="absolute";
        document.getElementById("sashiAddId").width = 160*rateX;
        document.getElementById("sashiAddId").height = 360*rateY;
        document.getElementById("sashiAddId").style.position="absolute";



        //更新時は初期位置設定無
        if (!updateFlg) {
        		//宛先の初期表示位置
            atePX = paperPosX + ((wakuX*1.3))-(80*rateX)/wakuRate;
            atePY = paperPosY + document.getElementById("kounouId").height + (wakuY*wakuRate)/7;
            YAHOO.util.Dom.setXY("ateId", [atePX, atePY], true);
            document.getElementById("putAtesakiX").value = pxTomm(atePX);
            document.getElementById("putAtesakiY").value = pxTomm(atePY);
            ateAddPX = atePX + document.getElementById("ateId").width + 160*rateX;
            ateAddPY = paperPosY + document.getElementById("kounouId").height + (wakuY*wakuRate)/20;
            YAHOO.util.Dom.setXY("ateAddId", [ateAddPX, ateAddPY], true);
            document.getElementById("putAtesakiAddX").value = pxTomm(ateAddPX);
            document.getElementById("putAtesakiAddY").value = pxTomm(ateAddPY);
            //差出人の初期表示位置
            sashiPX = paperPosX + 15;
            sashiPY = paperPosY + document.getElementById("kounouId").height + (wakuY*wakuRate)*7/16;
            YAHOO.util.Dom.setXY("sashiId", [sashiPX, sashiPY], true);
            document.getElementById("putSashiX").value = pxTomm(sashiPX);
            document.getElementById("putSashiY").value = pxTomm(sashiPY);
            sashiAddPX = sashiPX + document.getElementById("sashiId").width + 15*rateX;
            sashiAddPY = paperPosY + document.getElementById("kounouId").height + (wakuY*wakuRate)*3/8;
            YAHOO.util.Dom.setXY("sashiAddId", [sashiAddPX, sashiAddPY], true);
            document.getElementById("putSashiAddX").value = pxTomm(sashiAddPX);
            document.getElementById("putSashiAddY").value = pxTomm(sashiAddPY);
        }


		}	else {
		//横
    		//宛先、差出人の表示サイズ設定
    		if (document.getElementById("ateAddId") != null) {
            document.getElementById("ateAddId").width = 950*rateX;
            document.getElementById("ateAddId").height = 250*rateY;
            document.getElementById("ateAddId").style.position="absolute";
    		}
    		if (document.getElementById("ateId") != null) {
            document.getElementById("ateId").width = 850*rateX;
            document.getElementById("ateId").height = 180*rateY;
            document.getElementById("ateId").style.position="absolute";
    		}
    		if (document.getElementById("sashiAddId") != null) {
            document.getElementById("sashiAddId").width = 800*rateX;
            document.getElementById("sashiAddId").height = 160*rateY;
            document.getElementById("sashiAddId").style.position="absolute";
    		}
    		if (document.getElementById("sashiId") != null) {
            document.getElementById("sashiId").width = 750*rateX;
            document.getElementById("sashiId").height = 100*rateY;
            document.getElementById("sashiId").style.position="absolute";
    		}

       	//シール裏面ならば縦幅を大きくする
    		if (document.getElementById("pRegType1") != null && document.getElementById("pRegType1").value == "3"
    						&& document.getElementById("hmma00802Form") == null) {
            document.getElementById("sashiAddId").height = 320*rateY;
            document.getElementById("sashiId").height = 250*rateY;
    		}

        //更新時は初期位置設定無
        if (!updateFlg) {
        		//宛先、差出人の初期表示位置
        		if (sheeruKbn == 1){
        		//印刷の種類①が宛名シール表面
                ateAddPX = paperPosX + 10;
                ateAddPY = paperPosY + (wakuY*wakuRate)/5;
                YAHOO.util.Dom.setXY("ateAddId", [ateAddPX, ateAddPY], true);
                document.getElementById("putAtesakiAddX").value = pxTomm(ateAddPX);
                document.getElementById("putAtesakiAddY").value = pxTomm(ateAddPY);
                atePX = paperPosX + 30;
                atePY = ateAddPY + document.getElementById("ateAddId").height + 350*rateY;
                YAHOO.util.Dom.setXY("ateId", [atePX, atePY], true);
                document.getElementById("putAtesakiX").value = pxTomm(atePX);
                document.getElementById("putAtesakiY").value = pxTomm(atePY);
        		} else {
        		//宛名シール表面以外
                ateAddPX = paperPosX + 10;
                ateAddPY = paperPosY + document.getElementById("ateAddId").height + (wakuY*wakuRate)/7;
                YAHOO.util.Dom.setXY("ateAddId", [ateAddPX, ateAddPY], true);
                document.getElementById("putAtesakiAddX").value = pxTomm(ateAddPX);
                document.getElementById("putAtesakiAddY").value = pxTomm(ateAddPY);
                atePX = paperPosX + 30;
                //印刷向き縦
                if (putPrintDestFlg == "true") {
                	atePY = ateAddPY + document.getElementById("ateAddId").height + 20*rateY;
                } else {
                	atePY = ateAddPY + document.getElementById("ateAddId").height + 50*rateY;
                }
                YAHOO.util.Dom.setXY("ateId", [atePX, atePY], true);
                document.getElementById("putAtesakiX").value = pxTomm(atePX);
                document.getElementById("putAtesakiY").value = pxTomm(atePY);
                //宛名シール裏面
                if (document.getElementById("pRegType1") != null && document.getElementById("pRegType1").value == "3") {
                    sashiAddPX = paperPosX + 13;
                    sashiAddPY = paperPosY + (wakuY*wakuRate)/5;
                    YAHOO.util.Dom.setXY("sashiAddId", [sashiAddPX, sashiAddPY], true);
                    document.getElementById("putSashiAddX").value = pxTomm(sashiAddPX);
                    document.getElementById("putSashiAddY").value = pxTomm(sashiAddPY);
                    sashiPX = paperPosX + 50;
                    sashiPY = sashiAddPY + document.getElementById("sashiAddId").height + 150*rateY;
                    YAHOO.util.Dom.setXY("sashiId", [sashiPX, sashiPY], true);
                    document.getElementById("putSashiX").value = pxTomm(sashiPX);
                    document.getElementById("putSashiY").value = pxTomm(sashiPY);
                } else {
                //その他の用紙
                    sashiAddPX = paperPosX + 40;
                    sashiAddPY = atePY + document.getElementById("ateId").height + (wakuY*wakuRate)/55;
                    YAHOO.util.Dom.setXY("sashiAddId", [sashiAddPX, sashiAddPY], true);
                    document.getElementById("putSashiAddX").value = pxTomm(sashiAddPX);
                    document.getElementById("putSashiAddY").value = pxTomm(sashiAddPY);
                   	//印刷向き横
                   	if (putPrintDestFlg == "false") {
	                    sashiPX = paperPosX + 100;
                   	} else {
                    	sashiPX = paperPosX + 40;
                   	}
                    sashiPY = sashiAddPY + document.getElementById("sashiAddId").height + 15*rateY;
                    YAHOO.util.Dom.setXY("sashiId", [sashiPX, sashiPY], true);
                    document.getElementById("putSashiX").value = pxTomm(sashiPX);
                    document.getElementById("putSashiY").value = pxTomm(sashiPY);
                }
        		}
        }
		}

		//初期位置の設定
    //更新時は初期位置設定無し
    if (!updateFlg) {
        //後納マークの初期表示位置
        kounouPX = paperPosX + 17;
        kounouPY = paperPosY + 20;
        YAHOO.util.Dom.setXY("kounouId", [kounouPX, kounouPY], true);
        document.getElementById("putKouX").value = pxTomm(kounouPX);
        document.getElementById("putKouY").value = pxTomm(kounouPY);
        //宛先郵便番号枠の初期表示位置
        postPX = paperPosX + 30 + document.getElementById("kounouId").width;
        postPY = paperPosY + 20;

        document.getElementById("putAddNoX").value = pxTomm(postPX);
        document.getElementById("putAddNoY").value = pxTomm(postPY);
        //差出人郵便番号枠の初期表示位置
        sashiPostPX = paperPosX + 5;
        sashiPostPY = paperPosY + wakuY*wakuRate-document.getElementById("sashiPostId").height-10;
        document.getElementById("putSashiAddNoX").value = pxTomm(sashiPostPX);
        document.getElementById("putSashiAddNoY").value = pxTomm(sashiPostPY);

        //用紙別初期設定
        paperinit();

        YAHOO.util.Dom.setXY("postId", [postPX, postPY], true);
        YAHOO.util.Dom.setXY("sashiPostId", [sashiPostPX, sashiPostPY], true);
		}


   	//更新時、登録済の位置を設定する
   	if (updateFlg) {
   			setXY();
   	}

   	//移動範囲＝用紙枠幅－(エレメント表示位置－用紙枠の表示位置＋エレメント幅）
   	//端まで移動するとPDFにした時にずれが目に付くので端までは移動させない。
   	var rangeX = 5;
   	var rangeY = 8;
   	var xsize = 0;
   	/*********後納**********/
   	if (document.getElementById("kounouId") != null) {
        var ddKounou = new YAHOO.util.DD("kounouId");
        // 移動範囲の設定。
        ddKounou.setXConstraint(kounouPX-paperPosX-rangeX, wakuX*wakuRate-(kounouPX+document.getElementById("kounouId").width-paperPosX)-(rangeX-3) + xsize, gridPoint);
        ddKounou.setYConstraint(kounouPY-paperPosY-rangeY, wakuY*wakuRate-(kounouPY+document.getElementById("kounouId").height-paperPosY)-(rangeY-10), gridPoint);
        // ドラッグ中の座標を取得
        ddKounou.onDrag = function() {
            var pos = YAHOO.util.Dom.getXY("kounouId");
            document.getElementById("putKouX").value = pxTomm(pos[0])-pxTomm(paperPosX);
            document.getElementById("putKouY").value = pxTomm(pos[1])-pxTomm(paperPosY);
       	}
       	//hiddenに保存
        var pos1 = YAHOO.util.Dom.getXY("kounouId");
        document.getElementById("putKouX").value = pxTomm(pos1[0])-pxTomm(paperPosX);
        document.getElementById("putKouY").value = pxTomm(pos1[1])-pxTomm(paperPosY);
   	}
   	/*********宛先郵便番号**********/
   	if (document.getElementById("postId") != null) {
        var ddPost = new YAHOO.util.DD("postId");
        // 移動範囲の設定。
        ddPost.setXConstraint(postPX-paperPosX-rangeX, wakuX*wakuRate-(postPX+document.getElementById("postId").width-paperPosX)-(rangeX-3) + xsize, gridPoint);
        ddPost.setYConstraint(postPY-paperPosY-rangeY-5, wakuY*wakuRate-(postPY+document.getElementById("postId").height-paperPosY)-(rangeY-5), gridPoint);
        // ドラッグ中の座標を取得
        ddPost.onDrag = function() {
            var pos = YAHOO.util.Dom.getXY("postId");
            document.getElementById("putAddNoX").value = pxTomm(pos[0])-pxTomm(paperPosX);
            document.getElementById("putAddNoY").value = pxTomm(pos[1])-pxTomm(paperPosY);
       	}
       	//hiddenに保存
        var pos2 = YAHOO.util.Dom.getXY("postId");
        document.getElementById("putAddNoX").value = pxTomm(pos2[0])-pxTomm(paperPosX);
        document.getElementById("putAddNoY").value = pxTomm(pos2[1])-pxTomm(paperPosY);
   	}
   	/*********宛先**********/
   	if (document.getElementById("ateId") != null) {
        var ddAte = new YAHOO.util.DD("ateId");
        // 移動範囲の設定。
        ddAte.setXConstraint(atePX-paperPosX-rangeX, wakuX*wakuRate-(atePX+document.getElementById("ateId").width-paperPosX)-(rangeX-3) + xsize, gridPoint);
        ddAte.setYConstraint(atePY-paperPosY-rangeY, wakuY*wakuRate-(atePY+document.getElementById("ateId").height-paperPosY)-(rangeY-10), gridPoint);
        // ドラッグ中の座標を取得
        ddAte.onDrag = function() {
            var pos = YAHOO.util.Dom.getXY("ateId");
            document.getElementById("putAtesakiX").value = pxTomm(pos[0])-pxTomm(paperPosX);
            document.getElementById("putAtesakiY").value = pxTomm(pos[1])-pxTomm(paperPosY);
       	}
       	//hiddenに保存
        var pos3 = YAHOO.util.Dom.getXY("ateId");
        document.getElementById("putAtesakiX").value = pxTomm(pos3[0])-pxTomm(paperPosX);
        document.getElementById("putAtesakiY").value = pxTomm(pos3[1])-pxTomm(paperPosY);

   	}
   	/*********宛先住所**********/
   	if (document.getElementById("ateAddId") != null) {
        var ddAteAdd = new YAHOO.util.DD("ateAddId");
        // 移動範囲の設定。
        ddAteAdd.setXConstraint(ateAddPX-paperPosX-rangeX, wakuX*wakuRate-(ateAddPX+document.getElementById("ateAddId").width-paperPosX)-(rangeX-3) + xsize, gridPoint);
        ddAteAdd.setYConstraint(ateAddPY-paperPosY-rangeY, wakuY*wakuRate-(ateAddPY+document.getElementById("ateAddId").height-paperPosY)-(rangeY-10), gridPoint);
        // ドラッグ中の座標を取得
        ddAteAdd.onDrag = function() {
            var pos = YAHOO.util.Dom.getXY("ateAddId");
            document.getElementById("putAtesakiAddX").value = pxTomm(pos[0])-pxTomm(paperPosX);
            document.getElementById("putAtesakiAddY").value = pxTomm(pos[1])-pxTomm(paperPosY);
       	}
       	//hiddenに保存
        var pos4 = YAHOO.util.Dom.getXY("ateAddId");
        document.getElementById("putAtesakiAddX").value = pxTomm(pos4[0])-pxTomm(paperPosX);
        document.getElementById("putAtesakiAddY").value = pxTomm(pos4[1])-pxTomm(paperPosY);
   	}
   	/*********差出人**********/
   	if (document.getElementById("sashiId") != null) {
        var ddSashi = new YAHOO.util.DD("sashiId");
        // 移動範囲の設定。
        ddSashi.setXConstraint(sashiPX-paperPosX-rangeX, wakuX*wakuRate-(sashiPX+document.getElementById("sashiId").width-paperPosX)-(rangeX-3) + xsize, gridPoint);
        ddSashi.setYConstraint(sashiPY-paperPosY-rangeY, wakuY*wakuRate-(sashiPY+document.getElementById("sashiId").height-paperPosY)-(rangeY-10), gridPoint);
        // ドラッグ中の座標を取得
        ddSashi.onDrag = function() {
            var pos = YAHOO.util.Dom.getXY("sashiId");
            document.getElementById("putSashiX").value = pxTomm(pos[0])-pxTomm(paperPosX);
            document.getElementById("putSashiY").value = pxTomm(pos[1])-pxTomm(paperPosY);
       	}
       	//hiddenに保存
        var pos5 = YAHOO.util.Dom.getXY("sashiId");
        document.getElementById("putSashiX").value = pxTomm(pos5[0])-pxTomm(paperPosX);
        document.getElementById("putSashiY").value = pxTomm(pos5[1])-pxTomm(paperPosY);
   	}
   	/*********差出人住所**********/
   	if (document.getElementById("sashiAddId") != null) {
        var ddSashiAdd = new YAHOO.util.DD("sashiAddId");
        // 移動範囲の設定。
        ddSashiAdd.setXConstraint(sashiAddPX-paperPosX-rangeX, wakuX*wakuRate-(sashiAddPX+document.getElementById("sashiAddId").width-paperPosX)-(rangeX-3) + xsize, gridPoint);
        ddSashiAdd.setYConstraint(sashiAddPY-paperPosY-rangeY, wakuY*wakuRate-(sashiAddPY+document.getElementById("sashiAddId").height-paperPosY)-(rangeY-10), gridPoint);
        // ドラッグ中の座標を取得
        ddSashiAdd.onDrag = function() {
            var pos = YAHOO.util.Dom.getXY("sashiAddId");
            document.getElementById("putSashiAddX").value = pxTomm(pos[0])-pxTomm(paperPosX);
            document.getElementById("putSashiAddY").value = pxTomm(pos[1])-pxTomm(paperPosY);
       	}
       	//hiddenに保存
        var pos6 = YAHOO.util.Dom.getXY("sashiAddId");
        document.getElementById("putSashiAddX").value = pxTomm(pos6[0])-pxTomm(paperPosX);
        document.getElementById("putSashiAddY").value = pxTomm(pos6[1])-pxTomm(paperPosY);
   	}
   	/*********差出人郵便番号**********/
   	if (document.getElementById("sashiPostId") != null) {
        var ddSashiPost = new YAHOO.util.DD("sashiPostId");
        // 移動範囲の設定。
        ddSashiPost.setXConstraint(sashiPostPX-paperPosX-rangeX, wakuX*wakuRate-(sashiPostPX+document.getElementById("sashiPostId").width-paperPosX)-(rangeX-3) + xsize, gridPoint);
        ddSashiPost.setYConstraint(sashiPostPY-paperPosY-rangeY, wakuY*wakuRate-(sashiPostPY+document.getElementById("sashiPostId").height-paperPosY)-(rangeY-10), gridPoint);
        // ドラッグ中の座標を取得
        ddSashiPost.onDrag = function() {
            var pos = YAHOO.util.Dom.getXY("sashiPostId");
            document.getElementById("putSashiAddNoX").value = pxTomm(pos[0])-pxTomm(paperPosX);
            document.getElementById("putSashiAddNoY").value = pxTomm(pos[1])-pxTomm(paperPosY);
       	}
       	//hiddenに保存
        var pos7 = YAHOO.util.Dom.getXY("sashiPostId");
        document.getElementById("putSashiAddNoX").value = pxTomm(pos7[0])-pxTomm(paperPosX);
        document.getElementById("putSashiAddNoY").value = pxTomm(pos7[1])-pxTomm(paperPosY);
   	}

	    // 宛名シール以外で郵便番号を表示
	if (sheeruKbn == 0) {
		// 郵便番号枠無し
		if (putAddWakuFlg == "2") {
			// 宛先有り
			if (putAtesakiFlg == "true") {
				document.getElementById("postId").src = "../../../img/dm/ate_waku_nashi_post.jpg";
			} else {
				YAHOO.util.Dom.setXY("postId", [ 100000, 100000 ], true);
				document.getElementById("postId").src = "../../../img/dm/dis_post.jpg";
				document.getElementById("postId").style.display = 'none';
			}
			// 差出人有り
			if (putSashiFlg == "true") {
				document.getElementById("sashiPostId").src = "../../../img/dm/ate_waku_nashi_post.jpg";
			} else {
				YAHOO.util.Dom.setXY("sashiPostId", [ 100000, 100000 ], true);
				document.getElementById("sashiPostId").src = "../../../img/dm/dis_post.jpg";
				document.getElementById("sashiPostId").style.display = 'none';
			}
			// 〒有り
		} else if (putAddWakuFlg == "1" || putAddWakuFlg == "3") {
//			// 表面
//			if (document.getElementById("uraFlag") == null || document.getElementById("uraFlag").value == "false") {
				// 宛先有り
				if (putAtesakiFlg == "true") {
					if (putAddWakuFlg == "1") {
						document.getElementById("postId").src = "../../../img/dm/ate_waku_ari_postmark.jpg";
					} else {
						document.getElementById("postId").src = "../../../img/dm/ate_waku_nashi_post.jpg";
					}
				} else {
					YAHOO.util.Dom.setXY("postId", [ 100000, 100000 ], true);
					document.getElementById("postId").src = "../../../img/dm/dis_post.jpg";
					document.getElementById("postId").style.display = 'none';
				}
				// 差出人有り
				if (putSashiFlg == "true") {
					if (putAddWakuFlg == "1") {
						document.getElementById("sashiPostId").src = "../../../img/dm/ate_waku_ari_postmark.jpg";
					} else {
						document.getElementById("sashiPostId").src = "../../../img/dm/ate_waku_nashi_post.jpg";
					}
				} else {
					YAHOO.util.Dom.setXY("sashiPostId", [ 100000, 100000 ], true);
					document.getElementById("sashiPostId").src = "../../../img/dm/dis_post.jpg";
					document.getElementById("sashiPostId").style.display = 'none';
				}
//			} else {
//				// 裏面
//				// 差出人有り
//				if (putSashiFlg == "true") {
//					if (putAddWakuFlg == "1") {
//						document.getElementById("sashiPostId").src = "../../../img/dm/ate_waku_ari_postmark.jpg";
//					} else {
//						document.getElementById("sashiPostId").src = "../../../img/dm/ate_waku_nashi_post.jpg";
//					}
//				} else {
//					YAHOO.util.Dom.setXY("sashiPostId", [ 100000, 100000 ], true);
//					document.getElementById("sashiPostId").src = "../../../img/dm/dis_post.jpg";
//					document.getElementById("sashiPostId").style.display = 'none';
//				}
//			}
			// 郵便番号枠有り
		} else {
//			// 表面
//			if (document.getElementById("uraFlag") == null || document.getElementById("uraFlag").value == "false") {
				// 宛先有り
				if (putAtesakiFlg == "true") {
					document.getElementById("postId").src = "../../../img/dm/ate_waku_ari_post.jpg";
				} else {
					YAHOO.util.Dom.setXY("postId", [ 100000, 100000 ], true);
					document.getElementById("postId").src = "../../../img/dm/dis_post.jpg";
					document.getElementById("postId").style.display = 'none';
				}
				// 差出人有り
				if (putSashiFlg == "true") {
					document.getElementById("sashiPostId").src = "../../../img/dm/ate_waku_ari_post.jpg";
				} else {
					YAHOO.util.Dom.setXY("sashiPostId", [ 100000, 100000 ], true);
					document.getElementById("sashiPostId").src = "../../../img/dm/dis_post.jpg";
					document.getElementById("sashiPostId").style.display = 'none';
				}
//			} else {
//				// 差出人有り
//				if (putSashiFlg == "true") {
//					document.getElementById("sashiPostId").src = "../../../img/dm/ate_waku_ari_post.jpg";
//				} else {
//					YAHOO.util.Dom.setXY("sashiPostId", [ 100000, 100000 ], true);
//					document.getElementById("sashiPostId").src = "../../../img/dm/dis_post.jpg";
//					document.getElementById("sashiPostId").style.display = 'none';
//				}
//			}
		}
	} else {
		// 宛先シールの場合は画像なし
		YAHOO.util.Dom.setXY("postId", [ 100000, 100000 ], true);
		YAHOO.util.Dom.setXY("sashiPostId", [ 100000, 100000 ], true);
		document.getElementById("postId").style.display = 'none';
		document.getElementById("sashiPostId").style.display = 'none';
	}

   	// 切手スペース無し
   	if (document.getElementById("kounouId") != null) {
       	if (putPostSpFlg == "true") {
            YAHOO.util.Dom.setXY("kounouId", [100000, 100000], true);
            document.getElementById("kounouId").src = "../../../img/dm/dis_kounou.jpg";
            document.getElementById("kounouId").style.display = 'none';
       	} else {
            document.getElementById("kounouId").src = "../../../img/dm/kounou.jpg";
       	}
   	}
   	// 宛先無し
   	if (putAtesakiFlg == "false") {
        YAHOO.util.Dom.setXY("ateId", [100000, 100000], true);
        YAHOO.util.Dom.setXY("ateAddId", [100000, 100000], true);
        document.getElementById("ateId").style.display = 'none';
        document.getElementById("ateAddId").style.display = 'none';
   	}
   	//差出人無し
   	if (putSashiFlg == "false") {
        YAHOO.util.Dom.setXY("sashiId", [100000, 100000], true);
        YAHOO.util.Dom.setXY("sashiAddId", [100000, 100000], true);
        document.getElementById("sashiId").style.display = 'none';
        document.getElementById("sashiAddId").style.display = 'none';
   	}

   	//シールならばレイアウトの表示しない
    if (sheeruKbn != 0) {
    	if (document.getElementById('layoutView') != null) {
    		// noneにすると描画領域を取得できないため座標も取得できない
				//document.getElementById('layoutView').style.display = 'none';
				document.getElementById('layoutView').style.visibility = 'hidden';
    	}
    }

	if (document.getElementById("dummyWakuFlag").value == "true") {
		document.getElementById('waku').style.display = 'none';
		if (document.getElementById("initFlg").value == "false") {
			document.getElementById("initFlg").value = "true";

			setPosValue();
			if(document.getElementById("doMakePdf") != null){
				document.getElementById("doMakePdf").click();
			}
		}
	}

}

//位置の設定
function setXY()
{

   	//宛先
   	if (document.getElementById("putAtesaki").value == "true") {

				if (document.getElementById("fputAtesakiAddX") != null) {
	   			document.getElementById("putAtesakiAddX").value = document.getElementById("fputAtesakiAddX").value
				}
				if (document.getElementById("fputAtesakiAddY") != null) {
	   			document.getElementById("putAtesakiAddY").value = document.getElementById("fputAtesakiAddY").value
				}
				if (document.getElementById("fputAtesakiX") != null) {
	   			document.getElementById("putAtesakiX").value = document.getElementById("fputAtesakiX").value
				}
				if (document.getElementById("fputAtesakiY") != null) {
	   			document.getElementById("putAtesakiY").value = document.getElementById("fputAtesakiY").value
				}

        ateAddPX = mmToPx(document.getElementById("putAtesakiAddX").value)+paperPosX;
        ateAddPY = mmToPx(document.getElementById("putAtesakiAddY").value)+paperPosY;
        YAHOO.util.Dom.setXY("ateAddId", [ateAddPX, ateAddPY], true);
        atePX = mmToPx(document.getElementById("putAtesakiX").value)+paperPosX;
        atePY = mmToPx(document.getElementById("putAtesakiY").value)+paperPosY;
        YAHOO.util.Dom.setXY("ateId", [atePX, atePY], true);
   	}
   	//差出人
   	if (document.getElementById("putSashi").value == "true") {

				if (document.getElementById("fputSashiAddX") != null) {
	   			document.getElementById("putSashiAddX").value = document.getElementById("fputSashiAddX").value
				}
				if (document.getElementById("fputSashiAddY") != null) {
	   			document.getElementById("putSashiAddY").value = document.getElementById("fputSashiAddY").value
				}
				if (document.getElementById("fputSashiX") != null) {
	   			document.getElementById("putSashiX").value = document.getElementById("fputSashiX").value
				}
				if (document.getElementById("fputSashiY") != null) {
	   			document.getElementById("putSashiY").value = document.getElementById("fputSashiY").value
				}
        sashiAddPX = mmToPx(document.getElementById("putSashiAddX").value)+paperPosX;
        sashiAddPY = mmToPx(document.getElementById("putSashiAddY").value)+paperPosY;
        YAHOO.util.Dom.setXY("sashiAddId", [sashiAddPX, sashiAddPY], true);
        sashiPX = mmToPx(document.getElementById("putSashiX").value)+paperPosX;
        sashiPY = mmToPx(document.getElementById("putSashiY").value)+paperPosY;
        YAHOO.util.Dom.setXY("sashiId", [sashiPX, sashiPY], true);
   	}
   	//切手スペース無し
		if (document.getElementById("fputKouX") != null) {
			document.getElementById("putKouX").value = document.getElementById("fputKouX").value
		}
		if (document.getElementById("fputKouY") != null) {
			document.getElementById("putKouY").value = document.getElementById("fputKouY").value
		}
   	if (document.getElementById("putPostSp").value == "false") {
        kounouPX = mmToPx(document.getElementById("putKouX").value)+paperPosX;
        kounouPY = mmToPx(document.getElementById("putKouY").value)+paperPosY;
        YAHOO.util.Dom.setXY("kounouId", [kounouPX, kounouPY], true);
   	}
    //宛先郵便番号枠の初期表示位置
    //枠なし、かつ宛先なしならば表示しない
   	if (!(document.getElementById("putAddWaku").value == "2" && document.getElementById("putAtesaki").value == "false")) {

				if (document.getElementById("fputAddNoX") != null) {
	   			document.getElementById("putAddNoX").value = document.getElementById("fputAddNoX").value
				}
				if (document.getElementById("fputAddNoY") != null) {
	   			document.getElementById("putAddNoY").value = document.getElementById("fputAddNoY").value
				}
        postPX = mmToPx(document.getElementById("putAddNoX").value)+paperPosX;
        postPY = mmToPx(document.getElementById("putAddNoY").value)+paperPosY;
        YAHOO.util.Dom.setXY("postId", [postPX, postPY], true);
   	}
    //差出人郵便番号枠の初期表示位置
    //枠なし、かつ宛先なしならば表示しない
   	if (!(document.getElementById("putAddWaku").value == "2" && document.getElementById("putSashi").value == "false")) {

				if (document.getElementById("fputSashiAddNoX") != null) {
	   			document.getElementById("putSashiAddNoX").value = document.getElementById("fputSashiAddNoX").value
				}
				if (document.getElementById("fputSashiAddNoY") != null) {
	   			document.getElementById("putSashiAddNoY").value = document.getElementById("fputSashiAddNoY").value
				}
        sashiPostPX = mmToPx(document.getElementById("putSashiAddNoX").value)+paperPosX;
        sashiPostPY = mmToPx(document.getElementById("putSashiAddNoY").value)+paperPosY;
        YAHOO.util.Dom.setXY("sashiPostId", [sashiPostPX, sashiPostPY], true);
   	}

   	//ポストカード上部記載文字
   	if(document.getElementById("uraFlag") == null || document.getElementById("uraFlag").value == "false"){
	   	if (document.getElementById("putPostCardStr") != null) {
	   		if (document.getElementById("putPostCardStr").value == '0') {
	   		//郵便はがき
	        var hagakiIdImageObj;
	        if (document.getElementById("hagakiId") == null) {
	        		hagakiIdImageObj = document.createElement("img");
	            hagakiIdImageObj.id = "hagakiId";
	            hagakiIdImageObj.src = "../../../img/dm/hagaki.jpg";
	            document.getElementById("postCardStr").appendChild(hagakiIdImageObj);
	        }
	        YAHOO.util.Dom.setXY("hagakiId", [paperPosX+((wakuX*wakuRate)/2)-30, paperPosY+10], true);
	   		} else if (document.getElementById("putPostCardStr").value == '1') {
	   		//POSTCARD
	        var postcardIdImageObj;
	        if (document.getElementById("postcardId") == null) {
	            var postcardIdImageObj = document.createElement("img");
	            postcardIdImageObj.id = "postcardId";
	            postcardIdImageObj.src = "../../../img/dm/postcard.jpg";
	            document.getElementById("postCardStr").appendChild(postcardIdImageObj);
	        }
	        YAHOO.util.Dom.setXY("postcardId", [paperPosX+((wakuX*wakuRate)/2)-30, paperPosY+10], true);
	   		}
	   	}
   	}
}

//PDFの出力
function printPDF(htmlFile, allPrint)
{
	var hidariAdjust = 0;
	if(document.getElementById("hidariAdjust") != null){
		hidariAdjust = parseFloat(document.getElementById("hidariAdjust").value);
	}
	var migiAdjust = 0;
	if(document.getElementById("migiAdjust") != null){
		migiAdjust = parseFloat(document.getElementById("migiAdjust").value);
	}
	var ueAdjust = 0;
	if(document.getElementById("ueAdjust") != null){
		ueAdjust = parseFloat(document.getElementById("ueAdjust").value);
	}
	var shitaAdjust = 0;
	if(document.getElementById("shitaAdjust") != null){
		shitaAdjust = parseFloat(document.getElementById("shitaAdjust").value);
	}

		//用紙サイズ
		if (document.getElementById("dummyWakuFlag").value == "true") {
	    var fmx = document.getElementById("fputFormX").value;
	    var fmy = document.getElementById("fputFormY").value;
		} else {
	    var fmx = document.getElementById("putFormX").value;
	    var fmy = document.getElementById("putFormY").value;
		}

		//後納マーク表示位置
		if (document.getElementById("dummyWakuFlag").value == "true") {
	    var pkx = document.getElementById("fputKouX").value;
	    var pky = document.getElementById("fputKouY").value;
		} else {
	    var pkx = document.getElementById("putKouX").value;
	    var pky = document.getElementById("putKouY").value;
		}
    //宛先郵便番号枠表示位置
		if (document.getElementById("dummyWakuFlag").value == "true") {
	    var pnx = document.getElementById("fputAddNoX").value;
	    var pny = document.getElementById("fputAddNoY").value;
		} else {
	    var pnx = document.getElementById("putAddNoX").value;
	    var pny = document.getElementById("putAddNoY").value;
		}

    //宛先表示位置
		if (document.getElementById("dummyWakuFlag").value == "true") {
	    var pax = document.getElementById("fputAtesakiX").value;
	    var pay = document.getElementById("fputAtesakiY").value;
		} else {
	    var pax = document.getElementById("putAtesakiX").value;
	    var pay = document.getElementById("putAtesakiY").value;
		}
    //シールならば
		if (document.getElementById("pRegType1") != null && document.getElementById("pRegType1").value == "3") {
    	//pay -= 15;
    } else {
        //縦テキスト
        if (document.getElementById("putTextDest").value == "true") {
				// なんの為にマイナスしているのかわからないがその分だけずれる
//        	pay -= 7;
        } else {
//        	pay -= 3;
        }
    }
    //宛先住所表示位置
		if (document.getElementById("dummyWakuFlag").value == "true") {
	    var padx = document.getElementById("fputAtesakiAddX").value;
	    var pady = document.getElementById("fputAtesakiAddY").value;
		} else {
	    var padx = document.getElementById("putAtesakiAddX").value;
	    var pady = document.getElementById("putAtesakiAddY").value;
		}
    //シールならば
		if (document.getElementById("pRegType1") != null && document.getElementById("pRegType1").value == "3") {
    	//pady -= 15;
		} else {
        //縦テキスト
        if (document.getElementById("putTextDest").value == "true") {
//    			pady -= 7;
        } else {
//    			pady -= 2;
        }
		}
    //差出人表示位置
		if (document.getElementById("dummyWakuFlag").value == "true") {
	    var psx = document.getElementById("fputSashiX").value;
	    var psy = document.getElementById("fputSashiY").value;
		} else {
	    var psx = document.getElementById("putSashiX").value;
	    var psy = document.getElementById("putSashiY").value;
		}
    //シールならば
		if (document.getElementById("pRegType1") != null && document.getElementById("pRegType1").value == "3") {
    	//psy = psy - 15;
    } else {
        //縦テキスト
        if (document.getElementById("putTextDest").value == "true") {
        } else {
//    			psy -= 2;
        }
    }
    //差出人住所表示位置
		if (document.getElementById("dummyWakuFlag").value == "true") {
	    var psdx = document.getElementById("fputSashiAddX").value;
	    var psdy = document.getElementById("fputSashiAddY").value;
		} else {
	    var psdx = document.getElementById("putSashiAddX").value;
	    var psdy = document.getElementById("putSashiAddY").value;
		}
    //シールならば
		if (document.getElementById("pRegType1") != null && document.getElementById("pRegType1").value == "3") {
    	//psdy = psdy - 15;
    } else {
        //縦テキスト
        if (document.getElementById("putTextDest").value == "true") {
        } else {
//    			psdy -= 2;
        }
    }
    //差出人郵便番号枠表示位置
		if (document.getElementById("dummyWakuFlag").value == "true") {
	    var spnx = document.getElementById("fputSashiAddNoX").value;
	    var spny = document.getElementById("fputSashiAddNoY").value;
		} else {
	    var spnx = document.getElementById("putSashiAddNoX").value;
	    var spny = document.getElementById("putSashiAddNoY").value;
		}

    //フォント
    if (document.getElementById("hmma00808Form")	 != null) {
			var fontKbn = document.getElementById("putFontSave").value;
    } else {
	   	var fontIdx = document.getElementById("putFont").selectedIndex;
			var fontKbn = document.getElementById("putFont").options[fontIdx].value;
    }

   	//印刷の種類①
   	var pRT1 = "";
   	if (document.getElementById("pRegType1") != null) {
   		pRT1 = document.getElementById("pRegType1").value;
   	}
   	//印刷の種類②
   	var pRT2 = "";
   	if (document.getElementById("pRegType2") != null) {
   		pRT2 = document.getElementById("pRegType2").value;
   	}

		// シールの種類
   	var lblCnt = "";
   	if (document.getElementById("dmLblCount") != null) {
   		lblCnt = document.getElementById("dmLblCount").value;
   	}

   	//用紙上余白
   	var uey
   	if (document.getElementById("ueYohaku") != null) {
   		uey = parseFloat(document.getElementById("ueYohaku").value) + ueAdjust;
   	}

   	//用紙下余白
   	var shty
   	if (document.getElementById("shitaYohaku") != null) {
   		shty = document.getElementById("shitaYohaku").value;
   	}

   	//用紙左余白
   	var hiy
   	if (document.getElementById("hidariYohaku") != null) {
   		hiy = parseFloat(document.getElementById("hidariYohaku").value) + hidariAdjust;
   	}

   	//用紙右余白
   	var miy
   	if (document.getElementById("migiYohaku") != null) {
   		miy = document.getElementById("migiYohaku").value;
   	}

   	//シール横幅
   	var shey
   	if (document.getElementById("sheYoko") != null) {
   		shey = parseFloat(document.getElementById("sheYoko").value) - hidariAdjust - migiAdjust;
   	}

   	//シール縦幅
   	var shet
   	if (document.getElementById("sheTate") != null) {
   		shet = parseFloat(document.getElementById("sheTate").value) - ueAdjust - shitaAdjust;
   	}

   	//宛名シール横間隔
   	var hsp
   	if (document.getElementById("horizonSP") != null) {
   		hsp = parseFloat(document.getElementById("horizonSP").value) + hidariAdjust + migiAdjust;
   	}
   	//宛名シール上下間隔
   	var vsp
   	if (document.getElementById("verticalSP") != null) {
   		vsp = parseFloat(document.getElementById("verticalSP").value) + ueAdjust + shitaAdjust;
   	}
		//宛名住所 テキスト横位置
		var ateAddTp
		if (document.getElementById("hmma00802Form")	 != null) {
			ateAddTp = getRadioValue("includeChildBody:hmma00802Form:putAteAddTP");
		} else 		if (document.getElementById("hmma00808Form")	 != null) {
			ateAddTp = document.getElementById("putAteAddTP").value;
		} else 		if (document.getElementById("hmma00210Form")	 != null) {
			ateAddTp = getRadioValue("includeChildBody:hmma00210Form:putAteAddTP");
		} else 		if (document.getElementById("hmma00211Form")	 != null) {
			ateAddTp = getRadioValue("includeChildBody:hmma00211Form:putAteAddTP");
		} else {
			ateAddTp = getRadioValue("putAteAddTP");
		}
		//宛名氏名 テキスト横位置
		var ateTp
		if (document.getElementById("hmma00802Form")	 != null) {
			ateTp = getRadioValue("includeChildBody:hmma00802Form:putAteTP");
		} else if (document.getElementById("hmma00808Form")	 != null) {
			ateTp = document.getElementById("putAteTP").value;
		} else if (document.getElementById("hmma00210Form")	 != null) {
			ateTp = getRadioValue("includeChildBody:hmma00210Form:putAteTP");
		} else if (document.getElementById("hmma00211Form")	 != null) {
			ateTp = getRadioValue("includeChildBody:hmma00211Form:putAteTP");
		} else {
			ateTp = getRadioValue("putAteTP");
		}
		//差出人住所 テキスト横位置
		var sashiAddTp
		if (document.getElementById("hmma00802Form")	 != null) {
			sashiAddTp = getRadioValue("includeChildBody:hmma00802Form:putSashiAddTP");
		} else if (document.getElementById("hmma00808Form")	 != null) {
			sashiAddTp = document.getElementById("putSashiAddTP").value;
		} else if (document.getElementById("hmma00210Form")	 != null) {
			sashiAddTp = getRadioValue("includeChildBody:hmma00210Form:putSashiAddTP");
		} else if (document.getElementById("hmma00211Form")	 != null) {
			sashiAddTp = getRadioValue("includeChildBody:hmma00211Form:putSashiAddTP");
		} else {
			sashiAddTp = getRadioValue("putSashiAddTP");
		}
		//差出人氏名 テキスト横位置
		var sashiTp
		if (document.getElementById("hmma00802Form")	 != null) {
			sashiTp = getRadioValue("includeChildBody:hmma00802Form:putSashiTP");
		} else if (document.getElementById("hmma00808Form")	 != null) {
			sashiTp = document.getElementById("putSashiTP").value;
		} else if (document.getElementById("hmma00210Form")	 != null) {
			sashiTp = getRadioValue("includeChildBody:hmma00210Form:putSashiTP");
		} else if (document.getElementById("hmma00211Form")	 != null) {
			sashiTp = getRadioValue("includeChildBody:hmma00211Form:putSashiTP");
		} else {
			sashiTp = getRadioValue("putSashiTP");
		}
   	//表裏判定
   	var omoteUra
		if (htmlFile == "hmma00807.html") {
			//裏面
			omoteUra = 1
		} else {
			//表面
   		omoteUra = 0
		}


   	//後納マーク横幅
   	var pkw = pxTomm(document.getElementById("kounouId").width);
   	//後納マーク縦幅
   	var pkh = pxTomm(document.getElementById("kounouId").height);
   	//宛先郵便番号枠横幅
   	var ppw = pxTomm(document.getElementById("postId").width);
   	//宛先郵便番号枠縦幅
   	var pph = pxTomm(document.getElementById("postId").height);
   	//宛先横幅
   	var paw = pxTomm(document.getElementById("ateId").width);
   	//宛先縦幅
   	var pah = pxTomm(document.getElementById("ateId").height);
   	//宛先住所横幅
   	var padw = pxTomm(document.getElementById("ateAddId").width);
   	//宛先住所縦幅
   	var padh = pxTomm(document.getElementById("ateAddId").height);
   	//差出人横幅
   	var psw = pxTomm(document.getElementById("sashiId").width);
   	//差出人縦幅
   	var psh = pxTomm(document.getElementById("sashiId").height);
   	//差出人住所横幅
   	var psdw = pxTomm(document.getElementById("sashiAddId").width);
   	//差出人住所縦幅
   	var psdh = pxTomm(document.getElementById("sashiAddId").height);
   	//差出人郵便番号枠横幅
   	var sppw = pxTomm(document.getElementById("sashiPostId").width);
   	//差出人郵便番号枠縦幅
   	var spph = pxTomm(document.getElementById("sashiPostId").height);

   	// 太字
   	var fstyl;
   	if(typeof $ != "undefined"){
   		if($("#fontStyle").attr("type") == "checkbox"){
   			fstyl = $("#fontStyle").prop("checked");
   		}else{
   			fstyl = $("#fontStyle").val();
   		}
   	}else{
   		fstyl = document.getElementById("fontStyle").value;
   	}

		// 1ファイルに出力するページ数
		var pdfKokyakuFromto = 0;
    if (document.getElementById("pdfKokyakuFromto") != null) {
    	if(typeof $ != "undefined"){
    		pdfKokyakuFromto = $("#pdfKokyakuFromto").val();
    	}else{
        	var index = document.getElementById("pdfKokyakuFromto").selectedIndex;
        	pdfKokyakuFromto = document.getElementById("pdfKokyakuFromto").options[index].value;
    	}
    }

   	var param = "putFormY=" + fmy + "&" +
   							"putFormX=" + fmx + "&" +
   							"putKouY=" + pky + "&" +
                "putKouX=" + pkx + "&" +
                "putAddNoY=" + pny + "&" +
                "putAddNoX=" + pnx + "&" +
                "putAtesakiY=" + pay + "&" +
                "putAtesakiX=" + pax + "&" +
                "putAtesakiAddY=" + pady + "&" +
                "putAtesakiAddX=" + padx + "&" +
                "putSashiY=" + psy + "&" +
                "putSashiX=" + psx + "&" +
                "putSashiAddY=" + psdy + "&" +
                "putSashiAddX=" + psdx + "&" +
                "putSashiAddNoY=" + spny + "&" +
                "putSashiAddNoX=" + spnx + "&" +
                "putKouWidth=" + pkw + "&" +
                "putKouHeight=" + pkh + "&" +
                "putPostWidth=" + ppw + "&" +
                "putPostHeight=" + pph + "&" +
                "putAteWidth=" + paw + "&" +
                "putAteHeight=" + pah + "&" +
                "putAteAddWidth=" + padw + "&" +
                "putAteAddHeight=" + padh + "&" +
                "putSashiWidth=" + psw + "&" +
                "putSashiHeight=" + psh + "&" +
                "putSashiAddWidth=" + psdw + "&" +
                "putSashiAddHeight=" + psdh + "&" +
                "putSashiPostWidth=" + sppw + "&" +
                "putSashiPostHeight=" + spph + "&" +
                "putFont=" + fontKbn + "&" +
                "allPrint=" + allPrint + "&" +
                "pRegType1=" + pRT1 + "&" +
                "pRegType2=" + pRT2 + "&" +
                "dmLblCount=" + lblCnt + "&" +
   		 					"ueYohaku=" + uey + "&" +
   		 					"shitaYohaku=" + shty + "&" +
   		 					"hidariYohaku=" + hiy + "&" +
   							"migiYohaku=" + miy + "&" +
               	"sheYoko=" + shey + "&" +
               	"sheTate=" + shet + "&" +
                "horizonSP=" + hsp + "&" +
                "verticalSP=" + vsp + "&" +
                "putAteAddTP=" + ateAddTp + "&" +
                "putAteTP=" + ateTp + "&" +
                "putSashiAddTP=" + sashiAddTp + "&" +
                "putSashiTP=" + sashiTp + "&" +
                "omoteUra=" + omoteUra + "&" +
                "fontStyle=" + fstyl + "&" +
                "pdfKokyakuFromto=" + pdfKokyakuFromto;

        //ポストカード上部記載文字
        if (document.getElementById("putPostCardStr") != null) {
        	param = param + "&putPostCardStr=" + document.getElementById("putPostCardStr").value;
        }
        //シール時、宛名印字形式
        if (document.getElementById("putSheeruKyaku") != null) {
        	param = param + "&putSheeruKyaku=" + document.getElementById("putSheeruKyaku").value;
        }
        //シール時、3列印刷指定
        if (document.getElementById("putThreePrint") != null) {
        	param = param + "&putThreePrint=" + document.getElementById("putThreePrint").value;
        }
       	//個人呼称
        if (document.getElementById("putKojinSyo") != null) {
        	param = param + "&putKojinSyo=" + document.getElementById("putKojinSyo").value;
        }
        //企業呼称
        if (document.getElementById("putKigyoSyo") != null) {
        	param = param + "&putKigyoSyo=" + document.getElementById("putKigyoSyo").value;
        }

       	//差出人編集内容（会社名）
    		if (document.getElementById("dmsCoName") != null) {
         	param = param + "&dmsCoName=" + encodeURI(document.getElementById("dmsCoName").value);
    		}
       	//差出人編集内容（部署）
				if (document.getElementById("dmsBusyo") != null) {
         	param = param + "&dmsBusyo=" + encodeURI(document.getElementById("dmsBusyo").value);
    		}
       	//差出人編集内容（部課名）
				if (document.getElementById("dmsBuka") != null) {
         	param = param + "&dmsBuka=" + encodeURI(document.getElementById("dmsBuka").value);
    		}
       	//差出人編集内容（名前）
				if (document.getElementById("dmsName") != null) {
         	param = param + "&dmsName=" + encodeURI(document.getElementById("dmsName").value);
    		}
       	//差出人編集内容（郵便番号）
				if (document.getElementById("dmsPostNo1") != null) {
         	param = param + "&dmsPostNo1=" + document.getElementById("dmsPostNo1").value;
    		}
       	//差出人編集内容（都道府県）
				if (document.getElementById("dmsAddcd") != null) {
         	param = param + "&dmsAddcd=" + encodeURI(document.getElementById("dmsAddcd").value);
    		}
       	//差出人編集内容（市・区）
    		if (document.getElementById("dmsAddress1") != null) {
         	param = param + "&dmsAddress1=" + encodeURI(document.getElementById("dmsAddress1").value);
    		}
       	//差出人編集内容（番地）
				if (document.getElementById("dmsAddress2") != null) {
         	param = param + "&dmsAddress2=" + encodeURI(document.getElementById("dmsAddress2").value);
    		}
       	//差出人編集内容（アパート・マンション）
				if (document.getElementById("dmsAddress3") != null) {
         	param = param + "&dmsAddress3=" + encodeURI(document.getElementById("dmsAddress3").value);
    		}
       	//差出人編集内容（電話番号）
				if (document.getElementById("dmsTel1") != null) {
         	param = param + "&dmsTel1=" + document.getElementById("dmsTel1").value;
    		}

	if(document.getElementById("hmma00802Form") != null){
		//宛先郵便番号フォントサイズ
		if (document.getElementById("putFontSizeAtePost") != null) {
			param = param + "&putFontSizeAtePost="
					+ encodeURI(document.getElementById("putFontSizeAtePost").value);
		}
		//宛先住所フォントサイズ
		if (document.getElementById("putFontSizeAteAddress") != null) {
			param = param + "&putFontSizeAteAddress="
					+ encodeURI(document.getElementById("putFontSizeAteAddress").value);
		}
		//宛先氏名フォントサイズ
		if (document.getElementById("putFontSizeAte") != null) {
			param = param + "&putFontSizeAte="
					+ encodeURI(document.getElementById("putFontSizeAte").value);
		}
		//差出人郵便番号フォントサイズ
		if (document.getElementById("putFontSizeSashiPost") != null) {
			param = param + "&putFontSizeSashiPost="
					+ encodeURI(document.getElementById("putFontSizeSashiPost").value);
		}
		//差出人住所フォントサイズ
		if (document.getElementById("putFontSizeSashiAddress") != null) {
			param = param + "&putFontSizeSashiAddress="
					+ encodeURI(document.getElementById("putFontSizeSashiAddress").value);
		}
		//差出人氏名フォントサイズ
		if (document.getElementById("putFontSizeSashi") != null) {
			param = param + "&putFontSizeSashi="
					+ encodeURI(document.getElementById("putFontSizeSashi").value);
		}
	}

	//宛名、差出人ダミーフラグ
	if(document.getElementById("hmma00802Form") != null && document.getElementById("dummyFlag") != null){
		param = param + "&dummyFlag=" + document.getElementById("dummyFlag").value;
	}else{
		param = param + "&dummyFlag=false";
	}

				window.open(htmlFile + "?" + param,"","");
}



function escElements()
{
		//用紙サイズ
    var fmx = document.getElementById("putFormX").value;
    var fmy = document.getElementById("putFormY").value;
		//後納マーク表示位置
    var pkx = document.getElementById("putKouX").value;
    var pky = document.getElementById("putKouY").value;
    //宛先郵便番号枠表示位置
    var pnx = document.getElementById("putAddNoX").value;
    var pny = document.getElementById("putAddNoY").value;
    //宛先表示位置
    var pax = document.getElementById("putAtesakiX").value;
    var pay = document.getElementById("putAtesakiY").value;
    //シールならば
		if (document.getElementById("pRegType1") != null && document.getElementById("pRegType1").value == "3") {
    	//pay -= 15;
    } else {
        //縦テキスト
        if (document.getElementById("putTextDest").value == "true") {
				// なんの為にマイナスしているのかわからないがその分だけずれる
//        	pay -= 7;
        } else {
//        	pay -= 3;
        }
    }
    //宛先住所表示位置
    var padx = document.getElementById("putAtesakiAddX").value;
    var pady = document.getElementById("putAtesakiAddY").value;
    //シールならば
		if (document.getElementById("pRegType1") != null && document.getElementById("pRegType1").value == "3") {
    	//pady -= 15;
		} else {
        //縦テキスト
        if (document.getElementById("putTextDest").value == "true") {
//    			pady -= 7;
        } else {
//    			pady -= 2;
        }
		}
    //差出人表示位置
    var psx = document.getElementById("putSashiX").value;
    var psy = document.getElementById("putSashiY").value;
    //シールならば
		if (document.getElementById("pRegType1") != null && document.getElementById("pRegType1").value == "3") {
    	//psy = psy - 15;
    } else {
        //縦テキスト
        if (document.getElementById("putTextDest").value == "true") {
        } else {
//    			psy -= 2;
        }
    }
    //差出人住所表示位置
    var psdx = document.getElementById("putSashiAddX").value;
    var psdy = document.getElementById("putSashiAddY").value;
    //シールならば
		if (document.getElementById("pRegType1") != null && document.getElementById("pRegType1").value == "3") {
    	//psdy = psdy - 15;
    } else {
        //縦テキスト
        if (document.getElementById("putTextDest").value == "true") {
        } else {
//    			psdy -= 2;
        }
    }
    //差出人郵便番号枠表示位置
    var spnx = document.getElementById("putSashiAddNoX").value;
    var spny = document.getElementById("putSashiAddNoY").value;
    //フォント
    var fontIdx = document.getElementById("putFont").selectedIndex;
		var fontKbn = document.getElementById("putFont").options[fontIdx].value;
   	//印刷の種類①
   	var pRT1 = "";
   	if (document.getElementById("pRegType1") != null) {
   		pRT1 = document.getElementById("pRegType1").value;
   	}
   	//印刷の種類②
   	var pRT2 = "";
   	if (document.getElementById("pRegType2") != null) {
   		pRT2 = document.getElementById("pRegType2").value;
   	}

		// シールの種類
   	var lblCnt = "";
   	if (document.getElementById("dmLblCount") != null) {
   		lblCnt = document.getElementById("dmLblCount").value;
   	}


   	//用紙上余白
   	var uey
   	if (document.getElementById("ueYohaku") != null) {
   		uey = document.getElementById("ueYohaku").value;
   	}

   	//用紙下余白
   	var shty
   	if (document.getElementById("shitaYohaku") != null) {
   		shty = document.getElementById("shitaYohaku").value;
   	}

   	//用紙左余白
   	var hiy
   	if (document.getElementById("hidariYohaku") != null) {
   		hiy = document.getElementById("hidariYohaku").value;
   	}

   	//用紙右余白
   	var miy
   	if (document.getElementById("migiYohaku") != null) {
   		miy = document.getElementById("migiYohaku").value;
   	}

   	//シール横幅
   	var shey
   	if (document.getElementById("sheYoko") != null) {
   		shey = document.getElementById("sheYoko").value;
   	}

   	//シール縦幅
   	var shet
   	if (document.getElementById("sheTate") != null) {
   		shet = document.getElementById("sheTate").value;
   	}

   	//宛名シール横間隔
   	var hsp
   	if (document.getElementById("horizonSP") != null) {
   		hsp = document.getElementById("horizonSP").value;
   	}
   	//宛名シール上下間隔
   	var vsp
   	if (document.getElementById("verticalSP") != null) {
   		vsp = document.getElementById("verticalSP").value;
   	}
		//宛名住所 テキスト横位置
		var ateAddTp
		if (document.getElementById("hmma00802Form") != null) {
			ateAddTp = getRadioValue("includeChildBody:hmma00802Form:putAteAddTP");
		} else	if (document.getElementById("hmma00802Form") != null) {
			ateAddTp = getRadioValue("includeChildBody:hmma00804Form:putAteAddTP");
		} else {
			ateAddTp = getRadioValue("putAteAddTP");
		}
		//宛名氏名 テキスト横位置
		var ateTp
		if (document.getElementById("hmma00802Form") != null) {
			ateTp = getRadioValue("includeChildBody:hmma00802Form:putAteTP");
		} else if (document.getElementById("hmma00804Form") != null) {
			ateTp = getRadioValue("includeChildBody:hmma00804Form:putAteTP");
		} else {
			ateTp = getRadioValue("putAteTP");
		}
		//差出人住所 テキスト横位置
		var sashiAddTp
		if (document.getElementById("hmma00802Form") != null) {
			sashiAddTp = getRadioValue("includeChildBody:hmma00802Form:putSashiAddTP");
		} else if (document.getElementById("hmma00804Form") != null) {
			sashiAddTp = getRadioValue("includeChildBody:hmma00804Form:putSashiAddTP");
		} else {
			sashiAddTp = getRadioValue("putSashiAddTP");
		}
		//差出人氏名 テキスト横位置
		var sashiTp
		if (document.getElementById("hmma00802Form") != null) {
			sashiTp = getRadioValue("includeChildBody:hmma00802Form:putSashiTP");
		} else if (document.getElementById("hmma00804Form") != null) {
			sashiTp = getRadioValue("includeChildBody:hmma00804Form:putSashiTP");
		} else {
			sashiTp = getRadioValue("putSashiTP");
		}

   	//表裏判定
   	var omoteUra
		if (document.getElementById("uraFlag") == null || document.getElementById("uraFlag").value == "false") {
			omoteUra = 0
		} else {
   		omoteUra = 1
		}
   	//後納マーク横幅
   	var pkw = pxTomm(document.getElementById("kounouId").width);
   	//後納マーク縦幅
   	var pkh = pxTomm(document.getElementById("kounouId").height);
   	//宛先郵便番号枠横幅
   	var ppw = pxTomm(document.getElementById("postId").width);
   	//宛先郵便番号枠縦幅
   	var pph = pxTomm(document.getElementById("postId").height);
   	//宛先横幅
   	var paw = pxTomm(document.getElementById("ateId").width);
   	//宛先縦幅
   	var pah = pxTomm(document.getElementById("ateId").height);
   	//宛先住所横幅
   	var padw = pxTomm(document.getElementById("ateAddId").width);
   	//宛先住所縦幅
   	var padh = pxTomm(document.getElementById("ateAddId").height);
   	//差出人横幅
   	var psw = pxTomm(document.getElementById("sashiId").width);
   	//差出人縦幅
   	var psh = pxTomm(document.getElementById("sashiId").height);
   	//差出人住所横幅
   	var psdw = pxTomm(document.getElementById("sashiAddId").width);
   	//差出人住所縦幅
   	var psdh = pxTomm(document.getElementById("sashiAddId").height);
   	//差出人郵便番号枠横幅
   	var sppw = pxTomm(document.getElementById("sashiPostId").width);
   	//差出人郵便番号枠縦幅
   	var spph = pxTomm(document.getElementById("sashiPostId").height);

   	var param = "putFormY=" + fmy + "&" +
   							"putFormX=" + fmx + "&" +
   							"putKouY=" + pky + "&" +
                "putKouX=" + pkx + "&" +
                "putAddNoY=" + pny + "&" +
                "putAddNoX=" + pnx + "&" +
                "putAtesakiY=" + pay + "&" +
                "putAtesakiX=" + pax + "&" +
                "putAtesakiAddY=" + pady + "&" +
                "putAtesakiAddX=" + padx + "&" +
                "putSashiY=" + psy + "&" +
                "putSashiX=" + psx + "&" +
                "putSashiAddY=" + psdy + "&" +
                "putSashiAddX=" + psdx + "&" +
                "putSashiAddNoY=" + spny + "&" +
                "putSashiAddNoX=" + spnx + "&" +
                "putKouWidth=" + pkw + "&" +
                "putKouHeight=" + pkh + "&" +
                "putPostWidth=" + ppw + "&" +
                "putPostHeight=" + pph + "&" +
                "putAteWidth=" + paw + "&" +
                "putAteHeight=" + pah + "&" +
                "putAteAddWidth=" + padw + "&" +
                "putAteAddHeight=" + padh + "&" +
                "putSashiWidth=" + psw + "&" +
                "putSashiHeight=" + psh + "&" +
                "putSashiAddWidth=" + psdw + "&" +
                "putSashiAddHeight=" + psdh + "&" +
                "putSashiPostWidth=" + sppw + "&" +
                "putSashiPostHeight=" + spph + "&" +
                "putFont=" + fontKbn + "&" +
                "pRegType1=" + pRT1 + "&" +
                "pRegType2=" + pRT2 + "&" +
                "dmLblCount=" + lblCnt + "&" +
   		 					"ueYohaku=" + uey + "&" +
   		 					"shitaYohaku=" + shty + "&" +
   		 					"hidariYohaku=" + hiy + "&" +
   							"migiYohaku=" + miy + "&" +
               	"sheYoko=" + shey + "&" +
               	"sheTate=" + shet + "&" +
                "horizonSP=" + hsp + "&" +
                "verticalSP=" + vsp + "&" +
                "putAteAddTP=" + ateAddTp + "&" +
                "putAteTP=" + ateTp + "&" +
                "putSashiAddTP=" + sashiAddTp + "&" +
                "putSashiTP=" + sashiTp + "&" +
                "omoteUra=" + omoteUra;

		if (document.getElementById("hmma00802Form") != null) {
			document.hmma00802Form.doFontToImage.click();
		}	else if (document.getElementById("hmma00804Form") != null) {
			document.hmma00804Form.doFontToImage.click();
		}

}


function setPosValue() {

		//用紙サイズ
    var fmx = document.getElementById("putFormX").value;
    var fmy = document.getElementById("putFormY").value;
		//後納マーク表示位置
    var pkx = document.getElementById("putKouX").value;
    var pky = document.getElementById("putKouY").value;
    //宛先郵便番号枠表示位置
    var pnx = document.getElementById("putAddNoX").value;
    var pny = document.getElementById("putAddNoY").value;
    //宛先表示位置
    var pax = document.getElementById("putAtesakiX").value;
    var pay = document.getElementById("putAtesakiY").value;

    //シールならば
		if (document.getElementById("pRegType1") != null && document.getElementById("pRegType1").value == "3") {
    	//pay -= 15;
    } else {
        //縦テキスト
        if (document.getElementById("putTextDest").value == "true") {
				// なんの為にマイナスしているのかわからないがその分だけずれる
        //	pay -= 7;
        } else {
        //	pay -= 3;
        }
    }

    //宛先住所表示位置
    var padx = document.getElementById("putAtesakiAddX").value;
    var pady = document.getElementById("putAtesakiAddY").value;
    //シールならば

		if (document.getElementById("pRegType1") != null && document.getElementById("pRegType1").value == "3") {
    	//pady -= 15;
		} else {
        //縦テキスト
        if (document.getElementById("putTextDest").value == "true") {
    		//	pady -= 7;
        } else {
    		//	pady -= 2;
        }
		}

    //差出人表示位置
    var psx = document.getElementById("putSashiX").value;
    var psy = document.getElementById("putSashiY").value;
    //シールならば
		if (document.getElementById("pRegType1") != null && document.getElementById("pRegType1").value == "3") {
    	//psy = psy - 15;
    } else {
        //縦テキスト
        if (document.getElementById("putTextDest").value == "true") {
        } else {
    		//	psy -= 2;
        }
    }

    //差出人住所表示位置
    var psdx = document.getElementById("putSashiAddX").value;
    var psdy = document.getElementById("putSashiAddY").value;
    //シールならば
		if (document.getElementById("pRegType1") != null && document.getElementById("pRegType1").value == "3") {
    	//psdy = psdy - 15;
    } else {
        //縦テキスト
        if (document.getElementById("putTextDest").value == "true") {
        } else {
    		//	psdy -= 2;
        }
    }

    //差出人郵便番号枠表示位置
    var spnx = document.getElementById("putSashiAddNoX").value;
    var spny = document.getElementById("putSashiAddNoY").value;
    //フォント
    var fontIdx = document.getElementById("putFont").selectedIndex;
		var fontKbn = document.getElementById("putFont").options[fontIdx].value;

   	//印刷の種類①
   	var pRT1 = "";
   	if (document.getElementById("pRegType1") != null) {
   		pRT1 = document.getElementById("pRegType1").value;
   	}

   	//印刷の種類②
   	var pRT2 = "";
   	if (document.getElementById("pRegType2") != null) {
   		pRT2 = document.getElementById("pRegType2").value;
   	}

		// シールの種類
   	var lblCnt = "";
   	if (document.getElementById("dmLblCount") != null) {
   		lblCnt = document.getElementById("dmLblCount").value;
   	}

   	//用紙上余白
   	var uey
   	if (document.getElementById("ueYohaku") != null) {
   		uey = document.getElementById("ueYohaku").value;
   	}

   	//用紙下余白
   	var shty
   	if (document.getElementById("shitaYohaku") != null) {
   		shty = document.getElementById("shitaYohaku").value;
   	}

   	//用紙左余白
   	var hiy
   	if (document.getElementById("hidariYohaku") != null) {
   		hiy = document.getElementById("hidariYohaku").value;
   	}

   	//用紙右余白
   	var miy
   	if (document.getElementById("migiYohaku") != null) {
   		miy = document.getElementById("migiYohaku").value;
   	}

   	//シール横幅
   	var shey
   	if (document.getElementById("sheYoko") != null) {
   		shey = document.getElementById("sheYoko").value;
   	}
   	//シール縦幅
   	var shet
   	if (document.getElementById("sheTate") != null) {
   		shet = document.getElementById("sheTate").value;
   	}

   	//宛名シール横間隔
   	var hsp
   	if (document.getElementById("horizonSP") != null) {
   		hsp = document.getElementById("horizonSP").value;
   	}

   	//宛名シール上下間隔
   	var vsp
   	if (document.getElementById("verticalSP") != null) {
   		vsp = document.getElementById("verticalSP").value;
   	}

		//宛名住所 テキスト横位置
		var ateAddTp
		if (document.getElementById("hmma00802Form") != null && document.getElementById("uraFlag").value == "false") {
			ateAddTp = getRadioValue("putAteAddTP");
		} else if (document.getElementById("hmma00802Form") != null && document.getElementById("uraFlag").value == "true") {
			ateAddTp = "0";
		} else {
			ateAddTp = document.getElementById("putAteAddTP").value;
		}

		//宛名氏名 テキスト横位置
		var ateTp
		if (document.getElementById("hmma00802Form") != null && document.getElementById("uraFlag").value == "false") {
			ateTp = getRadioValue("putAteTP");
		} else if (document.getElementById("hmma00802Form") != null && document.getElementById("uraFlag").value == "true") {
			ateTp = "0";
		} else {
			ateTp = document.getElementById("putAteTP").value;
		}

		//差出人住所 テキスト横位置
		var sashiAddTp
		if (document.getElementById("hmma00802Form") != null) {
			sashiAddTp = getRadioValue("putSashiAddTP");
		} else {
			sashiAddTp = document.getElementById("putSashiAddTP").value;
		}

		//差出人氏名 テキスト横位置
		var sashiTp
		if (document.getElementById("hmma00802Form") != null) {
			sashiTp = getRadioValue("putSashiTP");
		} else {
			sashiTp = document.getElementById("putSashiTP").value;
		}


   	//表裏判定
   	var omoteUra
		if (document.getElementById("uraFlag") == null || document.getElementById("uraFlag").value == "false") {
			omoteUra = 0
		} else {
   		omoteUra = 1
		}

   	//後納マーク横幅
   	var pkw = "0";
   	if (document.getElementById("kounouId") != null) {
   		pkw = pxTomm(document.getElementById("kounouId").width);
		} else {
   		pkw = document.getElementById("putKouWidth").value;
		}
   	//後納マーク縦幅
   	var pkh = 0;
   	if (document.getElementById("kounouId") != null) {
	   	pkh = pxTomm(document.getElementById("kounouId").height);
   	} else {
	   	pkh = document.getElementById("putKouHeight").value;
   	}
   	//宛先郵便番号枠横幅
   	var ppw = 0;
   	if (document.getElementById("postId") != null) {
	   	ppw = pxTomm(document.getElementById("postId").width);
   	} else {
	   	ppw = document.getElementById("putPostWidth").value;
   	}
   	//宛先郵便番号枠縦幅
   	var pph = 0;
   	if (document.getElementById("postId") != null) {
   		pph = pxTomm(document.getElementById("postId").height);
   	} else {
   		pph = document.getElementById("putPostHeight").value;
   	}
   	//宛先横幅
   	var paw = 0;
   	if (document.getElementById("ateId") != null) {
	   	paw = pxTomm(document.getElementById("ateId").width);
   	} else {
	   	paw = document.getElementById("putAteWidth").value;
   	}
   	//宛先縦幅
   	var pah = 0;
   	if (document.getElementById("ateId") != null) {
	   	pah = pxTomm(document.getElementById("ateId").height);
   	} else {
	   	pah = document.getElementById("putAteHeight").value;
   	}
   	//宛先住所横幅
   	var padw = 0;
   	if (document.getElementById("ateAddId") != null) {
	   	padw = pxTomm(document.getElementById("ateAddId").width);
   	} else {
	   	padw = document.getElementById("putAteAddWidth").value;
   	}
   	//宛先住所縦幅
   	var padh = 0;
   	if (document.getElementById("ateAddId") != null) {
	   	padh = pxTomm(document.getElementById("ateAddId").height);
   	} else {
	   	padh = document.getElementById("putAteAddHeight").value;
   	}
   	//差出人横幅
   	var psw = 0;
   	if (document.getElementById("sashiId") != null) {
	   	psw = pxTomm(document.getElementById("sashiId").width);
   	} else {
	   	psw = document.getElementById("putSashiWidth").value;
   	}
   	//差出人縦幅
   	var psh = 0;
   	if (document.getElementById("sashiId") != null) {
	   	psh = pxTomm(document.getElementById("sashiId").height);
   	} else {
	   	psh = document.getElementById("putSashiHeight").value;
   	}
   	//差出人住所横幅
   	var psdw = 0;
   	if (document.getElementById("sashiAddId") != null) {
	   	psdw = pxTomm(document.getElementById("sashiAddId").width);
   	} else {
	   	psdw = document.getElementById("putSashiAddWidth").value;
   	}
   	//差出人住所縦幅
   	var psdh = 0;
   	if (document.getElementById("sashiAddId") != null) {
	   	psdh = pxTomm(document.getElementById("sashiAddId").height);
   	} else {
	   	psdh = document.getElementById("putSashiAddHeight").value;
   	}
   	//差出人郵便番号枠横幅
   	var sppw = 0;
   	if (document.getElementById("sashiPostId") != null) {
	   	sppw = pxTomm(document.getElementById("sashiPostId").width);
   	} else {
	   	sppw = document.getElementById("putSashiPostWidth").value;
   	}
   	//差出人郵便番号枠縦幅
   	var spph = 0;
   	if (document.getElementById("sashiPostId") != null) {
   		spph = pxTomm(document.getElementById("sashiPostId").height);
   	} else {
   		spph = document.getElementById("putSashiPostHeight").value;
   	}

   	document.getElementById("putFormY").value = fmy;
   	document.getElementById("putFormX").value = fmx;
   	if(document.getElementById("putPostSp").value == "false"){
	   	document.getElementById("putKouY").value = pky;
	    document.getElementById("putKouX").value = pkx;
   	}
   	if(document.getElementById("putAtesaki").value == "true"){
	    document.getElementById("putAddNoY").value = pny;
	    document.getElementById("putAddNoX").value = pnx;
	    document.getElementById("putAtesakiY").value = pay;
	    document.getElementById("putAtesakiX").value = pax;
	    document.getElementById("putAtesakiAddY").value = pady;
	    document.getElementById("putAtesakiAddX").value = padx;
   	}
   	if(document.getElementById("putSashi").value == "true"){
	    document.getElementById("putSashiY").value = psy;
	    document.getElementById("putSashiX").value = psx;
	    document.getElementById("putSashiAddY").value = psdy;
	    document.getElementById("putSashiAddX").value = psdx;
	    document.getElementById("putSashiAddNoY").value = spny;
	    document.getElementById("putSashiAddNoX").value = spnx;
   	}
   	if(document.getElementById("putPostSp").value == "false"){
	    document.getElementById("putKouWidth").value = pkw;
	    document.getElementById("putKouHeight").value = pkh;
   	}
   	if(document.getElementById("putAtesaki").value == "true"){
	    document.getElementById("putPostWidth").value = ppw;
	    document.getElementById("putPostHeight").value = pph;
	    document.getElementById("putAteWidth").value = paw;
	    document.getElementById("putAteHeight").value = pah;
	    document.getElementById("putAteAddWidth").value = padw;
	    document.getElementById("putAteAddHeight").value = padh;
   	}
   	if(document.getElementById("putSashi").value == "true"){
	    document.getElementById("putSashiWidth").value = psw;
	    document.getElementById("putSashiHeight").value = psh;
	    document.getElementById("putSashiAddWidth").value = psdw;
	    document.getElementById("putSashiAddHeight").value = psdh;
	    document.getElementById("putSashiPostWidth").value = sppw;
	    document.getElementById("putSashiPostHeight").value = spph;
   	}

		if (document.getElementById("hmma00808Form") == null) {
    	document.getElementById("putFont").value = fontKbn;
		}

    document.getElementById("pRegType1").value = pRT1;
    document.getElementById("pRegType2").value = pRT2;

		if (document.getElementById("ueYohaku") != null){
	   	document.getElementById("ueYohaku").value = uey;
		}

		if (document.getElementById("shitaYohaku") != null){
  	 	document.getElementById("shitaYohaku").value = shty;
		}

		if (document.getElementById("hidariYohaku") != null){
   		document.getElementById("hidariYohaku").value = hiy;
		}

		if (document.getElementById("migiYohaku") != null){
	   	document.getElementById("migiYohaku").value = miy;
		}

		if (document.getElementById("sheYoko") != null){
	    document.getElementById("sheYoko").value = shey;
		}

		if (document.getElementById("sheTate") != null){
  	  document.getElementById("sheTate").value = shet;
		}

		if (document.getElementById("horizonSP") != null){
	    document.getElementById("horizonSP").value = hsp;
		}

		if (document.getElementById("verticalSP") != null){
  	  document.getElementById("verticalSP").value = vsp;
		}

		if (document.getElementById("putAteAddTP") != null){
	    document.getElementById("putAteAddTP").value = ateAddTp;
		}

		if (document.getElementById("putAteTP") != null){
  	  document.getElementById("putAteTP").value = ateTp;
		}

		if (document.getElementById("putSashiAddTP") != null){
    	document.getElementById("putSashiAddTP").value = sashiAddTp;
		}

		if (document.getElementById("putSashiTP") != null){
	    document.getElementById("putSashiTP").value = sashiTp;
		}

    document.getElementById("omoteUra").value = omoteUra;

		document.getElementById("fputKouY").value = document.getElementById("putKouY").value;
		document.getElementById("fputKouX").value = document.getElementById("putKouX").value;
		document.getElementById("fputAddNoY").value = document.getElementById("putAddNoY").value;
		document.getElementById("fputAddNoX").value = document.getElementById("putAddNoX").value;
		document.getElementById("fputAtesakiY").value = document.getElementById("putAtesakiY").value;
		document.getElementById("fputAtesakiX").value = document.getElementById("putAtesakiX").value;
		document.getElementById("fputAtesakiAddY").value = document.getElementById("putAtesakiAddY").value;
		document.getElementById("fputAtesakiAddX").value = document.getElementById("putAtesakiAddX").value;
		document.getElementById("fputSashiY").value = document.getElementById("putSashiY").value;
		document.getElementById("fputSashiX").value = document.getElementById("putSashiX").value;
		document.getElementById("fputSashiAddY").value = document.getElementById("putSashiAddY").value;
		document.getElementById("fputSashiAddX").value = document.getElementById("putSashiAddX").value;
		document.getElementById("fputSashiAddNoY").value = document.getElementById("putSashiAddNoY").value;
		document.getElementById("fputSashiAddNoX").value = document.getElementById("putSashiAddNoX").value;
		document.getElementById("fputFormY").value = document.getElementById("putFormY").value;
		document.getElementById("fputFormX").value = document.getElementById("putFormX").value;


		if (document.getElementById("hmma00802Form") != null) {
			document.getElementById("blnConf").value = true;
		}	else	if (document.getElementById("hmma00804Form") != null) {
			document.getElementById("blnConf").value = true;
		}


//		if (document.getElementById("hmma00802Form") != null || document.getElementById("hmma00804Form") != null) {
//
//
//			if( navigator.appName == "Microsoft Internet Explorer" || navigator.userAgent.indexOf( "MSIE" ) != -1 ) {
//				returnValue = ret;
//			} else {
//				window.opener.returnValue = ret;
//			}
//			self.window.close();
//		}

}

//ピクセル値からｍｍ値の変換
function pxTomm(pxVal)
{
	return 	(pxVal*209.90277) / 595.0;
	//return (pxVal*297.03888) / 842.0;
}

//ｍｍ値からピクセル値の変換 (X座標)
function mmToPx(pxVal)
{
	return 	(pxVal*595.0) / 209.90277;
	//return (pxVal*842.0) / 297.03888;
}

//編集前用紙サイズの保存
function setPrePutForm()
{
	document.getElementById("prePutFormY").value = document.getElementById("putFormY").value;
	document.getElementById("prePutFormX").value = document.getElementById("putFormX").value;
	document.getElementById("prePutPrintDest").value = getRadioValue("putPrintDest");
	document.getElementById("prePutTextDest").value = getRadioValue("putTextDest");
}

//画像の設定
function initImage()
{
		if (document.getElementById("waku") != null) {
        var kounouIdImageObj = document.createElement("img");
        kounouIdImageObj.id = "kounouId";
        kounouIdImageObj.src = "../../../img/dm/white.jpg";
        kounouIdImageObj.height = 70;
        kounouIdImageObj.width = 70;
        document.getElementById("waku").appendChild(kounouIdImageObj);

        var postIdImageObj = document.createElement("img");
        postIdImageObj.id = "postId";
        postIdImageObj.src = "../../../img/dm/white.jpg";
        postIdImageObj.height = 30;
        postIdImageObj.width = 160;
        document.getElementById("waku").appendChild(postIdImageObj);

        var ateIdImageObj = document.createElement("img");
        ateIdImageObj.id = "ateId";
       	ateIdImageObj.src = "../../../img/dm/white.jpg";
        //ateIdImageObj.style.border="dotted 3px #4CB4F5";
        ateIdImageObj.style.border="dotted 3px #F3B412";
        document.getElementById("waku").appendChild(ateIdImageObj);

        var ateAddIdImageObj = document.createElement("img");
        ateAddIdImageObj.id = "ateAddId";
       	ateAddIdImageObj.src = "../../../img/dm/white.jpg";
        //ateAddIdImageObj.style.border="dotted 3px #F3B412";
        ateAddIdImageObj.style.border="dotted 3px #4CB4F5";
        document.getElementById("waku").appendChild(ateAddIdImageObj);

        var sashiIdImageObj = document.createElement("img");
        sashiIdImageObj.id = "sashiId";
       	sashiIdImageObj.src = "../../../img/dm/white.jpg";
        sashiIdImageObj.style.border="dotted 3px #92E30C";
        document.getElementById("waku").appendChild(sashiIdImageObj);

        var sashiAddIdImageObj = document.createElement("img");
        sashiAddIdImageObj.id = "sashiAddId";
       	sashiAddIdImageObj.src = "../../../img/dm/white.jpg";
        //sashiAddIdImageObj.style.border="dotted 3px #ff33ff";
        sashiAddIdImageObj.style.border="dotted 3px #006600";
        document.getElementById("waku").appendChild(sashiAddIdImageObj);

        var sashiPostIdImageObj = document.createElement("img");
        sashiPostIdImageObj.id = "sashiPostId";
        sashiPostIdImageObj.src = "../../../img/dm/white.jpg";
        sashiPostIdImageObj.height = 15;
        sashiPostIdImageObj.width = 80;
        document.getElementById("waku").appendChild(sashiPostIdImageObj);
		}
}

//用紙別初期設定
function paperinit() {

    //宛先郵便番号枠の初期表示位置
    //枠なし、かつ宛先なしならば表示しない
   	if (!(document.getElementById("putAddWaku").value == "2" && document.getElementById("putAtesaki").value == "false")) {
    		// 印刷の向き
    		var putPrintDestFlg = document.getElementById("putPrintDest").value;
    		//印刷の向き縦
    		if (putPrintDestFlg == "true") {
    				//定形はがき
        		if (document.getElementById("pRegType1").value == "1") {
                //最小サイズ　090×140
    		    		if (document.getElementById("pRegType2").value == "dm1") {
    		    			postPX -= 5;
    		    			// 郵便番号の縦位置固定
    		    			//postPY += 5;
    		    			postPY += 15;
    		    		}
                //官製はがき　100×148
    		    		if (document.getElementById("pRegType2").value == "dm2") {
    		    			postPX += 22;
									// これを基準とする
    		    			postPY += 16;

    		    			sashiPostPX += 10;
    		    			sashiPostPY += 6;
    		    		}
                //最大サイズ　107×154
    		    		if (document.getElementById("pRegType2").value == "dm3") {
    		    			postPX += 46;
    		    			// 郵便番号の縦位置固定
    		    			//postPY += 20;
    		    			postPY += 15;
    		    		}
        		}

    				//封筒
        		if (document.getElementById("pRegType1").value == "2") {
                //長刑３号　120×235
    		    		if (document.getElementById("pRegType2").value == "dm4") {
    		    			postPX += 86;
    		    			// 郵便番号の縦位置固定
    		    			//postPY += 14;
    		    			postPY += 15;
                	//sashiPostPX
                	sashiPostPY -= 30;
    		    		}
                //長刑４号　090×205
    		    		if (document.getElementById("pRegType2").value == "dm5") {
    		    			postPX -= 7;
    		    			// 郵便番号の縦位置固定
    		    			//postPY += 5;
    		    			postPY += 15;
                	//sashiPostPX
                	sashiPostPY -= 30;
    		    		}
                //角刑８号　119×197
    		    		if (document.getElementById("pRegType2").value == "dm6") {
    		    			postPX += 86;
    		    			// 郵便番号の縦位置固定
    		    			//postPY += 14;
    		    			postPY += 15;
                	//sashiPostPX
                	sashiPostPY -= 30;
    		    		}
                //洋刑３号　098×148
    		    		if (document.getElementById("pRegType2").value == "dm7") {
    		    			postPX += 18;
    		    			// 郵便番号の縦位置固定
    		    			//postPY += 12;
    		    			postPY += 15;
                	//sashiPostPX
                	sashiPostPY -= 20;
    		    		}
                //洋刑４号　105×235
    		    		if (document.getElementById("pRegType2").value == "dm8") {
    		    			postPX += 38;
    		    			// 郵便番号の縦位置固定
    		    			//postPY += 12;
    		    			postPY += 15;
                	//sashiPostPX
                	sashiPostPY -= 30;
    		    		}
                //洋刑５号　095×217
    		    		if (document.getElementById("pRegType2").value == "dm9") {
    		    			postPX += 10;
    		    			// 郵便番号の縦位置固定
    		    			//postPY += 12;
    		    			postPY += 15;
                	//sashiPostPX
                	sashiPostPY -= 20;
    		    		}
                //洋刑６号　098×190
    		    		if (document.getElementById("pRegType2").value == "dm10") {
    		    			postPX += 18;
    		    			// 郵便番号の縦位置固定
    		    			//postPY += 12;
    		    			postPY += 15;
                	//sashiPostPX
                	sashiPostPY -= 10;
    		    		}
        		}
    		}

   	}
}


// 枠の位置取得（枠の位置を変えた時用）
function getPaperAdjust() {
			//外枠の座標が取れれば設定
    var pos = YAHOO.util.Dom.getXY("waku");
    if (pos[0] != 0 && pos[1] != 0) {
        paperPosX = pos[0];
        paperPosY = pos[1]-5;
    }
    document.getElementById("paperPosX").value = paperPosX;
    document.getElementById("paperPosY").value = paperPosY;

}

// オブジェクトの移動範囲設定（枠の位置を変えた時用）
function setMoveLimit() {
   	//移動範囲＝用紙枠幅－(エレメント表示位置－用紙枠の表示位置＋エレメント幅）
   	//端まで移動するとPDFにした時にずれが目に付くので端までは移動させない。
   	var rangeX = 5;
   	var rangeY = 8;
   	var xsize = 0;
   	/*********後納**********/
   	if (document.getElementById("kounouId") != null && document.getElementById("putPostSp") == 'false') {
        var ddKounou = new YAHOO.util.DD("kounouId");
        // 移動範囲の設定。
        ddKounou.setXConstraint(kounouPX-paperPosX-rangeX, wakuX*wakuRate-(kounouPX+document.getElementById("kounouId").width-paperPosX)-(rangeX-3) + xsize, gridPoint);
        ddKounou.setYConstraint(kounouPY-paperPosY-rangeY, wakuY*wakuRate-(kounouPY+document.getElementById("kounouId").height-paperPosY)-(rangeY-10), gridPoint);
        // ドラッグ中の座標を取得
        ddKounou.onDrag = function() {
            var pos = YAHOO.util.Dom.getXY("kounouId");
            document.getElementById("putKouX").value = pxTomm(pos[0])-pxTomm(paperPosX);
            document.getElementById("putKouY").value = pxTomm(pos[1])-pxTomm(paperPosY);
       	}
       	//hiddenに保存
        var pos1 = YAHOO.util.Dom.getXY("kounouId");
        document.getElementById("putKouX").value = pxTomm(pos1[0])-pxTomm(paperPosX);
        document.getElementById("putKouY").value = pxTomm(pos1[1])-pxTomm(paperPosY);
   	}
   	/*********宛先郵便番号**********/
   	if (document.getElementById("postId") != null && document.getElementById("putAtesaki").value == "true") {
        var ddPost = new YAHOO.util.DD("postId");
        // 移動範囲の設定。
        ddPost.setXConstraint(postPX-paperPosX-rangeX, wakuX*wakuRate-(postPX+document.getElementById("postId").width-paperPosX)-(rangeX-3) + xsize, gridPoint);
        ddPost.setYConstraint(postPY-paperPosY-rangeY-5, wakuY*wakuRate-(postPY+document.getElementById("postId").height-paperPosY)-(rangeY-5), gridPoint);
        // ドラッグ中の座標を取得
        ddPost.onDrag = function() {
            var pos = YAHOO.util.Dom.getXY("postId");
            document.getElementById("putAddNoX").value = pxTomm(pos[0])-pxTomm(paperPosX);
            document.getElementById("putAddNoY").value = pxTomm(pos[1])-pxTomm(paperPosY);
       	}
       	//hiddenに保存
        var pos2 = YAHOO.util.Dom.getXY("postId");
        document.getElementById("putAddNoX").value = pxTomm(pos2[0])-pxTomm(paperPosX);
        document.getElementById("putAddNoY").value = pxTomm(pos2[1])-pxTomm(paperPosY);
   	}
   	/*********宛先**********/
   	if (document.getElementById("ateId") != null && document.getElementById("putAtesaki").value == "true") {
        var ddAte = new YAHOO.util.DD("ateId");
        // 移動範囲の設定。
        ddAte.setXConstraint(atePX-paperPosX-rangeX, wakuX*wakuRate-(atePX+document.getElementById("ateId").width-paperPosX)-(rangeX-3) + xsize, gridPoint);
        ddAte.setYConstraint(atePY-paperPosY-rangeY, wakuY*wakuRate-(atePY+document.getElementById("ateId").height-paperPosY)-(rangeY-10), gridPoint);
        // ドラッグ中の座標を取得
        ddAte.onDrag = function() {
            var pos = YAHOO.util.Dom.getXY("ateId");
            document.getElementById("putAtesakiX").value = pxTomm(pos[0])-pxTomm(paperPosX);
            document.getElementById("putAtesakiY").value = pxTomm(pos[1])-pxTomm(paperPosY);
       	}
       	//hiddenに保存
        var pos3 = YAHOO.util.Dom.getXY("ateId");
        document.getElementById("putAtesakiX").value = pxTomm(pos3[0])-pxTomm(paperPosX);
        document.getElementById("putAtesakiY").value = pxTomm(pos3[1])-pxTomm(paperPosY);
   	}
   	/*********宛先住所**********/
   	if (document.getElementById("ateAddId") != null && document.getElementById("putAtesaki").value == "true") {
        var ddAteAdd = new YAHOO.util.DD("ateAddId");
        // 移動範囲の設定。
        ddAteAdd.setXConstraint(ateAddPX-paperPosX-rangeX, wakuX*wakuRate-(ateAddPX+document.getElementById("ateAddId").width-paperPosX)-(rangeX-3) + xsize, gridPoint);
        ddAteAdd.setYConstraint(ateAddPY-paperPosY-rangeY, wakuY*wakuRate-(ateAddPY+document.getElementById("ateAddId").height-paperPosY)-(rangeY-10), gridPoint);
        // ドラッグ中の座標を取得
        ddAteAdd.onDrag = function() {
            var pos = YAHOO.util.Dom.getXY("ateAddId");
            document.getElementById("putAtesakiAddX").value = pxTomm(pos[0])-pxTomm(paperPosX);
            document.getElementById("putAtesakiAddY").value = pxTomm(pos[1])-pxTomm(paperPosY);
       	}
       	//hiddenに保存
        var pos4 = YAHOO.util.Dom.getXY("ateAddId");
        document.getElementById("putAtesakiAddX").value = pxTomm(pos4[0])-pxTomm(paperPosX);
        document.getElementById("putAtesakiAddY").value = pxTomm(pos4[1])-pxTomm(paperPosY);
   	}
   	/*********差出人**********/
   	if (document.getElementById("sashiId") != null && document.getElementById("putSashi").value == "true") {
        var ddSashi = new YAHOO.util.DD("sashiId");
        // 移動範囲の設定。
        ddSashi.setXConstraint(sashiPX-paperPosX-rangeX, wakuX*wakuRate-(sashiPX+document.getElementById("sashiId").width-paperPosX)-(rangeX-3) + xsize, gridPoint);
        ddSashi.setYConstraint(sashiPY-paperPosY-rangeY, wakuY*wakuRate-(sashiPY+document.getElementById("sashiId").height-paperPosY)-(rangeY-10), gridPoint);
        // ドラッグ中の座標を取得
        ddSashi.onDrag = function() {
            var pos = YAHOO.util.Dom.getXY("sashiId");
            document.getElementById("putSashiX").value = pxTomm(pos[0])-pxTomm(paperPosX);
            document.getElementById("putSashiY").value = pxTomm(pos[1])-pxTomm(paperPosY);
       	}
       	//hiddenに保存
        var pos5 = YAHOO.util.Dom.getXY("sashiId");
        document.getElementById("putSashiX").value = pxTomm(pos5[0])-pxTomm(paperPosX);
        document.getElementById("putSashiY").value = pxTomm(pos5[1])-pxTomm(paperPosY);
   	}
   	/*********差出人住所**********/
   	if (document.getElementById("sashiAddId") != null && document.getElementById("putSashi").value == "true") {
        var ddSashiAdd = new YAHOO.util.DD("sashiAddId");
        // 移動範囲の設定。
        ddSashiAdd.setXConstraint(sashiAddPX-paperPosX-rangeX, wakuX*wakuRate-(sashiAddPX+document.getElementById("sashiAddId").width-paperPosX)-(rangeX-3) + xsize, gridPoint);
        ddSashiAdd.setYConstraint(sashiAddPY-paperPosY-rangeY, wakuY*wakuRate-(sashiAddPY+document.getElementById("sashiAddId").height-paperPosY)-(rangeY-10), gridPoint);
        // ドラッグ中の座標を取得
        ddSashiAdd.onDrag = function() {
            var pos = YAHOO.util.Dom.getXY("sashiAddId");
            document.getElementById("putSashiAddX").value = pxTomm(pos[0])-pxTomm(paperPosX);
            document.getElementById("putSashiAddY").value = pxTomm(pos[1])-pxTomm(paperPosY);
       	}
       	//hiddenに保存
        var pos6 = YAHOO.util.Dom.getXY("sashiAddId");
        document.getElementById("putSashiAddX").value = pxTomm(pos6[0])-pxTomm(paperPosX);
        document.getElementById("putSashiAddY").value = pxTomm(pos6[1])-pxTomm(paperPosY);
   	}
   	/*********差出人郵便番号**********/
   	if (document.getElementById("sashiPostId") != null && document.getElementById("putSashi").value == "true") {
        var ddSashiPost = new YAHOO.util.DD("sashiPostId");
        // 移動範囲の設定。
       	ddSashiPost.setXConstraint(sashiPostPX-paperPosX-rangeX, wakuX*wakuRate-(sashiPostPX+document.getElementById("sashiPostId").width-paperPosX)-(rangeX-3) + xsize, gridPoint);
        ddSashiPost.setYConstraint(sashiPostPY-paperPosY-rangeY, wakuY*wakuRate-(sashiPostPY+document.getElementById("sashiPostId").height-paperPosY)-(rangeY-10), gridPoint);
        // ドラッグ中の座標を取得
        ddSashiPost.onDrag = function() {
            var pos = YAHOO.util.Dom.getXY("sashiPostId");
            document.getElementById("putSashiAddNoX").value = pxTomm(pos[0])-pxTomm(paperPosX);
            document.getElementById("putSashiAddNoY").value = pxTomm(pos[1])-pxTomm(paperPosY);
       	}
       	//hiddenに保存
        var pos7 = YAHOO.util.Dom.getXY("sashiPostId");
        document.getElementById("putSashiAddNoX").value = pxTomm(pos7[0])-pxTomm(paperPosX);
        document.getElementById("putSashiAddNoY").value = pxTomm(pos7[1])-pxTomm(paperPosY);
   	}
}
