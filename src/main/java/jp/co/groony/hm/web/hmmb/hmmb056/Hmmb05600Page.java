/**
 * 
 */
package jp.co.groony.hm.web.hmmb.hmmb056;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.dto.BbsCategoryDto;
import jp.co.groony.hm.dto.BbsFavoriteThreadDto;
import jp.co.groony.hm.dto.BbsThreadDto;
import jp.co.groony.util.GrDate;

/**
 * 掲示板 - モバイルTop
 * @author shimajiri;2010/05/26
 * 
 */
public class Hmmb05600Page extends Hmmb056Page{

	/*---------------------------------------*/
	/*-メンバ変数							-*/
	/*---------------------------------------*/
	/**
	 * 新着投稿Index
	 * @author shimajiri;2010/05/26
	 */
	public int bbsNewWriteIndex;

	/**
	 * 新着投稿リスト
	 * @author shimajiri;2010/05/26
	 */
	public List<BbsThreadDto> bbsNewWriteItems;

	/**
	 * 新着投稿掲示板 - 掲示板名
	 * @author shimajiri;2010/05/26
	 */
	public String bbsThreadName;
	
	/**
	 * 新着投稿掲示板 - 投稿件数
	 * @author shimajiri;2010/05/26
	 */
	public Integer bbsNewWriteNumber;

	/**
	 * お気に入り掲示板Index
	 * @author shimajiri;2010/05/26
	 */
	public int bbsFavoriteThreadIndex;

	/**
	 * お気に入り掲示板リスト
	 * @author shimajiri;2010/05/26
	 */
	public List<BbsFavoriteThreadDto> bbsFavoriteThreadItems;

	/**
	 * お気に入り掲示板 - 掲示板名
	 * @author shimajiri;2010/05/26
	 */
	public String bbsFavoriteThreadName;
	
	/**
	 * お気に入り掲示板 - 投稿件数
	 * @author shimajiri;2010/05/26
	 */
	public Integer bbsThreadNumber;

	/**
	 * カテゴリーIndex
	 * @author shimajiri;2010/05/26
	 */
	public int bbsCategoryIndex;

	/**
	 * カテゴリーリスト
	 * @author shimajiri;2010/05/26
	 */
	public List<BbsCategoryDto> bbsCategoryItems;

	/**
	 * カテゴリー名
	 * @author shimajiri;2010/05/26
	 */
	public String bbsCategoryName;

	/*---------------------------------------*/
	/*-定数									-*/
	/*---------------------------------------*/
	/**
	 * 画面ロジック
	 * @author shimajiri;2010/05/26
	 */
	public Hmmb05600Logic hmmb05600Logic;
	/*---------------------------------------*/
	/*-メソッド								-*/
	/*---------------------------------------*/
	/**
	 * 初期処理
	 * @author shimajiri;2010/05/26
	 * @return
	 */
	public Class initialize() {
		
		return null;
	}

	/**
	 * 描画前処理
	 * @author shimajiri;2010/05/26
	 * @return
	 */
	public Class prerender() {
		// 掲示板カテゴリー取得
		this.bbsCategoryItems = this.hmmb05600Logic.getCategoryList(this.getHansokuUserDto().getCompanyCd());
		// 新着投稿掲示板取得
		this.bbsNewWriteItems = this.hmmb05600Logic.getNewThreadList(this.getHansokuUserDto().getCompanyCd());
		// お気に入り掲示板取得
		this.bbsFavoriteThreadItems = this.hmmb05600Logic.getFavoriteList(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId());
		return null;
	}
	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/*-Link変更		------------------------------*/
	/**
	 * メインメニュー
	 * @author shimajiri:2010/05/26
	 * @return
	 * @throws IOException
	 */
	public String getgoHmmb00001Href()throws IOException{
		// セッションID取得
		String sessionid = this.request.getRequestedSessionId();

		long teUniquekey = Long.parseLong(GrDate.getSysDateTimeStr("yyyyMMddHHmmssSSS"));
		
		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb000/hmmb00001.html;jsessionid=" + sessionid 
		+ "?sessionCompanyCd=" + this.getHansokuUserDto().getCompanyCd()
		+ "&te-uniquekey=" + teUniquekey;
	}

	/**
	 * カテゴリー変更画面
	 * @author shimajiri;2010/05/26
	 * @return
	 * @throws IOException
	 */
	public String getgoHmmb05601Href()throws IOException{
		// セッションID取得
		String sessionid = this.request.getRequestedSessionId();

		long teUniquekey = Long.parseLong(GrDate.getSysDateTimeStr("yyyyMMddHHmmssSSS"));
		// 掲示板カテゴリーコード
		long categoryCd = this.bbsCategoryItems.get(this.bbsCategoryIndex).getBbsCategoryCd();
		
		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb056/hmmb05601.html;jsessionid=" + sessionid 
		+ "?sessionCompanyCd=" + this.getHansokuUserDto().getCompanyCd()
		+ "&bbsCategoryCd=" + categoryCd
		+ "&te-uniquekey=" + teUniquekey;
	}
	/**
	 * 投稿表示画面 - 新着
	 * @author shimajiri;2010/05/26
	 * @return
	 * @throws IOException
	 */
	public String getgoHmmb05602ThreadHref()throws IOException{
		// セッションID取得
		String sessionid = this.request.getRequestedSessionId();

		long teUniquekey = Long.parseLong(GrDate.getSysDateTimeStr("yyyyMMddHHmmssSSS"));
		// 掲示板スレッドコード
		long threadCd = this.bbsNewWriteItems.get(this.bbsNewWriteIndex).getBbsThreadCd();
		long categoryCd = this.bbsNewWriteItems.get(this.bbsNewWriteIndex).getBbsCategoryCd();
		
		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb056/hmmb05602.html;jsessionid=" + sessionid 
		+ "?sessionCompanyCd=" + this.getHansokuUserDto().getCompanyCd()
		+ "&bbsThreadCd=" + threadCd
		+ "&bbsCategoryCd=" + categoryCd
		+ "&te-uniquekey=" + teUniquekey;
	}
	/**
	 * 投稿表示画面 - お気に入り
	 * @author shimajiri;2010/05/26
	 * @return
	 * @throws IOException
	 */
	public String getgoHmmb05602FavoriteHref()throws IOException{
		// セッションID取得
		String sessionid = this.request.getRequestedSessionId();

		long teUniquekey = Long.parseLong(GrDate.getSysDateTimeStr("yyyyMMddHHmmssSSS"));
		// 掲示板スレッドコード
		long threadCd = this.bbsFavoriteThreadItems.get(this.bbsFavoriteThreadIndex).getBbsThreadCd();
		long categoryCd = this.bbsFavoriteThreadItems.get(this.bbsFavoriteThreadIndex).getBbsCategoryCd();
		
		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb056/hmmb05602.html;jsessionid=" + sessionid 
		+ "?sessionCompanyCd=" + this.getHansokuUserDto().getCompanyCd()
		+ "&bbsThreadCd=" + threadCd
		+ "&bbsCategoryCd=" + categoryCd
		+ "&te-uniquekey=" + teUniquekey;
	}
}
