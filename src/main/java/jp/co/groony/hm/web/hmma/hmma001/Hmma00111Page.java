/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma001;

import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * ユーザ一覧
 * @author ootsubo
 *
 */
public class Hmma00111Page extends Hmma001Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	/**
	 * パスワード有効日数
	 */
	@PageScope
	@RegularExpression( messageId="Wapp0010",pattern = "[0-9]+", target="doUpdPassValid")
	public String passValidDays;
	/**
	 * パスワード有効期限区分
	 */
	@PageScope
	@Required
	public String passValidPeriodKbn;
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00111Logic hmma00111Logic;
	

	/**
	 * パスワード有効期限区分リスト
	 */
	@PageScope
	public List<FormListDto> passValidPeriodKbnItems;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 * @throws Exception 
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//パスワード有効期限区分リストの設定
		this.passValidPeriodKbnItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_PASSVALID_KBN);
		
		//パスワード有効期限情報の設定
		CompanyDto coDto = this.hmma00111Logic.selCompanyById(this.hansokuUserDto.getCompanyCd());
		this.passValidPeriodKbn = coDto.getCoPassvalidPeriodKbn();
		if(!GrStr.isBlank(coDto.getCoPassvalidDays())){
			this.passValidDays = coDto.getCoPassvalidDays();
		}else{
			this.passValidDays = null;
		}
		
		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		// レイアウト情報設定
		this.setInfoForLayout();
		
		return null;
	}
	

	/**
	 * パスワード有効期限の設定ボタン処理
	 *
	 */
	public Class doUpdPassValid(){
		
		//入力チェック
		if(HmConst.PV_PERIODKBN_WARN.equals(this.passValidPeriodKbn) || HmConst.PV_PERIODKBN_ENFORCE.equals(this.passValidPeriodKbn)){
			if(null == this.passValidDays){
				//パスワード有効日数未設定
	    		this.facesMessageHelper.addWarnMessage("includeChildBody:hmma00100Form:passValidDays", "Wapp1012");
	    		return null;	//バリデーションに引っかかったのでリターン
			}
		}else if(HmConst.PV_PERIODKBN_NO.equals(this.passValidPeriodKbn)){
			this.passValidDays = null;
		}
		
		//会社テーブルのパスワード有効期限区分、パスワード有効日数を更新する。
		this.hmma00111Logic.updPassValid(this.getHansokuUserDto(), this.passValidPeriodKbn, this.passValidDays);
		
		FacesMessageUtil.addInfoMessage("Iapp1012");
		
		return null;
	}
	
/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/	
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMA_LAYOUT_HTML;
	}
	
}
