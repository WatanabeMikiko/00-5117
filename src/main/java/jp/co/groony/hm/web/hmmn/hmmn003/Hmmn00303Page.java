/**
 *
 */
package jp.co.groony.hm.web.hmmn.hmmn003;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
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
 * 担当営業編集
 * @author matuda
 *
 */
public class Hmmn00303Page extends Hmmn003Page{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 担当営業名
	 */
	@PageScope
	@Required(target="doOnceUpdate")
	@Length(maximum=200, target="doOnceUpdate")
	@RegularExpression( messageId="Eapp0009",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doOnceUpdate")
	public String taName;
	/**
	 * 担当営業名（更新前）
	 */
	@PageScope
	public String taNameOld;
	/**
	 * 役割
	 */
	@PageScope
	@Required(target="doOnceUpdate")
	public String taRole;
	/**
	 * 担当営業コード(ログインＩＤ)
	 */
	@SubapplicationScope
	@Required(target="doOnceUpdate")
	@Length(maximum=30, target="doOnceUpdate")
	@RegularExpression( messageId="Eapp0005",pattern = "[0-9a-zA-Z]+(-[0-9a-zA-Z]+)*", target="doOnceUpdate")
	public String taEigyoCd;
	/**
	 * 担当営業コード（更新前）
	 */
	@PageScope
	public String taEigyoCdOld;
	/**
	 * パスワード
	 */
	@PageScope
	@Required(target="doOnceUpdate")
	@Length(maximum=30, target="doOnceUpdate")
	@RegularExpression( messageId="Eapp0006",pattern = "[0-9a-zA-Z]+(-[0-9a-zA-Z]+)*", target="doOnceUpdate")
	public String taPass;
	/**
	 * メールアドレス
	 */
	@PageScope
	@Email(target="doOnceUpdate", pattern=HmConst.EMAIL_VALIDATOR_PATTERN)
	@Length(maximum=100, target="doOnceUpdate")
	public String taMail;
	/**
	 * 電話番号1
	 */
	@PageScope
	@Length(maximum=30, target="doOnceUpdate")
	@RegularExpression(messageId="Eapp0007",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU  , target="doOnceUpdate")
	public String taTel1;
//	/**
//	 * 電話番号2
//	 */
//	@PageScope
//	@Length(maximum=4, target="doOnceUpdate")
//	@RegularExpression(messageId="Eapp0007",pattern = "[0-9]+" , target="doOnceUpdate")
//	public String taTel2;
//	/**
//	 * 電話番号3
//	 */
//	@PageScope
//	@Length(maximum=4, target="doOnceUpdate")
//	@RegularExpression(messageId="Eapp0007",pattern = "[0-9]+" , target="doOnceUpdate")
//	public String taTel3;
	/**
	 * 携帯番号1
	 */
	@PageScope
	@Length(maximum=30, target="doOnceUpdate")
	@RegularExpression(messageId="Eapp0008",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU  , target="doOnceUpdate")
	public String taMTel1;
//	/**
//	 * 携帯番号2
//	 */
//	@PageScope
//	@Length(maximum=4, target="doOnceUpdate")
//	@RegularExpression(messageId="Eapp0008",pattern = "[0-9]+" , target="doOnceUpdate")
//	public String taMTel2;
//	/**
//	 * 携帯番号3
//	 */
//	@PageScope
//	@Length(maximum=4, target="doOnceUpdate")
//	@RegularExpression(messageId="Eapp0008",pattern = "[0-9]+" , target="doOnceUpdate")
//	public String taMTel3;
	/**
	 * 郵便番号1
	 */
	@SubapplicationScope
	@Length(maximum=30, target="doOnceUpdate")
	@RegularExpression(messageId="Eapp0020",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU  , target="doOnceUpdate")
	public String taPostNo1;
//	/**
//	 * 郵便番号2
//	 */
//	@SubapplicationScope
//	@Length(maximum=4, target="doOnceUpdate")
//	@RegularExpression(messageId="Eapp0020",pattern = "[0-9]+" , target="doOnceUpdate")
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
	@Length(maximum=50, target="doOnceUpdate")
	@RegularExpression( messageId="Eapp0010",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doOnceUpdate")
	public String taAddress1;
	/**
	 * 住所2(区番地建物)
	 */
	@SubapplicationScope
	@Length(maximum=50, target="doOnceUpdate")
	@RegularExpression( messageId="Eapp0010",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doOnceUpdate")
	public String taAddress2;
	/**
	 * 住所3(予備)
	 */
	@SubapplicationScope
	@Length(maximum=50, target="doOnceUpdate")
	@RegularExpression( messageId="Eapp0010",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doOnceUpdate")
	public String taAddress3;
	/**
	 * 添付画像
	 */
	@PageScope
	public UploadedFile uploadedFile;
	/**
	 * 画像削除チェック
	 */
	@PageScope
	public boolean delOption;
	/**
	 * メール受信区分
	 */
	@PageScope
	public int[] taMailKbn;
	/**
	 * 備考
	 */
	@PageScope
	@Length(maximum=2000, target="doOnceUpdate")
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
	 * 担当営業画像URL
	 */
	@PageScope
	public String imageUrl;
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
	/**
	 * 登録日付
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日 HH時mm分ss秒")
	public Timestamp regDate;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 画像ファイル
	 */
	@PageScope
	public String taImage;
	/**
	 * 登録ユーザ
	 */
	@PageScope
	public String regUser;
	/**
	 * 更新ユーザ
	 */
	@PageScope
	public String updUser;
	/**
	 * 更新日付
	 */
	@PageScope
	public Timestamp updDate;
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 画像の有無
	 */
	@PageScope
	public boolean imageFlg;
	/**
	 * 削除表示
	 */
	@PageScope
	public boolean delDispFlg;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmmn00303Logic hmmn00303Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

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
	 * @return
	 */
	public Class initialize() throws Exception{

		//都道府県リストを取得
		this.taAddCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);
		//画面入力パラメータチェック
		if(null == this.taEigyoCd) throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		//役割（担当者役割）リストの設定
		this.taRoleItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_TANTOU_ROLE_KBN);
		//メール受信（担当営業受信メール区分）リストの設定
		this.taMailKbnItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_TANTOU_EIGYOU_MAIL_KBN);
		//メール受信選択取得
		this.taMailKbn = this.hmmn00303Logic.getTaMailKbn(this);

		return null;
	}


	/**
	 * @return
	 */
	public Class prerender() {

		//担当営業名（更新前）を設定
		this.taNameOld = this.taName;
		//担当営業コード（更新前）
		this.taEigyoCdOld = this.taEigyoCd;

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
	 * 担当営業更新トランザクション
	 * @return
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_003 + ",taEigyoCd")
	public Class doOnceUpdate()
	throws SRuntimeException, IOException {

		//データチェック
		this.hmmn00303Logic.validateData(this);

		//更新
		this.hmmn00303Logic.doUpdate(this);

		//ファイル削除(ファイル変更もしくは削除チェックの場合)
		if( null != this.uploadedFile && this.imageFlg || this.delOption ){
			String delFilePath =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.TANTOU_EIGYOU_FOLDER__NAME + File.separator +
				this.taEigyoCd + File.separator +
				HmConst.IMAGE_FOLDER__NAME + File.separator +
				this.taImage;
				//フォルダー削除(hm_data/manager/担当営業コード/画像)
				GrFile.del(delFilePath);
		}

		//ファイルアップロード(ファイル指定で削除チェック無い場合)
		if(null != this.uploadedFile && !this.delOption ){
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
		return Hmmn00302Page.class;
	}

	/**
	 * 担当営業の削除
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_003)
	public Class doOnceDelete()
	throws Exception{

		//削除
		this.hmmn00303Logic.deleteById(this);

		//一覧画面に遷移
		return Hmmn00300Page.class;
	}

	/**
	 * 画像URL[ダイナミックプロパティ]
	 * @return
	 */
	public String getImageUrlHref(){
		return this.imageUrl;
	}

	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMN_LAYOUT_HTML;
	}

	/**
     * ダイナミックプロパティdoOnceDelete
     * @return
     */
    public boolean getDoOnceDeleteDisabled() {

    	if(this.delDispFlg){
    		 return false;
    	}else{
    		 return true;
    	}

    }
}
