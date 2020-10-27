var ddUpImgId = new Array();
var ddUpDivId = new Array();
var popPaperPosX = 204;
var popPaperPosY = 204;
//テキストのサイズ
var tHeight;
var tWidth;
//カーソルの位置（横）
var curX = 0;
//カーソルの位置（縦）
var curY = 0;
//表示倍率
var viewRatioVal = 1;

//選択画像
var targetElement;

//背景画像
var backImg;

/**
 * 描画開始位置を設定
 */
var initPosition = function() {
		//外枠の座標が取れれば設定
    var pos = YAHOO.util.Dom.getXY("imageUrl");
    if (pos[0] != 0 && pos[1] != 0) {
        popPaperPosX = pos[0];
        popPaperPosY = pos[1];
    }
}

/**
 *	ビューの初期化
 */
var initView = function() {

  	//背景の倍率
		//var backImg = document.getElementById("imageUrl");
		backImg = document.getElementById("imageUrl");
		backImg.style.border="dotted 3px #4CB4F5";

		var viewRatioIndex = document.getElementById("viewRatio").selectedIndex;
		var viewRatio = document.getElementById("viewRatio").options[viewRatioIndex].value;
		viewRatioVal = viewRatio/100;
		var pdSizeY = document.getElementById("pdSizeY").value*viewRatioVal;
		var pdSizeX = document.getElementById("pdSizeX").value*viewRatioVal;
  	backImg.style.height = pdSizeY + "px";
  	backImg.style.width = pdSizeX + "px";

    //ごみ箱領域の生成と画像削除処理
    trashBox = new YAHOO.util.DDTarget("trashArea");

		/*
		var aaa = document.getElementById("slider-bg");
  	aaa.style.width = 358;
   	var slider = YAHOO.widget.Slider.getHorizSlider("slider-bg", "slider-thumb", 0, 300, 1);
   	slider.onChange = function(firstOfst, secondOfst) {
   			window.status = slider.getXValue();
   	}
		*/
		//F5対策のカウント
   	document.getElementById("viewDispCnt").value = parseInt(document.getElementById("viewDispCnt").value) + 1;
}

/**
 *	テキストの初期化
 */
var initTextArea = function() {

		tHeight = document.getElementById("pdSizeY").value;
		tWidth = document.getElementById("pdSizeX").value;
		var tRate = document.getElementById("pdDispRate").value;
		var tImageUrl = document.getElementById("imageUrl").value;
		var tpcNo = document.getElementById("pcNo").value;
		var tpdNo = document.getElementById("pdNo").value;

		//テキストエディタの生成
    tinyMCE.init({
        theme : "advanced",
        mode : "exact",
        elements : "popUserComment",
        width: 950,
        height: 84,
        theme_advanced_toolbar_location : "top",
    //    theme_advanced_layout_manager : "SimpleLayout",
        theme_advanced_toolbar_align : "left",
//        theme_advanced_buttons1 : "fontselect,fontsizeselect,separator,forecolor",
        theme_advanced_buttons1 : "fontsizeselect,separator,bold,italic,underline,separator,forecolor",
        theme_advanced_buttons2 : "",
        theme_advanced_buttons3 : "",
//				theme_advanced_fonts : "ゴシック=ＭＳ ゴシック,ＭＳ ゴシック;明朝=ＭＳ 明朝,ＭＳ 明朝;",
				theme_advanced_font_sizes : "8,9,10,11,12,14,16,18,20,22,24,26,28,36,48,72,124,144,180,200",
    		//font_size_style_values: "8px,9px,10px,11px,12px,14px,16px,18px,20px,22px,24px,26px,28px,36px,48px,72px,124px,144px,180px,200px",
        nowrap : true,
				force_br_newlines : true,
				popup_scrollbars : true,
        theme_advanced_blockformats : "p,div,h1,h2,h3,h4,h5,h6,pre,blockquote,code",
        theme_advanced_layout_manager : "SimpleLayout",
    		editor_selector : "tinymceEditor",
    		content_css : "../../../css/pop/userComment.css",
				handle_event_callback : "myHandleEvent",
				//onchange_callback : "myCustomOnChangeHandler",
        //content_css : "styles-content.css",    // テキストエリアのフォントサイズを指定
        //popups_css  : "styles-popups.css",    // ポップアップウィンドウのフォント名を指定
        //apply_source_formatting : true,        // 出力する HTML を整形してくれる。デフォルトはオフ。
        language    : "ja"            // 日本語対応
    });
    //myForm.popUserComment.wrap = 'hard';

}

/**
 * テキストエディタの入力を制御
 */
