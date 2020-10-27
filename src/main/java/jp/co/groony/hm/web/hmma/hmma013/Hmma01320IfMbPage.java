/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.sql.Timestamp;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.EnqOneqAnsitemDto;
import jp.co.groony.hm.dto.EnqQuestionExpDto;
import jp.co.groony.hm.dto.EnqueteDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.logic.EnqueteLogic;
import jp.co.groony.hm.logic.GenerationLogic;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;


/**
 * アンケート－回答フォームライブプレビュー（モバイル）　ページ
 * @author T.Anzawa
 *
 */
public class Hmma01320IfMbPage extends Hmma013Page {

/*----------------------------------------------*/
/* 画面パラメータ								*/
/*----------------------------------------------*/
	/**
	 * アンケート番号
	 */
	public Integer enqNo;
	/**
	 * バックグラウンドカラー
	 */
	public String bgColor;
	/**
	 * フォントカラー
	 */
	public String fontColor;
	/**
	 * ボーダーカラー
	 */
	public String bdColor;
	/**
	 * モバイルリンクフラグ
	 */
	public boolean mblinkflg;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * アンケート名
	 */
	@PageScope
	public String enqName;
	/**
	 * 公開開始日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp enqOpenDatetime;
	/**
	 * 公開終了日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp enqCloseDatetime;
	/**
	 * 公開期間無期限フラグ
	 */
	@PageScope
	public boolean enqNoTermLimit;
	/**
	 * 年代リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> kyaNendaiItems;
	/**
	 * 性別リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> kyaSexItems;
	/**
	 * 職業リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> kyaSyokugyoCdItems;
	/**
	 * 都道府県リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> kyaAddCdItems;
	/**
	 * 収入リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> incomeCdItems;
	/**
	 * 家族構成リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> familyCdItems;

	/**
	 * [表示用]アンケート設問拡張情報リストIndex
	 */
	@PageScope
	public int enqqIndex;
	/**
	 * [表示用]アンケート設問拡張情報リスト
	 */
	@PageScope
	public List<EnqQuestionExpDto> enqqItems;
	/**
	 * [表示用]アンケート設問拡張情報リスト要素DTO
	 */
	@PageScope
	public EnqQuestionExpDto enqq;
	/**
	 * [表示用]アンケート設問拡張情報リスト項目（設問順序）
	 */
	@PageScope
	public Integer enqqDispOrder;
	/**
	 * [表示用]アンケート設問拡張情報リスト項目（設問テキスト）
	 */
	@PageScope
	public String enqqText;
	/**
	 * [表示用]アンケート設問拡張情報リスト項目（フリー回答設問の回答結果）
	 */
	@PageScope
	public String freeqAns;
	/**
	 * [表示用]アンケート設問拡張情報リスト項目（択一回答設問の回答結果（回答番号））
	 */
	@PageScope
	public String enqOneAnsResult;
	/**
	 * [表示用]択一回答設問の回答項目リスト（回答用ラジオボタンフォーム）
	 * ※アンケート設問拡張情報リストにネストされているリストです。
	 */
	@PageScope
	public List<FormListDto> enqOneAnsResultItems;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 年代コード
	 */
	@PageScope
	public String kyaNendai;
	/**
	 * 性別コード
	 */
	@PageScope
	public String kyaSex;
	/**
	 * 都道府県コード
	 */
	@PageScope
	public String kyaAddCd;
	/**
	 * 職業コード
	 */
	@PageScope
	public String kyaSyokugyoCd;
	/**
	 * 収入コード
	 */
	@PageScope
	public String incomeCd;
	/**
	 * 家族構成コード
	 */
	@PageScope
	public String familyCd;

	// 09/05/19 ootsubo 追加
	/**
	 * 選択チェックボックス用フラグ
	 */
	@PageScope
	public boolean selFlg;
	/**
	 * 選択項目リスト
	 * 複数選択回答時に使用
	 */
	@PageScope
	public List<EnqOneqAnsitemDto> enqOneAnsItems;
	/**
	 * ダミーのhidden値
	 */
	public int chkDumHide;
	/**
	 * 選択肢内容
	 */
	public String aitemText;
	// 09/05/19 ootsubo 追加 ここまで

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 基本項目フラグ
	 * ※基本項目が1つも設定されていない場合はfalse
	 */
	@PageScope
	public boolean baseItemflg;
	/**
	 * 基本項目フラグ（氏名）
	 */
	@PageScope
	public boolean nameflg;
	/**
	 * 基本項目フラグ（ニックネーム）
	 */
	@PageScope
	public boolean nickflg;
	/**
	 * 基本項目フラグ（電話番号）
	 */
	@PageScope
	public boolean telflg;
	/**
	 * 基本項目フラグ（年代）
	 */
	@PageScope
	public boolean geneflg;
	/**
	 * 基本項目フラグ（性別）
	 */
	@PageScope
	public boolean sexflg;
	/**
	 * 基本項目フラグ（職業）
	 */
	@PageScope
	public boolean jobflg;
	/**
	 * 基本項目フラグ（メールアドレス）
	 */
	@PageScope
	public boolean maddflg;
	/**
	 * 基本項目フラグ（都道府県）
	 */
	@PageScope
	public boolean addcdflg;
	/**
	 * 基本項目フラグ（住所）
	 */
	@PageScope
	public boolean addflg;
	/**
	 * 基本項目フラグ（収入）
	 */
	@PageScope
	public boolean incomeflg;
	/**
	 * 基本項目フラグ（家族構成）
	 */
	@PageScope
	public boolean familyflg;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * アンケート共通ロジック
	 */
	public transient EnqueteLogic enqueteLogic;

