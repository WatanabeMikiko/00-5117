window.onload = function() {
	mondayTeikyuRadioClick();
	tuesdayTeikyuRadioClick();
	wednesdayTeikyuRadioClick();
	thursdayTeikyuRadioClick();
	fridayTeikyuRadioClick();
	saturdayTeikyuRadioClick();
	sundayTeikyuRadioClick();
}

$(document).ready(function(){
	$(".inputText.time").timepickerCustomize(1,true);
});

/**
 * 月曜日の特定曜日のチェックボックスの有効・無効を制御する
 */
function mondayTeikyuRadioClick(){
	if(document.getElementById("mondayTeikyuRadio2").checked){
		document.getElementById("mondayTeikyu1").disabled = false;
		document.getElementById("mondayTeikyu2").disabled = false;
		document.getElementById("mondayTeikyu3").disabled = false;
		document.getElementById("mondayTeikyu4").disabled = false;
		document.getElementById("mondayTeikyu5").disabled = false;
	}else{
		document.getElementById("mondayTeikyu1").disabled = true;
		document.getElementById("mondayTeikyu2").disabled = true;
		document.getElementById("mondayTeikyu3").disabled = true;
		document.getElementById("mondayTeikyu4").disabled = true;
		document.getElementById("mondayTeikyu5").disabled = true;
	}
}

/**
 * 火曜日の特定曜日のチェックボックスの有効・無効を制御する
 */
function tuesdayTeikyuRadioClick(){
	if(document.getElementById("tuesdayTeikyuRadio2").checked){
		document.getElementById("tuesdayTeikyu1").disabled = false;
		document.getElementById("tuesdayTeikyu2").disabled = false;
		document.getElementById("tuesdayTeikyu3").disabled = false;
		document.getElementById("tuesdayTeikyu4").disabled = false;
		document.getElementById("tuesdayTeikyu5").disabled = false;
	}else{
		document.getElementById("tuesdayTeikyu1").disabled = true;
		document.getElementById("tuesdayTeikyu2").disabled = true;
		document.getElementById("tuesdayTeikyu3").disabled = true;
		document.getElementById("tuesdayTeikyu4").disabled = true;
		document.getElementById("tuesdayTeikyu5").disabled = true;
	}
}

/**
 * 水曜日の特定曜日のチェックボックスの有効・無効を制御する
 */
function wednesdayTeikyuRadioClick(){
	if(document.getElementById("wednesdayTeikyuRadio2").checked){
		document.getElementById("wednesdayTeikyu1").disabled = false;
		document.getElementById("wednesdayTeikyu2").disabled = false;
		document.getElementById("wednesdayTeikyu3").disabled = false;
		document.getElementById("wednesdayTeikyu4").disabled = false;
		document.getElementById("wednesdayTeikyu5").disabled = false;
	}else{
		document.getElementById("wednesdayTeikyu1").disabled = true;
		document.getElementById("wednesdayTeikyu2").disabled = true;
		document.getElementById("wednesdayTeikyu3").disabled = true;
		document.getElementById("wednesdayTeikyu4").disabled = true;
		document.getElementById("wednesdayTeikyu5").disabled = true;
	}
}

/**
 * 木曜日の特定曜日のチェックボックスの有効・無効を制御する
 */
function thursdayTeikyuRadioClick(){
	if(document.getElementById("thursdayTeikyuRadio2").checked){
		document.getElementById("thursdayTeikyu1").disabled = false;
		document.getElementById("thursdayTeikyu2").disabled = false;
		document.getElementById("thursdayTeikyu3").disabled = false;
		document.getElementById("thursdayTeikyu4").disabled = false;
		document.getElementById("thursdayTeikyu5").disabled = false;
	}else{
		document.getElementById("thursdayTeikyu1").disabled = true;
		document.getElementById("thursdayTeikyu2").disabled = true;
		document.getElementById("thursdayTeikyu3").disabled = true;
		document.getElementById("thursdayTeikyu4").disabled = true;
		document.getElementById("thursdayTeikyu5").disabled = true;
	}
}

/**
 * 金曜日の特定曜日のチェックボックスの有効・無効を制御する
 */
function fridayTeikyuRadioClick(){
	if(document.getElementById("fridayTeikyuRadio2").checked){
		document.getElementById("fridayTeikyu1").disabled = false;
		document.getElementById("fridayTeikyu2").disabled = false;
		document.getElementById("fridayTeikyu3").disabled = false;
		document.getElementById("fridayTeikyu4").disabled = false;
		document.getElementById("fridayTeikyu5").disabled = false;
	}else{
		document.getElementById("fridayTeikyu1").disabled = true;
		document.getElementById("fridayTeikyu2").disabled = true;
		document.getElementById("fridayTeikyu3").disabled = true;
		document.getElementById("fridayTeikyu4").disabled = true;
		document.getElementById("fridayTeikyu5").disabled = true;
	}
}

/**
 * 土曜日の特定曜日のチェックボックスの有効・無効を制御する
 */
function saturdayTeikyuRadioClick(){
	if(document.getElementById("saturdayTeikyuRadio2").checked){
		document.getElementById("saturdayTeikyu1").disabled = false;
		document.getElementById("saturdayTeikyu2").disabled = false;
		document.getElementById("saturdayTeikyu3").disabled = false;
		document.getElementById("saturdayTeikyu4").disabled = false;
		document.getElementById("saturdayTeikyu5").disabled = false;
	}else{
		document.getElementById("saturdayTeikyu1").disabled = true;
		document.getElementById("saturdayTeikyu2").disabled = true;
		document.getElementById("saturdayTeikyu3").disabled = true;
		document.getElementById("saturdayTeikyu4").disabled = true;
		document.getElementById("saturdayTeikyu5").disabled = true;
	}
}

/**
 * 日曜日の特定曜日のチェックボックスの有効・無効を制御する
 */
function sundayTeikyuRadioClick(){
	if(document.getElementById("sundayTeikyuRadio2").checked){
		document.getElementById("sundayTeikyu1").disabled = false;
		document.getElementById("sundayTeikyu2").disabled = false;
		document.getElementById("sundayTeikyu3").disabled = false;
		document.getElementById("sundayTeikyu4").disabled = false;
		document.getElementById("sundayTeikyu5").disabled = false;
	}else{
		document.getElementById("sundayTeikyu1").disabled = true;
		document.getElementById("sundayTeikyu2").disabled = true;
		document.getElementById("sundayTeikyu3").disabled = true;
		document.getElementById("sundayTeikyu4").disabled = true;
		document.getElementById("sundayTeikyu5").disabled = true;
	}
}
