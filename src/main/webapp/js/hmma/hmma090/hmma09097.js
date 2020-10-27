function linkCardTypeDelRow( cardTypeDtoIndex ){
 	var str1 = "includeChildBody:hmma09097Form:cardTypeDtoItems:";
 	var index=cardTypeDtoIndex;

 	document.getElementById(str1+index+":doDelete").click();
}