	/**
	 * 回答キー
	 */
	@PageScope
	public String secRepKey;

	/**
	 * 年代ロジック
	 */
	public transient GenerationLogic generationLogic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		if(null != this.enqNo){
			EnqueteDto enqDto = this.enqueteLogic.selEnqueteById(this.getHansokuUserDto().getCompanyCd(), this.enqNo);
			if(null == enqDto || enqDto.isEnqDelflg()){
				//アンケート情報が削除された、または削除フラグが立っている。
				FacesMessageUtil.addInfoMessage("Eapp1134");
				return null;
			}else{
				//表示項目の設定
				this.enqName = enqDto.getEnqName();
				this.enqNoTermLimit = enqDto.isEnqNoTermLimit();
				this.enqOpenDatetime = enqDto.getEnqOpenDatetime();
				this.enqCloseDatetime = enqDto.getEnqCloseDatetime();

				//基本入力項目フラグの設定
				this.nameflg = enqDto.isEnqQnameFlg();
				this.nickflg = enqDto.isEnqQnickFlg();
				this.telflg = enqDto.isEnqQtelFlg();
				this.geneflg = enqDto.isEnqQageFlg();
				this.sexflg = enqDto.isEnqQsexFlg();
				this.jobflg = enqDto.isEnqQjobFlg();
				this.maddflg = enqDto.isEnqQmailFlg();
				this.addcdflg = enqDto.isEnqQaddFlg();
				this.addflg = enqDto.isEnqQaddressFlg();
				this.incomeflg = enqDto.isEnqQincomeFlg();
				this.familyflg = enqDto.isEnqQfamilyFlg();
				this.baseItemflg = this.nameflg || this.nickflg || this.telflg || this.geneflg || this.sexflg || this.jobflg || this.maddflg || this.addcdflg || this.addflg || this.incomeflg || this.familyflg;

				//アンケート設問拡張リストの取得
				this.enqqItems = this.enqueteLogic.selEnqQuestionExpList(this.getHansokuUserDto().getCompanyCd(), this.enqNo);

			}
		}
		//年代リストの設定
		if(this.geneflg) this.kyaNendaiItems = this.generationLogic.getFormList(this.hansokuUserDto.getCompanyCd());
		//性別リストの設定
		if(this.sexflg) this.kyaSexItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_SEX_CD);
		//都道府県リストの設定
		if(this.addcdflg) this.kyaAddCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);
		//職業リストの設定
		if(this.jobflg) this.kyaSyokugyoCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_JOB_CD);
		//収入リストの設定
		if(this.incomeflg) this.incomeCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_INCOME_KBN);
		//家族構成リストの設定
		if(this.familyflg) this.familyCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_FAMILY_STRUCT);

		return null;
	}

	/**
	 * 択一回答設問かどうか
	 */
	public boolean isOneAnsq(){

		if(HmConst.ENQQ_QKBN_ONE.equals(this.enqqItems.get(this.enqqIndex).getEnqqKbn())){
			return true;
		}else{
			return false;
		}
	}
	/**
	 * フリー設問かどうか
	 */
	public boolean isFreeq(){

		if(HmConst.ENQQ_QKBN_FREE.equals(this.enqqItems.get(this.enqqIndex).getEnqqKbn())){
			return true;
		}else{
			return false;
		}
	}
	// 09/05/19 ootsubo 追加
	/**
	 * 複数選択回答設問かどうか
	 */
	public boolean isMultiAnsq(){

		if(HmConst.ENQQ_QKBN_MULTI.equals(this.enqqItems.get(this.enqqIndex).getEnqqKbn())){
			return true;
		}else{
			return false;
		}
	}
	/**
	 * 必須回答かどうか
	 */
	public boolean isEnqqRequiredFlg(){

		return this.enqqItems.get(this.enqqIndex).isEnqqRequiredFlg();
	}

	/**
	 * BODY背景色ダイナミックプロパティ
	 * @return
	 */
	public String gethmma01320IfMbBodyBgcolor(){

		return "#" + this.bgColor;
	}
	/**
	 * ボーダー色ダイナミックプロパティ
	 * @return
	 */
	public String getmbBorderStyle(){

		return "border:solid #" + this.bdColor + " 1px";
	}
	/**
	 * 文字色ダイナミックプロパティ
	 * @return
	 */
	public String getTextfontColor(){

		return this.fontColor;
	}

	/**
	 * 回答キーに関する表示項目 表示・非表示
	 * @return
	 */
	public String getansKeyDisp2Style() {

		if( true == GrStr.isBlank( this.secRepKey ) ) {
			return "display:none;";
		} else {
			return "display:inline;";
		}
	}

	/**
	 * 無期限アンケートの場合
	 * @return
	 */
	public boolean isEnqNoTerm() {

		if( false == this.enqNoTermLimit ) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 期限有りアンケートの場合
	 * @return
	 */
	public boolean isNotEnqNoTerm() {

		if( false == this.enqNoTermLimit ) {
			return true;
		} else {
			return false;
		}
	}
}
