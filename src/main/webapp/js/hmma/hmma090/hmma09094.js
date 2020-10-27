function linkSpecialDiscountDelRow( specialDiscountDtoIndex ){
 	var str1 = "includeChildBody:hmma09094Form:specialDiscountDtoItems:";
 	var index=specialDiscountDtoIndex;

 	document.getElementById(str1+index+":doDelete").click();
}
