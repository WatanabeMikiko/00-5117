function linkChoiceDelRow(interviewSheetChoicesDtoIndex) {
	var str1 = "includeChildBody:hmma090O1Form:interviewSheetChoicesDtoItems:";
	var index = interviewSheetChoicesDtoIndex;

	document.getElementById(str1 + index + ":doDelete").click();
}
