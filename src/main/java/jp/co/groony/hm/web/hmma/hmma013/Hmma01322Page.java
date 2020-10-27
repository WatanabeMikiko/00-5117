/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.EnqOneqAnsitemDto;
import jp.co.groony.hm.dto.EnqQuestionExpDto;
import jp.co.groony.hm.dto.EnqueteDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.logic.EnqueteLogic;
import jp.co.groony.hm.logic.GenerationLogic;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;


/**
 * アンケート－回答フォーム（PCリンク用）　ページ
 * @author T.Anzawa
 *
 */
public class Hmma01322Page extends Hmma013Page {

/*----------------------------------------------*/
/* 画面パラメータ								*/
/*----------------------------------------------*/
	/**
	 * アンケート番号
	 */
	@PageScope
	public Integer enqNo;
	/**
	 * 会社コード
	 */
	@PageScope
	public Integer companyCd;
	/**
	 * バックグラウンドカラー
	 */
	@PageScope
	public String bgColor;
	/**
	 * フォントカラー
	 */
	@PageScope
	public String fontColor;
	/**
	 * ボーダーカラー
	 */
	@PageScope
	public String bdColor;
	/**
	 * モバイルリンクフラグ
	 */
	@PageScope
	public boolean mblinkflg;
	/**
	 * 参照区分
	 * pk製品紹介サイトの問い合わせフォームとして
	 * 使用する場合は"1"
	 */
	@PageScope
	public String refKbn;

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
	@TimestampConverter(pattern="yyyy年MM月dd日 HH時mm分")
	public Timestamp enqOpenDatetime;
	/**
	 * 公開終了日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日 HH時mm分")
	public Timestamp enqCloseDatetime;
	/**
	 * 公開期間無期限フラグ
	 */
	@PageScope
	public boolean enqNoTermLimit;
	/**
	 * 公開ステータス名称
	 */
	@PageScope
	public String enqOpenStsName;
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
	 * 回答キー
	 */
	@Required(target="doRepKey")
	@PageScope
	public String secRepKey;
	/**
	 * 基本項目（氏名）
	 */
	@Length(maximum=100, target="doReplyRegist")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doReplyRegist")
	@PageScope
	public String repName;
	/**
	 * 基本項目（ニックネーム）
	 */
	@Length(maximum=100, target="doReplyRegist")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doReplyRegist")
	@PageScope
	public String repNick;
	/**
	 * 基本項目（電話番号１）
	 */
	@Length(maximum=30, target="doReplyRegist")
	@RegularExpression(messageId="Eapp0007",pattern = "[0-9]+" , target="doReplyRegist")
	@PageScope
	public String repTel1;
	/**
	 * 基本項目（電話番号２）
	 */
	/*
	@Length(maximum=10, target="doReplyRegist")
	@RegularExpression(messageId="Eapp0007",pattern = "[0-9]+" , target="doReplyRegist")
	@PageScope
	public String repTel2;
	*/
	/**
	 * 基本項目（電話番号３）
	 */
	/*
	@Length(maximum=10, target="doReplyRegist")
	@RegularExpression(messageId="Eapp0007",pattern = "[0-9]+" , target="doReplyRegist")
	@PageScope
	public String repTel3;
	*/
	/**
	 * 基本項目（年代コード）
	 */
	@PageScope
	public String kyaNendai;
	/**
	 * 基本項目（性別コード）
	 */
	@PageScope
	public String kyaSex;
	/**
	 * 基本項目（職業コード）
	 */
	@PageScope
	public String kyaSyokugyoCd;
	/**
	 * 基本項目（メルアド）
	 */
	@Email(target="doReplyRegist", pattern=HmConst.EMAIL_VALIDATOR_PATTERN)
	@Length(maximum=100, target="doReplyRegist")
	@PageScope
	public String repMail;
	/**
	 * 基本項目（都道府県コード）
	 */
	@PageScope
	public String kyaAddCd;
	/**
	 * 基本項目（住所）
	 */
	@Length(maximum=200, target="doReplyRegist")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doReplyRegist")
	@PageScope
	public String repAddress;
	/**
	 * 基本項目（収入コード）
	 */
	@PageScope
	public String incomeCd;
	/**
	 * 基本項目（家族構成コード）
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
	/**
	 * 回答キーで特定された顧客
	 */
	@PageScope
	public KokyakuDto kokyakuDto;
	/**
	 * 回答済みフラグ
	 */
	@PageScope
	public boolean alreadyReplyFlg;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 基本項目フラグ
	 * ※基本項目が1つも設定されていない場合にtrue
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
	/**
	 * アンケート無効フラグ
	 */
	@PageScope
	public boolean invalidEnqflg;