function myHandleEvent(e) {

	var e = e || window.event;

	//window.status = "event:" + e.type + " " + "x:" + curX + ",y:" + curY + ",key:" + e.keyCode;

	//Safari (Mac OSX用ブラウザ)の場合
  if(navigator.userAgent.indexOf("Safari")!=-1){
 		func_moz();
  }
	//Netscape6 や Mozilla(オープンソース版)
  else if(navigator.userAgent.indexOf("Gecko")!=-1){
  	func_moz()
  }
	//Internet Explorer
  else if(navigator.appName=="Microsoft Internet Explorer" || navigator.userAgent.indexOf("MSIE")!=-1){
		func_ie();
  }
	//Opreaすべて
  else if(window.opera){
  	func_opera();
  }
 	else {
 		func_moz();
 	}
 	//すべてのイベントでカーソル位置が用紙サイズを超えていればカーソル移動を無効にする
 	//横幅を超えた場合はキー入力を無効
 	if ((e.type == "keypress" || e.type == "keyup" || e.type == "keydown") && curX >= tWidth*0.94) {
 		//backspaceと←のみ入力を許可
 		if (e.keyCode != 37 && e.keyCode != 8) {
     		return false;
 		}
 	}
 	//リターンキーの入力を無効
 	if ((e.type == "keypress" || e.type == "keyup" || e.type == "keydown") && e.keyCode == 13) {
 		return false;
 	}

	return true; // Continue handling
}

/**
 * アップロード画像の描画
 */
