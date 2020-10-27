/**
 * 
 */
package jp.co.groony.hm.web.hmmb.hmmb056;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.dto.BbsWriteDataDto;
import jp.co.groony.util.GrDate;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 掲示板投稿内容表示 - モバイル
 * @author shimajiri;2010/05/26
 *
 */
public class Hmmb05602Page extends Hmmb056Page{

	/*---------------------------------------*/
	/*-メンバ変数							-*/
	/*---------------------------------------*/
	/**
	 * カテゴリーコード
	 * @author shimajiri;2010/05/26
	 */
	public long bbsCategoryCd;

	/**
	 * 掲示板コード
	 * @author shimajiri;2010/05/26
	 */
	public long bbsThreadCd;

	/**
	 * 投稿コード
	 * @author shimajiri;2010/05/26
	 */
	public long bbsWriteDataCd;

	/**
	 * 販促ユーザ名
	 * @author shimajiri;2010/05/26
	 */
	public String haUserName;

	/**
	 * 販促ユーザID
	 * @author shimajiri;2010/05/26
	 */
	public String haUserId;

	/**
	 * 投稿内容(登録用)
	 * @author shimajiri;2010/05/26
	 */
	public String bbsWriteTextInput;

//	/**
//	* 画像パス(登録用)
//	* @author shimajiri;2010/05/26
//	*/
//	public String bbsUploadImgPathInput;

	/**
	 * 掲示板Index
	 * @author shimajiri;2010/05/26
	 */
	public int bbsIndex;

	/**
	 * 掲示板リスト
	 * @author shimajiri;2010/05/26
	 */
	@PageScope
	public List<BbsWriteDataDto> bbsItems;


	/**
	 * 投稿本文(表示用)
	 * @author shimajiri;2010/05/26
	 */
	@PageScope
	public String bbsWriteText;

//	/**
//	* 画像パス(表示用)
//	* @author shimajiri;2010/05/26
//	*/
//	public String bbsUploadImgPath;

	/**
	 * 画像表示フラグ
	 * @author shimajiri;2010/05/28
	 */
	@PageScope
	public boolean loodImgFlg;

	/**
	 * 編集ボタン表示フラグ
	 */
	public boolean compileFlg;
	/**
	 * 掲示板名
	 * @author shimajiri;2010/05/28
	 */
	@PageScope
	public String bbsThreadName;

	/*---------------------------------------*/
	/*-表示フラグ							-*/
	/*---------------------------------------*/
	/**
	 * 前・次フラグ
	 * @author shimajiri;2010/05/31
	 */
	public String npFlg;

	/**
	 * 表示開始投稿番号
	 * @author shimajiri;2010/05/31
	 */
	@SubapplicationScope
	public Integer startNum;
	/**
	 * 表示フラグ（前）
	 * @author shimajiri;2010/05/31
	 */
	public boolean priveFlg;
	/**
	 * 表示フラグ（次）
	 * @author shimajiri;2010/05/31
	 */
	public boolean nextFlg;
	/**
	 * 表示フラグ（投稿）
	 * @author shimajiri;2010/05/31
	 */
	public boolean writeFlg;
	
	/**
	 * ボタン表示フラグ
	 * @author shimajiri;2010/06/02
	 */
	public boolean bbsFavoriteBtnFlg;
	/*---------------------------------------*/
	/*-定数									-*/
	/*---------------------------------------*/
	/**
	 * 画面ロジック
	 * @author shimajiri;2010/05/26
	 */
	public Hmmb05602Logic hmmb05602Logic;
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
		long maxThreCd = this.hmmb05602Logic.getMaxWriteCd(this.getHansokuUserDto().getCompanyCd(), this.bbsCategoryCd, this.bbsThreadCd);

		// 	表示を5件ごとにする
		if(this.npFlg != null){
			if(this.npFlg.equals("n")){
				this.startNum -= 5;
			}else{
				this.startNum += 5;
			}
			this.npFlg = null;
		}else{
			// 初期は1
			this.startNum = 0;
		}
		
		this.bbsItems = this.hmmb05602Logic.getWrigteList(this.getHansokuUserDto().getCompanyCd(), this.bbsCategoryCd, this.bbsThreadCd,maxThreCd - this.startNum,maxThreCd - this.startNum - 4,this.getHansokuUserDto().getHaUserId());
		this.bbsThreadName = this.hmmb05602Logic.getBbsThreadName(this.getHansokuUserDto().getCompanyCd(), this.bbsCategoryCd, this.bbsThreadCd);
		this.haUserName = this.getHansokuUserDto().getHaUserName();
		// 前・次表示
		this.priveFlg = true;
		this.nextFlg = true;
		if((long)this.startNum + 5 >= maxThreCd){
			this.priveFlg = false;
		}
		if(this.startNum == 0){
			this.nextFlg = false;
		}
		// 投稿可否
		if(maxThreCd == 100){
			this.writeFlg = false;
		}else{
			this.writeFlg = true;
		}
		// お気入りボタン表示用フラグ設定
		try{
			this.hmmb05602Logic.bbsFavoriteThreadDao.selectById(this.getHansokuUserDto().getCompanyCd(), this.haUserId, this.bbsCategoryCd, this.bbsThreadCd).getHaUserId();
			this.bbsFavoriteBtnFlg = false;
		}catch(Exception e){
			this.bbsFavoriteBtnFlg = true;
		}
		
