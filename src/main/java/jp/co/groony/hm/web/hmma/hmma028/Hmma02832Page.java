package jp.co.groony.hm.web.hmma.hmma028;

import javax.faces.context.FacesContext;

import jp.co.groony.hm.HmDynamicResponse;

import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * 概要書面・契約書PDF
 * @author shirokawa
 */
public class Hmma02832Page extends Hmma028Page {

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 出力するPDFの区分
	 */
	@PageScope
	public String pdfKbn;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma028_hmma02832";

	/**
	 * 画面ロジック
	 */
	public transient Hmma02832Logic hmma02832Logic;

	/**
	 * 出力するPDFの区分（概要書面）
	 */
	public static final String PDF_KBN_OUTLINE = "1";
	/**
	 * 出力するPDFの区分（契約書）
	 */
	public static final String PDF_KBN_CLAUSE = "2";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto,PAGE_ID, PAGE_ID)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		HmDynamicResponse hmDynamicResponse = new HmDynamicResponse();
		hmDynamicResponse.setHmProp( this.hmProp );
		hmDynamicResponse.setRequest( this.request );
		hmDynamicResponse.setResponse( this.response );

		if(this.officeCd == null || this.termId == null || this.reservationCd == null || !(this.pdfKbn.equals(PDF_KBN_OUTLINE) || this.pdfKbn.equals(PDF_KBN_CLAUSE)) ){
			throw new Exception("パラメータ不正");
		}

		String dataPath = this.hmma02832Logic.createPdf(this.getHansokuUserDto().getCompanyCd(), this.officeCd, this.termId, this.reservationCd, this.pdfKbn);

		if(dataPath != null){
			hmDynamicResponse.outPdfData( dataPath );
		}

		// レスポンス出力が完了したことを通知する
		final FacesContext context = FacesContext.getCurrentInstance();
		context.responseComplete();

		return null;
	}

}
