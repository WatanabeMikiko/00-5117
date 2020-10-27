function linkUserRoleDelRow( userRoleDtoIndex ){
 	var str1 = "includeChildBody:hmma09098Form:userRoleDtoItems:";
 	var index=userRoleDtoIndex;

 	document.getElementById(str1+index+":doDelete").click();
}