		return null;
	}

	/**
	 * お気に入りに登録 or 削除
	 * @author shimajiri;2010/05/26
	 * @return
	 */
	public Class doFavoriteThread() {
		this.hmmb05602Logic.insOrDelFavoriteBbs(this);
		return null;
	}

	/**
	 * 編集
	 * @author shimajiri;2010/05/26
	 * @return
	 */
	public Class doCompile() {
		this.bbsCategoryCd = this.bbsItems.get(this.bbsIndex).getBbsCategoryCd();
		this.bbsThreadCd = this.bbsItems.get(this.bbsIndex).getBbsThreadCd();
		this.bbsWriteDataCd = this.bbsItems.get(this.bbsIndex).getBbsWriteDataCd();
		return Hmmb05603Page.class;
	}

	/**
	 * 投稿(投稿したら最新表示)
	 * @author shimajiri;2010/05/26
	 * @return
	 */
	public Class doExecute() {
		this.bbsWriteDataCd = 
			this.hmmb05602Logic.insBbsWriteData(this, this.bbsThreadCd);
		this.startNum = 0;
		return Hmmb05604Page.class;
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
	 * 掲示板Topに戻る
	 * @author shimajiri:2010/05/26
	 * @return
	 * @throws IOException
	 */
	public String getgoHmmb05600Href()throws IOException{
		// セッションID取得
		String sessionid = this.request.getRequestedSessionId();

		long teUniquekey = Long.parseLong(GrDate.getSysDateTimeStr("yyyyMMddHHmmssSSS"));

		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb056/hmmb05600.html;jsessionid=" + sessionid 
		+ "?sessionCompanyCd=" + this.getHansokuUserDto().getCompanyCd()
		+ "&te-uniquekey=" + teUniquekey;
	}
	/**
	 * スレッド一覧に戻る
	 * @author shimajiri:2010/05/26
	 * @return
	 * @throws IOException
	 */
	public String getgoHmmb05601Href()throws IOException{
		// セッションID取得
		String sessionid = this.request.getRequestedSessionId();

		long teUniquekey = Long.parseLong(GrDate.getSysDateTimeStr("yyyyMMddHHmmssSSS"));
		long categoryCd = this.bbsCategoryCd;

		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb056/hmmb05601.html;jsessionid=" + sessionid 
		+ "?sessionCompanyCd=" + this.getHansokuUserDto().getCompanyCd()
		+ "&bbsCategoryCd=" + categoryCd
		+ "&te-uniquekey=" + teUniquekey;
	}
	/**
	 * 画像表示画面
	 * @author shimajiri:2010/05/26
	 * @return
	 * @throws IOException
	 */
	public String getgoHmmb05605Href()throws IOException{
		// セッションID取得
		String sessionid = this.request.getRequestedSessionId();

		long teUniquekey = Long.parseLong(GrDate.getSysDateTimeStr("yyyyMMddHHmmssSSS"));
		long categoryCd = this.bbsCategoryCd;
		long writeCd = this.bbsItems.get(this.bbsIndex).getBbsWriteDataCd();
		long threadCd = this.bbsItems.get(this.bbsIndex).getBbsThreadCd();
		String haUserId = this.bbsItems.get(this.bbsIndex).getHaUserId();
		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb056/hmmb05605.html;jsessionid=" + sessionid 
		+ "?sessionCompanyCd=" + this.getHansokuUserDto().getCompanyCd()
		+ "&bbsCategoryCd=" + categoryCd
		+ "&bbsWriteDataCd=" + writeCd
		+ "&bbsThreadCd=" + threadCd
		+ "&haUserId=" + haUserId 
		+ "&te-uniquekey=" + teUniquekey;
	}

	/**
	 * 次
	 * @author shimajiri;2010/05/31
	 * @return
	 * @throws IOException
	 */
	public String getGoNextHref() throws IOException{
		// セッションID取得
		String sessionid = this.request.getRequestedSessionId();

		long teUniquekey = Long.parseLong(GrDate.getSysDateTimeStr("yyyyMMddHHmmssSSS"));
		long categoryCd = this.bbsCategoryCd;

		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb056/hmmb05602.html;jsessionid=" + sessionid 
		+ "?sessionCompanyCd=" + this.getHansokuUserDto().getCompanyCd()
		+ "&bbsCategoryCd=" + categoryCd
		+ "&bbsThreadCd=" + this.bbsThreadCd
		+ "&npFlg=n"
		+ "&te-uniquekey=" + teUniquekey;
	}
	/**
	 * 前
	 * @author shimajiri;2010/05/31
	 * @return
	 * @throws IOException
	 */
	public String getGoPrivHref() throws IOException{
		// セッションID取得
		String sessionid = this.request.getRequestedSessionId();

		long teUniquekey = Long.parseLong(GrDate.getSysDateTimeStr("yyyyMMddHHmmssSSS"));
		long categoryCd = this.bbsCategoryCd;

		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb056/hmmb05602.html;jsessionid=" + sessionid 
		+ "?sessionCompanyCd=" + this.getHansokuUserDto().getCompanyCd()
		+ "&bbsCategoryCd=" + categoryCd
		+ "&bbsThreadCd=" + this.bbsThreadCd
		+ "&npFlg=p"
		+ "&te-uniquekey=" + teUniquekey;
	}

	/*- ボタンの表示変更		------------------------------*/
	/**
	 * お気に入りボタンの表示
	 * @author shimajiri;2010/06/02
	 * @return
	 */
	public String getdoFavoriteThreadValue(){
		String res = null;
		if(this.bbsFavoriteBtnFlg){
			res = "お気に入りに登録";
		}else{
			res = "お気に入りから削除";
		}
		return res;
	}
}
