/**
 *
 */
package jp.co.groony.hm.web.hmmn.hmmn003;

import java.io.File;
import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * 担当営業新規登録
 * @author matuda
 *
 */
public class Hmmn00301Page extends Hmmn003Page{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 担当営業名
	 */
	@PageScope
	@Required(target="doOnceInsert")
	@Length(maximum=200, target="doOnceInsert")
	@RegularExpression( messageId="Eapp0009",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doOnceInsert")
	public String taName;
	/**
	 * 役割
	 */
	@PageScope
	@Required(target="doOnceInsert")
	public String taRole;
	/**
	 * 担当営業コード(ログインＩＤ)
	 */
	@PageScope
	@Required(target="doOnceInsert")
	@Length(maximum=30, target="doOnceInsert")
	@RegularExpression( messageId="Eapp0005",pattern = "[0-9a-zA-Z]+(-[0-9a-zA-Z]+)*", target="doOnceInsert")
	public String taEigyoCd;
	/**
	 * パスワード
	 */
	@PageScope
	@Required(target="doOnceInsert")
	@Length(maximum=30, target="doOnceInsert")
	@RegularExpression( messageId="Eapp0006",pattern = "[0-9a-zA-Z]+(-[0-9a-zA-Z]+)*", target="doOnceInsert")
	public String taPass;
	/**
	 * メールアドレス
	 */
	@PageScope
	@Email(target="doOnceInsert", pattern=HmConst.EMAIL_VALIDATOR_PATTERN)
	@Length(maximum=100, target="doOnceInsert")
	public String taMail;
	/**
	 * 電話番号1
	 */
	@PageScope
	@Length(maximum=30, target="doOnceInsert")
	@RegularExpression(messageId="Eapp0007",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU  , target="doOnceInsert")
	public String taTel1;
//	/**
//	 * 電話番号2
//	 */
//	@PageScope
//	@Length(maximum=4, target="doOnceInsert")
//	@RegularExpression(messageId="Eapp0007",pattern = "[0-9]+" , target="doOnceInsert")
//	public String taTel2;
//	/**
//	 * 電話番号3
//	 */
//	@PageScope
//	@Length(maximum=4, target="doOnceInsert")
//	@RegularExpression(messageId="Eapp0007",pattern = "[0-9]+" , target="doOnceInsert")
//	public String taTel3;
	/**
	 * 携帯番号1
	 */
	@PageScope
	@Length(maximum=30, target="doOnceInsert")
	@RegularExpression(messageId="Eapp0008",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU  , target="doOnceInsert")
	public String taMTel1;
//	/**
//	 * 携帯番号2
//	 */
//	@PageScope
//	@Length(maximum=4, target="doOnceInsert")
//	@RegularExpression(messageId="Eapp0008",pattern = "[0-9]+" , target="doOnceInsert")
//	public String taMTel2;
//	/**
//	 * 携帯番号3
//	 */
//	@PageScope
//	@Length(maximum=4, target="doOnceInsert")
//	@RegularExpression(messageId="Eapp0008",pattern = "[0-9]+" , target="doOnceInsert")
//	public String taMTel3;
	/**
	 * 郵便番号1
	 */
	@SubapplicationScope
	@Length(maximum=30, target="doOnceInsert")
	@RegularExpression(messageId="Eapp0020",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU  , target="doOnceInsert")
	public String taPostNo1;
//	/**
//	 * 郵便番号2
//	 */
//	@SubapplicationScope
//	@Length(maximum=4, target="doOnceInsert")
//	@RegularExpression(messageId="Eapp0020",pattern = "[0-9]+" , target="doOnceInsert")
//	public String taPostNo2;
	/**
	 * 都道府県コード
	 */
	@SubapplicationScope
	public String taAddCd;
	/**
	 * 住所1(市町村)
	 */
	@SubapplicationScope
	@Length(maximum=50, target="doOnceInsert")
	@RegularExpression( messageId="Eapp0010",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doOnceInsert")
	public String taAddress1;
	/**
	 * 住所2(区番地建物)
	 */
	@SubapplicationScope
	@Length(maximum=50, target="doOnceInsert")
	@RegularExpression( messageId="Eapp0010",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doOnceInsert")
	public String taAddress2;
	/**
	 * 住所3(予備)
	 */
	@SubapplicationScope
	@Length(maximum=50, target="doOnceInsert")
	@RegularExpression( messageId="Eapp0010",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doOnceInsert")
	public String taAddress3;
	/**
	 * 添付画像
	 */
	@PageScope
	public UploadedFile uploadedFile;
	/**
	 * メール受信区分
	 */
	@PageScope
	public int[] taMailKbn;
	/**
	 * 備考
	 */
	@PageScope
	@Length(maximum=2000, target="doOnceInsert")
	public String taBikou;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 役割リスト
	 */
	@PageScope
	public List<FormListDto> taRoleItems;
	/**
	 * メール受信リスト
	 */
	@PageScope
	public List<FormListDto> taMailKbnItems;
	/**
	 * 都道府県リスト
	 */
	@PageScope
	public List taAddCdItems;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmmn00301Logic hmmn00301Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class initialize() {

		//都道府県リストを取得
		this.taAddCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);
		//役割（担当者役割）リストの設定
		this.taRoleItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_TANTOU_ROLE_KBN);
		//メール受信（担当営業受信メール区分）リストの設定
		this.taMailKbnItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_TANTOU_EIGYOU_MAIL_KBN);

		return null;
	}


	/**
	 * @return
	 */
	public Class prerender() {

		//レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 郵便番号から住所を設定
	 */
	public void doSetAddressByZipCode() {

		String[] address = GrStr.getaddressByZipCode(this.taPostNo1);
		if (address != null) {
    		//都道府県
			this.taAddCd = this.hmCommonLogic.getAreaCode(address[0]);
    		//市・区
    		this.taAddress1 = address[1] + address[2];
		} else {
			this.taAddCd = null;
    		this.taAddress1 = null;
    		if (!GrStr.isBlank(this.taPostNo1)) {
    			throw new SRuntimeException("Eapp0047");
    		}
		}
	}

	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_003)
	public Class doHmmn00300() {

		//一覧画面に遷移
		return Hmmn00300Page.class;
	}


	/**
	 * 担当営業登録トランザクション
	 * @return
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class doOnceInsert()
	throws SRuntimeException, IOException {

		//データチェック
		this.hmmn00301Logic.validateData(this);

		//登録
		this.hmmn00301Logic.doInsert(this);

		//ファイルアップロード
		if(null != this.uploadedFile){
			//アップロードパス生成
			String wFilePath =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.TANTOU_EIGYOU_FOLDER__NAME + File.separator +
				this.taEigyoCd + File.separator +
				HmConst.IMAGE_FOLDER__NAME + File.separator +
				GrFile.getFileName(this.uploadedFile.getName());
			//アップロード
			this.hmCommonLogic.uploadFile(this.uploadedFile, wFilePath);
		}

		//一覧画面に遷移
		return Hmmn00300Page.class;
	}

	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMN_LAYOUT_HTML;
	}

}
