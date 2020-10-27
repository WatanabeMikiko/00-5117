
(function(jQuery){
	
	var minYear;
	var minYearMonth;
	var maxYear;
	var maxYearMonth;
	
	var selectYear;
	var selectYearMonth;
	
	var dateFormat;
	var textBox;
	var calendar;
	
	var onSelect;
	var btnIcon;
	
	//ボタン作成
	function createButton(btnImage,btnTitle){
		var btn;
		if(btnImage == null){
			btn = jQuery("<input/>").attr({"type":"button","value":btnTitle,"alt":btnTitle,"title":btnTitle});
		}else{
			btn = jQuery("<a/>").append(jQuery("<img/>").attr({"src":btnImage,"alt":btnTitle,"title":btnTitle}));
		}
		btn.bind("click",function(){
			if(calendar.css("display") == "none"){
				calendarShow();
			}else{
				calendarHide();
			}
		});
		btn.addClass("monthCalendarButton");
		btnIcon = btn;
		return btn;
	}
	
	//カレンダーを消す
	function calendarClose(event) {
		if (jQuery(event.target).parents(".monthCalendar").length == 0 && jQuery(event.target).parents(".monthCalendarButton").length == 0) {
			if(calendar != null) {
				if(calendar.css("display") != "none"){
					calendarHide();
				}
			}
		}
	}
	
	//カレンダー作成
	function createCalendar(){
		
		//枠作成
//		var cal = jQuery("<div/>").attr({"class" : "monthCalendar"}).css("position","absolute").hide().bind("blur", function() { if(calendar != null) calendarHide();});
		var cal = jQuery("<div/>").attr({"class" : "monthCalendar"}).css("position","absolute").hide();
		
		//ヘッダー
		var header = 
			jQuery("<table/>").css("width","100%").addClass("monthCalendarHeader").append(
				jQuery("<tr/>").append(
					jQuery("<td/>").attr({"align":"center"}).append(
						//前ボタン
						jQuery("<a/>").addClass("btnPrevOff").attr({"name":"btnPrev"}).append(
							jQuery("<div/>").append(
								jQuery("<input/>").attr({"type":"hidden","name":"enableFlag","value":"true"})
							)
						).hover(
							function(){
								if(jQuery(this).find("input[name='enableFlag']").val() == "true"){
									jQuery(this).removeClass("btnPrevOff");
									jQuery(this).addClass("btnPrevOn");
								}
							},
							function(){
								if(jQuery(this).find("input[name='enableFlag']").val() == "true"){
									jQuery(this).removeClass("btnPrevOn");
									jQuery(this).addClass("btnPrevOff");
								}
							}
						).bind("click",function(){
							if(jQuery(this).find("input[name='enableFlag']").val() == "true"){
								setYear(parseInt(getYear()) - 1);
							}
						})
					)
				).append(
					jQuery("<td/>").attr({"align":"center"}).append(
						//年
						jQuery("<p/>").addClass("year").append(
							jQuery("<span/>").attr({"name":"yearVal"}).text(new Date().getFullYear())
						).append(
							jQuery("<span/>").addClass("mTani").text("年")
						)
					)
				).append(
					jQuery("<td/>").attr({"align":"center"}).append(
						//次ボタン
						jQuery("<a/>").addClass("btnNextOff").attr({"name":"btnNext"}).append(
							jQuery("<div/>").append(
								jQuery("<input/>").attr({"type":"hidden","name":"enableFlag","value":"true"})
							)
						).hover(
							function(){
								if(jQuery(this).find("input[name='enableFlag']").val() == "true"){
									jQuery(this).removeClass("btnNextOff");
									jQuery(this).addClass("btnNextOn");
								}
							},
							function(){
								if(jQuery(this).find("input[name='enableFlag']").val() == "true"){
									jQuery(this).removeClass("btnNextOn");
									jQuery(this).addClass("btnNextOff");
								}
							}
						).bind("click",
							function(){
								if(jQuery(this).find("input[name='enableFlag']").val() == "true"){
									setYear(parseInt(getYear()) + 1);
								}
							}
						)
					)
				)
			);
		//ヘッダー追加
		cal.append(header);
		//カレンダー部分追加		
		cal.append(createMonth().addClass("monthCalendarList"));
		return cal;
	}
	
	//カレンダーの月一覧部分作成
	function createMonth(){
		var ul = jQuery("<ul/>");
		for(var month=1 ; month<=12 ; month++){			
			var li = 
				jQuery("<li/>").addClass("normalMonth").append(
					jQuery("<a/>").append(
						jQuery("<p/>").append(
							jQuery("<span/>").text(month).attr({"name":"monthVal"})
						).append(
							jQuery("<span/>").addClass("mTani").text("月")
						)
					).append(
						jQuery("<input/>").attr({"type":"hidden","name":"enableFlag","value":"true"})
					).bind("click",
						function(){
							if(jQuery(this).children("input[name='enableFlag']").val() == "true"){
								selectMonth(jQuery(this).find("span[name='monthVal']").text());
							}
						}
					)
				).append(
					jQuery("<input/>").attr({"type":"hidden","name":"className","value":""})
				);
			if(month == 4 || month == 7 || month == 10 )li.addClass("clear");
			li.hover(
				function(){
					if(jQuery(this).find("input[name='enableFlag']").val() == "true"){
						jQuery(this).removeClass(jQuery(this).children("input[name='className']").val());
						jQuery(this).addClass("mouseoverMonth");
					}
				},
				function(){
					if(jQuery(this).find("input[name='enableFlag']").val() == "true"){
						jQuery(this).removeClass("mouseoverMonth");
						jQuery(this).addClass(jQuery(this).children("input[name='className']").val());
					}
				}
			);
			ul.append(li);
		}
		return ul;
	}
	
	//カレンダーの月を選択された時の処理
	function selectMonth(month){
		selectYear = getYear();
		selectYearMonth = month;
		jQuery(textBox).val(getStrDate(getYear(),month));
		calendarHide();
		setYear(selectYear);
		onSelect();
	}
	
	//カレンダーを表示する
	function calendarShow(){
		
		if(textBox.css("display") == "none"){
			if (jQuery("html").width() > btnIcon.offset().left + calendar.outerWidth()) {
				calendar.css("left",btnIcon.offset().left + "px");
			} else {
				calendar.css("left",(btnIcon.offset().left + btnIcon.outerWidth() - calendar.outerWidth()) + "px");
			}
			if (jQuery("html").height() > btnIcon.offset().top + calendar.outerHeight()) {
				calendar.css("top",(btnIcon.offset().top + btnIcon.outerHeight()) + "px");
			} else {
				calendar.css("top",(btnIcon.offset().top - calendar.outerHeight()) + "px");
			}
		} else {
			if (jQuery("html").width() > textBox.offset().left + calendar.outerWidth()) {
				calendar.css("left",textBox.offset().left + "px");
			} else {
				calendar.css("left",(textBox.offset().left + textBox.outerWidth() - calendar.outerWidth()) + "px");
			}
			if (jQuery("html").height() > btnIcon.offset().top + calendar.outerHeight()) {
				calendar.css("top",(textBox.offset().top + textBox.outerHeight()) + "px");
			} else {
				calendar.css("top",(textBox.offset().top - calendar.outerHeight()) + "px");
			}
		}
		calendar.fadeIn(100);
	}
	
	//カレンダーを非表示にする
	function calendarHide(){
		calendar.fadeOut(100);
	}
	
	//現在カレンダーに表示されている年を取得
	function getYear(){
		return parseInt(calendar.children("table.monthCalendarHeader").find("span[name='yearVal']").text());
	}
	
	//カレンダーに年を設定する
	function setYear(year){
		
		year = parseInt(year);
		
		if(year > maxYear || year < minYear)return;
		
		if(parseInt(new Date().getFullYear()) == parseInt(year)){
			calendar.children("table.monthCalendarHeader").find("p.year").removeClass("normalYear nowYear");
			calendar.children("table.monthCalendarHeader").find("p.year").addClass("nowYear");
		}else{
			calendar.children("table.monthCalendarHeader").find("p.year").removeClass("normalYear nowYear");
			calendar.children("table.monthCalendarHeader").find("p.year").addClass("normalYear");
		}
		calendar.children("table.monthCalendarHeader").find("span[name='yearVal']").text(year);
		
		if(year <= minYear){
			calendar.children("table.monthCalendarHeader").find("a[name='btnPrev']").removeClass("btnPrevOff btnPrevOn btnPrevDown");
			calendar.children("table.monthCalendarHeader").find("a[name='btnPrev']").addClass("btnPrevDown");
			calendar.children("table.monthCalendarHeader").find("a[name='btnPrev']").find("input[name='enableFlag']").val("false");
		}else{
			calendar.children("table.monthCalendarHeader").find("a[name='btnPrev']").removeClass("btnPrevOff btnPrevOn btnPrevDown");
			calendar.children("table.monthCalendarHeader").find("a[name='btnPrev']").addClass("btnPrevOff");
			calendar.children("table.monthCalendarHeader").find("a[name='btnPrev']").find("input[name='enableFlag']").val("true");
		}
		
		if(year >= maxYear){
			calendar.children("table.monthCalendarHeader").find("a[name='btnNext']").removeClass("btnNextOff btnNextOn btnNextDown");
			calendar.children("table.monthCalendarHeader").find("a[name='btnNext']").addClass("btnNextDown");
			calendar.children("table.monthCalendarHeader").find("a[name='btnNext']").find("input[name='enableFlag']").val("false");
		}else{
			calendar.children("table.monthCalendarHeader").find("a[name='btnNext']").removeClass("btnNextOff btnNextOn btnNextDown");
			calendar.children("table.monthCalendarHeader").find("a[name='btnNext']").addClass("btnNextOff");
			calendar.children("table.monthCalendarHeader").find("a[name='btnNext']").find("input[name='enableFlag']").val("true");
		}
		
		calendar.children("ul.monthCalendarList").children("li").each(function(){
			
			var nowDate = new Date();
			var nowYear = nowDate.getFullYear();
			var nowYearMonth = nowDate.getMonth() + 1;
			
			var year = getYear();
			var month = parseInt(jQuery(this).find("span[name='monthVal']").text());
			
			if( (year == minYear && month < minYearMonth) 
					|| year == maxYear && month > maxYearMonth){
				jQuery(this).find("input[name='enableFlag']").val("false");
				jQuery(this).children("input[name='className']").val("disabledMonth");
				jQuery(this).removeClass("normalMonth selectMonth nowMonth disabledMonth");
				jQuery(this).addClass("disabledMonth");
			}else if(year == selectYear && month == selectYearMonth){
				jQuery(this).find("input[name='enableFlag']").val("true");
				jQuery(this).children("input[name='className']").val("selectMonth");
				jQuery(this).removeClass("normalMonth selectMonth nowMonth disabledMonth");
				jQuery(this).addClass("selectMonth");
			}else if(year == nowYear && month == nowYearMonth){
				jQuery(this).find("input[name='enableFlag']").val("true");
				jQuery(this).children("input[name='className']").val("nowMonth");
				jQuery(this).removeClass("normalMonth selectMonth nowMonth disabledMonth");
				jQuery(this).addClass("nowMonth");
			}else{
				jQuery(this).find("input[name='enableFlag']").val("true");
				jQuery(this).children("input[name='className']").val("normalMonth");
				jQuery(this).removeClass("normalMonth selectMonth nowMonth disabledMonth");
				jQuery(this).addClass("normalMonth");
			}
		});
		
		return this;
	}
	
	//年月を文字列にする
	function getStrDate(year,month){
		year = parseInt(year);
		month = parseInt(month);
		var strDate = dateFormat;
		strDate = strDate.replace("yyyy",year);
		strDate = strDate.replace("MM",("0" + month.toString()).slice(-2));
		strDate = strDate.replace("M",month.toString());
		return strDate;
	}
	
	//文字列の年月を数値にする
	function getYearMonth(strDate){
		
		var patern = dateFormat;
		patern = patern.replace("MM","M");
		
		if(patern.indexOf("yyyy") < 0 || patern.indexOf("M") < 0){
			return [0,0];
		}
		
		var reverseFlag = (patern.indexOf("yyyy") > patern.indexOf("M"));
		
		patern = patern.replace("/","\/");//スラッシュのエスケープ
		patern = patern.replace("yyyy","([0-9]{4})");
		patern = patern.replace("M","([0-9]{1,2})");
		
		reg = new RegExp(patern);
		
		var data = reg.exec(strDate);
		
		if(!reverseFlag){
			return [parseInt(RegExp.$1),parseInt(RegExp.$2)];
		}else{
			return [parseInt(RegExp.$2),parseInt(RegExp.$1)];
		}
	}
	
	jQuery.fn.monthCalendar = function(options){
		var options = jQuery.extend({
			minDate:null,
			maxDate:null,
			dateFormat:"yyyy/MM",
			btnImage:null,
			btnTitle:"m",
			onSelect:function(){}
			
		},options);
		
		dateFormat = options.dateFormat;
		textBox = this;
		
		if(this.val() == null || this.val() == ""){
			selectYear = new Date().getFullYear();
			selectYearMonth = new Date().getMonth() + 1;
			this.val(getStrDate(selectYear,selectYearMonth));
		}else{
			var selectDate = getYearMonth(this.val());
			selectYear = selectDate[0];
			selectYearMonth = selectDate[1];
		}
		
		var minDate = getYearMonth(options.minDate);
		minYear = minDate[0];
		minYearMonth = minDate[1];
		var maxDate = getYearMonth(options.maxDate);
		maxYear = maxDate[0];
		maxYearMonth = maxDate[1];
		
		textBox.after(createButton(options.btnImage,options.btnTitle));
		calendar = createCalendar();
		textBox.after(calendar);
		
		jQuery("*").click(function(event) {calendarClose(event);});
		
		setYear(selectYear);
		
		onSelect = options.onSelect;
	}
	
})(jQuery);

