
/**
 *	
 */
var callHmma09033 = function(idx) {
	
	var officeCd = document.getElementById('includeChildBody:hmma09033Form:officeItems:' + idx + ':officeCd').value;
	document.getElementById('selectOffice').value = officeCd
	document.getElementById('includeChildBody:hmma09033Form:officeItems:' + idx + ':doConfiguration').click();
	
}
