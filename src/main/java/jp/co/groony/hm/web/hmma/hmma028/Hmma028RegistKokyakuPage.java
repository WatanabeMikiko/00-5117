/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma028;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;

import javax.faces.context.FacesContext;
import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.logic.GenerationLogic;
import jp.co.groony.hm.logic.PublicKaiinNoLogic;
import jp.co.groony.util.GrDate;

import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 新規顧客登録　共通処理抽象クラス
 * @author mcea-yamada
 *
 */
public class Hmma028RegistKokyakuPage extends Hmma028Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 顧客名(姓)
	 */
	@PageScope
	@Length(maximum=25, target="doKyaInsert,doKyaInsertKokyakuRegistLink")
	@RegularExpression( messageId="Eapp0009",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target="doKyaInsert,doKyaInsertKokyakuRegistLink")
	public String kyaNameSei;
	/**
	 * 顧客名(名)
	 */
	@PageScope
	@Length(maximum=25, target="doKyaInsert,doKyaInsertKokyakuRegistLink")
	@RegularExpression( messageId="Eapp0009",pattern = HmConst.PATTERN_ZENKAKU_ALL_SPACE, target="doKyaInsert,doKyaInsertKokyakuRegistLink")
	public String kyaNameMei;
	/**
	 * フリガナ
	 */
	@PageScope
	@Length(maximum=50, target="doKyaInsert,doKyaInsertKokyakuRegistLink")
	@RegularExpression( messageId="Eapp0014",pattern = HmConst.PATTERN_ZENKAKU_KATAKANA_ZENKAKKO, target="doKyaInsert,doKyaInsertKokyakuRegistLink")
	public String kyaFurigana;

	/**
	 * 性別リスト
	 */
	@PageScope
	public List<FormListDto> kyaSexItems;
	/**
	 * 性別
	 */
	@PageScope
	public String kyaSex;

	/**
	 * 生年月日
	 */
	@PageScope
	@DateTimeConverter(pattern="yyyy/MM/dd", target="doKyaInsert,doKyaInsertKokyakuRegistLink")
	public Date kyaBirthday;
	/**
	 * 生年月日 年
	 */
	@PageScope
	@Required
	public Integer kyaBirthdayYear;
	/**
	 * 生年月日 年リスト
	 */
	@PageScope
	public List<FormListDto> kyaBirthdayYearItems;
	/**
	 * 生年月日 月
	 */
	@PageScope
	@Required
	public Integer kyaBirthdayMonth;
	/**
	 * 生年月日 月リスト
	 */
	@PageScope
	public List<FormListDto> kyaBirthdayMonthItems;
	/**
	 * 生年月日 日
	 */
	@PageScope
	@Required
	public Integer kyaBirthdayDay;
	/**
	 * 生年月日 日リスト
	 */
	@PageScope
	public List<FormListDto> kyaBirthdayDayItems;

	/**
	 * 年代
	 */
	@PageScope
	public String kyaNendai;
	/**
	 * 年代リスト
	 */
	@PageScope
	public List<FormListDto> kyaNendaiItems;

	/**
	 * 電話番号
	 */
	@PageScope
	@Length(maximum=15, target="doKyaInsert,doKyaInsertKokyakuRegistLink")
	@RegularExpression(messageId="Eapp0007",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target="doKyaInsert,doKyaInsertKokyakuRegistLink")
	public String kyaTel;
	/**
	 * メールアドレス
	 */
	@PageScope
	@Email(target="doKyaInsert,doKyaInsertKokyakuRegistLink", pattern=HmConst.EMAIL_VALIDATOR_PATTERN_CHECK)
	@Length(maximum=100, target="doKyaInsert,doKyaInsertKokyakuRegistLink")
	public String kyaMailAddress;

	/**
	 * 公開会員番号
	 */
	@PageScope
	@Length(maximum=20, target="doKyaInsert,doKyaInsertKokyakuRegistLink")
	@RegularExpression(messageId="Wapp0021",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU, target="doKyaInsert,doKyaInsertKokyakuRegistLink")
	public String kyaPublicKaiinNo;

	/**
	 * DM配信フラグ
	 */
	@PageScope
	public boolean kyaDmFlg;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 開始時間
	 */
	@PageScope
	@TimestampConverter(pattern="H:mm")
	public Timestamp reservationStartTime;

	/**
	 * 公開会員番号（登録完了後の表示用）
	 */
	@PageScope
	public String kyaPublicKaiinNoDisp;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 会員情報登録フラグ
	 */
	@PageScope
	public boolean insertFlg;

	/**
	 * 姓のヒント
	 */
	@PageScope
	public String kyaNameSeiHint;
	/**
	 * フリガナのヒント
	 */
	@PageScope
	public String kyaFuriganaHint;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 顧客登録共通ロジック
	 */
	public transient Hmma028RegistKokyakuLogic hmma028RegistKokyakuLogic;
	/**
	 * 公開会員番号ロジック
	 */
	public transient PublicKaiinNoLogic publicKaiinNoLogic;
	/**
	 * 年代ロジック
	 */
	public transient GenerationLogic generationLogic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 */
	public Class<?> initialize() throws IOException, Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
