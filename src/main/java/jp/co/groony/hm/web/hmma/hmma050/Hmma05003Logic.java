/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma050;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.RssGadgetDispDao;
import jp.co.groony.hm.dto.RssGadgetDispDto;
import jp.co.groony.util.GrDate;

import org.seasar.framework.exception.SRuntimeException;

import de.nava.informa.impl.basic.ChannelBuilder;
import de.nava.informa.parsers.FeedParser;





/**
 * 新着メール表示ガジェット設定 ロジック
 * @author ootsubo
 *
 */
public class Hmma05003Logic extends Hmma050Logic {
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * RSS表示ガジェットTBL DAO
	 */
	public RssGadgetDispDao rssGadgetDispDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * RSS表示ガジェットリスト取得
	 */
	public List<RssGadgetDispDto> getRgdList( final Integer companyCd, final String haUserId ) {
		
		List<RssGadgetDispDto> li = this.rssGadgetDispDao.selectByHaUserId( companyCd, haUserId );
		
		if( 0 == li.size() ) {
			li.add( new RssGadgetDispDto() );
		}
		
		return li;
	}
	
	/**
	 * RSS表示ガジェット更新
	 *
	 */
	public void updateRgdDisp( final Integer companyCd, final String haUserId, final List<RssGadgetDispDto> rgdList ) {
		
		// 1度全て削除
		this.rssGadgetDispDao.deleteByHaUserId( companyCd, haUserId );
		
		// URLがRSSのURLか判断
		this.getUrlError( rgdList );

		int rgdCd = 1;
		for( RssGadgetDispDto rgdDto : rgdList ) {
			
			RssGadgetDispDto rssGadgetDispDto = new RssGadgetDispDto();
			rssGadgetDispDto.setCompanyCd( companyCd );
			rssGadgetDispDto.setHaUserId( haUserId );
			rssGadgetDispDto.setRgdCd( rgdCd );
			rssGadgetDispDto.setRgdName( rgdDto.getRgdName() );
			rssGadgetDispDto.setRgdUrl( rgdDto.getRgdUrl() );
			rssGadgetDispDto.setRegUser( haUserId );
			rssGadgetDispDto.setRegDate( GrDate.getSysTimestamp() );
			rssGadgetDispDto.setUpdUser( haUserId );
			rssGadgetDispDto.setTimestamp( GrDate.getSysTimestamp() );
			
			this.rssGadgetDispDao.insert( rssGadgetDispDto );
			
			rgdCd++;
		}
	}
	/**
	 * RSS URLエラー判断
	 * @author shimajiri
	 * @param rgdList
	 * @return エラーフラグ
	 */
	private void getUrlError(final List<RssGadgetDispDto> rgdList){
		/*------------------*/
		/*-変数宣言と初期化-*/
		/*------------------*/
		// URLエラー番号
		Integer rssUrlErrorNum = 0;
		/*---------------------*/
		/*-URLがRSSのURLか判断-*/
		/*---------------------*/
		// 登録件数分繰り返し
		for(RssGadgetDispDto rgdDto : rgdList){
			// URL番号
			rssUrlErrorNum++;
			try{
				// URLのページのRSSを読み取り
				FeedParser.parse(new ChannelBuilder(), new URL(rgdDto.getRgdUrl()));
			}catch (Exception e) {
				// URL間違い
				List<Object> olist = new ArrayList<Object>();
				olist.add( rssUrlErrorNum );
				throw new SRuntimeException( "Eapp1581" , olist.toArray() );
			}
		}
	}
}
