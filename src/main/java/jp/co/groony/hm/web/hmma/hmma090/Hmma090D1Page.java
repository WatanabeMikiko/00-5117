package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CardBrandDto;
import jp.co.groony.hm.dto.CardBrandInfoDto;
import jp.co.groony.hm.dto.CardTypeDto;
import jp.co.groony.hm.dto.CreditCardReaderTypeDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.util.GrDate;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * クレジットカード決済　設定
 * @author T.Ohuchi
 */
public class Hmma090D1Page extends Hmma090Page{

	/**
	 * カード区分（その他:0　クレジット:1　電子マネー等:2
	 */
    public static final String CARD_USEKBN_01 = "1";

/*-----------------------------------------------*/
/*-画面入力項目									-*/
/*-----------------------------------------------*/

	/**
	 * 選択肢
	 */
	@PageScope
	public List<FormListDto> tenpoGroupItems;
	/**
	 * 店舗コード
	 */
	@PageScope
	public Integer tenpoGroup;

	/**
	 * 所属店舗
	 */
	@PageScope
	public String tenpoGroupName;

	/**
	 * クレジットカード決済区分 利用する/利用しない（追加用）
	 */
	@PageScope
	public boolean cardBrandKbn;

	/**
	 * 契約端末番号（追加用）
	 */
	@Required(target="doInsert")
	@Length(minimum = 1, maximum = 10, target="doInsert")
	@PageScope
	public String crTermIdForIns;

	/**
	 * カード区分（追加用）
	 */
	@Required(target="doInsert")
	@PageScope
	public String cardKbnForIns;

	/**
	 * ブランド選択（追加用）
	 * カード種類リストインデックス
	 */
	@PageScope
	public Integer insCardBrandDtoIndex;
	/**
	 * ブランド選択（追加用）
	 * カード種類リスト
	 */
	@PageScope
	public List<CardBrandDto> insCardBrandDtoItems;

	/**
	 * ブランド選択（一覧用）
	 * カード種類リストインデックス
	 */
	@PageScope
	public Integer cardBrandDtoIndex;
	/**
	 * ブランド選択（一覧用）
	 * カード種類リスト
	 */
	@PageScope
	public List<CardBrandDto> cardBrandDtoItems;

	/**
	 * ブランド（追加用）
	 */
	@Required(target="doInsert")
	@PageScope
	public String cardBrandForIns;

	/**
	 * ブランド チェック
	 */
	public boolean setBrandChk;


	/**
	 * カード種類リストインデックス
	 */
	@PageScope
	public int cardTypeDtoIndex;
	/**
	 * カード種類リスト項目（カード種類コード）
	 */
	@Required(target="doInsert")
	@PageScope
	public Integer cardTypeCd;

	/**
	 * カード種類リスト項目（カード区分）
	 */
	@Required(target="doInsert")
	@PageScope
	public String cardKbn;

	/**
	 * ブランドリスト項目（ブランド）
	 */
	@Required(target="doInsert")
	@PageScope
	public String cardBrand;

	/**
	 * カード種類リスト項目（カード名）
	 */
	@PageScope
	public String cardName;


	/**
	 * 決済種類（1：クレジット　2：入金お任せ 3:コンビニ）
	 */
	@Required(target="doInsert")
	@PageScope
	public String settlementType;

	/**
	 * 全てチェックフラグ
	 */
	@PageScope
	public boolean allChk;


/*-----------------------------------------------*/
/*-画面表示項目									-*/
/*-----------------------------------------------*/
	/**
	 * 店舗インデックス
	 */
	@PageScope
	public int cardBrandInfoIndex;

	/**
	 * クレジットカード決済設定リスト
	 */
	@PageScope
	public List<CardBrandInfoDto> cardBrandInfoItems;

	public String[] cardBrandInfo;

	/**
	 * クレジットカード決済区分
	 */
	@PageScope
	public boolean cardSettlementKbn;

	/**
	 * 端末ID
	 */
	@Required(target="doUpdate")
	@Length(minimum = 1, maximum = 15, target="doUpdate")
	@PageScope
	public String crTermId;

	/**
	 * ブランド種類コード
	 */
	@PageScope
	public boolean cardBrandCdKbn;

	/**
	 * 店舗名
	 */
	@SubapplicationScope
	public String ofName;

	/**
	 * 店舗コード
	 */
	@SubapplicationScope
	public Integer officeCd;

	/**
	 * クレジットカード決済区分 利用する/利用しない（一覧用）
	 */
	@Required(target="doUpdate")
	@PageScope
	public boolean kobetuCardBrandKbn;

