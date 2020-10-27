//■TimeLine --------------------------------------------------------------------------


var linkAry = [];
var nowPageLinkNum = 0;
var idxFlag = true;

//パスを取得する
var mepath = location.pathname;
mepath = mepath.slice(-12);

//カテゴリーパスを数字に変換する
var myCategoryPath = mepath.slice(0,3);
myCategoryPath = myCategoryPath.replace("c","");
myCategoryPath = Number(myCategoryPath);

//ページパスを数字に変換する
var myPagePath = mepath.slice(-8);
if ( myPagePath == "idx.html")
{
	myPagePath = myPagePath.slice(0,3);

}
else
{
	myPagePath = myPagePath.slice(0,3);
	myPagePath = myPagePath.slice(-2);
	myPagePath = Number(myPagePath);
}
leftNavigationResize();



//■Functions --------------------------------------------------------------------------
//左ﾒﾆｭリサイズ
function leftNavigationResize()
{
	winHeight = $(window).height();
	winHeight = winHeight-35;
	$('#leftNavigation').css(
							{
								height:winHeight
							});
}


//ナビゲーションを作成する
function buildNavigation()
{
	var tagdata = "";
	var genreClass = "";

	for( i=0 ; i < pagedata.length ; i++ )
	{
		var catenum = fillZero(i);
		tagdata += ( "<h2 class=" + pagedata[i][1] + "><a href=../c" + catenum + "/idx.html>" + pagedata[i][0] + "</a></h2>" );
		tagdata += ( "<ul>" );

		//リンク移動用の配列に追加していく
		linkAry.push("../c" + catenum + "/idx.html");

		//サブカテゴリー取得
		for( h=0 ; h < pagedata[i][2].length ; h++ )
		{
			pagenum = fillZero(h);

			//リンク移動用の配列に追加していく
			linkAry.push("../c" + catenum + "/p" + pagenum + ".html");

			//自分がいるところは太字にする
			if ( catenum == myCategoryPath && pagenum == myPagePath )
			{
				tagdata += ( "<li class=now>" + pagedata[i][2][h][0] + "</li>" );

				nowPageLinkNum = linkAry.length;
				nowPageLinkNum -= 1

			}else{
				tagdata += ( "<li><a href=../c" + catenum + "/p" + pagenum + ".html>" + pagedata[i][2][h][0] + "</a></li>" );
			}

			if( catenum == myCategoryPath && myPagePath == "idx" && idxFlag )
			{
				idxFlag = false;
				nowPageLinkNum = linkAry.length;
				nowPageLinkNum -= 2
			}

			//サブリンクがある
			if ( pagedata[i][2][h].length > 1 )
			{
				tagdata += ("<ul>");
				//サブリンク取得
				for( j=1 ; j < pagedata[i][2][h].length ; j++ )
				{
					tagdata += ( "<li><a href=../c" + catenum + "/p" + pagenum + ".html#s" + fillZero(j) + ">" + pagedata[i][2][h][j] + "</a></li>" );
				}
				tagdata += ("</ul>");
			}
		}
		tagdata += ( "</ul>" );
	}
	return tagdata;
}


//足跡とページリンクを作成する
function buildLevel()
{
	//足跡
	var addhtml = "";
	var catenum = fillZero(myCategoryPath);
	var pagenum = 0;

	addhtml += '<div class="history">';
	if ( myPagePath == "idx")
	{
		addhtml += ("»&nbsp;<a href=../c" + catenum + "/idx.html>" + pagedata[myCategoryPath][0] + "</a>");
	}else{
		pagenum = fillZero(myPagePath);
		addhtml += ("»&nbsp;<a href=../c" + catenum + "/idx.html>" + pagedata[myCategoryPath][0] + "</a>&nbsp;&nbsp;»&nbsp;<a href=../c" + catenum + "/p" + pagenum + ".html>" + pagedata[myCategoryPath][2][myPagePath][0] + "</a>");
	}
	addhtml += '</div>';

	//ページリンク
	var prevLinkNum = nowPageLinkNum - 1;
	if( prevLinkNum == -1)
	{
		prevLinkNum = linkAry.length;
		prevLinkNum -= 1;
	}
	var nextLinkNum = nowPageLinkNum + 1;
	if( nextLinkNum == linkAry.length)
	{
		nextLinkNum = 0;
	}
	addhtml += '<div class="pageLinkTop">';
	addhtml += "<p><a href=" + linkAry[prevLinkNum] + " class=pageLinkPrevBorderTop><img src=../../../../img/help/pos/btn_pagelinktop_prev_off.png /></a><a href=" + linkAry[nextLinkNum] + "><img src=../../../../img/help/pos/btn_pagelinktop_next_off.png  /></a></p>";
	addhtml += '</div>';
	return addhtml;

}

//ページリンク
function buildPageLinkBottom()
{
	var addhtml = "";
	var prevLinkNum = nowPageLinkNum - 1;
	if( prevLinkNum == -1)
	{
		prevLinkNum = linkAry.length;
		prevLinkNum -= 1;
	}
	var nextLinkNum = nowPageLinkNum + 1;
	if( nextLinkNum == linkAry.length)
	{
		nextLinkNum = 0;
	}
	addhtml += '<div class="pageLink">';
	addhtml += "<p>ページ移動：<a href=" + linkAry[prevLinkNum] + " class=pageLinkPrevBorder><img src=../../../../img/help/pos/btn_page_prev_off.png /></a><a href=" + linkAry[nextLinkNum] + "><img src=../../../../img/help/pos/btn_page_next_off.png  /></a></p>";
	addhtml += '</div>';
	return addhtml;
}


//タイトルを作成する
function buildTitle()
{
	var textTitle = "";
	if ( myPagePath == "idx")
	{
		textTitle = pagedata[myCategoryPath][0];
	}else{
		textTitle = pagedata[myCategoryPath][2][myPagePath][0];
	}
	return textTitle;
}


//二桁の数字にする
function fillZero(num) {
  var src = new String(num);
  var cnt = 2 - src.length;
  if (cnt <= 0) return src;
  while (cnt-- > 0) src = "0" + src; return src;
}


//LeftMenuを表示する
$(document).ready(function(){
	$("#header").html(buildHead());
	$("#leftNavigationContainer").html(buildNavigation());
	$("#level").html(buildLevel());
	$("#pageTitle").html(buildTitle());
	$("#pageLinkBottom").html(buildPageLinkBottom());
	leftNavigationResize();
});


$( window ).resize(function(){
	leftNavigationResize();
});