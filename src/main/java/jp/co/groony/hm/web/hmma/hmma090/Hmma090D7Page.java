package jp.co.groony.hm.web.hmma.hmma090;

import java.sql.Timestamp;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CardBrandInfoDto;
import jp.co.groony.hm.dto.CreditCardReaderTypeDto;
import jp.co.groony.util.GrDate;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * クレジットカードリーダー　設定
 * @author T.Kitagawa
 */
public class Hmma090D7Page extends Hmma090Page {

/*-----------------------------------------------*/
/*-画面入力項目									-*/
/*-----------------------------------------------*/


/*-----------------------------------------------*/
/*-画面表示項目									-*/
/*-----------------------------------------------*/

	/** クレジットカードリーダー種類コード */
	@PageScope
	public Integer creditCardReaderTypeCd;

	/** クレジットカードリーダー種類コード */
	@PageScope
	public Integer creditCardReaderTypeCdIndex;

	/** クレジットカードリーダーのリスト */
	@PageScope
	public Map<String, Integer> creditCardReaderTypeCdItems;

	/** クレジットカードリーダー種類のリスト */
	@PageScope
	public List<CreditCardReaderTypeDto> creditCardReaderTypeDtoItems;

	@PageScope
	public Map<Integer, Integer> beforeSettings;

	@PageScope
	public Integer creditCardReaderTypeDtoIndex;

	/** 店舗名 */
	@PageScope
	public String ofName;

	/** クレジットカード決済可能なブランドの集合 */
	private static final Set<String> CARD_BRAND_SET;

/*-----------------------------------------------*/
/*-画面メンバ									-*/
/*-----------------------------------------------*/
	/**
	 * 画面ID
	 * 権限判定で使用。
	 * 当画面の利用権限はクレジットカード決済設定画面の利用権限と同一とする。
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090D1";

	/**
	 * 画面ロジック
	 */
	public  Hmma090D7Logic hmma090D7Logic;

/*-----------------------------------------------*/
/*-メソッド										-*/
/*-----------------------------------------------*/

	static {
		SortedSet<String> tmp = new TreeSet<String>();
		tmp.add(HmConst.HCD_VISA_CARD_COUNT);
		tmp.add(HmConst.HCD_MASTER_CARD_COUNT);
		tmp.add(HmConst.HCD_JCB_CARD_COUNT);
		tmp.add(HmConst.HCD_AMERICANEXP_CARD_COUNT);
		tmp.add(HmConst.HCD_DINERSCLUB_CARD_COUNT);
		CARD_BRAND_SET = Collections.unmodifiableSortedSet(tmp);
	}