	/**
	 * クーポン送信フラグ
	 */
	@PageScope
	public boolean couponFlg;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01322Logic hmma01322Logic;
	/**
	 * 年代ロジック
	 */
	public transient GenerationLogic generationLogic;
	/**
	 * アンケート共通ロジック
	 */
	public transient EnqueteLogic enqueteLogic;
	/**
	 * フリー回答MAXサイズ
	 */
	private static final int FREEANS_MAX_LENGTH = 4000;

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

		//パラメータチェック
		if(null == this.enqNo || null == this.companyCd){
			throw new SRuntimeException("E0001");
		}

		EnqueteDto enqDto = this.enqueteLogic.selEnqueteById(this.companyCd, this.enqNo);
		if(null == enqDto || enqDto.isEnqDelflg()){
			//アンケート情報が削除された、または削除フラグが立っている。
			FacesMessageUtil.addInfoMessage("Eapp1134");
			this.invalidEnqflg = true;

		}else{

			//回答後クーポン送信フラグセット　送信条件：クーポン適用
			if( enqDto.isEnqCouponUse()){
				this.couponFlg = true;
			}else{
				this.couponFlg = false;
			}

			//表示項目の設定
			this.enqName = enqDto.getEnqName();
			this.enqNoTermLimit = enqDto.isEnqNoTermLimit();
			this.enqOpenDatetime = enqDto.getEnqOpenDatetime();
			this.enqCloseDatetime = enqDto.getEnqCloseDatetime();
			this.enqOpenStsName = enqDto.getEnqOpenStsName();

            this.bgColor = enqDto.getEnqBackGroundColor();
            if (GrStr.isBlank(this.bgColor)) {
            	this.bgColor = HmConst.WHITE_COLOR_CD;
            }
            this.fontColor = enqDto.getEnqCharColor();
            if (GrStr.isBlank(this.fontColor)) {
            	this.fontColor = HmConst.BLACK_COLOR_CD;
            }
            this.bdColor = enqDto.getEnqBoderColor();
            if (GrStr.isBlank(this.bdColor)) {
            	this.bdColor = HmConst.BLACK_COLOR_CD;
            }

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
			this.enqqItems = this.enqueteLogic.selEnqQuestionExpList(this.companyCd, this.enqNo);

			//アンケート期間のチェック
			//2010/02/25 ikemoto アンケートの公開開始を削除し公開終了のみチェックする　ID336
			//if(!HmConst.ENQ_OPEN_STS_IN.equals(this.enqueteLogic.selEnqueteExpById(this.enqNo).getEnqOpenSts())){
			if(HmConst.ENQ_OPEN_STS_END.equals(this.enqueteLogic.selEnqueteExpById(this.companyCd, this.enqNo).getEnqOpenSts())){
				FacesMessageUtil.addInfoMessage("Iapp1135");
				this.invalidEnqflg = true;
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
		}


		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		return null;
	}