	/**
	 * カード種類リスト項目（一覧用カード名）
	 */
	@PageScope
	public String cardBrandNameUse;

	/**
	 * Visa,MasterCard,JCB,AmericanExpress,DinersClubInternational（一覧用）
	 */
	@Required(target="doUpdate")
	@PageScope
	public boolean kobetuChkBrandFlg;

	/**
	 * Visa（一覧用）
	 */
	@PageScope
	public boolean kobetuChkVisaFlg;

	/**
	 * MasterCard（一覧用）
	 */
	@PageScope
	public boolean kobetuChkMasterFlg;

	/**
	 * JCB（一覧用）
	 */
	@PageScope
	public boolean kobetuChkJcbFlg;

	/**
	 * AmericanExpress（一覧用）
	 */
	@PageScope
	public boolean kobetuChkAmexFlg;

	/**
	 * DinersClubInternational（一覧用）
	 */
	@PageScope
	public boolean kobetuChkDinersFlg;

	/**
	 * 一覧用　対象カード名
	 */
	@PageScope
	public String targetCardName;

/*-----------------------------------------------*/
/*-画面メンバ									-*/
/*-----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090D1";

	/**
	 * 画面ロジック
	 */
	public  Hmma090D1Logic hmma090D1Logic;

/*-----------------------------------------------*/
/*-メソッド										-*/
/*-----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class<?> initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma090D1Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		//店舗の設定
		if (this.tenpoGroupItems == null) {
			this.tenpoGroupItems = this.tenpoGroupLogic.getTenpoGroupLis(
					this.hansokuUserDto.getCompanyCd(),
					this.hansokuUserDto.getHaUserId(), false, false, true);
		}

		this.cardBrandInfoItems = this.hmma090D1Logic.getCardBrandInfo(this.getHansokuUserDto());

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

		//カード種類リストの取得
		List<CardTypeDto> wkCardTypeDtoItems;
		wkCardTypeDtoItems = this.hmma090D1Logic.getCardBrandList(this.getHansokuUserDto().getCompanyCd());

		//ブランドリスト取得
		List<FormListDto> brandItems = this.hmCommonLogic.getFormList( null, HmConst.HCD_CARD_BRAND);

		//カード種類のブランド情報を取得
		cardBrandDtoItems = new ArrayList<CardBrandDto>();
		for(CardTypeDto wkCardTypeDto : wkCardTypeDtoItems){
			if( !wkCardTypeDto.getCardBrand().equals("0") && wkCardTypeDto.getCardKbn().equals(CARD_USEKBN_01) ){
				// カード種類がクレジット　＆＆　カード種類のクレジット　ブランドが指定済
				// のときのみクレジットカード決済の設定可能
				boolean brandFlg = false; //// 同一ブランド有無
				for(FormListDto wkBrand : brandItems){
					CardBrandDto branddto = new CardBrandDto();
					if( wkBrand.getValue().equals(wkCardTypeDto.getCardBrand()) ){

						if( 0 < cardBrandDtoItems.size()){
							for(CardBrandDto wkCardBrandDto : cardBrandDtoItems){
								// 同一ブランドの確認
								if(wkCardBrandDto.getCardBrand().equals(wkBrand.getValue())){
									// 既に存在
									brandFlg = true;
								}
							}
						}

						if(!brandFlg){
							branddto.setCardBrand(wkBrand.getValue());
							branddto.setCardName(wkBrand.getLabel());
							branddto.setCardKbn(wkCardTypeDto.getCardKbn());
							branddto.setCardTypeCd(wkCardTypeDto.getCardTypeCd());
							cardBrandDtoItems.add(branddto);
							branddto = null;
						}
					}
				}

			}
		}

		// クレジットカード決済情報　取得
		this.cardBrandInfoItems = this.hmma090D1Logic.getCardBrandInfo(this.getHansokuUserDto());

		return null;
	}

	/**
	 * 電子ﾏﾈｰ・ｸﾚｼﾞｯﾄｶｰﾄﾞタブ名「電子ﾏﾈｰ・ｸﾚｼﾞｯﾄｶｰﾄﾞ」
	 */
	public static final String CARD_KBN_TAB = "cardKbnTab";

	/**
	 * クレジットカード決済タブ名「クレジットカード決済」
	 */
	public static final String BRAND_KBN_TAB = "brandKbnTab";

	/**
	 * 選択中タブ
	 */
	@SubapplicationScope
	public String selectCardKbnTab090D1;


