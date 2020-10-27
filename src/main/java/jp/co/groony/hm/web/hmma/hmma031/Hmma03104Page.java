/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma031;

import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.MerchantTypeDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 小口精算-取引先名メンテ画面pageクラス
 * 
 * @author S.Kubota
 * 
 */
public class Hmma03104Page extends Hmma031Page {

	/*----------------------------------------------*/
	/* 画面入力項目                                 */
	/*----------------------------------------------*/
	/**
	 * 順序（追加用）
	 */
	@Required(target = "doInsert")
	@NumberLength(integralMax = 9, target = "doInsert")
	@LongRange(minimum = 1, target = "doInsert")
	@PageScope
	public Integer dispOrderForIns;

	/**
	 * 取引先名（追加用）
	 */
	@Required(target = "doInsert")
	@Length(maximum = 30, target = "doInsert")
	@RegularExpression(messageId = "Wapp0008", pattern = "[^｡-ﾟ]*", target = "doInsert")
	@PageScope
	public String merchantNameForIns;

	/**
	 * 取引先名リストインデックス→hidden
	 */
	@PageScope
	public int merchantTypeDtoIndex;

	/**
	 * 取引先名リスト項目（取引先コード）→Serial(自動付与値)
	 */
	@PageScope
	public Integer merchantTypeCd;

	/**
	 * 取引先名リスト項目（順序）
	 */
	@Required(target = "doUpdate")
	@NumberLength(integralMax = 9, target = "doUpdate")
	@LongRange(minimum = 1, target = "doUpdate")
	@PageScope
	public Integer dispOrder;

	/**
	 * 取引先名リスト項目（取引先名）
	 */
	@Required(target = "doUpdate")
	@Length(maximum = 30, target = "doUpdate")
	@RegularExpression(messageId = "Wapp0008", pattern = "[^｡-ﾟ]*", target = "doUpdate")
	@PageScope
	public String merchantName;

	/**
	 * 取引先名リスト
	 */
	@PageScope
	public List<MerchantTypeDto> merchantTypeDtoItems;

	/**
	 * 保存ボタンの表示
	 */
	@PageScope
	public boolean saveDispFlg;

	/*----------------------------------------------*/
	/* 画面表示項目                                 */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面保持項目                                 */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面制御項目                                 */
	/*----------------------------------------------*/

	/**
	 * 出納管理編集権限フラグ
	 */
	@PageScope
	public boolean authCashbookEdit;

	/*----------------------------------------------*/
	/* メンバ変数                                   */
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma03104Logic hmma03104Logic;

	/*----------------------------------------------*/
	/* メソッド                                     */
	/*----------------------------------------------*/
	/**
	 * 画面初期処理
	 * 
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		this.isHaveAuthority();

		// 所属店舗グループ設定
		this.syozokuTenpoGroupName = this.hmma03104Logic.getTenpoGroupName(
				this.getHansokuUserDto().getTenpoGroupNo());

		return null;
	}

	/**
	 * 画面表示前処理
	 * 
	 * @return
	 */
	public Class<?> prerender() {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		// 権限設定
		this.setAuthority();

		// 取引先名リストの取得
		this.merchantTypeDtoItems = this.hmma03104Logic.getMerchantTypeDtoList(
				this.getHansokuUserDto().getCompanyCd());

		// 取引先名リストが存在する場合のみ保存ボタンを表示する。且つ、出納管理編集権限がある場合
		this.saveDispFlg = false;
		if (this.merchantTypeDtoItems != null
				&& this.merchantTypeDtoItems.size() > 0
				&& this.authCashbookEdit) {
			this.saveDispFlg = true;
		}

		return null;
	}

	/**
	 * 新しく取引先名を追加ボタン押下処理
	 */
	public Class<?> doInsert() {

		// 登録
		this.hmma03104Logic.insertMerchantType(this);

		// 入力領域のクリア
		initInputField();

		return null;
	}

