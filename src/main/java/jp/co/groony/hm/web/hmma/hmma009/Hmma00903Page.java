/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma009;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.DmSenderDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;

/**
 * @author T.Anzawa
 *
 */
public class Hmma00903Page extends Hmma009Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
	/**
	 * メルマガ情報（更新用）
	 */
	@PageScope
	public DmSenderDto dmsDtoForUpd;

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
	@Length(maximum=100, target="doUpdate")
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
	@Length(maximum=100, target="doUpdate")
	public String dmsBusyo;
	/**
	 * 部課
	 */
	@PageScope
	@Length(maximum=100, target="doUpdate")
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
	@Length(maximum=100, target="doUpdate")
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
	@Length(maximum=30, target="doUpdate")
	@RegularExpression(messageId="Eapp0020",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU, target="doUpdate")
	public String dmsPostNo1;
//	/**
//	 * 郵便番号２
//	 */
//	@PageScope
//	@Length(maximum=4, target="doUpdate")
//	@RegularExpression(messageId="Eapp0020",pattern = "[0-9]+" , target="doUpdate")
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
	@Length(maximum=50, target="doUpdate")
	public String dmsAddress1;
	/**
	 * 住所２
	 */
	@PageScope
	@Length(maximum=50, target="doUpdate")
	public String dmsAddress2;
	/**
	 * 住所３
	 */
	@PageScope
	@Length(maximum=50, target="doUpdate")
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
	@Length(maximum=30, target="doUpdate")
	@RegularExpression(messageId="Eapp0007",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target="doUpdate")
	public String dmsTel1;
//	/**
//	 * 電話番号２
//	 */
//	@PageScope
//	@Length(maximum=4, target="doUpdate")
//	@RegularExpression(messageId="Eapp0007",pattern = "[0-9]+" , target="doUpdate")
//	public String dmsTel2;
//	/**
//	 * 電話番号３
//	 */
//	@PageScope
//	@Length(maximum=4, target="doUpdate")
//	@RegularExpression(messageId="Eapp0007",pattern = "[0-9]+" , target="doUpdate")
//	public String dmsTel3;


/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 都道府県（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> dmsAddcdItems;

	/**
	 * 登録日付
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日 HH時mm分ss秒")
	public Timestamp regDate;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * DM差出人番号
	 */
	@PageScope
	public Integer dmsNo;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00903Logic hmma00903Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma009_hmma00903";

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

		//画面入力パラメータチェック
		if(null == this.dmsDtoForUpd) throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		//都道府県リスト（プルダウン）の設定
		this.dmsAddcdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);

		//画面情報の初期設定
		if(this.dmsNo == null){
			this.setInitPageInfo();
		}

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
	 * メルマガテンプレートの更新
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schDmsCoName,schDmsName,schDmsBusyo,schDmsBuka,pageNum00900,sortType00900,pageLimit00900")
	public Class doUpdate()
	throws SRuntimeException, IOException {

		//更新
		this.hmma00903Logic.doUpdate(this);

		return Hmma00900Page.class;
	}

	/**
	 * メルマガテンプレートの削除
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class doDelete() {

		//削除
		this.hmma00903Logic.deleteById(this);

		//一覧画面に遷移
		return Hmma00900Page.class;
	}

	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schDmsCoName,schDmsName,schDmsBusyo,schDmsBuka,pageNum00900,sortType00900,pageLimit00900")
	public Class doHmma00700() {

		//一覧画面に遷移
		return Hmma00900Page.class;
	}

	/**
	 * 画面情報の初期設定
	 */
	private void setInitPageInfo(){

		//画面情報の初期設定
		//差出人番号
		this.dmsNo = this.dmsDtoForUpd.getDmsNo();
    	//会社名表示フラグ
    	this.dmsCoNameFlg = this.dmsDtoForUpd.isDmsCoNameFlg();
    	//会社名
    	this.dmsCoName = this.dmsDtoForUpd.getDmsCoName();
    	//部署・部課名表示フラグ
    	this.dmsBusyoFlg = this.dmsDtoForUpd.isDmsBusyoFlg();
    	//部署
    	this.dmsBusyo = this.dmsDtoForUpd.getDmsBusyo();
    	//部課
    	this.dmsBuka = this.dmsDtoForUpd.getDmsBuka();
    	//名前表示フラグ
    	this.dmsNameFlg = this.dmsDtoForUpd.isDmsNameFlg();
    	//名前
    	this.dmsName = this.dmsDtoForUpd.getDmsName();
    	//住所表示フラグ
    	this.dmsAddressFlg = this.dmsDtoForUpd.isDmsAddressFlg();
    	//郵便番号
    	this.dmsPostNo1 = this.dmsDtoForUpd.getDmsPostNo1();
//    	this.dmsPostNo2 = this.dmsDtoForUpd.getDmsPostNo2();
    	//都道府県
    	this.dmsAddCd = this.dmsDtoForUpd.getDmsAddCd();
    	//住所１
    	this.dmsAddress1 = this.dmsDtoForUpd.getDmsAddress1();
    	//住所２
    	this.dmsAddress2 = this.dmsDtoForUpd.getDmsAddress2();
    	//住所３
    	this.dmsAddress3 = this.dmsDtoForUpd.getDmsAddress3();
    	//電話番号表示フラグ
    	this.dmsTelFlg = this.dmsDtoForUpd.isDmsTelFlg();
    	//電話番号
    	this.dmsTel1 = this.dmsDtoForUpd.getDmsTel1();
//    	this.dmsTel2 = this.dmsDtoForUpd.getDmsTel2();
//    	this.dmsTel3 = this.dmsDtoForUpd.getDmsTel3();

		this.regDate = this.dmsDtoForUpd.getRegDate();

	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

}
