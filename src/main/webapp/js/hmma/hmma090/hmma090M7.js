
$(document).ready(function(){

	// 日付入力Datepickerの設定
  $('#releaseday').datepicker({
	  	showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"開始日付",
			dateFormat: 'yy/mm/dd',
			showMonthAfterYear: true,
			dayNamesMin:['日','月','火','水','木','金','土'],
			monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月'],
			showOn:"off"
  });

	$("#koukaiOfficeCd, #categoryCd").multiselect({
		selectedList: 5
	});


  tinymce.init({
    	selector: "#TinyMCE",
    	language: "ja",
    	menubar: false,   // メニューバーを隠す
    	plugins: "textcolor image link", // 文字色、画像ボタン、リンク用のプラグインを適用
    	toolbar: "undo redo | fontsizeselect | forecolor bold | alignleft aligncenter alignright | link",
			force_br_newlines : true,
			popup_scrollbars : true,
      theme_advanced_blockformats : "p,div,h1,h2,h3,h4,h5,h6,pre,blockquote,code",
      theme_advanced_layout_manager : "SimpleLayout",
    	editor_selector : "tinymceEditor",
    	convert_fonts_to_spans : false,
			handle_event_callback : "myHandleEvent",
			convert_urls : false,
			extended_valid_elements : "marquee[height|width|behavior|direction|scrolldelay|scrollamount|hspace|vspace|loop]",
    	height: 604,
    	content_css: "../../../css/wysiwyg.css?var=201703",
  });

	//公開日区分
  $("[name$=':roKoukaiKbn']").change(function(){

  	releaseday_enable($(this).val());
  });

	releaseday_enable($("[name$=':roKoukaiKbn']:checked").val());

	$("[name$=':roRangeKbn']").change(function(){
		rangeKbnChange($(this).val());
	});

	rangeKbnChange($("[name$=':roRangeKbn']:checked").val());

	//datepickerが画面下に表示されるので消す
	$(".ui-datepicker").css("display","none");

});

//公開日時の可否
var releaseday_enable = function(val){

  	if (val == "3") {

			//公開日時有効
    	$("#releaseday").removeAttr("disabled");
    	$("#releaseday_h").removeAttr("disabled");
    	$("#releaseday_m").removeAttr("disabled");
    	$("#releaseday").removeClass("disabled");
    	$("#releaseday_h").removeClass("disabled");
    	$("#releaseday_m").removeClass("disabled");
			$("#releaseday").datepicker( "option", "showOn","button");

  	} else {

			//公開日時無効
    	$("#releaseday").attr("disabled", "true" );
    	$("#releaseday_h").attr("disabled", "true" );
    	$("#releaseday_m").attr("disabled", "true" );
    	$("#releaseday").addClass("disabled");
    	$("#releaseday_h").addClass("disabled");
    	$("#releaseday_m").addClass("disabled");
			$("#releaseday").datepicker( "option", "showOn", "off");
			$("#releaseday").val("");
			$("#releaseday_h").val("");
			$("#releaseday_m").val("");

  	}
}


var rangeKbnChange = function(val){
	if(val == "1"){
		$("#koukaiOfficeCd").multiselect("enable");
		$("#btnDoHmma090M9Enable").css("display", "none");
		$("#btnDoHmma090M9Disable").css("display", "");
	}else{
		$("#koukaiOfficeCd").multiselect("disable");
		$("#btnDoHmma090M9Enable").css("display", "");
		$("#btnDoHmma090M9Disable").css("display", "none");
	}
}


var setRichText = function(){

  tinyMCE.get("TinyMCE").focus();
  tinyMCE.triggerSave();

	document.getElementById("roText").value = document.getElementById("TinyMCE").value;

	document.getElementById("roText").value = replaseTeUrl(document.getElementById("roText").value);

	document.getElementById("roText").value = document.getElementById("roText").value.replace(/id="includeChildBody:hmma090M7Form:htmlImageFileItems:\d+:htmlUploadImage"/g, "");

  tinyMCE.execCommand('mceRemoveControl', true, 'ModelField');

}

var setRichTextSubmit = function(methodId){

	setRichText();

	linkSubmit(methodId);
}

/**
 * テキスト内に画像しかない場合、続けて全角文字を入力すると画像が消えるための対応
 */
function myHandleEvent(e) {

 	if ((e.type == "click")) {
		tinyMCE.triggerSave();
 	}

	return true; // Continue handling
}