	/**
	 * 初期処理
	 * @return
	 */
	public Class<?> initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)) throw new Exception(this.labelHelper.getLabelValue("E0000002"));

		// 店舗登録なしの時対応
		if (!this.isTenpo()) throw new SRuntimeException("Wapp0015");

		//所属店舗グループ設定
		this.syozokuTenpoGroupName = this.hmma090D7Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		// 汎用マスタに登録済みのクレジットカードリーダーを全件取得する
		this.creditCardReaderTypeCdItems = this.hmma090D7Logic.selectCreditCardReader();

		// ログインユーザーに操作可能な店舗のクレジットカードリーダー種類を取得する
		this.creditCardReaderTypeDtoItems = this.hmma090D7Logic.select(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId());

		// 設定変更前の状態を保存する
		this.beforeSettings = new HashMap<Integer, Integer>();
		for (CreditCardReaderTypeDto dto : this.creditCardReaderTypeDtoItems) this.beforeSettings.put(dto.getOfficeCd(), dto.getCreditCardReaderTypeCd());

		return null;
	}

	/**
	 * 更新
	 * @return
	 */
	public Class<?> doUpdate() {
		// クレジットカードリーダーの設定内容によりクレジットカード決済の設定を連動させる
		boolean isShowMessage1991 = false;
		boolean isShowMessage1922 = false;
		boolean isShowMessage1923 = false;

		Integer companyCd = this.getHansokuUserDto().getCompanyCd();
		String  updUser   = this.getHansokuUserDto().getHaUserId();

		for (CreditCardReaderTypeDto dto : creditCardReaderTypeDtoItems) {
			List<CardBrandInfoDto> brandList = this.hmma090D7Logic.selectCardBrandInfo(companyCd, dto.getOfficeCd());
			if (brandList == null || brandList.size() == 0) {
				dto.setCreditCardReaderTypeCd(0);
				isShowMessage1923 = true;
			}

			Integer beforeSetting = this.beforeSettings.get(dto.getOfficeCd());
			if (!dto.getCreditCardReaderTypeCd().equals(beforeSetting)) {
				this.hmma090D7Logic.update(dto, updUser);
				isShowMessage1991 = true;
			}

			if (brandList != null && brandList.size() > 0) {
				boolean isUpdate;

				if (dto.getCreditCardReaderTypeCd() == 0) {
					// クレジットカードリーダーを使用しない場合は、１件でもクレジット決済を行う設定がされていれば更新対象とする
					isUpdate = false;
					for (CardBrandInfoDto brand : brandList) isUpdate |= CARD_BRAND_SET.contains(brand.getCardBrand()) && HmConst.CARD_SETTLEMENT_KBN_USE.equals(brand.getCardSettlementKbn());
				} else {
					// クレジットカードリーダーを使用する場合は、全件クレジット決済を行なわない設定がされていれば更新対象とする
					isUpdate = true;
					for (CardBrandInfoDto brand : brandList) isUpdate &= CARD_BRAND_SET.contains(brand.getCardBrand()) && HmConst.CARD_SETTLEMENT_KBN_UNUSE.equals(brand.getCardSettlementKbn());
				}

				if (isUpdate) {
					String cardSettlementKbn = (dto.getCreditCardReaderTypeCd() == 0) ? HmConst.CARD_SETTLEMENT_KBN_UNUSE : HmConst.CARD_SETTLEMENT_KBN_USE;
					Timestamp updDate = GrDate.getSysTimestamp();
					for (CardBrandInfoDto brand : brandList) {
						if (!CARD_BRAND_SET.contains(brand.getCardBrand())) continue;
						brand.setCardSettlementKbn(cardSettlementKbn);
						brand.setUpdUser(updUser);
						brand.setUpdDate(updDate);
						this.hmma090D7Logic.updateCardBrandInfo(brand);
					}
				}
				isShowMessage1922 |= isUpdate;
			}
		}

		if (isShowMessage1991) FacesMessageUtil.addInfoMessage("Iapp1991"); // [使用するクレジットカードリーダーを保存しました。]
		if (isShowMessage1922) FacesMessageUtil.addWarnMessage("Wapp1922"); // [クレジットカード決済の設定を変更しました。「クレジットカード決済」タブの設定内容を必ずご確認ください。]
		if (isShowMessage1923) {
			// ログインユーザーの所属店舗を検索
			String TenpoGroupKbn = this.hmma090D7Logic.getTenpoGroupKbn(companyCd, updUser);
			String message = (HmConst.TENPO_GROUP_KBN_ONE.equals(TenpoGroupKbn)) ? "Wapp1923" : "Wapp1924";
			FacesMessageUtil.addWarnMessage(message); // [クレジットカード決済の設定がありません。「クレジットカード決済」タブで利用するクレジットカードの情報を登録してください。]
		}

		// 設定変更前の状態を保存する
		this.beforeSettings = new HashMap<Integer, Integer>();
		for (CreditCardReaderTypeDto dto : this.creditCardReaderTypeDtoItems) this.beforeSettings.put(dto.getOfficeCd(), dto.getCreditCardReaderTypeCd());

		return null;
	}

	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout() {return HmConst.HMMA_LAYOUT_HTML;}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/**
	 * 色変え
	 */
	public String getCreditCardReaderRowStyleClass() {return (this.creditCardReaderTypeDtoIndex % 2 == 0) ? HmConst.CLASS_TABLE_ALT : "";}
}
