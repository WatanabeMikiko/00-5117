/**
 * 
 */
$(document).ready(
	
	function () {
		// 時間入力コンボボックスの設定
		window.dhx_globalImgPath="../../../img/jquery/dhtmlxCombo/";
		dhtmlXComboFromSelect("restrictionHourInput");
		dhtmlXComboFromSelect("restrictionMinuteInput");
		// テキストボックスからフォーカスが離れたときイベント
		$("input.dhx_combo_input").blur(
			function(){
				var strHour = $("input.dhx_combo_input").get(0).value;
				var strMin = $("input.dhx_combo_input").get(1).value;
				if(strHour != "--" && strMin != "--"){
					$("#hour").val(strHour);
					$("#minutes").val(strMin);
				}
			}
		);
		// リストをクリックしたときイベント
		$(".dhx_combo_list").click(
			function(){
				var strHour = $("input.dhx_combo_input").get(0).value;
				var strMin = $("input.dhx_combo_input").get(1).value;
				if(strHour != "--" && strMin != "--"){
					$("#hour").val(strHour);
					$("#minutes").val(strMin);
				}
			}
		);
		// リストをクリックしたときイベント
		$("#doSearch").click(
			function(){
				var strHour = $("input.dhx_combo_input").get(0).value;
				var strMin = $("input.dhx_combo_input").get(1).value;
				if(strHour != "--" && strMin != "--"){
					$("#hour").val(strHour);
					$("#minutes").val(strMin);
				}
			}
		);
	}
);
