/**
 * 
 */
package jp.co.groony.hm.web.hmmb.hmmb056;

import java.io.File;
import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.util.GrDate;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 投稿画像表示 - モバイル
 * @author shimajiri;2010/05/28
 *
 */
public class Hmmb05605Page extends Hmmb056Page{

	/*---------------------------------------*/
	/*-メンバ変数							-*/
	/*---------------------------------------*/
	/**
	 * カテゴリーコード
	 * @author shimajiri;2010/05/28
	 */
	public long bbsCategoryCd;

	/**
	 * 掲示板コード
	 * @author shimajiri;2010/05/28
	 */
	public long bbsThreadCd;

	/**
	 * 投稿コード
	 * @author shimajiri;2010/05/28
	 */
	public long bbsWriteDataCd;
	
	/**
	 * 投稿ユーザId
	 * @author shimajiri;2010/06/02
	 */
	public String haUserId;
	
	/**
	 * 表示開始投稿番号
	 * @author shimajiri;2010/06/02
	 */
	@SubapplicationScope
	public Integer startNum;

	/*---------------------------------------*/
	/*-画像関係変数							-*/
	/*---------------------------------------*/
	/**
	 * 画像パス
	 * @author shimajiri;2010/05/28
	 */
	@PageScope
	public String bbsImgPath;

	/**
	 * 
	 * @author shimajiri;2010/05/28
	 */
	public String bbsWriteDispImg;

	/*---------------------------------------*/
	/*-定数									-*/
	/*---------------------------------------*/
	/**
	 * 画面ロジック
	 * @author shimajiri;2010/05/28
	 */
	public Hmmb05605Logic hmmb05605Logic; 
	
	/*---------------------------------------*/
	/*-メソッド								-*/
	/*---------------------------------------*/
	/**
	 * 初期処理
	 * @author shimajiri;2010/05/28
	 * @return
	 */
	public Class initialize() {
		// フォルダパス
		String strVar = 
			this.hmmb05605Logic.bbsUploodFileName(this.getHansokuUserDto().getCompanyCd(), this.bbsCategoryCd, this.bbsThreadCd, this.bbsWriteDataCd);
		String val = strVar.replace(".", "/").split("/")[1];
		if (val.compareToIgnoreCase("jpg") == 0
				|| val.compareToIgnoreCase("jpeg") == 0
				|| val.compareToIgnoreCase("gif") == 0
				|| val.compareToIgnoreCase("png") == 0)  {

			this.bbsImgPath = 
				File.separator +
				HmConst.COMPANY_FOLDER_NAME + 
				File.separator +
				this.getHansokuUserDto().getCompanyCd() + 
				File.separator +
				HmConst.USER_FOLDER_NAME + 
				File.separator +
				this.haUserId + 
				File.separator +
				HmConst.BBS_DATA_TEMP_FOLDER_NAME +
				File.separator +
				this.bbsCategoryCd + 
				File.separator +
				this.bbsThreadCd + 
				File.separator + strVar;
		}	
		return null;
	}

	/**
	 * 描画前処理
	 * @author shimajiri;2010/05/28
	 * @return
	 */
	public Class prerender() {
		return null;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/*-グラフ隠し	--------------------------------*/
	/**
	 * グラフのURLを隠すダイナミックプロパティ
	 * @author shimajiri;2010/05/28
	 * @return
	 */
	public String getgraphImgPathSrc() {

		return "hmmb05699.html?printType=" + HmConst.PRINT_TYPE_BINARY + "&dataPath=" + this.bbsImgPath;
	}
	/*-Link変更		--------------------------------*/
	/**
	 * メインメニュー
	 * @author shimajiri:2010/05/28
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
	 * 投稿内容一覧表示
	 * @author shimajiri;2010/05/28
	 * @return
	 * @throws IOException
	 */
	public String getgoHmmb05602Href()throws IOException{
		// セッションID取得
		String sessionid = this.request.getRequestedSessionId();

		long teUniquekey = Long.parseLong(GrDate.getSysDateTimeStr("yyyyMMddHHmmssSSS"));
		// 掲示板スレッドコード
		long threadCd = this.bbsThreadCd;
		long categoryCd = this.bbsCategoryCd;
		
		return 
		this.hmCommonLogic.getViewUrl() 
		+ "hmmb/hmmb056/hmmb05602.html;jsessionid=" + sessionid 
		+ "?sessionCompanyCd=" + this.getHansokuUserDto().getCompanyCd()
		+ "&bbsThreadCd=" + threadCd
		+ "&bbsCategoryCd=" + categoryCd
		+ "&startNum=" + this.startNum
		+ "&te-uniquekey=" + teUniquekey;
	}
	
	
}
