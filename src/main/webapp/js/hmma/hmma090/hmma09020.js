
$("#ikkatuButton").ready(function(){
	$("#ikkatuButton").bind("click",function(){
		$("#posSystemManageItems").find("input[type=radio]").val([$("input:radio[name=ikkatuTicketChangeKbn]:checked").val()]);
	});
});

