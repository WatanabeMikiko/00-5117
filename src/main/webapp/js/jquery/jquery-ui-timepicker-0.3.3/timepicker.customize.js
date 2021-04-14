(function ( $ ) {

	$.fn.timepickerCustomize = function(interval,ampm,maxHour,maxMinute,deselect){

		if(typeof interval !== "number"){
			interval = 5;
		}

		if(typeof ampm !== "boolean"){
			ampm = false;
		}

		if(typeof maxHour === "number" && typeof maxMinute === "number"){
			if(maxHour > 23 || maxMinute > 59){
				maxHour = undefined;
				maxMinute = undefined;
			}
		}else{
			maxHour = undefined;
			maxMinute = undefined;
		}

		if(typeof deselect !== "boolean"){
			deselect = true;
		}

		return this.each(function(index, element){

			var $element = $(element);

			if(interval > 1){
				$element.attr("readonly", "readonly");
			}

			var $button = $("<img />");
			$button.attr("src", "../../../img/hmma/icon/clock.png");
			$button.css("cursor","pointer");
			$button.css("margin-left","4px");
			$button.css("margin-bottom","2px");

			var title = $element.attr("title");
			if(typeof title === "string" && title != ""){
				$button.attr("alt", title);
				$button.attr("title", title);
			}

			$element.after($button);

			var starts = 0;
			var ends = 0;
			for(var i = 0 ; i < 60 ; i += interval){
				ends = i;
			}

			var rows = 4;
			if(interval == 1){
				rows = 6;
			}

			var options = {
					showLeadingZero: false,
					showMinutesLeadingZero: false,
					showPeriodLabels: ampm,
					defaultTime: "00:00",
					showOn: "both",
					button: $button,
					hourText: "時",
					minuteText: "分",
					amPmText: ["午前", "午後"],
					minutes: {
						starts: starts,
						ends: ends,
						interval: interval
					},
					rows: rows,
					onSelect : function(value,element){
						var hours = element.hours;
						var minutes = element.minutes;
						if(hours >= 0 && minutes >= 0){
							var change = false;
							if(typeof maxHour === "number" && typeof maxMinute === "number"){
								if(hours == maxHour){
									if(minutes > maxMinute){
										minutes = maxMinute;
										change = true;
									}
								}else if(hours > maxHour){
									hours = maxHour;
									minutes = maxMinute;
									change = true;
								}
							}
							if(hours < 10){
								change = true;
							}
							if(change){
								$(this).val((hours < 10 ? "0" + hours : hours) + ":" + (minutes < 10 ? "0" + minutes : minutes));
							}
						}
					},
					showDeselectButton: deselect,
					deselectButtonText: "クリア"
			};

			if(typeof maxHour === "number" && typeof maxMinute === "number"){
				var maxMinuteOption = maxMinute;
				if(maxMinuteOption == 0){
					maxMinuteOption = 0.1;
				}
				options.maxTime = {
						hour: maxHour,
						minute: maxMinuteOption
				};
			}

			return $element.timepicker(options);
		});

	};

}( jQuery ));