
/**
 *	
 */
var callHmma09060 = function(idx) {
	
	var officeCd = document.getElementById('includeChildBody:hmma09060Form:officeItems:' + idx + ':officeCd').value;
	document.getElementById('selectOffice').value = officeCd;
	document.getElementById('includeChildBody:hmma09060Form:officeItems:' + idx + ':doHmma09061').click();
	
}