	/**
	 * 電子ﾏﾈｰ・ｸﾚｼﾞｯﾄｶｰﾄﾞ種類タブの場合true、それ以外false
	 * @return
	 */
	public boolean isSalesKbnTabAllFlg(){
		if(this.selectCardKbnTab090D1.equals(CARD_KBN_TAB)) return true;
		else return false;
	}

	/**
	 * クレジットカード決済タブの場合true、それ以外false
	 * @return
	 */
	public boolean isSalesKbnTabTechFlg(){
		if(this.selectCardKbnTab090D1.equals(BRAND_KBN_TAB)) return true;
		else return false;
	}


	/**
	 * 追加
	 */
	public Class<?> doInsert(){

		//登録
		if(null == this.tenpoGroup){
			// 店舗が未選択時は処理中断
			FacesMessageUtil.addInfoMessage("Eapp1932"); // [店舗を選択してください。]
			return null;
		}
		//ブランド情報選択確認
		boolean cardSelChk = false;
		if( 0 >= this.cardBrandDtoItems.size()){
			// カード種別情報にブランドを登録されていない場合、処理中断
			// ブランドが未選択時
			FacesMessageUtil.addInfoMessage("Eapp1942"); // [電子ﾏﾈｰ・ｸﾚｼﾞｯﾄｶｰﾄﾞ種類でブランドが選択されていません。]
			return null;
		}
		for(CardBrandDto cardBrandDto : this.cardBrandDtoItems){
			if( null != cardBrandDto.getCardBrand() && !cardBrandDto.getCardBrand().equals("0") &&
				null != cardBrandDto.getCardKbn() && cardBrandDto.getCardKbn().equals(Hmma090D1Page.CARD_USEKBN_01) &&
				null != cardBrandDto.getCardBrandForIns() && cardBrandDto.getCardBrandForIns().equals("true"))
			{
				cardSelChk = true;
			}
		}
		if( 0 < this.cardBrandDtoItems.size() && !cardSelChk){
			// 未選択状態
			// ブランドが未選択時
			FacesMessageUtil.addInfoMessage("Eapp1933"); // [ブランドを選択してください。]
			return null;
		}

		this.hmma090D1Logic.insCardBrand(this);

		// 決済利用区分が「利用する」の場合
		final Integer companyCd = this.getHansokuUserDto().getCompanyCd();
		final Integer officeCd = this.hmma090D1Logic.getOfficeCd(companyCd, this.tenpoGroup);
		final String updUser = this.getHansokuUserDto().getHaUserId();
		final Timestamp updDate = GrDate.getSysTimestamp();
		boolean changedCreditCardReaderSetting = false;
		final Integer newCreditCardReaderTypeCd = (this.cardBrandKbn) ? 1 /* Vega3000 */ : 0 /* なし */;

		// クレジットカードリーダー種類を取得して、設定値を確認する
		CreditCardReaderTypeDto creditCardReaderType = this.hmma090D1Logic.selectCreditCardReaderType(companyCd, officeCd);
		if (creditCardReaderType != null) {
			if (creditCardReaderType.getCreditCardReaderTypeCd() == 0 && creditCardReaderType.getCreditCardReaderTypeCd() != newCreditCardReaderTypeCd) {
				// クレジットカードリーダー種類を更新する
				creditCardReaderType.setCreditCardReaderTypeCd(newCreditCardReaderTypeCd);
				creditCardReaderType.setUpdUser(updUser);
				creditCardReaderType.setUpdDate(updDate);
				this.hmma090D1Logic.updateCreditCardReaderType(creditCardReaderType);
				changedCreditCardReaderSetting = true;
			}
		} else {
			// クレジットカードリーダー種類を新規登録する
			CreditCardReaderTypeDto newRecord = new CreditCardReaderTypeDto();
			newRecord.setCompanyCd(companyCd);
			newRecord.setOfficeCd(officeCd);
			newRecord.setCreditCardReaderTypeCd(newCreditCardReaderTypeCd);
			newRecord.setRegUser(updUser);
			newRecord.setRegDate(updDate);
			newRecord.setUpdUser(updUser);
			newRecord.setUpdDate(updDate);
			this.hmma090D1Logic.insertCreditCardReaderType(newRecord);
			changedCreditCardReaderSetting = (this.cardBrandKbn);
		}
		if (changedCreditCardReaderSetting) FacesMessageUtil.addWarnMessage("Wapp1921");

		//入力領域のクリア
//		this.cardIpCodeForIns = null;
		this.cardBrand = null;
		this.crTermIdForIns = null;
		this.cardKbnForIns = null;
		this.cardBrandForIns = null;
		this.tenpoGroup = 0;

		//初期化
		this.settlementType = "0";

		FacesMessageUtil.addInfoMessage("Iapp1940"); // [クレジットカード決済を保存しました]

		return null;
	}

