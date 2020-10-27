package jp.co.groony.hm.web.hmml.hmml011;

import java.io.IOException;
import java.sql.Date;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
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

		return null;
	}

	public Class<?> prerender() {

		if(!this.isKokyaku()){
			throw new SRuntimeException("Eapp5001");
		}

		return null;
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

		this.kokyakuDto = null;

		return Hmml01110Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	public Class<?> doBack(){

		if(this.liveMembersFlag) return Hmml01108Page.class;
		else return Hmml01107Page.class;
	}

}