	/**
	 * 回答キー適用ボタン処理
	 */
	public Class doRepKey(){

		//回答済みかチェック
		if(this.alreadyReplyFlg){
			FacesMessageUtil.addInfoMessage("Iapp1133");
			return null;
		}

		//alreadyReplyFlgによるチェックが効かない場合（ブラウザ戻るボタン）
		String sesEnqNo = (String)this.session.getAttribute("answeredEndqNo");
		if (sesEnqNo != null && sesEnqNo.equals(this.companyCd+"_"+this.enqNo)) {
			this.alreadyReplyFlg = true;
			FacesMessageUtil.addInfoMessage("Iapp1133");
			return null;
		}

		//回答キーで顧客情報取得
		this.kokyakuDto = this.enqueteLogic.selKokyakuByRepKey(this.companyCd, this.enqNo, this.secRepKey);
		if(null == this.kokyakuDto){
			//無効な回答キー
			this.facesMessageHelper.addWarnMessage("hmma01322Form:secRepKey", "Iapp1132");
		}else{
			//回答済みかチェック
			if(null != this.enqueteLogic.selReplyByKokyakucd(this.companyCd, this.enqNo, this.kokyakuDto.getKokyakuCd())){
				//回答済み
				this.alreadyReplyFlg = true;
				FacesMessageUtil.addInfoMessage("Iapp1133");
				return null;
			}

			//画面入力項目の初期値として設定
			this.repName = this.kokyakuDto.getKyaName();
			this.repTel1 = this.kokyakuDto.getKyaTel1();
			/*
			this.repTel2 = this.kokyakuDto.getKyaTel2();
			this.repTel3 = this.kokyakuDto.getKyaTel3();
			//電話番号をハイフンで分ける
			this.repTel1 = "";
			this.repTel2 = "";
			this.repTel3 = "";
			if (!GrStr.isBlank(this.kokyakuDto.getKyaTel1())) {
				String[] buf = this.kokyakuDto.getKyaTel1().split("-");
				if (buf.length >= 0) {
					this.repTel1 = buf[0];
					if (buf.length >= 1) {
						this.repTel2 = buf[1];
						if (buf.length >= 2) {
							String buf1 = "";
							for (int i = 2; i < buf.length; i++) {
								buf1 += buf[i];
							}
							this.repTel3 = buf1;
						}
					}
				}
			}
			*/
			this.kyaNendai = this.kokyakuDto.getKyaNendai();
			this.kyaSex = this.kokyakuDto.getKyaSex();
			this.kyaSyokugyoCd = this.kokyakuDto.getKyaSyokugyoCd();
			this.repMail = this.kokyakuDto.getKyaMailAddress();
			this.kyaAddCd = this.kokyakuDto.getKyaAddCd();
			this.repAddress = this.kokyakuDto.getKyaAddressDsp();
		}

		return null;
	}

	/**
	 * 回答ボタン処理
	 */
	public Class doReplyRegist(){

		//回答済みかチェック
		if(this.alreadyReplyFlg){
			FacesMessageUtil.addInfoMessage("Iapp1133");
			return null;
		}

		//alreadyReplyFlgによるチェックが効かない場合（ブラウザ戻るボタン）
		String sesEnqNo = (String)this.session.getAttribute("answeredEndqNo");
		if (sesEnqNo != null && sesEnqNo.equals(this.companyCd+"_"+this.enqNo)) {
			this.alreadyReplyFlg = true;
			FacesMessageUtil.addInfoMessage("Iapp1133");
			return null;
		}

		//入力チェック
		if(this.myValidate("hmma01322Form")) return null;

		//回答登録
		String couponSerialNo = this.hmma01322Logic.replyRegist(this);

		this.alreadyReplyFlg = true;	//回答済み
		FacesMessageUtil.addInfoMessage("Iapp1134");

		//回答後クーポン送信
		if( !GrStr.isBlank( couponSerialNo ) ){
			this.enqueteLogic.enqCouponMail(this.companyCd, this.enqNo, this.repName, this.repNick, this.repMail, couponSerialNo);
			FacesMessageUtil.addInfoMessage("Iapp1139");
		}

		//回答済みアンケート番号をセッションに保持
		this.session.setAttribute("answeredEndqNo", this.companyCd+"_"+this.enqNo);

		return null;
	}