	/**
	 * 更新
	 * @return
	 */
	public Class<?> doUpdate() {

		//既存カード種類のブランド情報を取得
		List<CardBrandInfoDto> wkCardBrandInfoItems = this.hmma090D1Logic.getCardBrandInfo(this.getHansokuUserDto());

		//変更されている場合のみ更新
		Set<Integer> changedOfficeCdSet = new TreeSet<Integer>();
		for(CardBrandInfoDto wkCardBrandDto : wkCardBrandInfoItems){
			for(CardBrandInfoDto cardBrandDto : this.cardBrandInfoItems){

				if( wkCardBrandDto.getCardBrand().equals(cardBrandDto.getCardBrand()) &&
					wkCardBrandDto.getCompanyCd().equals(cardBrandDto.getCompanyCd()) &&
					wkCardBrandDto.getOfficeCd().equals(cardBrandDto.getOfficeCd()) &&
					wkCardBrandDto.getCardBrandCd().equals(cardBrandDto.getCardBrandCd()) &&
					wkCardBrandDto.getCardTypeCd().equals(cardBrandDto.getCardTypeCd()) &&
					(!wkCardBrandDto.getCardIpCd().equals(cardBrandDto.getCardIpCd()) ||
					 !wkCardBrandDto.getCrTermId().equals(cardBrandDto.getCrTermId()) ||
					  wkCardBrandDto.kobetuCardBrandKbn != cardBrandDto.kobetuCardBrandKbn )
				){

					//決済利用区分
					if(cardBrandDto.kobetuCardBrandKbn){
						// 決済利用区分 利用する：1
						cardBrandDto.setCardSettlementKbn(HmConst.CARD_SETTLEMENT_KBN_USE);
					}else{
						// 決済利用区分 利用しない:0
						cardBrandDto.setCardSettlementKbn(HmConst.CARD_SETTLEMENT_KBN_UNUSE);
					}

					// 重複データ　チェック
					Integer countData = this.hmma090D1Logic.cardBrandInfoDao.selectByBrandUpdateCount(cardBrandDto.getCompanyCd(), cardBrandDto.getOfficeCd(), cardBrandDto.getCrTermId(),
							cardBrandDto.getCardBrand(), cardBrandDto.getCardTypeCd(), cardBrandDto.getCardKbn(), cardBrandDto.getCardIpCd(), cardBrandDto.getCardBrandCd());
//					Integer countData = this.hmma090D1Logic.cardBrandInfoDao.selectByBrandUpdateCount(cardBrandDto.getCompanyCd(), cardBrandDto.getOfficeCd(), cardBrandDto.getCrTermId(),
//							cardBrandDto.getCardBrand(), cardBrandDto.getCardTypeCd(), cardBrandDto.getCardKbn(), cardBrandDto.getCardIpCd(), cardBrandDto.getCardSettlementKbn(), cardBrandDto.getCardBrandCd());
					if(0 < countData){
						Object[] args = { "重複したカードブランド情報を変更"};
						throw new SRuntimeException( "Wapp1916", args );
					}

					//更新
					this.hmma090D1Logic.updCardBrand(cardBrandDto,this.getHansokuUserDto().getHaUserId());

					// 更新を行った店舗コードを保存する
					changedOfficeCdSet.add(cardBrandDto.getOfficeCd());
				}

			}

		}

		FacesMessageUtil.addInfoMessage("Iapp1939"); // [クレジットカード決済を保存しました]

		// クレジットカード決済の設定内容によりクレジットカードリーダーの設定を連動させる
		if (changedOfficeCdSet.size() > 0) {
			final Integer companyCd = this.getHansokuUserDto().getCompanyCd();
			final String updUser = this.getHansokuUserDto().getHaUserId();
			final Timestamp updDate = GrDate.getSysTimestamp();
			boolean changedCreditCardReaderSetting = false;
			for (Integer officeCd : changedOfficeCdSet) {
				// クレジットカード決済情報を取得する
				List<CardBrandInfoDto> settings = this.hmma090D1Logic.selectCardBrandInfo(companyCd, officeCd);

				// クレジットカード決済を使用するかどうかを判断する
				Integer creditCardReaderTypeCd = 0;
				for (CardBrandInfoDto setting : settings) if (HmConst.CARD_SETTLEMENT_KBN_USE.equals(setting.getCardSettlementKbn())) creditCardReaderTypeCd = 1; // 設定変更後のクレジットカードリーダー：Default=Vega3000

				// クレジットカードリーダー種類を取得して、設定値を確認する
				CreditCardReaderTypeDto creditCardReaderType = this.hmma090D1Logic.selectCreditCardReaderType(companyCd, officeCd);
				if (creditCardReaderType != null) {
					if (creditCardReaderTypeCd == 0 && creditCardReaderType.getCreditCardReaderTypeCd() == 0) continue; // クレジットカード決済を行わない かつ クレジットカードリーダー種類が「なし」の場合は問題なし
					if (creditCardReaderTypeCd != 0 && creditCardReaderType.getCreditCardReaderTypeCd() != 0) continue; // クレジットカード決済を行う     かつ クレジットカードリーダー種類が「なし」以外の場合は問題なし

					// クレジットカードリーダー種類を更新する
					creditCardReaderType.setCreditCardReaderTypeCd(creditCardReaderTypeCd);
					creditCardReaderType.setUpdUser(updUser);
					creditCardReaderType.setUpdDate(updDate);
					this.hmma090D1Logic.updateCreditCardReaderType(creditCardReaderType);
				} else {
					// クレジットカードリーダー種類を新規登録する
					CreditCardReaderTypeDto newRecord = new CreditCardReaderTypeDto();
					newRecord.setCompanyCd(companyCd);
					newRecord.setOfficeCd(officeCd);
					newRecord.setCreditCardReaderTypeCd(creditCardReaderTypeCd);
					newRecord.setRegUser(updUser);
					newRecord.setRegDate(updDate);
					newRecord.setUpdUser(updUser);
					newRecord.setUpdDate(updDate);
					this.hmma090D1Logic.insertCreditCardReaderType(newRecord);
				}
				changedCreditCardReaderSetting = true;
			}
			if (changedCreditCardReaderSetting) FacesMessageUtil.addWarnMessage("Wapp1921");
		}

		return null;

	}