	/**
	 * 保存ボタン押下処理(更新)
	 * 
	 * @return
	 */
	public Class<?> doUpdate() {
		// 仕分け項目リストの再取得(更新前)
		List<MerchantTypeDto> tempMerchantTypeDtoItems
				= this.hmma03104Logic.getMerchantTypeDtoList(this.getHansokuUserDto().getCompanyCd());

		// 画面表示と突合せを行い、変更されている場合のみ更新
		for (MerchantTypeDto merchantTypeDto : this.merchantTypeDtoItems) {

			// 同一エントリを検索する
			for (MerchantTypeDto tempMerchantTypeDto : tempMerchantTypeDtoItems) {
				if (merchantTypeDto.getCompanyCd().equals(tempMerchantTypeDto.getCompanyCd())
						&& merchantTypeDto.getMerchantTypeCd().equals(tempMerchantTypeDto.getMerchantTypeCd())) {

					// 変更されている場合更新する
					if (!(merchantTypeDto.getMerchantName().equals(tempMerchantTypeDto.getMerchantName())
							&& merchantTypeDto.getDispOrder().equals(tempMerchantTypeDto.getDispOrder())
							&& merchantTypeDto.getRegUser().equals(tempMerchantTypeDto.getRegUser())
							&& merchantTypeDto.getRegDate().equals(tempMerchantTypeDto.getRegDate())
							&& merchantTypeDto.getUpdUser().equals(tempMerchantTypeDto.getUpdUser())
							&& merchantTypeDto.getUpdDate().equals(tempMerchantTypeDto.getUpdDate()))) {

						// 更新
						this.hmma03104Logic.updateMerchantType(
								merchantTypeDto, this.getHansokuUserDto().getHaUserId());
					}
					break;
				}
			}
		}

		// 更新メッセージ設定
		FacesMessageUtil.addInfoMessage("Iapp1312");

		return null;
	}

	/**
	 * 削除ボタン押下処理
	 * 
	 * @return
	 */
	public Class<?> doDelete() {

		// 削除
		this.hmma03104Logic.deleteMerchantType(
				this.merchantTypeDtoItems.get(this.merchantTypeDtoIndex));

		return null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority() {
		//出納管理編集権限取得
		this.authCashbookEdit = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_CASHBOOK, HmConst.FUNC_CD_CASHBOOK_EDIT);
	}

	/*----------------------------------------------*/
	/* ページ遷移メソッド                           */
	/*----------------------------------------------*/

	@Override
	public Class<?> doHmma03100() {

		// 入力領域のクリア
		initInputField();

		return super.doHmma03100();
	}

	@Override
	public Class<?> doHmma03102() {

		// 入力領域のクリア
		initInputField();

		return super.doHmma03102();
	}

	@Override
	public Class<?> doHmma03103() {

		// 入力領域のクリア
		initInputField();

		return super.doHmma03103();
	}

	@Override
	public Class<?> doHmma03105() {

		// 入力領域のクリア
		initInputField();

		return super.doHmma03105();
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ                       */
	/*----------------------------------------------*/

	/**
	 * Itemsの削除ボタンのonclickイベント
	 * 
	 * @return
	 */
	public String getMerchantTypeDelLinkOnclick() {
		return "linkMerchantTypeDelRow('" + this.merchantTypeDtoIndex + "');";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * 
	 * @return　cssのクラス名
	 */
	public String getSgrowStyleClass() {
		String ret = HmConst.CLASS_CELL_RIGHT;

		// 奇数行
		if ((merchantTypeDtoIndex + 1) % 2 == 0) {

			ret += HmConst.CLASS_TABLE_ALT;
		}

		return ret;
	}

	/*----------------------------------------------*/
	/* プロパティ                                   */
	/*----------------------------------------------*/

	/**
	 * HMMA用のレイアウトHTML指定
	 * 
	 * @return
	 */
	public String getLayout() {
		return HmConst.HMMA_LAYOUT_HTML;
	}

	/*----------------------------------------------*/
	/* privateメソッド                              */
	/*----------------------------------------------*/

	/**
	 * 入力領域のクリアメソッド
	 */
	private void initInputField() {

		// 順序
		this.dispOrderForIns = null;
		// 取引先名
		this.merchantNameForIns = null;
	}
}
