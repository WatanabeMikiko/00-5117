
$("#ikkatuButton").ready(function(){
	$("#ikkatuButton").bind("click",function(){

		var val = $("input:radio[name=ikkatuCancelCountKbn]:checked").val();

		list = document.getElementById("posSystemManageItems").getElementsByTagName("option");
		var count = list.length;
		   for(i=0; i<count;i++){
		      if(list[i].value == val){
		    	  list[i].selected = true;
		      }
		   }
	});
});

