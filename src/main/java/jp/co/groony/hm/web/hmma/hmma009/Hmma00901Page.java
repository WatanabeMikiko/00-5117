/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma009;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;

/**
 * DM差出人の登録
 * @author ikemoto
 *
 */
public class Hmma00901Page extends Hmma009Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 会社名表示フラグ
	 */
	@PageScope
	public boolean dmsCoNameFlg;
	/**
	 * 会社名
	 */
	@PageScope
	@Length(maximum=100, target="doInsert")
	public String dmsCoName;

	/**
	 * 部署・部課名表示フラグ
	 */
	@PageScope
	public boolean dmsBusyoFlg;
	/**
	 * 部署
	 */
	@PageScope
	@Length(maximum=100, target="doInsert")
	public String dmsBusyo;
	/**
	 * 部課
	 */
	@PageScope
	@Length(maximum=100, target="doInsert")
	public String dmsBuka;

	/**
	 * 名前表示フラグ
	 */
	@PageScope
	public boolean dmsNameFlg;
	/**
	 * 名前
	 */
	@PageScope
	@Length(maximum=100, target="doInsert")
	public String dmsName;

	/**
	 * 住所表示フラグ
	 */
	@PageScope
	public boolean dmsAddressFlg;
	/**
	 * 郵便番号１
	 */
	@PageScope
	@Length(maximum=30, target="doInsert")
	@RegularExpression(messageId="Eapp0020",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU, target="doInsert")
	public String dmsPostNo1;
//	/**
//	 * 郵便番号２
//	 */
//	@PageScope
//	@Length(maximum=4, target="doInsert")
//	@RegularExpression(messageId="Eapp0020",pattern = "[0-9]+" , target="doInsert")
//	public String dmsPostNo2;

	/**
	 * 都道府県コード
	 */
	@PageScope
	public String dmsAddCd;

	/**
	 * 住所１
	 */
	@PageScope
	@Length(maximum=50, target="doInsert")
	public String dmsAddress1;
	/**
	 * 住所２
	 */
	@PageScope
	@Length(maximum=50, target="doInsert")
	public String dmsAddress2;
	/**
	 * 住所３
	 */
	@PageScope
	@Length(maximum=50, target="doInsert")
	public String dmsAddress3;

	/**
	 * 電話番号表示フラグ
	 */
	@PageScope
	public boolean dmsTelFlg;
	/**
	 * 電話番号１
	 */
	@PageScope
	@Length(maximum=30, target="doInsert")
	@RegularExpression(messageId="Eapp0007",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU, target="doInsert")
	public String dmsTel1;
//	/**
//	 * 電話番号２
//	 */
//	@PageScope
//	@Length(maximum=4, target="doInsert")
//	@RegularExpression(messageId="Eapp0007",pattern = "[0-9]+" , target="doInsert")
//	public String dmsTel2;
//	/**
//	 * 電話番号３
//	 */
//	@PageScope
//	@Length(maximum=4, target="doInsert")
//	@RegularExpression(messageId="Eapp0007",pattern = "[0-9]+" , target="doInsert")
//	public String dmsTel3;


/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 都道府県（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> dmsAddcdItems;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * DM差出人一覧項目（DM差出人コード）
	 */
	@SubapplicationScope
	public Integer dmsNo;
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00901Logic hmma00901Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma009_hmma00901";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//都道府県リスト（プルダウン）の設定
		this.dmsAddcdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);

		//初期値
    	//会社名表示フラグ
    	dmsCoNameFlg = true;
    	//部署・部課名表示フラグ
    	dmsBusyoFlg = true;
    	//名前表示フラグ
    	dmsNameFlg = true;
    	//住所表示フラグ
    	dmsAddressFlg = true;
    	//電話番号表示フラグ
    	dmsTelFlg = true;

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//権限設定
		this.setAuthority(PAGE_ID);

		return null;
	}

	/**
	 * 郵便番号から住所を設定
	 */
	public void doSetAddressByZipCode() {

		String[] address = GrStr.getaddressByZipCode(this.dmsPostNo1);
		if (address != null) {
    		//都道府県
			this.dmsAddCd = this.hmmaCommonLogic.hmCommonLogic.getAreaCode(address[0]);
    		//市・区
    		this.dmsAddress1 = address[1] + address[2];
		} else {
			this.dmsAddCd = null;
    		this.dmsAddress1 = null;
    		if (!GrStr.isBlank(this.dmsPostNo1)) {
    			throw new SRuntimeException("Eapp0047");
    		}
		}
	}

	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="dmsNo,schDmsCoName,schDmsName,schDmsBusyo,schDmsBuka,pageNum00900,sortType00900,pageLimit00900")
	public Class doHmma00900() {

		//一覧画面に遷移
		return Hmma00900Page.class;
	}

	/**
	 * DM差出人登録トランザクション
	 * @return
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class doInsert()
	throws SRuntimeException, IOException {

		//登録
		this.hmma00901Logic.doInsert(this);

		//一覧画面に遷移
		return Hmma00900Page.class;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

}
