
var bottomSwitch = true;



$(document).ready(function()
{
	reposition();
	 $(window).bind("resize", reposition);
});




function reposition()
{

	wh = $(window).height();
	if( !bottomSwitch )
	{
		whp = wh-30;
	}else{
		whp = wh-180;
	}
	$("#bottomContainer").css("top",whp + "px");
}




function bottomWindowToggle()
{
	if ( !bottomSwitch )
	{
		bottomWindowOpen();
	}
	else
	{
		bottomWindowClose();
	}
}

function bottomWindowClose()
{
	bottomSwitch = false;
	wh = $(window).height();
	whp = wh-30;
	$("#bottomContainer").animate({ top:whp }, "fast" );
}

function bottomWindowOpen()
{
	bottomSwitch = true;
	wh = $(window).height();
	whp = wh-180;
	$("#bottomContainer").animate({ top:whp }, "fast" );
}