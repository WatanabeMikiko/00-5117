
/**
 * 売上区分タブ選択時の処理
 */
function selectSalesKbnTabFunction(selectTab){
	
	document.getElementById("selectSalesKbnTab").value = selectTab;
	
	linkSubmit('doSelectSalesKbnTab');
	
}

//プラスボタンとマイナスボタンのjQueryプラグイン
(function(jQuery){
	
	jQuery.fn.incrementDecrementButton = function(options){
		var options = jQuery.extend({
			incrementCount:1,
			decrementCount:1,
			defaultValue:0,
			maxValue:null,
			minValue:null
		},options);
		
		var textBox = this;
		var incrementCount = parseInt(options.incrementCount);
		var decrementCount = parseInt(options.decrementCount);
		var defaultValue = parseInt(options.defaultValue);
		
		var incrementButton = jQuery("<a/>").addClass("btnComboPlus");
		incrementButton.bind("click",function(){
			if(textBox.val() == null || textBox.val() == "" || isNaN(textBox.val()) ){
				textBox.val(defaultValue);
			}
			textBox.val(parseInt(textBox.val()) + incrementCount);
			textBox.change();
		});
		
		var decrementButton = jQuery("<a/>").addClass("btnComboMinus").addClass("pr10").addClass("mr7").addClass("borderRightInCell");
		decrementButton.bind("click",function(){
			if(textBox.val() == null || textBox.val() == "" || isNaN(textBox.val()) ){
				textBox.val(defaultValue);
			}
			textBox.val(parseInt(textBox.val()) - decrementCount);
			textBox.change();
		});
		
		textBox.closest("div").after(incrementButton);
		
		incrementButton.after(decrementButton);
		
		textBox.bind("change",function(){
			if(textBox.val() == null || textBox.val() == "" || isNaN(textBox.val()) ){
				textBox.val(defaultValue);
			}
			var val = parseInt(textBox.val());
			if(options.maxValue != null){
				var maxValue = parseInt(options.maxValue)
				if(maxValue < val){
					textBox.val(maxValue);
				}
			}
			if(options.minValue != null){
				var minValue = parseInt(options.minValue)
				if(minValue > val){
					textBox.val(minValue);
				}
			}
		});
		
		textBox.bind("keypress",function(e){
			if("0123456789".indexOf(String.fromCharCode(e.which),0) >= 0){
				//数字はOK
				return true;
			}else if(e.which == 0 || e.which == 8){
				//DELやBSもOK
				return true;
			}else{
				return false;
			}
		});
		
	}
	
})(jQuery);

//プラスボタンとマイナスボタンを追加
$("#goodsProperStockTempItems").ready(function(){
	//適正在庫
	$.each($("#goodsProperStockTempItems [id$=goodsProperStockCnt]"),function(){
		$(this).incrementDecrementButton({
			minValue:0,
			defaultValue:$(this).nextAll("input[id$=goodsProperStockCntOld]").val()
		});
	});
});

