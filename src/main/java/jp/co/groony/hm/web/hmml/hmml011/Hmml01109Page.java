package jp.co.groony.hm.web.hmml.hmml011;

import java.io.IOException;
import java.sql.Date;
import java.util.ArrayList;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.InterviewSheetAnswerDto;
import jp.co.groony.hm.logic.PublicKaiinNoLogic;
import jp.co.groony.util.GrStr;

/**
 * セルフ属性登録 顧客情報編集登録内容確認
 * @author shirokawa
 */
public class Hmml01109Page extends Hmml011Page {

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * フリガナ
	 */
	@PageScope
	public String kyaFurigana;
	/**
	 * 顧客名(姓)
	 */
	@PageScope
	public String kyaNameSei;
	/**
	 * 顧客名(名)
	 */
	@PageScope
	public String kyaNameMei;
	/**
	 * 表示用性別
	 */
	@PageScope
	public String kyaSexDisp;

	/**
	 * 生年月日
	 */
	@PageScope
	public Date kyaBirthday;

	/**
	 * 電話番号1
	 */
	@PageScope
	public String kyaTel1;
	/**
	 * 携帯番号1
	 */
	@PageScope
	public String kyaMTel1;

	/**
	 * 郵便番号
	 */
	@PageScope
	public String kyaPostNo1;
	/**
	 * 表示用住所
	 */
	@PageScope
	public String kyaAddressDisp;

	/**
	 * メールアドレス
	 */
	@PageScope
	public String kyaMailAddress;
	/**
	 * 表示用メールアドレス区分
	 */
	@PageScope
	public String makKbnDisp;

	/**
	 * 初回来店動機(表示用)
	 */
	@PageScope
	public String kyaDoukiDsp;

	/**
	 * 顧客 パスワード
	 */
	@PageScope
	public String kyaPass;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 公開会員番号自動採番有無
	 */
	@PageScope
	public boolean autoPublicKaiinNo;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmml01109Logic hmml01109Logic;

	/**
	 * 公開会員番号ロジック
	 */
	public transient PublicKaiinNoLogic publicKaiinNoLogic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	public Class<?> initialize() {

		this.kyaFurigana = this.kokyakuDto.getKyaFurigana();
		this.kyaNameSei = this.kokyakuDto.getKyaNameSei();
		this.kyaNameMei = this.kokyakuDto.getKyaNameMei();

		String kyaSex = this.hmCommonLogic.getItemName(HmConst.HCD_SEX_CD, this.kokyakuDto.getKyaSex());
		if(!GrStr.isBlank(kyaSex)){
			this.kyaSexDisp = "(" + kyaSex + ")";
		}else{
			this.kyaSexDisp = null;
		}

		this.kyaBirthday = this.kokyakuDto.getKyaBirthday();

		this.kyaTel1 = this.kokyakuDto.getKyaTel1();
		this.kyaMTel1 = this.kokyakuDto.getKyaMTel1();

		this.kyaPostNo1 = this.kokyakuDto.getKyaPostNo1();
		this.kyaAddressDisp = "";
		if(!GrStr.isBlank(this.kokyakuDto.getKyaAddCd()))this.kyaAddressDisp += this.hmCommonLogic.getItemName(HmConst.HCD_AREA_CD, this.kokyakuDto.getKyaAddCd());
		if(!GrStr.isBlank(this.kokyakuDto.getKyaAddress1()))this.kyaAddressDisp += this.kokyakuDto.getKyaAddress1();
		if(!GrStr.isBlank(this.kokyakuDto.getKyaAddress2()))this.kyaAddressDisp += this.kokyakuDto.getKyaAddress2();
		if(!GrStr.isBlank(this.kokyakuDto.getKyaAddress3()))this.kyaAddressDisp += this.kokyakuDto.getKyaAddress3();

		this.kyaMailAddress = this.kokyakuDto.getKyaMailAddress();
		if(HmConst.MAK_KBN_PC.equals(this.kokyakuDto.getMakKbn())){
			this.makKbnDisp = "PC・スマホ";
		}else if(HmConst.MAK_KBN_MB.equals(this.kokyakuDto.getMakKbn())){
			this.makKbnDisp = "携帯";
		}else{
			this.makKbnDisp = null;
		}

		this.kyaPass = this.kokyakuDto.getKyaPass();

		String hmml01109AutoPublicKaiinNo = this.hmCommonLogic.getStrParam(this.kokyakuDto.getCompanyCd(), null, HmConst.HMML01109_AUTO_PUBLIC_KAIINNO);
		this.autoPublicKaiinNo = (null == hmml01109AutoPublicKaiinNo || ! hmml01109AutoPublicKaiinNo.equals(HmConst.PARAM_ON)) ? false : true;		

		this.kyaDoukiDsp = this.hmml01109Logic.getRaitenDoukiDisp(this.kokyakuDto.getCompanyCd(), this.kokyakuDto.getKyaDouki());
		
		return null;
	}

