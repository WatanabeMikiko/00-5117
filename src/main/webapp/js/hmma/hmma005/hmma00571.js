
$(document).ready(function(){

	$("#categoryCd").multiselect({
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

});

var setRichText = function(){

  tinyMCE.get("TinyMCE").focus();
  tinyMCE.triggerSave();

	document.getElementById("roText").value = document.getElementById("TinyMCE").value;

	document.getElementById("roText").value = replaseTeUrl(document.getElementById("roText").value);

	document.getElementById("roText").value = document.getElementById("roText").value.replace(/id="includeChildBody:hmma00570Form:htmlImageFileItems:\d+:htmlUploadImage"/g, "");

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
