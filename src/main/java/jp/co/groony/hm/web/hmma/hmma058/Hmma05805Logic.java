/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma058;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.RssGadgetDispDao;
import jp.co.groony.hm.dto.RssDispDto;
import jp.co.groony.hm.dto.RssGadgetDispDto;
import de.nava.informa.core.ChannelIF;
import de.nava.informa.core.ItemIF;
import de.nava.informa.impl.basic.ChannelBuilder;
import de.nava.informa.parsers.FeedParser;






/**
 * シフト表ガジェット ロジック
 * @author shimajiri:2010/04/09
 */
public class Hmma05805Logic extends Hmma058Logic {
	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * RSS Dao
	 */
	public RssGadgetDispDao rssGadgetDispDao;
	/**
	 * RSSタイトル
	 */
	public String rssTitle;
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * RSSを取得
	 * @author shimajiri
	 * @return
	 */
	public List<RssGadgetDispDto> getRssList(Hmma05805Page page){
		// RSSリスト
		List<RssGadgetDispDto> rssList = new ArrayList<RssGadgetDispDto>();
		// RSSの登録サイト取得
		rssList = 
			this.rssGadgetDispDao.selectByHaUserId(
					page.getHansokuUserDto().getCompanyCd(),
					page.getHansokuUserDto().getHaUserId());
		// 登録サイトがあるとき
		if(rssList.size() != 0){
			// 登録サイト分繰り返し
			for(RssGadgetDispDto dto:rssList){
				// RSS取得
				List<RssDispDto> list = this.getRssMiniList(dto.getRgdUrl(),dto.getRgdName());
				// RSSリスト生成
				dto.setRssMiniItems(list);
				// RSSのタイトル
				dto.setRssTitle(this.rssTitle);
			}
		}
		return rssList;
	}
	/**
	 * RSSの内容取得
	 * １タイトルにつき５件まで表示
	 * @author shimajiri
	 * @return 戻り値用変数
	 */
	private List<RssDispDto> getRssMiniList(String url,String rgdName ){
		// 戻り値用変数
		List<RssDispDto> list = new ArrayList<RssDispDto>();
		// RSSページ代入用変数
		ChannelIF channel = null;
		URL rssUrl = null;
		try{
			// 
			rssUrl = new URL(url);
			// URLのページのRSSを読み取り
			channel = FeedParser.parse(new ChannelBuilder(), rssUrl);
			// 件数
			int cnt = 0;
			// RSSを
			for( ItemIF obj : channel.getItems() ) {
				// 1件追加につき、1プラス
				cnt++;
				// dtoを宣言
				RssDispDto dto = new RssDispDto();
//////////////////////////////////////////////////////////////////////////////
//				日付を表示しないためコメントアウト							//
//////////////////////////////////////////////////////////////////////////////
//				// 日付（yyyy年MM月dd日 HH時mm分）							//
//				String date = null;											//
//				date = GrDate.dateToStr(obj.getDate(),"yyyy/MM/dd HH:mm");	//
//////////////////////////////////////////////////////////////////////////////
				// RSS内容
				String title = obj.getTitle();
				// 35文字以上は切り捨て
				if(title.length() >= 35){
					title = title.substring(0,35);
					title += "...";
				}
				/***dtoにセット***/
				// RSS記事タイトル
				dto.setRssText(title);
				// RSS記事URL
				dto.setRssUrl(obj.getLink());
				// リストに追加
				list.add(dto);
				// １タイトルにつき５件まで
				if(cnt >= Integer.parseInt(HmConst.RSS_DISP_NUMBER)){
					break;
				}
			}
			// タイトル
			String cTitle = channel.getTitle();
			// 文字数制限(35文字)
			// 35文字以上は切り捨てし、「...」を追加
			if(cTitle.length() >= 35){
				cTitle = cTitle.substring(0,35);
				cTitle += "...";
			}
			// サイトのタイトル表示
			this.rssTitle = cTitle;
		}catch(Exception e){
			// URL間違いorリンク先が削除されていたとき
			this.rssTitle = url ;
			RssDispDto dto = new RssDispDto();
			dto.setRssText("無効なＵＲＬです。確認してください。");
			dto.setRssUrl(rssUrl);
			list.add(dto);
		}
		return list;
	}
}