	public Class<?> prerender() {

		if(!this.isKokyaku()){
			throw new SRuntimeException("Eapp5001");
		}

		return null;
	}

	/**
	 * 公開会員番号を返す
	 * @return 公開会員番号
	 */
	public String getKyaPublicKaiinNo() {
		return this.kokyakuDto.getKyaPublicKaiinNo();
	}

	/**
	 * 公開会員番号を設定する
	 * @param kyaPublicKaiinNo
	 */
	public void setKyaPublicKaiinNo(String kyaPublicKaiinNo) {
		this.kokyakuDto.setKyaPublicKaiinNo(kyaPublicKaiinNo);
	}

	/**
	 * 公開会員番号自動採番を行うかどうかを返す
	 */
	public boolean isAutoPublicKaiinNo() {
		return this.autoPublicKaiinNo;
	}

	/**
	 * 登録完了
	 * @return
	 * @throws IOException
	 */
	public Class<?> doUpdate() throws IOException{

		if(!GrStr.isBlank(this.kokyakuDto.getKyaMailAddress())
				&& this.hmml01109Logic.isExistsKyaMailAddress(this.kokyakuDto.getCompanyCd(), this.kokyakuDto.getKyaMailAddress(), this.kokyakuDto.getKokyakuCd())){
			throw new SRuntimeException("Wapp5016");
		}

		// 公開会員番号について、自動採番カスタマイズあり会社、かつ公開会員番号未登録時は自動採番を行う
		if (this.autoPublicKaiinNo) {
			String kyaPublicKaiinNo = this.getKyaPublicKaiinNo();
			if (null == kyaPublicKaiinNo || kyaPublicKaiinNo.isEmpty()) {
				try {
					Integer kyaOfficeCd = this.kokyakuDto.getKyaRegOfficeCd();
					if (null == kyaOfficeCd) {
						// 所属店舗未指定の場合は販促ユーザが所属する店舗のコード＝URL内の店舗コードを使用する
						kyaOfficeCd = this.officeCd;
					}
					kyaPublicKaiinNo = this.publicKaiinNoLogic.getNewPublicKaiinNo(this.kokyakuDto.getCompanyCd(), kyaOfficeCd, this.kokyakuDto.getHaUserName());
					this.kokyakuDto.setKyaPublicKaiinNo(kyaPublicKaiinNo);
				} catch(PublicKaiinNoLogic.PublicKaiinNoLogicException e) {
					throw new SRuntimeException("Wapp0001");
				}
			}
		}

		try{
			if(this.liveMembersFlag){
				//会員登録
				this.hmml01109Logic.registKokyaku(this.kokyakuDto, this.officeCd);
			}else{
				//顧客データを更新するだけ
				this.hmml01109Logic.updateKokyaku(this.kokyakuDto);
			}
		}catch(NotSingleRowUpdatedRuntimeException e){
			throw new SRuntimeException("Wapp0001");
		}

//		this.kokyakuDto = null;

		if (this.hmml01109Logic.isExistsQuestions(this.kokyakuDto.getCompanyCd(), this.kokyakuDto.getKokyakuCd())) {
			this.interviewSheetAnswerDtoItems = new ArrayList<InterviewSheetAnswerDto>();
			this.goBackToFirstPage = true;
			return Hmml01111Page.class;
		} else {
			return Hmml01110Page.class;
		}
	}

	/**
	 * 戻る
	 * @return
	 */
	public Class<?> doBack(){

		if (this.liveMembersFlag)
			return Hmml01108Page.class;
		else if (this.ksrsKyaDoukiVisibledFlag)
			return Hmml01113Page.class;

		return Hmml01107Page.class;
	}

}
