function linkQuestionDelRow( interviewSheetQuestionDtoIndex ){
 	var str1 = "includeChildBody:hmma090O0Form:interviewSheetQuestionDtoItems:";
 	var index=interviewSheetQuestionDtoIndex;

 	document.getElementById(str1+index+":doDelete").click();
}