//
//		// 画面権限のチェック
//		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto,PAGE_ID, PAGE_ID)) {
////			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
//		}

		//登録フラグ初期化
		this.insertFlg = false;

		//会員番号を消す
		this.kyaPublicKaiinNoDisp = null;

		//性別リストの設定
		this.kyaSexItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_SEX_CD);

		//生年月日リストの設定
		this.kyaBirthdayYearItems = this.hmma028RegistKokyakuLogic.getYearFormList();
		this.kyaBirthdayYearItems.add(0, new FormListDto("","0"));
		this.kyaBirthdayMonthItems = this.hmma028RegistKokyakuLogic.getMonthFormList();
		this.kyaBirthdayMonthItems.add(0, new FormListDto("","0"));
		this.kyaBirthdayDayItems = this.hmma028RegistKokyakuLogic.getDayFormList();
		this.kyaBirthdayDayItems.add(0, new FormListDto("","0"));

		//年代リストの設定
		this.kyaNendaiItems = this.generationLogic.getFormList(this.hansokuUserDto.getCompanyCd());

		//レセコン連携モードの取得
		this.rezeptLinkMode = this.hmma028RegistKokyakuLogic.getRezeptLinkMode(this.getHansokuUserDto().getCompanyCd(), this.officeCd);

		//保険区分リストの設定
		this.insuranceKbnItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_INSURANCE_KBN);

		this.hmma028RegistKokyakuLogic.getSimpleRegKokyaku(this);

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//表示用の開始時間設定
		this.reservationStartTime = GrDate.strToTimestamp(this.selectTime, "HH:mm");

		return null;
	}

	/**
	 * 決定ボタン
	 * @return
	 * @throws UnsupportedEncodingException
	 */
	public Class<?> doKyaInsert() throws UnsupportedEncodingException{

		//生年月日が入力されている場合
		if(this.kyaBirthdayYear != 0 || this.kyaBirthdayMonth != 0 || this.kyaBirthdayDay != 0){
			//生年月日整合性チェック
			String kyaBirthday = this.kyaBirthdayYear.toString() + "/" + this.kyaBirthdayMonth.toString() + "/" + this.kyaBirthdayDay.toString();
			if(!GrDate.isParseDate(kyaBirthday, HmConst.FORMAT_YYYYMMDD)){
				String[] args = {kyaBirthday};
				FacesMessageUtil.addInfoComponentMessage(FacesContext.getCurrentInstance(), "hmma02818Form:kyaBirthday", "Wapp1281", args);
				return null;
			}
			//生年月日設定
			this.kyaBirthday = GrDate.changeDate(this.kyaBirthdayYear, this.kyaBirthdayMonth, this.kyaBirthdayDay);
		}

		//顧客登録
		KokyakuDto kyaDto = this.hmma028RegistKokyakuLogic.insertKokyaku(this);

		if(kyaDto != null){

			// 顧客所属店舗マッピングテーブルにレコード追加
			this.hmma028RegistKokyakuLogic.insertKokyakuOfficeMapping(this, kyaDto.getKokyakuCd(), kyaDto.getKyaKaiinNo());

			this.kyaPublicKaiinNoDisp = kyaDto.getKyaPublicKaiinNo();
			this.kokyakuCd = kyaDto.getKokyakuCd();
			this.insertFlg = true;

			if(this.rezeptLinkMode && !this.kokyakuRegistLinkFlag){
				this.rezeptLinkUrl =
					this.hmma028RegistKokyakuLogic.getRezeptLinkAddNewUrl(
							this.getHansokuUserDto().getCompanyCd(), this.officeCd, kyaDto.getKyaPrimaryKokyakuCd(), kyaDto.getKyaPublicKaiinNo(), this);
			}else{
				this.rezeptLinkUrl = null;
			}

			//保険区分表示フラグ
			this.insuranceKbnDisp = true;
		}

		return null;

	}

	/**
	 * 会員選択ダイアログへ
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties="reservationDialogKbn,officeCd,termId,haUserId,haUserName,openDate,selectTime,tentativeFlg,reservationCd,reservationFrameKbn")
	public Class<?> doHmma02802(){
		return Hmma02802Page.class;
	}

	/**
	 * レセコン連携モードか否か
	 * @return
	 */
	public boolean isRezeptLinkMode(){
		return this.rezeptLinkMode;
	}

	/**
	 * 会員番号自動発行ボタン
	 * @return
	 */
	public Class doPublicKaiinNo() throws Exception{

		//公開会員番号を発行する
		try{
			this.kyaPublicKaiinNo = this.publicKaiinNoLogic.getNewPublicKaiinNo(this.getHansokuUserDto().getCompanyCd(), this.officeCd, this.getHansokuUserDto().getHaUserId());
		}catch(PublicKaiinNoLogic.PublicKaiinNoLogicException e){
			int exceptionCode = e.getExceptionCode();
			if(exceptionCode == PublicKaiinNoLogic.EXCEPTION_CODE_SEQUENCE_DIGIT_OVER){
				FacesMessageUtil.addWarnComponentMessage(FacesContext.getCurrentInstance(), "hmma02818Form:kyaPublicKaiinNo", "Iapp0013");
			}else{
				//桁数以外のエラーはExceptionをthrowする
				throw new Exception(e);
			}
		}

		return null;
	}

}