var addImages = function() {

		var tHeight = document.getElementById("pdSizeY").value;
		var tWidth = document.getElementById("pdSizeX").value;
		//アップロード画像のURLを取得し、その個数分画像を生成する
		var upimageUrls = document.getElementById("arreyimageUrl").value.split(",");
		//var upimageUrls = myForm.arreyimageUrl.value.split(",");
		//アップロード画像の表示位置を取得
		var upimagePos = document.getElementById("arreyimageData").value.split(",");
		//var upimagePos = myForm.arreyimageData.value.split(",");
    for (i = 0; i < upimageUrls.length; i++) {

    		if (upimageUrls[i] == null || upimageUrls[i] == "") {
    			break;
    		}
       	var si = upimageUrls[i].lastIndexOf("/");
       	var ei = upimageUrls[i].lastIndexOf(".");
       	var imgId =	upimageUrls[i].substring(si+1, ei);

		        var imageObj = document.createElement("img");
  		      //ファイル名をIDに使用（同じファイルでも乱数が付くから一意になる）
    		    imageObj.id = imgId;

    				//Internet Explorer png画像の表示
      			if(navigator.appName=="Microsoft Internet Explorer" || navigator.userAgent.indexOf("MSIE")!=-1){
          		  imageObj.src = "./ie6png.gif";
						} else {
  	      			imageObj.src = upimageUrls[i];
						}

		        imageObj.style.position="absolute";
 		 	      //表示位置の設定
  	  	   	var iPos = upimagePos[i].split(":");
   		   	 	//表示位置がセットされていない場合は初期位置に表示
      	 		var imageObjLeft = 0;
	     	  	var imageObjTop = 0;

						if (isNaN(iPos[1])) {
							iPos[1] = "0.0";
						}
						if (isNaN(iPos[2])) {
							iPos[2] = "0.0";
						}


  	    	 	if (iPos[1] == "0.0" && iPos[2] == "0.0") {
    	    	    imageObjLeft = popPaperPosX;
      	    	  imageObjTop = popPaperPosY;
       			} else {
       				//倍率により表示位置を設定（サーバからは常に倍率100%での表示位置が渡される）
	            imageObj.style.left = popPaperPosX + Math.round((iPos[1]-popPaperPosX)*viewRatioVal);
  	          imageObj.style.top = popPaperPosY + Math.round((iPos[2]-popPaperPosY)*viewRatioVal);
		        	var dx = iPos[1];
		        	var dy = iPos[2];

					  	imageObjLeft = Math.round((dx*viewRatioVal)+popPaperPosX);
					  	imageObjTop = Math.round((dy*viewRatioVal)+popPaperPosY);

				  		/*
							//Safari (Mac OSX用ブラウザ)の場合(位置調整)
					  	if(navigator.userAgent.indexOf("Safari")!=-1){
								imageObjTop -= 30;
							//firefoxの場合(位置調整)
			       	} else if(navigator.userAgent.indexOf("Gecko")!=-1){
								imageObjTop -= 20;
						  }
						 	*/

						 	if(navigator.userAgent.indexOf("Gecko")!=-1){
						 		imageObjLeft = imageObjLeft + 2;
						 		imageObjTop = imageObjTop + 2;
						 	}

		       	}

		        imageObj.style.left = imageObjLeft + "px";
  		      imageObj.style.top = imageObjTop + "px";

    		    //z-index設定
      		  imageObj.style.zIndex = iPos[3];

						// リスナーの追加
						if (imageObj.attachEvent) {
						    imageObj.attachEvent("onclick", imageObjClick);
						    imageObj.attachEvent("ondblclick", imageObjdblClick);
						} else {
				  		  imageObj.addEventListener("click", imageObjClick, false);
				  		  imageObj.addEventListener("dblclick", imageObjdblClick, false);
						}

						// リスナーの追加
						if (backImg.attachEvent) {
						    backImg.attachEvent("onclick", backImgClick);
						    //backImg.attachEvent("ondblclick", imageObjdblClick);
						} else {
				  		  backImg.addEventListener("click", backImgClick, false);
						}

 				if (upimageUrls[i].indexOf("txtimage") > -1) {

	  	      document.getElementById("result").appendChild(imageObj);

						//ファイル名から画像のサイズを取得する
						var imgSize = imgId.substring(imgId.indexOf("image")+5, imgId.length)

	       		var imgHeight = imgSize.substring(0, imgSize.indexOf("-"));
 	      		var imgWidth = imgSize.substring(imgSize.indexOf("-")+1, imgSize.length);
		       	imgHeight = imgHeight*viewRatioVal;
  		     	imgWidth = imgWidth*viewRatioVal;
    		   	imageObj.style.width = imgWidth + "px";
      		 	imageObj.style.height = imgHeight + "px";

	      	 	/*********追加画像**********/
 		      	var ddUpImg = new YAHOO.util.DD(imgId);
		       	//ファイル名の保存
	    	 		ddUpImgId[i] = upimageUrls[i].substring(si+1, upimageUrls[i].length);

  	 				//Internet Explorer png画像の表示
   		  		if(navigator.appName=="Microsoft Internet Explorer" || navigator.userAgent.indexOf("MSIE")!=-1){
 	    	  			imageObj.style.filter="progid:DXImageTransform.Microsoft.AlphaImageLoader(src='" + upimageUrls[i] + "',sizingMethod='scale');";
	      		}



		       	//ごみ箱へ移動した際の処理
    				ddUpImg.on('dragDropEvent', function(ev, id) {
    						if ("trashArea" == ev.info) {
        						var imgObj = document.getElementById(this.id);
                		document.getElementById("result").removeChild(imgObj);
		                document.getElementById("removeimage").value  = document.getElementById("removeimage").value + this.id + ",";
    						}
        		}, ddUpImg, true);

 				} else {

						// 一番上の親はhtml側に記述されているobjectにする必要あり
	  	      var objDivBase = document.getElementById("panelDiv");

						//ファイル名から画像のサイズを取得する
						var imgSize = imgId.substring(imgId.indexOf("image")+5, imgId.length)
						var imgHeight = imgSize.substring(0, imgSize.indexOf("-"));
 	      		var imgWidth = imgSize.substring(imgSize.indexOf("-")+1, imgSize.length);
//		       	imgHeight = imgHeight*viewRatioVal;
//  		     	imgWidth = imgWidth*viewRatioVal;

						// 画像枠
  		      var objDiv = document.createElement("div");

    		    objDiv.id = imgId;
						objDiv.style.position = "absolute";
						objDiv.style.top = imageObjTop + "px";
						objDiv.style.left = imageObjLeft + "px";
						objDiv.style.backgroundImage = "url('" + upimageUrls[i] + "')" ;
						objDiv.style.backgroundRepeat	= "no-repeat";
    	    	objDiv.style.height = imgHeight + "px";
      	  	objDiv.style.width = imgWidth + "px";
						objDivBase.appendChild(objDiv);

						// イベントハンドル
						var objHndl = document.createElement("div");
						objHndl.id = "handleDiv" + i;
						objHndl.style.position = "absolute";
						objHndl.style.bottom = "0px";
						objHndl.style.right = "0px";
						objHndl.style.width = "10px";
						objHndl.style.height = "10px";
						//objHndl.style.backgroundColor = "#FF0000";
						objHndl.style.cursor = "nw-resize";
						objDiv.appendChild(objHndl);

						// リスナーの追加
						if (objDiv.attachEvent) {
						    objDiv.attachEvent("onclick", divObjClick);
						} else {
				  		  objDiv.addEventListener("click", divObjClick, false);
						}


						// リスナーの追加
						if (backImg.attachEvent) {
						    backImg.attachEvent("onclick", backImgClick);
						} else {
				  		  backImg.addEventListener("click", backImgClick, false);
						}



						// 枠拡大縮小

 						var dd, dd2;
	    	   	dd = new YAHOO.example.DDResize(objDiv.id , objHndl.id, "panelresize");
						/*
  	     		dd2 = new YAHOO.util.DD(objDiv.id, "paneldrag");
	      		dd2.addInvalidHandleId(objHndl.id);
						*/
						// 移動
//	  	      var ddUpObj = new YAHOO.util.DD(objDiv.id, "paneldrag");
//	  	      ddUpObj.addInvalidHandleId(objHndl.id);

	  	      var ddUpObj = new YAHOO.util.DD(objDiv);
	  	      ddUpObj.addInvalidHandleId(objHndl.id);

		       	//ファイル名の保存
	    	 		ddUpDivId[i] = upimageUrls[i].substring(si+1, upimageUrls[i].length);
						// ドラッグ終了イベント
						dd.on('endDragEvent',function(ev,id) {

							var ePos = YAHOO.util.Dom.getXY(document.getElementById(this.id));
					 		var dx = ePos[0] - popPaperPosX;
 							var dy = ePos[1] - popPaperPosY;
					 		var imgX = Math.round(dx/viewRatioVal);
					 		var imgY = Math.round(dy/viewRatioVal);

 							var imgH = document.getElementById(this.id).style.height;
 							var imgW = document.getElementById(this.id).style.width;

							imgH = imgH.replace("px","");
							imgW = imgW.replace("px","");

							setImagePos(false);
							document.getElementById("editImageInfo").value  = this.id + "," + (imgX).toString() + "," + (imgY).toString();
							document.getElementById("divPos").value = (imgH).toString() + "," + (imgW).toString();
							remakeImage();

						}, dd, true);

		       	//ごみ箱へ移動した際の処理
    				ddUpObj.on('dragDropEvent', function(ev,id) {
    						if ("trashArea" == ev.info) {
        						var imgObj = document.getElementById(this.id);
                		document.getElementById("panelDiv").removeChild(imgObj);
                		document.getElementById("removeimage").value  = document.getElementById("removeimage").value + this.id + ",";
		    				}
    		    }, ddUpObj, true);
				}

    }
}