	/**
	 * 入力項目のバリデーション
	 */
	private boolean myValidate(final String formName){

		boolean validateFlg = false;

		//基本項目
		if(this.nameflg && GrStr.isBlank(this.repName)){
    		List<Object> olist = new ArrayList<Object>();
    		olist.add("お名前");
			this.facesMessageHelper.addWarnMessage(formName + ":repName", "Eapp113h", olist.toArray());
			validateFlg = true;
		}
		if(this.nickflg && GrStr.isBlank(this.repNick)){
    		List<Object> olist = new ArrayList<Object>();
    		olist.add("ニックネーム");
			this.facesMessageHelper.addWarnMessage(formName + ":repNick", "Eapp113h", olist.toArray());
			validateFlg = true;
		}
		if(this.telflg && GrStr.isBlank(this.repTel1)){
    		List<Object> olist = new ArrayList<Object>();
    		olist.add("電話番号");
			this.facesMessageHelper.addWarnMessage(formName + ":repTel1", "Eapp113h", olist.toArray());
			validateFlg = true;
		}
		/*
		if(this.telflg && GrStr.isBlank(this.repTel2)){
			this.facesMessageHelper.addWarnMessage(formName + ":repTel2", "Wapp0009");
			validateFlg = true;
		}
		if(this.telflg && GrStr.isBlank(this.repTel3)){
			this.facesMessageHelper.addWarnMessage(formName + ":repTel3", "Wapp0009");
			validateFlg = true;
		}
		*/
		if(this.geneflg && GrStr.isBlank(this.kyaNendai)){
    		List<Object> olist = new ArrayList<Object>();
    		olist.add("年齢");
			this.facesMessageHelper.addWarnMessage(formName + ":kyaNendai", "Eapp113h", olist.toArray());
			validateFlg = true;
		}
		if(this.sexflg && GrStr.isBlank(this.kyaSex)){
    		List<Object> olist = new ArrayList<Object>();
    		olist.add("性別");
			this.facesMessageHelper.addWarnMessage(formName + ":kyaSex", "Eapp113h", olist.toArray());
			validateFlg = true;
		}
		if(this.jobflg && GrStr.isBlank(this.kyaSyokugyoCd)){
    		List<Object> olist = new ArrayList<Object>();
    		olist.add("ご職業");
			this.facesMessageHelper.addWarnMessage(formName + ":kyaSyokugyoCd", "Eapp113h", olist.toArray());
			validateFlg = true;
		}
		if(this.maddflg && GrStr.isBlank(this.repMail)){
    		List<Object> olist = new ArrayList<Object>();
    		olist.add("メールアドレス");
			this.facesMessageHelper.addWarnMessage(formName + ":repMail", "Eapp113h", olist.toArray());
			validateFlg = true;
		}
		if(this.addcdflg && GrStr.isBlank(this.kyaAddCd)){
    		List<Object> olist = new ArrayList<Object>();
    		olist.add("都道府県");
			this.facesMessageHelper.addWarnMessage(formName + ":kyaAddCd", "Eapp113h", olist.toArray());
			validateFlg = true;
		}
		if(this.addflg && GrStr.isBlank(this.repAddress)){
    		List<Object> olist = new ArrayList<Object>();
    		olist.add("ご住所");
			this.facesMessageHelper.addWarnMessage(formName + ":repAddress", "Eapp113h", olist.toArray());
			validateFlg = true;
		}
		if(this.incomeflg && GrStr.isBlank(this.incomeCd)){
    		List<Object> olist = new ArrayList<Object>();
    		olist.add("年収");
			this.facesMessageHelper.addWarnMessage(formName + ":incomeCd", "Eapp113h", olist.toArray());
			validateFlg = true;
		}
		if(this.familyflg && GrStr.isBlank(this.familyCd)){
    		List<Object> olist = new ArrayList<Object>();
    		olist.add("同居のご家族");
			this.facesMessageHelper.addWarnMessage(formName + ":familyCd", "Eapp113h", olist.toArray());
			validateFlg = true;
		}

		//アンケート項目
        for(EnqQuestionExpDto enqqEDto : (List<EnqQuestionExpDto>) this.enqqItems){
			List<Object> olist = new ArrayList<Object>();
			olist.add(enqqEDto.getEnqqText());

        	if(HmConst.ENQQ_QKBN_ONE.equals(enqqEDto.getEnqqKbn())){
        		if(GrStr.isBlank(enqqEDto.getEnqOneAnsResult())){
            		FacesMessageUtil.addInfoMessage("Eapp1137",olist.toArray());
        			validateFlg = true;
        			break;
        		}
        	}else if(HmConst.ENQQ_QKBN_FREE.equals(enqqEDto.getEnqqKbn())){
        		if(true == enqqEDto.isEnqqRequiredFlg() && GrStr.isBlank(enqqEDto.getFreeqAns())){
            		FacesMessageUtil.addInfoMessage("Eapp1137",olist.toArray());
        			validateFlg = true;
        			break;
	    		}else if(!GrStr.isBlank(enqqEDto.getFreeqAns()) && FREEANS_MAX_LENGTH < enqqEDto.getFreeqAns().getBytes().length){	//桁数チェック
	    			olist.add(FREEANS_MAX_LENGTH);
	        		FacesMessageUtil.addInfoMessage("Eapp1139",olist.toArray());
	    			validateFlg = true;
	    			break;
	    		}
        	}
        }

		return validateFlg;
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
	 * 回答ボタンのダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoReplyRegistDisabled() throws IOException{

		//アンケート無効チェック
		if(this.invalidEnqflg){
			return true;
		}

		//回答済みかチェック
		if(this.alreadyReplyFlg){
			return true;
		}

		return false;
	}

	/**
	 * 適用ボタンのダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoRepKeyDisabled() throws IOException{

		//アンケート無効チェック
		if(this.invalidEnqflg){
			return true;
		}

		//回答済みかチェック
		if(this.alreadyReplyFlg){
			return true;
		}

		return false;
	}

	/**
	 * BODY背景色ダイナミックプロパティ
	 * @return
	 */
	public String getHmma01322BodyBgcolor(){

		return "#" + this.bgColor;
	}
	/**
	 * TABLE背景色ダイナミックプロパティ
	 * @return
	 */
	public String getTablestyleBgcolor(){

		return "#" + this.bgColor;
	}
	/**
	 * TABLEボーダー色ダイナミックプロパティ
	 * @return
	 */
	public String getTablestyleBordercolor(){

		return "#" + this.bdColor;
	}
	/**
	 * 文字色ダイナミックプロパティ
	 * @return
	 */
	public String getTextfontColor(){

		return "#" + this.fontColor;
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

	/**
	 * 回答キーに関する表示項目 表示・非表示
	 * @return
	 */
	public String getansKeyDisp1Style() {

		if( true == "1".equals( this.refKbn ) ) {
			return "display:none;";
		} else {
			return "display:inline;";
		}
	}

	/**
	 * 回答キーに関する表示項目 表示・非表示
	 * @return
	 */
	public String getansKeyDisp2Style() {

		if( true == "1".equals( this.refKbn )
				|| true == GrStr.isBlank( this.secRepKey ) ) {
			return "display:none;";
		} else {
			return "display:inline;";
		}
	}

	/**
	 * ボタンの名称 回答するor送信する
	 * @return
	 */
	public String getdoReplyRegistValue() {

		if( true == "1".equals( this.refKbn ) ) {
			return "送信する";
		} else {
			return "回答する";
		}
	}

	/**
	 * 画面上部メッセージの表示・非表示
	 * 共通ではjavascriptを使用しているが、モバイル版アンケート回答でjavascriptが使用できなため
	 * アンケート回答はサーバ側で判断
	 * @return
	 */
	public String getMessageDispStyle() {

		if( FacesMessageUtil.hasMessages() ) {
			return "display:inline;";
		} else {
			return "display:none;";
		}

	}

}
