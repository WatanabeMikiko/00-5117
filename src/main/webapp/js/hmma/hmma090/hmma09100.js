function linkTicketTypeDelRow( ticketTypeDtoIndex ){
 	var str1 = "includeChildBody:hmma09100Form:ticketTypeDtoItems:";
 	var index=ticketTypeDtoIndex;

 	document.getElementById(str1+index+":doDelete").click();
}