function remakeImage() {
	setTrashDiv();
	setImagePos(false);
	setTxtComment();
	document.getElementById("doRemakeImage").click();
}



// 画像クリックイベントリスナー
function divObjClick(e)
{
	var e = e || window.event;
	var elm = e.target || e.srcElement;
	if (null != targetElement) {
		// 背景画像の枠線は消さない
		if (targetElement.id.indexOf("imageUrl") == -1) {
			targetElement.style.border = "";
			targetElement.style.backgroundColor = "";
		}
	}
	elm.style.border = "solid 2px #ff0000";

	targetElement = elm;
}


// 画像クリックイベントリスナー
function imageObjClick(e)
{
	var e = e || window.event;
	var elm = e.target || e.srcElement;

	if (null != targetElement) {
		// 背景画像の枠線は消さない
		if (targetElement.id.indexOf("imageUrl") == -1) {
			targetElement.style.border = "";
		}
	}
	elm.style.border = "solid 2px #ff0000";
	targetElement = elm;
}

// 画像ダブルクリックイベントリスナー
function imageObjdblClick(e)
{
	var e = e || window.event;
	var elm = e.target || e.srcElement;

	targetElement = elm;

	if (targetElement.id.indexOf("txtimage") > -1) {
		setImagePos(false);
		var ePos = YAHOO.util.Dom.getXY(targetElement);
 		var dx = ePos[0] - popPaperPosX;
 		var dy = ePos[1] - popPaperPosY;
 		var imgX = Math.round(dx/viewRatioVal);
 		var imgY = Math.round(dy/viewRatioVal);

		// ボタンに表示する文字列書き換え
		var objH = document.getElementById("btnAddImgTextH");
		objH.innerHTML = "横書きテキスト更新";
		var objV = document.getElementById("btnAddImgTextV");
		objV.innerHTML = "縦書きテキスト更新";


		// フラグセット
		document.getElementById("editFlg").value = true;
		// disabled変更
		document.getElementById("doEditTxtImgH").disabled = true;
		document.getElementById("doEditTxtImgV").disabled = true;

		document.getElementById("editImageInfo").value  = targetElement.id + "," + (imgX).toString() + "," + (imgY).toString();
		document.getElementById("doEditImage").click();

	}

}

// 背景画像クリックイベント
function backImgClick(e)
{
	var e = e || window.event;
	var elm = e.target || e.srcElement;
	if (null != targetElement) {
		targetElement.style.border = "";
		targetElement.style.backgroundColor = "";
	}
	elm.style.border="dotted 3px #4CB4F5";

	// ボタンに表示する文字列書き換え
	var objH = document.getElementById("btnAddImgTextH");
	objH.innerHTML = "横書きテキスト追加";
	var objV = document.getElementById("btnAddImgTextV");
	objV.innerHTML = "縦書きテキスト追加";


	// フラグセット
	document.getElementById("editFlg").value = false;
	// disabled変更
	document.getElementById("doEditTxtImgH").disabled = true;
	document.getElementById("doEditTxtImgV").disabled = true;

	targetElement = elm;
}


// ゴミ箱に編集前画像を入れる
function setTrash()
{
	var editimg = document.getElementById("editImageInfo").value.split(",");
	var imgObj = document.getElementById(editimg[0]);

  document.getElementById("result").removeChild(imgObj);
  document.getElementById("removeimage").value  = document.getElementById("removeimage").value + editimg[0] + ",";
}

// ゴミ箱に編集前画像を入れる
function setTrashDiv()
{
	var editimg = document.getElementById("editImageInfo").value.split(",");
	var imgObj = document.getElementById(editimg[0]);

	if (imgObj != null) {
	  document.getElementById("panelDiv").removeChild(imgObj);
	  document.getElementById("removeimage").value  = document.getElementById("removeimage").value + editimg[0] + ",";
	}
}

