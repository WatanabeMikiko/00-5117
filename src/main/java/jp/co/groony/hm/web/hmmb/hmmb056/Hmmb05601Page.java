/**
 * 
 */
package jp.co.groony.hm.web.hmmb.hmmb056;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.dto.BbsFavoriteThreadDto;
import jp.co.groony.hm.dto.BbsThreadDto;
import jp.co.groony.util.GrDate;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * スレッド作成
 * @author shimajiri;2010/05/26
 *
 */
public class Hmmb05601Page extends Hmmb056Page{

	/*---------------------------------------*/
	/*-メンバ変数							-*/
	/*---------------------------------------*/
	/**
	 * 販促ユーザ名
	 * @author shimajiri;2010/05/26
	 */
	@PageScope
	public String haUserName;

	/**
	 * 販促ユーザId
	 * @author shimajiri;2010/05/26
	 */
	@PageScope
	public String haUserId;
	
	/**
	 * 掲示板カテゴリー名
	 * @author shimajiri;2010/05/27
	 */
	public String categoryName;
	
	/**
	 * 掲示板名
	 * @author shimajiri;2010/05/26
	 */
	@Required(target="doExecute")
	public String bbsThreadNameInput;

	/**
	 * 掲示板投稿本文
	 * @author shimajiri;2010/05/26
	 */
	public String bbsWriteText;
//
//	/**
//	 * 投稿画像パス
//	 * @author shimajiri;2010/05/26
//	 */
//	public UploadedFile attachFileHtmlImg;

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
	 * 新着投稿掲示板名
	 * @author shimajiri;2010/05/26
	 */
	public String bbsThreadName;

	/**
	 * 新着投稿掲示板投稿件数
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
	 * お気に入り掲示板名
	 * @author shimajiri;2010/05/26
	 */
	public String bbsFavoriteThreadName;

	/**
	 * お気に入り掲示板投稿件数
	 * @author shimajiri;2010/05/26
	 */
	public Integer bbsThreadNumber;
	/*---------------------------------------*/
	/*-画面遷移用							-*/
	/*---------------------------------------*/
	/**
	 * 最大スレッドコード
	 * @author shimajiri;2010/05/27
	 */
	public long maxThreadCd;
	/**
	 * 掲示板カテゴリー
	 * @author shimajiri;2010/05/26
	 */
	@SubapplicationScope
	public long bbsCategoryCd;
	
	/**
	 * 掲示板コード
	 * @author shimajiri;2010/05/26
	 */
	@SubapplicationScope
	public long bbsThreadCd;
	/*---------------------------------------*/
	/*-定数									-*/
	/*---------------------------------------*/
	/**
	 * 画面ロジック
	 * @author shimajiri;2010/05/26
	 */
	public Hmmb05601Logic hmmb05601Logic;
	/*---------------------------------------*/
	/*-メソッド								-*/
	/*---------------------------------------*/
	/**
	 * @author shimajiri;2010/05/26
	 * @return
	 */
	public Class initialize() {
		this.haUserId = this.getHansokuUserDto().getHaUserId();
		this.haUserName = this.getHansokuUserDto().getHaUserName();
		this.maxThreadCd = 
			this.hmmb05601Logic.bbsThreadDao.selectMaxNo(this.getHansokuUserDto().getCompanyCd(), this.bbsCategoryCd);
		
		return null;
	}

	/**
	 * @author shimajiri;2010/05/26
	 * @return
	 */
	public Class prerender() {
		// 新着投稿掲示板取得
		this.bbsNewWriteItems = this.hmmb05601Logic.getNewThreadList(this.getHansokuUserDto().getCompanyCd(),this.bbsCategoryCd);
		// お気に入り掲示板取得
		this.bbsFavoriteThreadItems = this.hmmb05601Logic.getFavoriteList(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(),this.bbsCategoryCd);

		return null;
	}
	
	/**
	 * 作成ボタン
	 * @author shimajiri;2010/05/26
	 * @return
	 */
	public Class doExecute() {
		// 掲示板登録 
		long bbsThreadCd = this.hmmb05601Logic.insBbsThread(this);
		// 掲示板内容登録
		this.hmmb05601Logic.insBbsWriteData(this, bbsThreadCd);
		this.bbsThreadNameInput = null;
		this.bbsWriteText = null;
		
		this.bbsThreadCd = bbsThreadCd;
		return Hmmb05604Page.class;
	}
	
//	/**
//	 * 掲示板画像アップロード
//	 * @return
//	 */
//	public void doAddAttachImage() throws Exception {
//		String imageTmpFolder = null;
//		//ファイルアップロード
//		if(null != this.attachFileHtmlImg){
//			imageTmpFolder = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + 
//			File.separator +
//			HmConst.COMPANY_FOLDER_NAME + 
//			File.separator +
//			this.getHansokuUserDto().getCompanyCd() + 
//			File.separator +
//			HmConst.USER_FOLDER_NAME + 
//			File.separator +
//			this.getHansokuUserDto().getHaUserId() +
//			File.separator +
//			HmConst.BBS_DATA_TEMP_FOLDER_NAME +
//			File.separator +
//			this.bbsCategoryCd +
//			File.separator +
//			this.bbsThreadCd;						
//			
//			//ファイル名
//			String upfn = "fn" + GrStr.getRandomStr() + "image." + GrFile.getExtention(this.attachFileHtmlImg.getName());
//			//アップロードパス生成
//			String wFilePath = this.hmmb05601Logic.getUpLoadImgDeskPath(imageTmpFolder, upfn);
//			//アップロード
//			this.hmCommonLogic.uploadFile(this.attachFileHtmlImg, wFilePath);
//			// DBに入れるのはファイル名だけ
//			this.imagePath = upfn;
//
//		}		
//
//		this.attachFileHtmlImg = null;
//	}		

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
	 * メインメニュー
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
}
