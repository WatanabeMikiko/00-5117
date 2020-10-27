/*
 * htmlメールのformタグチェック
 */
var formTagChecker = function(str){

		if (str.match(/<form/)) {
		  if(!window.confirm('メール内容にformタグが含まれているため、メールが携帯で表示されない場合があります。\nこのまま進めますか？')) {
		  	return false;
		  }
		}
		return true;
}

/*
 * ユーザがテンプレート管理でメール内容を表示し、ソースをコピーした場合にformタグが含まれていると
 * softbankでメールが表示されなかったのでテンプレート管理のformタグが含まれている場合は削除する
 */
var clearTemplateFormTag = function(str){

		//メルマガテンプレート
		str = str.replace('<form id="hmma00702IfForm" action="/hm/view/hmma/hmma007/hmma00702If.html" enctype="application/x-www-form-urlencoded" method="post">', '');
		str = str.replace('<form id="hmma00702IfForm" action="/hm-hmma/view/hmma/hmma007/hmma00702If.html" enctype="application/x-www-form-urlencoded" method="post">', '');
		str = str.replace(/<input name="hmma00702IfForm\/view\/hmma\/hmma007\/hmma00702If.html" type="hidden" value="hmma00702IfForm" \/>(.*)<\/form>/, "$1");
		str = str.replace(/<input name="hmma00702IfForm\/view\/hmma\/hmma007\/hmma00702If.html" type="hidden" value="hmma00702IfForm" \/>(.*)\n<\/form>/, "$1");

		//アンケートメールテンプレート
		str = str.replace('<form id="hmma01392IfForm" action="/hm/view/hmma/hmma013/hmma01392If.html" enctype="application/x-www-form-urlencoded" method="post">', '');
		str = str.replace('<form id="hmma01392IfForm" action="/hm-hmma/view/hmma/hmma013/hmma01392If.html" enctype="application/x-www-form-urlencoded" method="post">', '');
		str = str.replace(/<input name="hmma01392IfForm\/view\/hmma\/hmma013\/hmma01392If.html" type="hidden" value="hmma01392IfForm" \/>(.*)<\/form>/, "$1");
		str = str.replace(/<input name="hmma01392IfForm\/view\/hmma\/hmma013\/hmma01392If.html" type="hidden" value="hmma01392IfForm" \/>(.*)\n<\/form>/, "$1");

		return str;
}

