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
import jp.co.groony.hm.dto.PublicGoodsCdNumberingPartsDetailsDto;
import jp.co.groony.hm.dto.PublicGoodsCdNumberingPartsDto;
import jp.co.groony.hm.logic.PublicGoodsCdLogic;

/**
 * 商品コード設定
 * @author shirokawa
 */
public class Hmma090A2Page extends Hmma090Page {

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
	 * 公開商品コード発番部品（一括連番／商品グループ連番）
	 */
	@PageScope
	public PublicGoodsCdNumberingPartsDto pgnpNumber;
	/**
	 * 公開商品コード発番部品明細リスト（一括連番／商品グループ連番）
	 */
	@PageScope
	public List<PublicGoodsCdNumberingPartsDetailsDto> pgnpdNumberItems;

	/**
	 * 公開商品コード発番部品（商品グループ固定値）
	 */
	@PageScope
	public PublicGoodsCdNumberingPartsDto pgnpGoodsGroupFixedValue;
	/**
	 * 公開商品コード発番部品明細リスト（商品グループ固定値）
	 */
	@PageScope
	public List<PublicGoodsCdNumberingPartsDetailsDto> pgnpdGoodsGroupFixedValueItems;

	/**
	 * 公開商品コード発番部品リスト（一括固定値）
	 */
	@PageScope
	public List<PublicGoodsCdNumberingPartsDto> pgnpCompanyFixedValueItems;

	/**
	 * 公開商品コード発番部品リスト（一括固定値）インデックス
	 */
	@PageScope
	public Integer pgnpCompanyFixedValueIndex;

	/**
	 * 公開商品コード発番部品リスト（一括固定値・削除リスト）
	 */
	@PageScope
	public List<PublicGoodsCdNumberingPartsDto> pgnpCompanyFixedValueDeleteItems;

	/**
	 * 公開商品コード発番部品リスト（未使用部品）
	 */
	@PageScope
	public List<PublicGoodsCdNumberingPartsDto> pgnpUnusedItems;

	/**
	 * 公開商品コード発番部品リスト（使用部品）
	 */
	@PageScope
	public List<PublicGoodsCdNumberingPartsDto> pgnpUsedItems;

	/*
	 * 公開商品コード発番部品明細(PublicGoodsCdNumberingPartsDetailsDto)の項目
	 */
	/**
	 * 商品グループ
	 *  連番の明細(pgnpdNumberItems)
	 *  商品グループ固定値の明細(pgnpdGoodsGroupFixedValueItems)
	 */
	@PageScope
	public String goodsGroup;
	/**
	 * 商品グループ名（表示項目）
	 *  連番の明細(pgnpdNumberItems)
	 *  商品グループ固定値の明細(pgnpdGoodsGroupFixedValueItems)
	 */
	@PageScope
	public String goodsGroupName;
	/**
	 * シーケンス値（入力項目）
	 *  連番の明細(pgnpdNumberItems)
	 */
	@Required
	@LongRange(minimum = 1)
	@PageScope
	public Integer pgnpdSequenceValue;
	/**
	 * 固定値（表示項目）
	 *  商品グループ固定値の明細(pgnpdGoodsGroupFixedValueItems)
	 */
	@Length(maximum=20)
	@RegularExpression(messageId="Wapp0021",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU)
	@PageScope
	public String pgnpdFixedValue;

	/*
	 * 公開商品コード発番部品(PublicGoodsCdNumberingPartsDto)の項目
	 */
	/**
	 * 固定値（表示項目）
	 *  一括固定値一覧(pgnpCompanyFixedValueItems)
	 */
	@PageScope
	public String pgnpFixedValue;
	/**
	 * 部品コード（非表示項目）
	 *  未使用部品一覧(pgnpUnusedItems)
	 *  使用部品一覧(pgnpUsedItems)
	 */
	@PageScope
	public Integer pgnpPartsCd;
	/**
	 * 部品区分（1:一括連番、2:一括固定値、3:商品グループ連番、4:商品グループ固定値）（非表示項目 JavaScriptで使う）
	 *  未使用部品一覧(pgnpUnusedItems)
	 *  使用部品一覧(pgnpUsedItems)
	 */
	@PageScope
	public String pgnpPartsKbn;
	/**
	 * 表示名（表示項目）
	 *  未使用部品一覧(pgnpUnusedItems)
	 *  使用部品一覧(pgnpUsedItems)
	 */
	@PageScope
	public String pgnpPartsDisp;
	/**
	 * 桁数（非表示項目 JavaScriptで使う）
	 *  未使用部品一覧(pgnpUnusedItems)
	 *  使用部品一覧(pgnpUsedItems)
	 */
	@PageScope
	public Integer pgnpDigit;
	/**
	 * プレビュー用（非表示項目 JavaScriptで使う）
	 *  未使用部品一覧(pgnpUnusedItems)
	 *  使用部品一覧(pgnpUsedItems)
	 */
	@PageScope
	public String pgnpPartsPreview;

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
	public transient Hmma090A2Logic hmma090A2Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090A2";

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
		this.scrollWindowTopThis = BigDecimal.ZERO;