	/*-----------------------------------------------*/
	/*-画面遷移										-*/
	/*-----------------------------------------------*/

	/*----------------------------------------------*/
	/*クレジットカード決済　追加 20140619 T.Ohuchi  			*/
	/*----------------------------------------------*/
	/**
	 * タブ選択処理
	 */
	public Class<?> doHmma090D1() {

		try {
			this.initialize();
		} catch (Exception e) {
			e.printStackTrace();
		}

		return null;
	}

	// # 20140404 T.Ohuchi ADD END

	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/**
	 * 色変え
	 */
	public String getcardBrandInfoRowStyleClass(){

		String ret = "";

		//奇数行
		if((this.cardBrandInfoIndex) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		return ret;

	}
	/**
	 * 保存 活性・不活性化指定
	 * @return
	 * @throws IOException
	 */
	public boolean getdoUpdateDisabled() throws IOException{

		//クレジット決済情報が存在する場合　活性
		if( null != this.cardBrandInfoItems && 0 < this.cardBrandInfoItems.size()){
			return true;
		}

		return false;
	}

	/**
	 * 決済ブランド状態　活性非活性設定（一覧）
	 * @return
	 */
	public String getCardBrandNameUse(){
		if( null != this.cardBrandInfoItems && 0 < this.cardBrandInfoItems.size() &&  0 <= this.cardBrandInfoIndex ){
			if(null != this.cardBrandDtoItems && 0 < this.cardBrandDtoItems.size()){
				for(CardBrandDto wkCardBrandDto : cardBrandDtoItems){
					if( wkCardBrandDto.getCardBrand().equals( this.cardBrandInfoItems.get(this.cardBrandInfoIndex).getCardBrand()) &&
						(	wkCardBrandDto.getCardBrand().equals(HmConst.HCD_VISA_CARD_COUNT) ||
							wkCardBrandDto.getCardBrand().equals(HmConst.HCD_MASTER_CARD_COUNT) ||
							wkCardBrandDto.getCardBrand().equals(HmConst.HCD_JCB_CARD_COUNT) ||
							wkCardBrandDto.getCardBrand().equals(HmConst.HCD_AMERICANEXP_CARD_COUNT) ||
							wkCardBrandDto.getCardBrand().equals(HmConst.HCD_DINERSCLUB_CARD_COUNT)
						) && this.cardBrandInfoItems.get(this.cardBrandInfoIndex).getCardKbn().equals(CARD_USEKBN_01)	){
						return wkCardBrandDto.getCardName();
					}
				}
			}
		}
		return ""; // 一覧の決済ブランドは参照のみ
	}

}
