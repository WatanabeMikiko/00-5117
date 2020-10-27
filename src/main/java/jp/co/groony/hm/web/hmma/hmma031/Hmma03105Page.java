/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma031;

import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.RemarksTypeDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 小口精算-摘要項目メンテ画面pageクラス
 * 
 * @author S.Kubota
 * 
 */
public class Hmma03105Page extends Hmma031Page {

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
	 * 摘要項目（追加用）
	 */
	@Required(target = "doInsert")
	@Length(maximum = 30, target = "doInsert")
	@RegularExpression(messageId = "Wapp0008", pattern = "[^｡-ﾟ]*", target = "doInsert")
	@PageScope
	public String remarksNameForIns;

	/**
	 * 摘要項目リストインデックス→hidden
	 */
	@PageScope
	public int remarksTypeDtoIndex;

	/**
	 * 摘要項目リスト項目（摘要項目コード）→Serial(自動付与値)
	 */
	@PageScope
	public Integer remarksTypeCd;

	/**
	 * 摘要項目リスト項目（順序）
	 */
	@Required(target = "doUpdate")
	@NumberLength(integralMax = 9, target = "doUpdate")
	@LongRange(minimum = 1, target = "doUpdate")
	@PageScope
	public Integer dispOrder;

	/**
	 * 摘要項目リスト項目（摘要項目）
	 */
	@Required(target = "doUpdate")
	@Length(maximum = 30, target = "doUpdate")
	@RegularExpression(messageId = "Wapp0008", pattern = "[^｡-ﾟ]*", target = "doUpdate")
	@PageScope
	public String remarksName;

	/**
	 * 摘要項目リスト
	 */
	@PageScope
	public List<RemarksTypeDto> remarksTypeDtoItems;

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
	public transient Hmma03105Logic hmma03105Logic;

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
		this.syozokuTenpoGroupName = this.hmma03105Logic.getTenpoGroupName(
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

		// 摘要項目リストの取得
		this.remarksTypeDtoItems = this.hmma03105Logic.getRemarksTypeDtoList(
				this.getHansokuUserDto().getCompanyCd());

		// 摘要項目リストが存在する場合のみ保存ボタンを表示する。且つ、出納管理編集権限がある場合
		this.saveDispFlg = false;
		if (this.remarksTypeDtoItems != null
				&& this.remarksTypeDtoItems.size() > 0
				&& this.authCashbookEdit) {
			this.saveDispFlg = true;
		}

		return null;
	}

	/**
	 * 新しく摘要項目を追加ボタン押下処理
	 */
	public Class<?> doInsert() {

		// 登録
		this.hmma03105Logic.insertRemarksType(this);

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
		List<RemarksTypeDto> tempRemarksTypeDtoItems
				= this.hmma03105Logic.getRemarksTypeDtoList(this.getHansokuUserDto().getCompanyCd());

		// 画面表示と突合せを行い、変更されている場合のみ更新
		for (RemarksTypeDto remarksTypeDto : this.remarksTypeDtoItems) {

			// 同一エントリを検索する
			for (RemarksTypeDto tempRemarksTypeDto : tempRemarksTypeDtoItems) {

				if (remarksTypeDto.getCompanyCd().equals(tempRemarksTypeDto.getCompanyCd())
						&& remarksTypeDto.getRemarksTypeCd().equals(tempRemarksTypeDto.getRemarksTypeCd())) {

					// 変更されている場合更新する
					if (!(remarksTypeDto.getRemarksName().equals(tempRemarksTypeDto.getRemarksName())
							&& remarksTypeDto.getDispOrder().equals(tempRemarksTypeDto.getDispOrder())
							&& remarksTypeDto.getRegUser().equals(tempRemarksTypeDto.getRegUser())
							&& remarksTypeDto.getRegDate().equals(tempRemarksTypeDto.getRegDate())
							&& remarksTypeDto.getUpdUser().equals(tempRemarksTypeDto.getUpdUser())
							&& remarksTypeDto.getUpdDate().equals(tempRemarksTypeDto.getUpdDate()))) {

						// 更新
						this.hmma03105Logic.updateRemarksType(
								remarksTypeDto, this.getHansokuUserDto().getHaUserId());
					}
					break;
				}
			}
		}

		// 更新メッセージ設定
		FacesMessageUtil.addInfoMessage("Iapp1313");

		return null;

	}

	/**
	 * 削除ボタン押下処理
	 * 
	 * @return
	 */
	public Class<?> doDelete() {

		// 削除
		this.hmma03105Logic.deleteRemarksType(
				this.remarksTypeDtoItems.get(this.remarksTypeDtoIndex));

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
	public Class<?> doHmma03104() {

		// 入力領域のクリア
		initInputField();

		return super.doHmma03104();
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ                       */
	/*----------------------------------------------*/

	/**
	 * Itemsの削除ボタンのonclickイベント
	 * 
	 * @return
	 */
	public String getRemarksTypeDelLinkOnclick() {
		return "linkRemarksTypeDelRow('" + this.remarksTypeDtoIndex + "');";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * 
	 * @return　cssのクラス名
	 */
	public String getSgrowStyleClass() {
		String ret = HmConst.CLASS_CELL_RIGHT;

		// 奇数行
		if ((remarksTypeDtoIndex + 1) % 2 == 0) {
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
		// 摘要項目
		this.remarksNameForIns = null;
	}
}
