/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuKanriGroupDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 顧客グループ修正
 * @author kakuta
 *
 */
public class Hmma01782Page extends Hmma017Page {

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma017_hmma01782";

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01782Logic hmma01782Logic;

/*----------------------------------------------*/
/* 入力項目										*/
/*----------------------------------------------*/
	/**
	 * 顧客グループ名称
	 */
	@PageScope
	@Required(target="doUpdate")
	@Length(maximum=100, target="doUpdate")
	public String kokyakuGroupName;

	/**
	 * 並び順
	 */
	@PageScope
	@NumberConverter(pattern="0", target="doUpdate")
	@Length(maximum=3, target="doUpdate")
	public Integer dspOrder;

	/**
	 * ECサイトから登録された顧客の所属グループ
	 */
	@PageScope
	public boolean ecNewKokyakuAttacheFlg;

/*----------------------------------------------*/
/* 保持・画面制御項目							*/
/*----------------------------------------------*/

	/**
	 * 一覧から選択されたグループ情報の番号
	 */
	@SubapplicationScope
	public Integer selKokyakuGroupCode;

	/**
	 * 一覧から選択されたグループ情報
	 */
	@PageScope
	public KokyakuKanriGroupDto kokyakuKanriGroupDto;

	/**
	 * POSを使用しているかどうかフラグ
	 */
	@PageScope
	public boolean doPosUseFlg;

	/**
	 * ECサイトの契約有無
	 */
	@PageScope
	public boolean itemAble;
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//権限設定
		this.setAuthority();

		// メールグループ情報取得
		this.getKokyakuKanriGroupInfo();

		// POSを契約しているかどうか
		this.doPosUseFlg = this.hmma01782Logic.isPosUse(this.hansokuUserDto.getCompanyCd());

		//ECサイトの契約有無
		this.itemAble = this.hmma01782Logic.isItemAble(this.hansokuUserDto.getCompanyCd());

        //顧客の一括操作、インポート、エクスポート機能の表示切替フラグ
        this.customersDataImportEnableFlg = this.isCustomersDataImportEnable();

        //他社レセコン連携の有無
        this.outsideRezeptCd = this.getOutsideRezeptCd();
        if (!GrStr.isBlank(this.outsideRezeptCd)) {
        	this.outsideRezeptLinkFlg = true;
        }

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 顧客グループ情報取得
	 * @return
	 */
	private void getKokyakuKanriGroupInfo() {

		this.kokyakuKanriGroupDto = this.hmma01782Logic.getKokyakuKanriGroupInfo( this.selKokyakuGroupCode );
		this.kokyakuGroupName = this.kokyakuKanriGroupDto.getKokyakuGroupName();
		this.dspOrder = this.kokyakuKanriGroupDto.getDspOrder();
		this.ecNewKokyakuAttacheFlg = this.kokyakuKanriGroupDto.isEcNewKokyakuAttacheFlg();
	}

	/**
	 * 顧客グループ更新
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_017)
	public Class doUpdate() {

		//ECサイトから登録された顧客の所属グループフラグがtrueならば、他顧客グループのフラグをfalseにする
		if (this.ecNewKokyakuAttacheFlg) {
			this.hmma01782Logic.allFalseEcNewKokyakuAttacheFlg(this.hansokuUserDto.getCompanyCd());
		}

		// 更新
		kokyakuKanriGroupDto.setKokyakuGroupName( this.kokyakuGroupName );
		kokyakuKanriGroupDto.setDspOrder( this.dspOrder );
		kokyakuKanriGroupDto.setUpdUser( this.hansokuUserDto.getHaUserId() );
		kokyakuKanriGroupDto.setEcNewKokyakuAttacheFlg(this.ecNewKokyakuAttacheFlg);
		this.hmma01782Logic.updateKokyakuKanriGroup( this.kokyakuKanriGroupDto );

		// テンプレ一覧画面に遷移
		return Hmma01780Page.class;
	}

/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/
	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}
}
