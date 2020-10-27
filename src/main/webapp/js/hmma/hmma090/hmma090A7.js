
$("#ikkatuButton").ready(function(){
	$("#ikkatuButton").bind("click",function(){

		var val = $("input:radio[name=ikkatuDiscountTaxChangeKbn]:checked").val();

		taxList = document.getElementById("posSystemManageItems").getElementsByTagName("option");
		var count = taxList.length;
		   for(i=0; i<count;i++){
		      if(taxList[i].value == val){
		    	  taxList[i].selected = true;
		      }
		   }
	});
});