//画像IdをzIndexでソート
function sortImageId(txtimageFlg) {

	var sortUpimgId = new Array();

  var idx = 0;
  for (i = 0; i < ddUpImgId.length; i++) {
		if (ddUpImgId[i] != null) {
  		var upimgId = ddUpImgId[i].substring(0, ddUpImgId[i].lastIndexOf("."));
  		if (targetElement.id != upimgId) {
	  		var upimg = document.getElementById(upimgId);
	  		var upimgTxtimageFlg = false;

				if (upimg.src.indexOf('txtimage') != -1) {
					upimgTxtimageFlg = true;
				}

				if (txtimageFlg == upimgTxtimageFlg) {
		  		sortUpimgId[idx]  = upimgId;
			  	idx++;
				}
	  	}
		}
  }

  for (i = 0; i < ddUpDivId.length; i++) {
		if (ddUpDivId[i] != null) {
	  	var upDivId = ddUpDivId[i].substring(0, ddUpDivId[i].lastIndexOf("."));
	  	if (targetElement.id != upDivId) {
		  	var upimg = document.getElementById(upDivId);
	  		var upimgTxtimageFlg = false;

				if (upimg.style.backgroundImage.indexOf('image') != -1) {
					upimgTxtimageFlg = true;
				}

				if (txtimageFlg == upimgTxtimageFlg) {
			  	sortUpimgId[idx]  = upDivId;
		  		idx++;
				}
  		}
		}
  }


  for (i=0; i < sortUpimgId.length-1; i++) {

		for (j=sortUpimgId.length-1; j > i; j--) {
	  	var zIndexA = document.getElementById(sortUpimgId[j]).style.zIndex;
	  	var zIndexB = document.getElementById(sortUpimgId[j-1]).style.zIndex;

			if(zIndexA < zIndexB){
			  var w = sortUpimgId[j];
			  sortUpimgId[j] = sortUpimgId[j-1];
			  sortUpimgId[j-1] = w;
			}
		}
  }

  return sortUpimgId;
}

// 最前面に表示
var setMoveFore = function() {
	if (null == targetElement) {
			return;
	}

	var txtimageFlg = false;

	if (targetElement.src!=null) {
			if (targetElement.src.indexOf('txtimage') != -1 || targetElement.src.indexOf('ie6png.gif') != -1) {
				txtimageFlg = true;
			}
	} else {
			if (targetElement.style.backgroundImage.indexOf('image') != -1) {
				txtimageFlg = true;
			}
	}

	var sortUpimgId = new Array();

	sortUpimgId = sortUpimgId.concat(sortImageId(false));

	if (txtimageFlg == false) {
		sortUpimgId.push(targetElement.id);
	}

	sortUpimgId = sortUpimgId.concat(sortImageId(true));

	if (txtimageFlg == true) {
		sortUpimgId.push(targetElement.id);
	}

  var idx = 1;
  for (i = 0; i < sortUpimgId.length; i++) {
  	document.getElementById(sortUpimgId[i]).style.zIndex = idx;
  	idx++;
  }
}

// 最背面に表示
var setMoveBack = function() {

	if (null == targetElement) {
			return;
	}

	var txtimageFlg = false;

	if (targetElement.src!=null) {
			if (targetElement.src.indexOf('txtimage') != -1) {
				txtimageFlg = true;
			}
	} else {
			if (targetElement.style.backgroundImage.indexOf('image') != -1) {
				txtimageFlg = true;
			}
	}

	var sortUpimgId = new Array();

	if (txtimageFlg == false) {
		sortUpimgId.push(targetElement.id);
	}

	sortUpimgId = sortUpimgId.concat(sortImageId(false));

	if (txtimageFlg == true) {
		sortUpimgId.push(targetElement.id);
	}

	sortUpimgId = sortUpimgId.concat(sortImageId(true));
  var idx = 1;
  for (i = 0; i < sortUpimgId.length; i++) {
  	document.getElementById(sortUpimgId[i]).style.zIndex = idx;
  	idx++;
  }
}

/**
 * アップロード画像の表示位置をセットする
 * ファイル名:posX:posY,ファイル名:posX:posY,......
 */
