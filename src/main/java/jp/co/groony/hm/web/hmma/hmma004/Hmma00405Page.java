/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma004;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.MgsmSendCountDao;
import jp.co.groony.hm.dto.FormListDto;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 読者グループ名入力
 *
 * @author ikemoto
 *
 */
public class Hmma00405Page extends Hmma004Page {




/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 配信先区分
	 */
	@SubapplicationScope
	public String mgTargetKbn;
	/**
	 * メルマガ名
	 */
	@SubapplicationScope
	@Required(target="doHmma00454If")
	@Length(maximum=200, target="doHmma00454If")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doHmma00454If")
	public String mgName;
	/**
	 * メルマガ送信アカウント
	 */
	@SubapplicationScope
	public String mgFromMadd;
	/**
	 * 送信者表示名
	 */
	@SubapplicationScope
	public String mgFromName;
	/**
	 * アドレス区分
	 */
	@SubapplicationScope
	public String mgTargetTadd;
	/**
	 * メルマガサイトURL(PC)
	 */
	@SubapplicationScope
	public String mgPcwebUrl;
	/**
	 * メルマガサイトURL(モバイル)
	 */
	@SubapplicationScope
	public String mgMbwebUrl;
	/**
	 * 配信設定（顧客区分）
	 */
	@SubapplicationScope
	public String mgTargetKokbn;
	/**
	 * 配信設定（性別）
	 */
	@SubapplicationScope
	public String mgTargetSex;
	/**
	 * 配信設定（エリア）
	 */
	@SubapplicationScope
	public String[] mgTargetArea;
	/**
	 * 配信設定（職業）
	 */
	@SubapplicationScope
	public String[] mgTargetJob;
	/**
	 * 配信設定（年代）
	 */
	@SubapplicationScope
	public String[] mgTargetGene;
	/**
	 * 配信設定（顧客グループ）
	 */
	@SubapplicationScope
	public Integer[] kyaKanriGrpCd;
	/**
	 * 備考
	 */
	@SubapplicationScope
	public String mgNote;
	/**
	 * 購読顧客セットアップフラグ
	 */
	@SubapplicationScope
	public boolean readerSetupFlg;

	/**
	 * 購読希望者に配信フラグ
	 */
	@SubapplicationScope
	public boolean mgSubscribeFlg;

	/**
	 * ANDまたはOR
	 */
	@SubapplicationScope
	public String schAndor;

	/**
	 * キーワード
	 */
	@SubapplicationScope
	public String schKyaKeyWord;

	/**
	 * 顧客区分（個人）
	 */
	@SubapplicationScope
	public boolean smgPersonal;

	/**
	 * 顧客区分（企業）
	 */
	@SubapplicationScope
	public boolean smgCompany;

	/**
	 * 性別（男）
	 */
	@SubapplicationScope
	public boolean smgMan;

	/**
	 * 性別（女）
	 */
	@SubapplicationScope
	public boolean smgWoman;

	/**
	 * メール種別（PC）
	 */
	@SubapplicationScope
	public boolean smgPc;

	/**
	 * メール種別（携帯）
	 */
	@SubapplicationScope
	public boolean smgMobile;
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * アドレス区分リスト
	 */
	@SubapplicationScope
	public List<FormListDto> mgTargetTaddItems;
	/**
	 * 配信設定（顧客区分）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> mgTargetKokbnItems;
	/**
	 * 配信設定（性別）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> mgTargetSexItems;
	/**
	 * 配信設定（エリア）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> mgTargetAreaItems;
	/**
	 * 配信設定（職業）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> mgTargetJobItems;
	/**
	 * 配信設定（年代）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> mgTargetGeneItems;
	/**
	 * 配信設定（顧客グループ）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> kyaKanriGrpCdItems;
	/**
	 * 配信除外者登録人数
	 */
	@PageScope
	public Integer mgExceptKokyakuCnt;
	/**
	 * 個別指定人数
	 */
	@PageScope
	public Integer mgIndividualKokyakuCnt;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * サブウインドウの戻り先
	 */
	@SubapplicationScope
	public Class windowRetPage;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * ウインドウ制御変数(hidden)
	 */
	@PageScope
	public String windowCtrl;

	/**
	 * 「2. 対象顧客の選択」のリンクを有効にするか否か
	 */
	@PageScope
	public boolean pan2Flg = false;
	/**
	 * 「3. 登録内容の確認」のリンクを有効にするか否か
	 */
	@PageScope
	public boolean pan3Flg = false;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	public static final String PAGE_ID = "hmma_hmma004_hmma00401";
	/**
	 * 会社TBL DAO
	 */
	public CompanyDao companyDao;

	/**
	 * 月別配信総数(DI対象)
	 */
	public MgsmSendCountDao mgsmSendCountDao;
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * ※サブウインドウから戻ったときもコールされます。
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() throws IOException {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//権限設定
		this.setAuthority();

    	//今月送信可能メルマガ件数
    	this.getMailSendAbleCnt();

        //前画面での情報が入力されていればリンクを有効にする
    	//「2. 対象顧客の選択」のリンクを有効にするか否か
        if (this.mgName != null) {
        	this.pan2Flg = true;
        } else {
        	this.pan2Flg = false;
        }
    	//「3. 登録内容の確認」のリンクを有効にするか否か
        if (this.pan2Flg && this.mgTargetKbn != null) {
        	this.pan3Flg = true;
        } else {
        	this.pan3Flg = false;
        }

		return null;
	}

	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schMgName,pageNum00400,sortType00400,pageLimit00400")
	public Class doHmma00400() {

		//一覧画面に遷移
		return Hmma00400Page.class;
	}

