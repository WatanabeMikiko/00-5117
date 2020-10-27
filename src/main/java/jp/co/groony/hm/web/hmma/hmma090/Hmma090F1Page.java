/**
 * @author y.tamura;2014/08/06
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.TabletTermDto;
import jp.co.groony.hm.web.hmma.logic.KarteLogic;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 端末設定
 * @author y.tamura
 *
 */
public class Hmma090F1Page extends Hmma090Page {

	/**
	 * 画面ロジック
	 */
	public transient Hmma090F1Logic hmma090F1Logic;

	/**
	 * 電子カルテ用共通ロジック
	 */
	public transient KarteLogic karteLogic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090F1";

	/**
	 * 端末リスト(変更・表示用)
	 */
	@SubapplicationScope
	public List<TabletTermDto> tabletTermNewItems;

	/**
	 * 端末Index
	 */
	public int tabletTermNewIndex;

	/**
	 * 端末Id
	 */
	@PageScope
	@Required(target = "doUpdate")
	public String modelName;

	/**
	 * 端末名
	 */
	@Required(target = "doUpdate")
	@Length(maximum = 30, target = "doUpdate")
	public String termName;

	/**
	 * 端末上限数
	 */
	@SubapplicationScope
	public Integer ptAllCnt;

	/**
	 * 端末合計台数
	 */
	@SubapplicationScope
	public Integer termCnt;

	/**
	 * 店舗名
	 */
	@SubapplicationScope
	public String ofName;

	/**
	 * 更新用端末ID
	 */
	@PageScope
	public String tabSerialIdPara;

	/**
	 * 端末バージョン
	 */
	@PageScope
	public String termVersion;

	/**
	 * アプリインストール用QRコード
	 */
	@PageScope
	public String tabletQrUrl;

	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/
	/**
	 * 選択店舗
	 */
	@SubapplicationScope
	public Integer selectOffice;

	/**
	 * 端末リスト(変更前)
	 */
	@PageScope
	public List<TabletTermDto> tabletTermList;

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/**
	 * 端末名(登録用)
	 */
	@PageScope
	@Required(target = "doInsert")
	@Length(maximum = 30, target = "doInsert")
	public String termNameIns;

	/**
	 * 端末ID(登録用)
	 */
	@PageScope
	@Required(target = "doInsert")
	public String tabSerialNoIns;

	/**
	 * 予約対応可能人数リスト(select用データ)
	 */
	@PageScope
	public List<HashMap<String, String>> appTypeItems;

	/**
	 * 端末ID
	 */
	public String tabTermId;

	/**
	 * アプリ種別
	 */
	public Integer appType;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class<?> initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() throws IOException {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		// 違うリストがほしいため、別々で取得
		// （いっぺんに取得すると同じリストと判断されてしまう?）
		// 画面保持
		this.tabletTermList = this.hmma090F1Logic.getTabletTermList(this.getHansokuUserDto().getCompanyCd(),
				this.selectOffice);
		// 編集用
		this.tabletTermNewItems = this.hmma090F1Logic.getTabletTermList(this.getHansokuUserDto().getCompanyCd(),
				this.selectOffice);

		// アプリ種別リスト
		for(TabletTermDto dto : this.tabletTermNewItems) {
			List<HashMap<String, String>> huListItems = this.createListBoxData();
			dto.setAppTypeItems(huListItems);
		}

		// 上限数
		this.ptAllCnt = this.karteLogic.getLimit(this.getHansokuUserDto().getCompanyCd(), this.selectOffice);

		// 現在数
		this.termCnt = this.tabletTermNewItems.size();

		return null;
	}

	/**
	 * 削除
	 * @return
	 */
	public Class<?> doDelete() {
		Integer index = this.tabletTermNewIndex;
		Long tabSerialNo = this.tabletTermNewItems.get(index).getTabTermId();

		int cnt = this.hmma090F1Logic.delPosTerm(tabSerialNo);
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage("Iapp0001", olist.toArray());
		return null;
	}

	/**
	 * 登録
	 * @return
	 */
	public Class<?> doInsert() {
		this.hmma090F1Logic.insPosTerm(this);
		return null;
	}

	/**
	 * 更新
	 * @return
	 */
	public Class<?> doUpdate() {
		int cnt = this.hmma090F1Logic.updTabletTerm(this.tabletTermList,
				this.tabletTermNewItems, this.getHansokuUserDto().getHaUserId());
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage("Iapp0002", olist.toArray());
		return null;
	}

	/**
	 * 予約対応可能人数リスト(select用データ)作成
	 * @return 予約対応可能人数リスト
	 */
	private List<HashMap<String, String>> createListBoxData() {

		List<HashMap<String, String>> tmpListBoxItems = new ArrayList<HashMap<String, String>>();

		HashMap<String, String> hashMap = new HashMap<String, String>();
		hashMap.put("label", "");
		hashMap.put("value", "0");
		tmpListBoxItems.add(hashMap);

		hashMap = new HashMap<String, String>();
		hashMap.put("label", "理容室／美容室");
		hashMap.put("value", "1");
		tmpListBoxItems.add(hashMap);

		hashMap = new HashMap<String, String>();
		hashMap.put("label", "エステティックサロン");
		hashMap.put("value", "2");
		tmpListBoxItems.add(hashMap);

		hashMap = new HashMap<String, String>();
		hashMap.put("label", "整体・整骨");
		hashMap.put("value", "3");
		tmpListBoxItems.add(hashMap);

		hashMap = new HashMap<String, String>();
		hashMap.put("label", "リラクゼーション");
		hashMap.put("value", "4");
		tmpListBoxItems.add(hashMap);

		return tmpListBoxItems;
	}

	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout() {

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ					　　*/
	/*----------------------------------------------*/
	/**
	 * Itemsの削除ボタンのonclickイベント
	 * @return
	 */
	public String getposTermDelLinkOnclick() {
		return "linkPosTermDelRow('" + this.tabletTermNewIndex + "');";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getSgrowStyleClass() {

		String ret = "";

		//奇数行
		if ((this.tabletTermNewIndex + 1) % 2 == 0)
			ret += HmConst.CLASS_TABLE_ALT;

		return ret;
	}

	/**
	 * 登録ボタンのOnclickの設定
	 * @return
	 */
	public String getinsBtnOnclick() {
		return "linkSubmit('doInsert');";
	}

	/**
	 * 戻るボタンフラグ
	 * @return
	 */
	public String getbackBtnOnclick() {
		if (this.isbackBtnFlg) {
			return "linkSubmit('doHmma09000')";
		}
		return "linkSubmit('doHmma090F0')";
	}

	/**
	 * QRコードURL
	 * @return
	 */
	public String getTabletQrUrlSrc() {

		return this.tabletQrUrl;
	}

	/**
	 * 端末上限数超えているか
	 *
	 * @return
	 */
	public boolean getLimitTermCount() {
		// 端末台数の上限
		if (this.tabletTermNewItems != null && this.tabletTermNewItems.size() < this.ptAllCnt) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 端末上限数超えているか
	 *
	 * @return
	 */
	public boolean getShowInsert() {
		return !getLimitTermCount();
	}
}