var setImagePos = function(pdfFlg) {
		var imgData = "";
    for (i = 0; i < ddUpImgId.length; i++) {
			if (ddUpImgId[i] != null) {
		  	 	var upimgId = ddUpImgId[i].substring(0, ddUpImgId[i].lastIndexOf("."));
   			 	var pos = YAHOO.util.Dom.getXY(upimgId);

		    	//常に倍率100％での表示位置をサーバにあげる
		    	//移動分
    			//原因不明だが座標が2ずつずれていくからその分を引く

		    	var dx = pos[0] - popPaperPosX;
    			var dy = pos[1] - popPaperPosY;

		    	//IEの場合(位置調整)
    			/*
					if(navigator.appName=="Microsoft Internet Explorer" || navigator.userAgent.indexOf("MSIE")!=-1){
	  		  	dx -= 2;
	    			dy -= 2;
					}
		    	*/

		    	/*
					//Safari (Mac OSX用ブラウザ)の場合(位置調整)
					if(navigator.userAgent.indexOf("Safari")!=-1){
				  	dy += 30;
					//firefoxの場合(位置調整)
					} else if(navigator.userAgent.indexOf("Gecko")!=-1){
		  			dy += 20;
				  }
					*/

					/*
    			var imgX = Math.round((dx/viewRatioVal)+popPaperPosX);
		    	var imgY = Math.round((dy/viewRatioVal)+popPaperPosY);
				 	*/
		    	var imgX = Math.round(dx/viewRatioVal);
    			var imgY = Math.round(dy/viewRatioVal);


		    	//pdfならばテキストエリア表示位置を引く
    			/*
		    	if (pdfFlg) {
    				imgX -= popPaperPosX;
    				imgY -= popPaperPosY;
		    	}
    			*/
			    var upimg = document.getElementById(upimgId);
	  		  var imgZ = "0";
			    if (null != upimg) {
	    			imgZ = upimg.style.zIndex;
	    			if (imgZ == "") {
		  		  	imgZ = "0";
	    			}
	  		  } else {
	  		  	imgZ = "0";
	  		  }

		    	imgData += ddUpImgId[i] + ":" + (imgX).toString() + ":" + (imgY).toString() + ":"+ (imgZ).toString() + ",";
			}
    }
    for (i = 0; i < ddUpDivId.length; i++) {
			if (ddUpDivId[i] != null) {
		    	var upimgId = ddUpDivId[i].substring(0, ddUpDivId[i].lastIndexOf("."));
	    		var upimg = document.getElementById(upimgId);

					var ePos = YAHOO.util.Dom.getXY(document.getElementById(upimgId));
			 		var dx = ePos[0] - popPaperPosX;
					var dy = ePos[1] - popPaperPosY;

			 		var imgX = Math.round(dx/viewRatioVal);
			 		var imgY = Math.round(dy/viewRatioVal);

	    		var imgZ = "0";

	    		if (null != upimg) {
	    			imgZ = upimg.style.zIndex;
	    			if (imgZ == "") {
		  		  	imgZ = "0";
	    			}
	  		  } else {
	  		  	imgZ = "0";
	  		  }

		    	imgData += ddUpDivId[i] + ":" + (imgX).toString() + ":" + (imgY).toString() + ":"+ (imgZ).toString() + ",";

			}
    }

    document.getElementById('arreyimageData').value = imgData;
}

var setImageResize = function() {
	  document.getElementById("editImageInfo").value = "";
	  document.getElementById("divPos").value = "";
    for (i = 0; i < ddUpDivId.length; i++) {
			if (ddUpDivId[i] != null) {
		    	var upimgId = ddUpDivId[i].substring(0, ddUpDivId[i].lastIndexOf("."));
	    		var upimg = document.getElementById(upimgId);

	    		var zIndex = 0;

					var ePos = YAHOO.util.Dom.getXY(document.getElementById(upimgId));

			 		var dx = ePos[0] - popPaperPosX;
					var dy = ePos[1] - popPaperPosY;

			 		var imgX = Math.round(dx/viewRatioVal);
			 		var imgY = Math.round(dy/viewRatioVal);

					var imgH = document.getElementById(upimgId).style.height;
					var imgW = document.getElementById(upimgId).style.width;

					imgH = imgH.replace("px","");
					imgW = imgW.replace("px","");

					document.getElementById("editImageInfo").value = document.getElementById("editImageInfo").value + upimgId + "," + (imgX).toString() + "," + (imgY).toString()+ ":";
					document.getElementById("divPos").value = document.getElementById("divPos").value + (imgH).toString() + "," + (imgW).toString() + ":";

					var imgObj = document.getElementById(upimgId);
  				document.getElementById("panelDiv").removeChild(imgObj);
				  document.getElementById("removeimage").value = document.getElementById("removeimage").value + upimgId + ",";

			}
    }
}

/**
 * テキストの内容をセットする
 */
var setTxtComment = function() {
		tinyMCE.triggerSave();
    tinyMCE.execCommand('mceRemoveControl', true, 'ModelField');
}

//PDFの表示
function printPOPPDF()
{

		var pdfPrintFlg = document.getElementById("pdfPrintFlg").value;

		if (pdfPrintFlg == "true") {
    		var hmDataUrl = document.getElementById("hmDataUrl").value;
    		var imageTmpFolder = document.getElementById("imageTmpFolder").value;
				window.open(hmDataUrl + "pop/" + imageTmpFolder + "/pop.pdf");
		}
}

/**
 * テキストエリアのカーソル位置取得（IE）
 */
