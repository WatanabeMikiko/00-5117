function addstring() 
{
	document.forms[0].q.value = 'site:login.power-k.jp\/hm-hmma\/view\/help\/pos\/ ' + document.forms[0].q.value;
	return true;
}

function buildHead()
{
	return ('<form onSubmit="addstring()" action="http://www.google.com/search"><input type="hidden" name="hl" value="ja" /><input type="hidden" name="ie" value="UTF-8"><input type="hidden" name="oe" value="UTF-8"><input class="seachForm" type="text" name="q" size="31" maxlength="256" value="" /><input type="image" name="btnG" src="../../../../img/help/pos/btn_search.png" value="検索" style="vertical-align:bottom; margin-right:12px;" /></form>');	
}