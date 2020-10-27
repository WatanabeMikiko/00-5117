package jp.co.groony.hm.web.hmma.hmma090;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.faces.context.FacesContext;
import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PublicKaiinNoNumberingPartsDetailsDto;
import jp.co.groony.hm.dto.PublicKaiinNoNumberingPartsDto;
import jp.co.groony.hm.logic.PublicKaiinNoLogic;

/**
 * 会員番号設定
 * @author shirokawa
 */
public class Hmma090A1Page extends Hmma090Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 連番の桁数
	 */
	@Required
	@PageScope
	public Integer numberDigit;

	/**
	 * 連番のセレクトボックス
	 */
	@PageScope
	public List<FormListDto> numberDigitItems;

	/**
	 * 連番の部品区分
	 */
	@PageScope
	public String numberKbn;

	/**
	 * 連番の部品区分（dtoの値保持用）
	 */
	@PageScope
	public String numberKbnHidden;

	/**
	 * 一括連番の現在値
	 */
	@Required
	@LongRange(minimum = 1)
	@PageScope
	public Integer sequenceValue;

	/**
	 * 一括固定値の追加用の入力欄
	 */
	@Required(target="doAddCompanyFixedValue")
	@Length(maximum=20, target="doAddCompanyFixedValue")
	@RegularExpression(messageId="Wapp0021",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU, target="doAddCompanyFixedValue")
	@PageScope
	public String insCompanyFixedValue;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 公開会員番号発番部品（一括連番／店舗毎連番）
	 */
	@PageScope
	public PublicKaiinNoNumberingPartsDto pknpNumber;
	/**
	 * 公開会員番号発番部品明細リスト（一括連番／店舗毎連番）
	 */
	@PageScope
	public List<PublicKaiinNoNumberingPartsDetailsDto> pknpdNumberItems;

	/**
	 * 公開会員番号発番部品（店舗毎固定値）
	 */
	@PageScope
	public PublicKaiinNoNumberingPartsDto pknpOfficeFixedValue;
	/**
	 * 公開会員番号発番部品明細リスト（店舗毎固定値）
	 */
	@PageScope
	public List<PublicKaiinNoNumberingPartsDetailsDto> pknpdOfficeFixedValueItems;

	/**
	 * 公開会員番号発番部品リスト（一括固定値）
	 */
	@PageScope
	public List<PublicKaiinNoNumberingPartsDto> pknpCompanyFixedValueItems;

	/**
	 * 公開会員番号発番部品リスト（一括固定値）インデックス
	 */
	@PageScope
	public Integer pknpCompanyFixedValueIndex;

	/**
	 * 公開会員番号発番部品リスト（一括固定値・削除リスト）
	 */
	@PageScope
	public List<PublicKaiinNoNumberingPartsDto> pknpCompanyFixedValueDeleteItems;

	/**
	 * 公開会員番号発番部品リスト（未使用部品）
	 */
	@PageScope
	public List<PublicKaiinNoNumberingPartsDto> pknpUnusedItems;

	/**
	 * 公開会員番号発番部品リスト（使用部品）
	 */
	@PageScope
	public List<PublicKaiinNoNumberingPartsDto> pknpUsedItems;

	/*
	 * 公開会員番号発番部品明細(PublicKaiinNoNumberingPartsDetailsDto)の項目
	 */
	/**
	 * オフィスコード
	 *  連番の明細(pknpdNumberItems)
	 *  店舗毎固定値の明細(pknpdOfficeFixedValueItems)
	 */
	@PageScope
	public Integer officeCd;
	/**
	 * オフィス名
	 *  連番の明細(pknpdNumberItems)
	 *  店舗毎固定値の明細(pknpdOfficeFixedValueItems)
	 */
	@PageScope
	public String ofName;
	/**
	 * 表示用オフィス名（表示項目）
	 *  連番の明細(pknpdNumberItems)
	 *  店舗毎固定値の明細(pknpdOfficeFixedValueItems)
	 */
	@PageScope
	public String ofNameDisp;
	/**
	 * シーケンス値（入力項目）
	 *  連番の明細(pknpdNumberItems)
	 */
	@Required
	@LongRange(minimum = 1)
	@PageScope
	public Integer pknpdSequenceValue;
	/**
	 * 固定値（表示項目）
	 *  店舗毎固定値の明細(pknpdOfficeFixedValueItems)
	 */
	@Length(maximum=20)
	@RegularExpression(messageId="Wapp0021",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU)
	@PageScope
	public String pknpdFixedValue;

	/*
	 * 公開会員番号発番部品(PublicKaiinNoNumberingPartsDto)の項目
	 */
	/**
	 * 固定値（表示項目）
	 *  一括固定値一覧(pknpCompanyFixedValueItems)
	 */
	@PageScope
	public String pknpFixedValue;
	/**
	 * 部品コード（非表示項目）
	 *  未使用部品一覧(pknpUnusedItems)
	 *  使用部品一覧(pknpUsedItems)
	 */
	@PageScope
	public Integer pknpPartsCd;
	/**
	 * 部品区分（1:一括連番、2:一括固定値、3:店舗連番、4:店舗固定値）（非表示項目 JavaScriptで使う）
	 *  未使用部品一覧(pknpUnusedItems)
	 *  使用部品一覧(pknpUsedItems)
	 */
	@PageScope
	public String pknpPartsKbn;
	/**
	 * 表示名（表示項目）
	 *  未使用部品一覧(pknpUnusedItems)
	 *  使用部品一覧(pknpUsedItems)
	 */
	@PageScope
	public String pknpPartsDisp;
	/**
	 * 桁数（非表示項目 JavaScriptで使う）
	 *  未使用部品一覧(pknpUnusedItems)
	 *  使用部品一覧(pknpUsedItems)
	 */
	@PageScope
	public Integer pknpDigit;
	/**
	 * プレビュー用（非表示項目 JavaScriptで使う）
	 *  未使用部品一覧(pknpUnusedItems)
	 *  使用部品一覧(pknpUsedItems)
	 */
	@PageScope
	public String pknpPartsPreview;

	/*
	 * 画面の項目（DTOと無関係）
	 */
	/**
	 * 未使用部品の部品コードの画面からの並び順（,で区切られる）
	 */
	@PageScope
	public String unusedPartsCdOrder;
	/**
	 * 使用部品の部品コードの画面からの並び順（,で区切られる）
	 */
	@PageScope
	public String usedPartsCdOrder;

	/**
	 * 仮部品コード（インサートせず暫定的に画面で使用するために使用する -1からデクリメントさせて使う）
	 */
	@PageScope
	public Integer tempPartsCd;

	/**
	 * ウィンドウの縦スクロール値（今回）
	 */
	@PageScope
	public BigDecimal scrollWindowTopThis;
	/**
	 * ウィンドウの縦スクロール値（前回）
	 */
	@PageScope
	public BigDecimal scrollWindowTopLast;

	/**
	 * 現在値の最大値
	 */
	@PageScope
	public Integer maxSequenceValue;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma090A1Logic hmma090A1Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090A1";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//ウィンドウの縦スクロール値初期化
		if(this.scrollWindowTopThis == null){
			this.scrollWindowTopThis = BigDecimal.ZERO;
		}
		if(this.scrollWindowTopLast == null){
			this.scrollWindowTopLast = BigDecimal.ZERO;
		}

		//公開会員番号部品を取得して画面に設定する
		this.hmma090A1Logic.setPublicKaiinNoNumberingParts(this);

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender(){
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();

		//桁数
		this.numberDigit = this.pknpNumber.getPknpDigit();
		//桁数のセレクトボックス
		this.numberDigitItems = new ArrayList<FormListDto>();
		for(int i = 1 ; i <= 9 ; i++){
			this.numberDigitItems.add(new FormListDto(Integer.valueOf(i).toString(), Integer.valueOf(i).toString()));
		}

		//連番の一括／店舗毎
		this.numberKbn = this.pknpNumber.getPknpPartsKbn();
		this.numberKbnHidden = this.pknpNumber.getPknpPartsKbn();
		//一括の連番の現在値
		this.sequenceValue = this.pknpNumber.getPknpSequenceValue();

		//現在値のエラーチェック
		this.errorCheckSequenceValue();

		return null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/**
	 * 画面更新（非表示・部品に何かしらの変更があったとき自動的に押されるボタン）
	 * @return
	 */
	public Class<?> doUpdate(){

		//DTOから画面項目に移した項目の保存
		this.savePage();

		//現在値のエラーチェック
		if(this.errorCheckSequenceValue()) return null;

		//未使用・使用リスト再作成
		this.hmma090A1Logic.setUnusedAndUsedItems(this);

		return null;

	}

	/**
	 * 追加ボタン（一括固定値）
	 * @return
	 */
	public Class<?> doAddCompanyFixedValue(){

		//DTOから画面項目に移した項目の保存
		this.savePage();

		//未使用・使用リスト再作成
		this.hmma090A1Logic.setUnusedAndUsedItems(this);

		//一括固定値の部品追加
		this.hmma090A1Logic.addPknpCompanyFixedValue(this);

		//画面の入力欄を消す
		this.insCompanyFixedValue = "";

		return null;
	}

	/**
	 * 削除ボタン（一括固定値）
	 * @return
	 */
	public Class<?> doDelCompanyFixedValue(){

		//DTOから画面項目に移した項目の保存
		this.savePage();

		//未使用・使用リスト再作成
		this.hmma090A1Logic.setUnusedAndUsedItems(this);

		//一括固定値の部品消す
		this.hmma090A1Logic.removePknpCompanyFixedValue(this);

		return null;
	}

	/**
	 * 設定ボタン
	 * @return
	 */
	public Class<?> doSetting(){

		//DTOから画面項目に移した項目の保存
		this.savePage();

		//現在値のエラーチェック
		if(this.errorCheckSequenceValue()) return null;

		//未使用・使用リスト再作成
		this.hmma090A1Logic.setUnusedAndUsedItems(this);

		//桁数のエラーチェック
		if(this.errorCheckTotalDigit()) return null;

		//画面のデータをDBに設定する
		this.hmma090A1Logic.update(this);

		FacesMessageUtil.addInfoMessage("Iapp1929");

		//ウィンドウの縦スクロール値初期化
		this.scrollWindowTopThis = BigDecimal.ZERO;

		this.scrollWindowTopLast = BigDecimal.ZERO;

		//公開会員番号部品を取得して画面に設定する
		this.hmma090A1Logic.setPublicKaiinNoNumberingParts(this);

		return null;
	}

	/**
	 * DTOから画面項目に移した項目の保存
	 */
	private void savePage(){

		//ウィンドウの縦スクロール値 今回の値を前回に入れる
		this.scrollWindowTopLast = this.scrollWindowTopThis;

		//桁数
		this.pknpNumber.setPknpDigit(this.numberDigit);

		//連番の一括／店舗毎
		this.pknpNumber.setPknpPartsKbn(this.numberKbn);
		this.numberKbnHidden = this.numberKbn;

		//一括の連番の現在値
		this.pknpNumber.setPknpSequenceValue(this.sequenceValue);

		//店舗毎連番
		this.pknpNumber.setPknpDetailsList(this.pknpdNumberItems);

		//店舗毎固定値
		this.pknpOfficeFixedValue.setPknpDetailsList(this.pknpdOfficeFixedValueItems);

	}

	/**
	 * 現在値のエラーチェック
	 * エラーがあるときtrue、エラーがないときfalse
	 * @return
	 */
	private boolean errorCheckSequenceValue(){

		//エラーフラグ
		boolean errorFlg = false;

		//10の桁数乗-1が最大値
		this.maxSequenceValue = Double.valueOf(Math.pow(10,this.numberDigit)).intValue() - 1;

		//連番の区分によってチェックする項目を変える
		if(PublicKaiinNoLogic.PARTS_KBN_COMPANY_NUMBER.equals(this.numberKbn)){
			//一括の連番の現在値が最大値以上の場合エラーにする
			if(this.sequenceValue > this.maxSequenceValue){
				FacesMessageUtil.addInfoComponentMessage(FacesContext.getCurrentInstance(), "includeChildBody:hmma090A1Form:sequenceValue", "Wapp1914");
				errorFlg = true;
			}
		}else if(PublicKaiinNoLogic.PARTS_KBN_OFFICE_NUMBER.equals(this.numberKbn)){
			//店舗毎連番のチェック
			for(int index = 0 ; index < this.pknpdNumberItems.size() ; index++ ){
				PublicKaiinNoNumberingPartsDetailsDto pknpdDto = this.pknpdNumberItems.get(index);
				Integer pknpdSequenceValue = pknpdDto.getPknpdSequenceValue();
				//一括の連番の現在値が最大値以上の場合エラーにする
				if(pknpdSequenceValue > this.maxSequenceValue){
					FacesMessageUtil.addWarnComponentMessage(FacesContext.getCurrentInstance(), "includeChildBody:hmma090A1Form:pknpdNumberItems:" + Integer.valueOf(index).toString() + ":pknpdSequenceValue", "Wapp1914");
					errorFlg = true;
				}
			}
		}else{
			//連番区分エラー
			errorFlg = true;
		}

		return errorFlg;
	}

	/**
	 * 使用部品の合計桁数のエラーチェック
	 * エラーがあるときtrue、エラーがないときfalse
	 * @return
	 */
	private boolean errorCheckTotalDigit(){

		//使用部品の桁数の合計を求める
		int totalDigit = 0;
		for(PublicKaiinNoNumberingPartsDto pknpDto : this.pknpUsedItems){
			totalDigit += pknpDto.getPknpDigit();
		}

		//桁数が20を超えていたらエラー（trueを返す）
		if(totalDigit > 20){
			FacesMessageUtil.addWarnMessage("Wapp1915");
			return true;
		}else{
			return false;
		}

	}

/*----------------------------------------------*/
/* プロパティ									*/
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
	 * 一括固定値の削除ボタンのonclickイベント
	 * @return
	 */
	public String getPknpCompanyFixedValueDelLinkOnclick(){

		return "linkSubmit('includeChildBody:hmma090A1Form:pknpCompanyFixedValueItems:" + this.pknpCompanyFixedValueIndex.toString() + ":doDelCompanyFixedValue');";

	}

}
