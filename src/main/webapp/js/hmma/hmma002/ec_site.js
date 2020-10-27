window.onload = function() {

  // 画像と説明タブ、デザインタブの初期表示
  var selIdx = 0;
  if (document.getElementById('ecImgTabDisp').value == 'true'
      || document.getElementById('ecDesignTabDisp').value == 'true') {
    selIdx = document.getElementById('selectedTabIndex').value;
    if (selIdx == null) {
      selIdx = 0;
    } else {
      selIdx = parseInt(selIdx);
    }
    $("#tabs").tabs('select', selIdx);
  }

  // ECサイト属性タブの表示、非表示
  enableEcSetting();

  document.getElementById('ecImgTabDisp').value = "false";
  document.getElementById('ecDesignTabDisp').value = "false";

  // 編集エリア設定
  initTextArea("ecpCommonHeaderFreeSpace");
  initTextArea("ecpCommonFooterFreeSpace");
  initTextArea("ecpCommonSidebarFreeSpace");
  initTextArea("ecpTopHeaderFreeSpace");
  initTextArea("ecpTopFooterFreeSpace");
};

enableEcSetting = function() {

  // ECサイト契約有りの場合
  if (document.getElementById('ecSiteAble').value == 'true') {

    // ECサイト店舗ならば、ECサイト属性のタブを表示する
    if (document.getElementById("ecSiteTenpoFlg2").checked) {

      // ECサイトの設定
      document.getElementById('ecSitePropertyDiv').className = "";
      if(document.getElementById('liveMembersURLSpan')) {
    	  document.getElementById('liveMembersURLSpan').className = "kamehameha";
      }
      if(document.getElementById('liveMembersURLTh')) {
    	  document.getElementById('liveMembersURLTh').className = "kamehameha";
      }

      // 画像登録タブ
      if (document.getElementById('ecImgTabDisp').value == 'true'
          && document.getElementById('selectedTabIndex').value == '1') {
        document.getElementById('li_tab2').className = "ui-state-default ui-corner-top ui-tabs-selected ui-state-active";
      } else {
        document.getElementById('li_tab2').className = "ui-state-default ui-corner-top";
      }

      // 特定商取引法タブ
      if (document.getElementById('ecImgTabDisp').value == 'true'
          && document.getElementById('selectedTabIndex').value == '2') {
        document.getElementById('li_tab3').className = "ui-state-default ui-corner-top ui-tabs-selected ui-state-active";
      } else {
        document.getElementById('li_tab3').className = "ui-state-default ui-corner-top";
      }

      // プライバシーポリシータブ
      if (document.getElementById('ecImgTabDisp').value == 'true'
          && document.getElementById('selectedTabIndex').value == '3') {
        document.getElementById('li_tab4').className = "ui-state-default ui-corner-top ui-tabs-selected ui-state-active";
      } else {
        document.getElementById('li_tab4').className = "ui-state-default ui-corner-top";
      }

      // ECサイトデザイン
      if (document.getElementById('li_tab5') != null) {
        if (document.getElementById('ecImgTabDisp').value == 'true'
            && document.getElementById('selectedTabIndex').value == '4') {
          document.getElementById('li_tab5').className = "ui-state-default ui-corner-top ui-tabs-selected ui-state-active";
        } else {
          document.getElementById('li_tab5').className = "ui-state-default ui-corner-top";
        }
      }

      // フリースペース編集登録タブ
      if (document.getElementById('li_tab6') != null) {
          if (document.getElementById('ecImgTabDisp').value == 'true'
              && document.getElementById('selectedTabIndex').value == '5') {
            document.getElementById('li_tab6').className = "ui-state-default ui-corner-top ui-tabs-selected ui-state-active";
          } else {
            document.getElementById('li_tab6').className = "ui-state-default ui-corner-top";
          }
      }

    } else {

      document.getElementById('ecSitePropertyDiv').className = "kamehameha";
      if(document.getElementById('liveMembersURLSpan')) {
    	  document.getElementById('liveMembersURLSpan').className = "";
      }
      if(document.getElementById('liveMembersURLTh')) {
    	  document.getElementById('liveMembersURLTh').className = "";
      }

      document.getElementById('li_tab2').className = "kamehameha";
      document.getElementById('li_tab3').className = "kamehameha";
      document.getElementById('li_tab4').className = "kamehameha";

      if (document.getElementById('li_tab5') != null) {
        document.getElementById('li_tab5').className = "kamehameha";
      }
      if (document.getElementById('li_tab6') != null) {
      	document.getElementById('li_tab6').className = "kamehameha";
      }

    }
  } else {

    document.getElementById('li_tab1').className = "kamehameha";
    document.getElementById('li_tab2').className = "kamehameha";
    document.getElementById('li_tab3').className = "kamehameha";
    document.getElementById('li_tab4').className = "kamehameha";

    if (document.getElementById('li_tab5') != null) {
      document.getElementById('li_tab5').className = "kamehameha";
    }
    document.getElementById('li_tab6').className = "kamehameha";
  }
};

saveLayoutNo = function(layoutNo, ecSiteLayoutDtoIndex) {

  $('[id$=layoutSelectFlg]').attr("checked", false);
  $('[id$=:' + ecSiteLayoutDtoIndex + ':layoutSelectFlg]')
      .attr("checked", true);

  $("#ecpLayoutNo").val(layoutNo);

};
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