	/**
	 * グループ名の入力へ
	 * @return
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties="mgTargetKbn,mgName,mgFromMadd,mgFromName,mgTargetTadd,mgPcwebUrl,mgMbwebUrl," +
					   "mgTargetKokbn,mgTargetSex,mgTargetArea,mgTargetJob,mgTargetGene,mgNote," +
					   "readerSetupFlg,mgSubscribeFlg,mgTargetTaddItems,mgTargetKokbnItems," +
					   "mgTargetSexItems,mgTargetAreaItems,mgTargetJobItems,mgTargetGeneItems," +
					   "mgExceptKokyakuCnt,mgIndividualKokyakuCnt," +
					   "windowRetPage,kyaKanriGrpCd," +
					   "mgTargetKokbnItems,mgTargetSexItems,mgTargetAreaItems," +
					   "mgTargetJobItems,mgTargetGeneItems,kyaKanriGrpCdItems,schAndor,schKyaKeyWord,smgPersonal,smgCompany,smgMan,smgWoman,smgPc,smgMobile")
	public Class doHmma00405()
	throws SRuntimeException, IOException {

		//顧客の利用メール選択へ
		return Hmma00405Page.class;
	}



	/**
	 * 顧客選択方法選択へ
	 * @return
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties="mgTargetKbn,mgName,mgFromMadd,mgFromName,mgTargetTadd,mgPcwebUrl,mgMbwebUrl," +
					   "mgTargetKokbn,mgTargetSex,mgTargetArea,mgTargetJob,mgTargetGene,mgNote," +
					   "readerSetupFlg,mgSubscribeFlg,mgTargetTaddItems,mgTargetKokbnItems," +
					   "mgTargetSexItems,mgTargetAreaItems,mgTargetJobItems,mgTargetGeneItems," +
					   "mgExceptKokyakuCnt,mgIndividualKokyakuCnt," +
					   "windowRetPage,kyaKanriGrpCd," +
					   "mgTargetKokbnItems,mgTargetSexItems,mgTargetAreaItems," +
					   "mgTargetJobItems,mgTargetGeneItems,kyaKanriGrpCdItems,schAndor,schKyaKeyWord,smgPersonal,smgCompany,smgMan,smgWoman,smgPc,smgMobile")
	public Class doHmma00454If()
	throws SRuntimeException, IOException {

		//顧客選択方法選択へ
		return Hmma00454IfPage.class;
	}

	/**
	 * 確認画面への遷移
	 * @return
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties="mgTargetKbn,mgName,mgFromMadd,mgFromName,mgTargetTadd,mgPcwebUrl,mgMbwebUrl," +
					   "mgTargetKokbn,mgTargetSex,mgTargetArea,mgTargetJob,mgTargetGene,mgNote," +
					   "readerSetupFlg,mgSubscribeFlg,mgTargetTaddItems,mgTargetKokbnItems," +
					   "mgTargetSexItems,mgTargetAreaItems,mgTargetJobItems,mgTargetGeneItems," +
					   "mgExceptKokyakuCnt,mgIndividualKokyakuCnt," +
					   "windowRetPage,kyaKanriGrpCd," +
					   "mgTargetKokbnItems,mgTargetSexItems,mgTargetAreaItems," +
					   "mgTargetJobItems,mgTargetGeneItems,kyaKanriGrpCdItems,schAndor,schKyaKeyWord,smgPersonal,smgCompany,smgMan,smgWoman,smgPc,smgMobile")
	public Class doHmma00409()
	throws SRuntimeException, IOException {

		//顧客の一覧へ
		return Hmma00409Page.class;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

		this.doHmma00405999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00405-999");
		this.doHmma00500999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00500-999");
		this.doHmma00507999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00507-999");
		this.doHmma00600999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00600-999");
		this.doHmma00700999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00700-999");
		this.doHmma00557999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00557-999");
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}


	/**
	 * step1と2の矢印画像
	 * @return　
	 */
	public String getstep1to2ImgSrc() {

        if (this.pan2Flg) {
        	return "../../../img/hmma/step/step_on_end.gif";
        } else {
        	return "../../../img/hmma/step/step_on_off_.gif";
        }
	}
	/**
	 * step2のパン屑クラス
	 * @return　
	 */
	public String getstep2PanClass() {

        if (this.pan2Flg) {
        	return "stepEnd";
        } else {
        	return "stepOff";
        }
	}

	/**
	 * step2と3の矢印画像
	 * @return　
	 */
	public String getstep2to3ImgSrc() {

        if (this.pan2Flg && this.pan3Flg) {
        	return "../../../img/hmma/step/step_end_end.gif";
        } else if (this.pan2Flg && !this.pan3Flg) {
        	return "../../../img/hmma/step/step_end_off.gif";
        } else {
        	return "../../../img/hmma/step/step_off_off_.gif";
        }
	}

	/**
	 * step3のパン屑クラス
	 * @return　
	 */
	public String getstep3PanClass() {

        if (this.pan3Flg) {
        	return "stepEnd";
        } else {
        	return "stepOff";
        }
	}
}