function func_ie(){
	var caretPos = document.selection.createRange();
	curY = (caretPos.offsetTop + document.documentElement.scrollTop);
	curX = (caretPos.offsetLeft + document.documentElement.scrollLeft);
}

/**
 * テキストエリアのカーソル位置取得（Mozilla FireFox (var2.0.0.11)）
 */
function func_moz(){

//	function capitalize(prop){
//	    return prop.replace(/-(.)/g, function(m, m1){
//	        return m1.toUpperCase()
//	    })
//	}
//
//	function imitateElement(elmOriginal, elmClone){
//	    var styleOriginal = getComputedStyle(elmOriginal,'');
//	    var styleClone = getComputedStyle(elmClone,'');
//
//	    elmClone.style.left = elmOriginal.offsetLeft + 'px';
//			elmClone.style.top = elmOriginal.offsetTop + 'px';
//
//	    var copyProps = [
//	        'width', 'height',
//	        'padding-left', 'padding-right', 'padding-top', 'padding-bottom',
//	        'border-left-style', 'border-right-style','border-top-style','border-bottom-style',
//	        'border-left-width', 'border-right-width','border-top-width','border-bottom-width',
//	        'font-family', 'font-size', 'line-height', 'letter-spacing', 'word-spacing']
//	    for(var i in copyProps){
//	        elmClone.style[capitalize(copyProps[i])] =
//	            styleOriginal.getPropertyValue(copyProps[i]);
//	    }
//
//	    elmClone.style.width = elmOriginal.offsetWidth;
//	    elmClone.style.height = elmOriginal.offsetHeight;
//			elmClone.style.visibility="hidden"; // 追加
//			elmClone.style.position = "absolute"; //追加
//
//	    elmClone.scrollLeft = elmOriginal.scrollLeft;
//	    elmClone.scrollTop = elmOriginal.scrollTop;
//	}
//
//  var elmOriginal = $('moztextarea');
// 	var elmClone = $('mozpre');
//  imitateElement(elmOriginal, elmClone);
//
//  var selectionEnd = elmOriginal.selectionEnd;
//  var value = elmOriginal.value;
//
//  var elmCursor = document.createElement('span');
//  elmCursor.innerHTML = '|';
//
//  elmClone.innerHTML = '';
//  elmClone.appendChild(document.createTextNode(value.substr(0,selectionEnd)));
//  elmClone.appendChild(elmCursor);
//
//	curX = elmOriginal.offsetLeft + elmCursor.offsetLeft +2;
//	curY = elmOriginal.offsetTop + elmCursor.offsetTop -2;

}

/**
 * テキストエリアのカーソル位置取得（Opera(var9.25)）
 */
function func_opera(){

	function capitalize(prop){
	    return prop.replace(/-(.)/g, function(m, m1){
	        return m1.toUpperCase()
	    })
	}

	function imitateElement(elmOriginal, elmClone){
	    var styleOriginal = getComputedStyle(elmOriginal,'');
	    var styleClone = getComputedStyle(elmClone,'');

	  	elmClone.style.left = elmOriginal.offsetLeft + 'px';
			elmClone.style.top = elmOriginal.offsetTop + 'px';

	    var copyProps = [
	        'width', 'height',
	        'padding-left', 'padding-right', 'padding-top', 'padding-bottom',
	        'border-left-style', 'border-right-style','border-top-style','border-bottom-style',
	        'border-left-width', 'border-right-width','border-top-width','border-bottom-width',
	        'font-family', 'font-size', 'letter-spacing', 'word-spacing']
	    for(var i in copyProps){
	        elmClone.style[capitalize(copyProps[i])] =
	            styleOriginal.getPropertyValue(copyProps[i]);
	    }

	    elmClone.style.width = elmOriginal.offsetWidth;
	    elmClone.style.height = elmOriginal.offsetHeight;
			elmClone.style.visibility="hidden"; // 追加
			elmClone.style.position = "absolute"; //追加
			if(!elmClone.style.lineHeight){
				elmClone.style.lineHeight = "122%" //15px
			}

	    elmClone.scrollLeft = elmOriginal.scrollLeft;
	    elmClone.scrollTop = elmOriginal.scrollTop;
	}

  var elmOriginal = $('operatextarea');
 	var elmClone = $('operapre');
  imitateElement(elmOriginal, elmClone);

  var selectionEnd = elmOriginal.selectionEnd;
  var value = elmOriginal.value;

  var elmCursor = document.createElement('span');
  elmCursor.innerHTML = '|';

  elmClone.innerHTML = '';
  elmClone.appendChild(document.createTextNode(value.substr(0,selectionEnd)));
  elmClone.appendChild(elmCursor);

	curX = elmOriginal.offsetLeft + elmCursor.offsetLeft +2;
	curY = elmOriginal.offsetTop + elmCursor.offsetTop -2;

}

