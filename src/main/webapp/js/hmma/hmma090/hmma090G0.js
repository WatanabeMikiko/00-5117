function linktitleTypeDelRow( beautyDiagnosisTitleDtoIndex ){
 	var str1 = "includeChildBody:hmma090G0Form:beautyDiagnosisTitleDtoItems:";
 	var index=beautyDiagnosisTitleDtoIndex;

 	document.getElementById(str1+index+":doDelete").click();
}

$(document).ready(function(){

	function changeTitleKbn($sgrow){
		var titleKbn = $sgrow.find("input:radio[name$='titleKbn']:checked").val();
		if(titleKbn === "2"){
			$sgrow.find(".doHmma090G1Link").addClass("disabled");
			$sgrow.find("input:submit[name$='doHmma090G1']").prop("disabled",true);
		}else{
			$sgrow.find(".doHmma090G1Link").removeClass("disabled").prop("disabled",false);
			$sgrow.find("input:submit[name$='doHmma090G1']").prop("disabled",false);
		}
	}

	$(".sgrow").each(function(index, element){
		$(element).find("input:radio[name$='titleKbn']").change(function(){
			changeTitleKbn($(this).parents(".sgrow"));
		});
		changeTitleKbn($(element));
	});

});