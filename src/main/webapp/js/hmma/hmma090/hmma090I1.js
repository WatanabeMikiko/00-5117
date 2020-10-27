window.onload = function() {


		//編集権限無し
		if ($("#lMServiceFuncEdit").val() != "true") {

			$("textarea").attr("disabled", "true" );

			$("#doUpdateLink").css('display', 'none');

		//編集権限有り
		} else {

    	initTextArea("reservationCalenderPageText");
    	initTextArea("reservationConfirmationPageText");
    	initTextArea("reservationCompletePageText");
		}

}
var initTextArea = function(elementId) {

  var htmlEditWidth;

  // テキストエディタの生成
  tinyMCE
      .init({
        theme : "advanced",
        mode : "exact",
        elements : elementId,
        plugins : "emoji,tellink,telunlink",
        width : 850,
        height : 120,
        theme_advanced_toolbar_location : "top",
        theme_advanced_toolbar_align : "left",
        theme_advanced_buttons1 : "fontsizeselect,separator,bold,italic,underline,forecolor",
        theme_advanced_buttons2 : "cut,copy,paste,undo,redo,separator,link,unlink,justifyleft,justifycenter,justifyright,separator,code,emoji,tellink,telunlink",
        theme_advanced_buttons3 : "",
        theme_advanced_font_sizes : "1,2,3,4,5,6,7",
        font_size_style_values : "1,2,3,4,5,6,7",
        nowrap : true,
        force_br_newlines : true,
        popup_scrollbars : true,
        theme_advanced_blockformats : "p,div,h1,h2,h3,h4,h5,h6,pre,blockquote,code",
        theme_advanced_layout_manager : "SimpleLayout",
        editor_selector : "tinymceEditor",
        content_css : "../../../css/pop/userComment.css",
        convert_fonts_to_spans : false,
        handle_event_callback : "myHandleEvent",
        convert_urls : false,
        invalid_elements : "input",
        extended_valid_elements : "marquee[height|width|behavior|direction|scrolldelay|scrollamount|hspace|vspace|loop],iframe[*]",
        language : "ja" // 日本語対応
      });
}
function myHandleEvent(e) {

  if ((e.type == "click")) {
    tinyMCE.triggerSave();
  }

  return true; // Continue handling
}