//view倍率の変更
function chViewRatio(myForm) {

	document.getElementById('chViewRatioVal').value = true;
	document.getElementById('pdfPrintFlg').value = false;

  //サーバ処理の実行

  setImagePos(false);
  setImageResize();

  setTxtComment();
	document.forms[myForm].submit();

}

// 画像の表示位置設定
var setImagesPos = function() {

		var tHeight = document.getElementById("pdSizeY").value;
		var tWidth = document.getElementById("pdSizeX").value;
		//アップロード画像のURLを取得し、その個数分画像を生成する
		var upimageUrls = document.getElementById("arreyimageUrl").value.split(",");
		//アップロード画像の表示位置を取得
		var upimagePos = document.getElementById("arreyimageData").value.split(",");
    for (i = 0; i < upimageUrls.length; i++) {

    		if (upimageUrls[i] == null || upimageUrls[i] == "") {
    			break;
    		}
       	var si = upimageUrls[i].lastIndexOf("/");
       	var ei = upimageUrls[i].lastIndexOf(".");
       	var imgId =	upimageUrls[i].substring(si+1, ei);

        var imageObj = document.createElement("img");
	      //ファイル名をIDに使用（同じファイルでも乱数が付くから一意になる）
		    imageObj.id = imgId;

				//Internet Explorer png画像の表示
  			if(navigator.appName=="Microsoft Internet Explorer" || navigator.userAgent.indexOf("MSIE")!=-1){
      		  imageObj.src = "./ie6png.gif";
				} else {
      			imageObj.src = upimageUrls[i];
				}

        imageObj.style.position="absolute";
 	      //表示位置の設定
  	   	var iPos = upimagePos[i].split(":");
	   	 	//表示位置がセットされていない場合は初期位置に表示
  	 		var imageObjLeft = 0;
   	  	var imageObjTop = 0;

				if (isNaN(iPos[1])) {
					iPos[1] = "0.0";
				}
				if (isNaN(iPos[2])) {
					iPos[2] = "0.0";
				}

    	 	if (iPos[1] == "0.0" && iPos[2] == "0.0") {
	    	    imageObjLeft = popPaperPosX;
  	    	  imageObjTop = popPaperPosY;
   			} else {
   				//倍率により表示位置を設定（サーバからは常に倍率100%での表示位置が渡される）

			  	imageObjLeft = popPaperPosX;
			  	imageObjTop = popPaperPosY;

       	}

        imageObj.style.left = imageObjLeft + "px";
	      imageObj.style.top = imageObjTop + "px";

		    //z-index設定
  		  imageObj.style.zIndex = iPos[3];
    }
}




function px2num(str){
	return parseInt(str.substring(0, str.indexOf("px")));
}

//保存の確認
var popSaveConfirm = function(btnId) {

	var pdtName = document.getElementById('pdtName').value;
	var updFlag = false;
	var saveAsFlag = false;

	if (null != pdtName && "" != pdtName) {
	  updFlag = window.confirm('上書きしてよろしいですか？');
	  if (updFlag == false) {
	  	return false;
	  }
	}

	if (updFlag == false || (null == pdtName  || "" == pdtName)) {
		pdtName = "";
		while ("" == pdtName) {
			pdtName = window.prompt("名前を入力してください", "");
		}
		saveAsFlag = true;
	}

	if (updFlag == false && (null == pdtName  || "" == pdtName)) {
		return false;
	}

	document.getElementById('pdtName').value = pdtName;
	document.getElementById('saveAsFlag').value = saveAsFlag;
	linkSubmit(btnId);

	return true;
}

//削除の確認
var popDeleteConfirm = function() {
  return window.confirm('削除してよろしいですか？');
}

function testABC(myForm) {

	document.getElementById('pdfPrintFlg').value = false;

  //サーバ処理の実行
  setImagePos(false);
  setTxtComment();
	document.forms[myForm].submit();

}

function linkSubmit( btnId ) {
	document.getElementById( btnId ).click();
}

/**
 * 文字の新規追加（横書き）更新制御
 */
function actAddHZ() {
	if (document.getElementById("editFlg").value	== "false") {
		document.getElementById("doCreateTxtImgH").click();
	} else {
		document.getElementById("doEditTxtImgH").click();
	}
}

/**
 * 文字の新規追加（縦書き）更新制御
 */
function actAddVL() {
	if (document.getElementById("editFlg").value	== "false") {
		document.getElementById("doCreateTxtImgV").click();
	} else {
		document.getElementById("doEditTxtImgV").click();
	}
}

function setPrintValue() {
	setImagePos(false);
	setTxtComment();

	document.getElementById('doPdfPrint').click();
}


//ページ遷移
function movePage011( appId, btnId, page, clkPrevFlg, clkNextFlg ){
	document.getElementById( 'page' + appId ).value = page;
	document.getElementById( 'clkPrevFlg' + appId ).value = clkPrevFlg;
	document.getElementById( 'clkNextFlg' + appId ).value = clkNextFlg;
	document.getElementById(btnId).click();
}