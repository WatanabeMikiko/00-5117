$(function(){
	var nowchecked = $("input[name$=kyaSex]:checked").val();
	$("input[name$=kyaSex]").click(function(){
		if($(this).val() == nowchecked) {
			$(this).prop("checked", false);
			nowchecked = false;
		} else {
			nowchecked = $(this).val();
		}
	});
});
