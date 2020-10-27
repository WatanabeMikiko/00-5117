/**
 * 
 */
package jp.co.groony.hm.web.hmmb.hmmb056;

import java.io.IOException;

import jp.co.groony.hm.dto.BbsWriteDataDto;
import jp.co.groony.util.GrDate;

/**
 * @author shimajiri;2010/05/28
 *
 */
public class Hmmb05603Page extends Hmmb056Page {

	/*---------------------------------------*/
	/*-メンバ変数							-*/
	/*---------------------------------------*/
	/**
	 * 販促ユーザ名
	 * @author shimajiri;2010/05/28
	 */
	public String haUserName;

	/**
	 * 書き込み内容
	 * @author shimajiri;2010/05/28
	 */
	public String bbsWriteText;
	
	/*---------------------------------------*/
	/*-画面遷移用							-*/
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
	 * 書き込みコード
	 * @author shimajiri;2010/05/28
	 */
	public long bbsWriteDataCd;
	
	/**
	 * 販促ユーザID
	 * @author shimajiri;2010/05/28
	 */
	public String haUserId;
	
	/**
	 * 画像更新チェック
	 * @author shimajiri;2010/06/02
	 */
	public boolean updBbsImg;
	
	/**
	 * 画像削除チェック
	 * @author shimajiri;2010/06/02
	 */
	public boolean delBbsImg;
	
	/**
	 * 削除チェック表示フラグ
	 * @author shimajiri;2010/06/02
	 */
	public boolean delImgFlg;
	/*---------------------------------------*/
	/*-定数									-*/
	/*---------------------------------------*/
	/**
	 * 画面ロジック
	 * @author shimajiri;2010/05/26
	 */
	public Hmmb05603Logic hmmb05603Logic;
	/*---------------------------------------*/
	/*-メソッド								-*/
	/*---------------------------------------*/
	/**
	 * 初期処理
	 * @author shimajiri;2010/05/28
	 * @return
	 */
	public Class initialize() {
		return null;
	}

	/**
	 * 描画前処理
	 * @author shimajiri;2010/05/28
	 * @return
	 */
	public Class prerender() {
		this.haUserName = this.getHansokuUserDto().getHaUserName();
		BbsWriteDataDto dto = 
			this.hmmb05603Logic.getWriteData(this.getHansokuUserDto().getCompanyCd(), this.bbsCategoryCd, this.bbsThreadCd, this.bbsWriteDataCd);
		this.bbsWriteText = dto.getBbsWriteText();
		if(dto.getBbsUploadImgPath() != null){
			this.delImgFlg = true;
		}else{
			this.delImgFlg = false;
		}
		return null;
	}
	
	/**
	 * 投稿削除
	 * @author shimajiri;2010/05/28
	 * @return
	 */
	public Class doDelete() {
		this.hmmb05603Logic.delBbsWriteData(this.getHansokuUserDto().getCompanyCd(), this.bbsCategoryCd, this.bbsThreadCd, this.bbsWriteDataCd);
		this.bbsWriteText = null;
		return Hmmb05602Page.class;
	}
	
	/**
	 * 投稿更新
	 * @author shimajiri;2010/05/28
	 * @return
	 */
	public Class doUpdate() {
		this.hmmb05603Logic.updBbsWriteData(this.getHansokuUserDto().getCompanyCd(), this.bbsCategoryCd, this.bbsThreadCd, this.bbsWriteDataCd, this.bbsWriteText,this.delBbsImg);
		this.bbsWriteText = null;
		Class resClass = Hmmb05602Page.class;
		if(this.updBbsImg){
			resClass = Hmmb05604Page.class;
		}
		if(this.delBbsImg){
			resClass = Hmmb05602Page.class;
		}
		return resClass;
	}
	
	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/*-Link変更		------------------------------*/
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
		
		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb056/hmmb05602.html;jsessionid=" + sessionid 
		+ "?sessionCompanyCd=" + this.getHansokuUserDto().getCompanyCd()
		+ "&te-uniquekey=" + teUniquekey;
		
	}

}
