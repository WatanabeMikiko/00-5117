$(function(){	$("#tabs").tabs({		select: function(event, ui) {				//選択したタブのindexをhiddenに保持        if(0 < $("#selectedTabIndex").size()){        	$("#selectedTabIndex").val(ui.index);
        }
		}
	});});