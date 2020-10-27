var picker;

/**
 * ready
 */
$(document).ready(function() {
	initView();
});

initView = function(){
	picker = new YAHOO.widget.ColorPicker("picker", {
		showhsvcontrols: false,    // フォームの表示
		showhexcontrols: false,
		showcontrols: false,
		showhexsummary: false,
		showrgbcontrols: false,
		showwebsafe: false,
		images: {
			PICKER_THUMB: "../../../js/yui/colorpicker/assets/picker_thumb.png",
			HUE_THUMB:    "../../../js/yui/colorpicker/assets/hue_thumb.png"
		}, txt: {                    // テキスト部分の設定
      ILLEGAL_HEX: "正しい値を入力してください",
      SHOW_CONTROLS: "",
      HIDE_CONTROLS: "",
      CURRENT_COLOR: "設定された色: {rgb}",
      CLOSEST_WEBSAFE: "Web環境に適した色: {rgb} クリックで選択",
      R: "R",
      G: "G",
      B: "B",
      H: "H",
      S: "S",
      V: "V",
      HEX: "#",
      DEG: "\u00B0",
      PERCENT: "%"
		}
	});
	var color = document.getElementById("schCategoryColor").value.replace("#","")
	picker.set("hex", color);
	picker.on("rgbChange", onBgRgbChange);
}


// イベント処理を行う関数
var onBgRgbChange = function(o) {
	document.getElementById("schCategoryColor").value = "#" + picker.get("hex");
}