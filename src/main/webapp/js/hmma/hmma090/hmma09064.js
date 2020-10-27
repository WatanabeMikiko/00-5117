
	function open09066() {
		var w		=480;
		var h		=480;
		var winName = '';
		var Width   = 'width='   + w;
		var Height  = ',height=' + h;
		var Left    = ',left='   + ((screen.width - w) / 2);
		var Top     = ',top='    + ((screen.height- h) / 2);
		var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
		var features = Option + Width + Height + Left + Top;
	
		winName =
			window.open('hmma09066.html' ,
				winName,features);
		if (window.focus) {
			winName.focus();
		}
	}