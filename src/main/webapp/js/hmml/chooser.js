function check(name)
{
	if ( name == "service1" )
	{
		checkSearch(name);
		for ( i=1 ; serviceAry.length > i ; i++ )
		{
			resetCheck(serviceAry[i]);
		}
	}
	else
	{
		checkSearch(name);
	}
}

function checkSearch(name)
{
	if( document.getElementById(name).checked == false )
	{
		document.getElementById(name+"Label").className = "active";
		document.getElementById(name).checked = true;
		
		if( name != "service1" )
		{
			document.getElementById("service1Label").className = "dammy";
			document.getElementById("service1").checked = false;
		}
	}
	else
	{
		document.getElementById(name+"Label").className = "dammy";
		document.getElementById(name).checked = false;
	}
}

function checkCheck( name )
{
	if ( document.getElementById(name).checked == true )
	{
		document.getElementById(name+"Label").className = "active";
		document.getElementById(name).checked = true;

		document.getElementById("service01Label").className = "dammy";
		document.getElementById("service01").checked = true;
	}
}

function resetCheck(name)
{
	document.getElementById(name).checked = false;
	document.getElementById(name+"Label").className = "off";
}