		this.scrollWindowTopLast = BigDecimal.ZERO;

		//公開商品コード部品を取得して画面に設定する
		this.hmma090A2Logic.setPublicGoodsCdNumberingParts(this);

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
		this.numberDigit = this.pgnpNumber.getPgnpDigit();
		//桁数のセレクトボックス
		this.numberDigitItems = new ArrayList<FormListDto>();
		for(int i = 1 ; i <= 9 ; i++){
			this.numberDigitItems.add(new FormListDto(Integer.valueOf(i).toString(), Integer.valueOf(i).toString()));
		}

		//連番の一括／商品グループ
		this.numberKbn = this.pgnpNumber.getPgnpPartsKbn();
		this.numberKbnHidden = this.pgnpNumber.getPgnpPartsKbn();
		//一括の連番の現在値
		this.sequenceValue = this.pgnpNumber.getPgnpSequenceValue();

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
		this.hmma090A2Logic.setUnusedAndUsedItems(this);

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
		this.hmma090A2Logic.setUnusedAndUsedItems(this);

		//一括固定値の部品追加
		this.hmma090A2Logic.addPgnpCompanyFixedValue(this);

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
		this.hmma090A2Logic.setUnusedAndUsedItems(this);

		//一括固定値の部品消す
		this.hmma090A2Logic.removePgnpCompanyFixedValue(this);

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
		this.hmma090A2Logic.setUnusedAndUsedItems(this);

		//桁数のエラーチェック
		if(this.errorCheckTotalDigit()) return null;

		//画面のデータをDBに設定する
		this.hmma090A2Logic.update(this);

		FacesMessageUtil.addInfoMessage("Iapp1930");

		//ウィンドウの縦スクロール値初期化
		this.scrollWindowTopThis = BigDecimal.ZERO;

		this.scrollWindowTopLast = BigDecimal.ZERO;

		//公開商品コード番号部品を取得して画面に設定する
		this.hmma090A2Logic.setPublicGoodsCdNumberingParts(this);

		return null;
	}

	/**
	 * DTOから画面項目に移した項目の保存
	 */
	private void savePage(){

		//ウィンドウの縦スクロール値 今回の値を前回に入れる
		this.scrollWindowTopLast = this.scrollWindowTopThis;

		//桁数
		this.pgnpNumber.setPgnpDigit(this.numberDigit);

		//連番の一括／商品グループ
		this.pgnpNumber.setPgnpPartsKbn(this.numberKbn);
		this.numberKbnHidden = this.numberKbn;

		//一括の連番の現在値
		this.pgnpNumber.setPgnpSequenceValue(this.sequenceValue);

		//商品グループ連番
		this.pgnpNumber.setPgnpDetailsList(this.pgnpdNumberItems);

		//商品グループ固定値
		this.pgnpGoodsGroupFixedValue.setPgnpDetailsList(this.pgnpdGoodsGroupFixedValueItems);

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
		if(PublicGoodsCdLogic.PARTS_KBN_COMPANY_NUMBER.equals(this.numberKbn)){
			//一括の連番の現在値が最大値以上の場合エラーにする
			if(this.sequenceValue > this.maxSequenceValue){
				FacesMessageUtil.addInfoComponentMessage(FacesContext.getCurrentInstance(), "includeChildBody:hmma090A2Form:sequenceValue", "Wapp1914");
				errorFlg = true;
			}
		}else if(PublicGoodsCdLogic.PARTS_KBN_GOODS_GROUP_NUMBER.equals(this.numberKbn)){
			//商品グループ連番のチェック
			for(int index = 0 ; index < this.pgnpdNumberItems.size() ; index++ ){
				PublicGoodsCdNumberingPartsDetailsDto pgnpdDto = this.pgnpdNumberItems.get(index);
				Integer pgnpdSequenceValue = pgnpdDto.getPgnpdSequenceValue();
				//一括の連番の現在値が最大値以上の場合エラーにする
				if(pgnpdSequenceValue > this.maxSequenceValue){
					FacesMessageUtil.addWarnComponentMessage(FacesContext.getCurrentInstance(), "includeChildBody:hmma090A2Form:pgnpdNumberItems:" + Integer.valueOf(index).toString() + ":pgnpdSequenceValue", "Wapp1914");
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
		for(PublicGoodsCdNumberingPartsDto pgnpDto : this.pgnpUsedItems){
			totalDigit += pgnpDto.getPgnpDigit();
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
	public String getPgnpCompanyFixedValueDelLinkOnclick(){

		return "linkSubmit('includeChildBody:hmma090A2Form:pgnpCompanyFixedValueItems:" + this.pgnpCompanyFixedValueIndex.toString() + ":doDelCompanyFixedValue');";

	}

}
