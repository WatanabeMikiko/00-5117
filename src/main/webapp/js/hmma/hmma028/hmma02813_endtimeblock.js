
var stuffRowSize = null;

var opListSize = 0;
var opListAIndex = 0;
var opAtoB = 0;

var endtimeblock = function(){

	if(stuffRowSize == null || stuffRowSize != $(".stuffRow").size()){

		stuffRowSize = $(".stuffRow").size();

		opListSize = $(".stuffRow:first").find("select:first").prop("length");
		opListAIndex = $(".stuffRow:first").find("select[id$=A]").prop("selectedIndex");
		opAtoB = $(".stuffRow:first").find("select[id$=B]").prop("selectedIndex") - opListAIndex;

	}else{

		var opListAIndexTemp = opListAIndex;
		$(".stuffRow").each(function(){
			if($(this).find("select[id$=A]").prop("selectedIndex") != opListAIndex){
				opListAIndexTemp = $(this).find("select[id$=A]").prop("selectedIndex");
			}
		});
		if(opListAIndexTemp > opListSize - opAtoB - 1){
			opListAIndexTemp = opListSize - opAtoB - 1;
		}
		opListAIndex = opListAIndexTemp;

		$(".stuffRow").find("select[id$=A]").prop("selectedIndex", opListAIndex).change();
		$(".stuffRow").find("select[id$=B]").prop("selectedIndex", opListAIndex + opAtoB).change();

	}

}

$(document).ready(function(){
	setInterval(endtimeblock,100);
});
