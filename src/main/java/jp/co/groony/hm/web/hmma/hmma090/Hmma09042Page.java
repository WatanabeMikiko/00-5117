package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.OfficeRaitenDokiDto;
import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.hm.dto.RaitenDokiGroupMappingDto;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.Required;

public class Hmma09042Page extends Hmma090Page {

	/**
	 * 画面ロジック
	 */
	public transient Hmma09042Logic hmma09042Logic;

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/
	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * POS管理DTO
	 */
	@PageScope
	public PosSystemManageDto psmDto;

	/**
	 * オフィスグループコード
	 * 編集画面へ引き渡す
	 */
	@SubapplicationScope
	public Integer officeCd;

	/**
	 * 初回来店動機
	 */
	@PageScope
	public Boolean psmRaitenDouki;

	private static final String PAGE_ID = "hmma_hmma090_hmma09043";

	/**
	 * 一括設定用フラグ
	 */
	@SubapplicationScope
	public boolean allSetSW;

	/**
	 * 店舗来店動機リストインデックス
	 */
	@PageScope
	public Integer officeRaitenDokiIndex;

	/**
	 * 店舗来店動機リスト
	 */
	@PageScope
	public List<OfficeRaitenDokiDto> officeRaitenDokiItems;

	/**
	 * 表示順
	 */
	@Required(target="doUpdateRaitenDoki")
	@NumberLength(integralMax=9, target="doUpdateRaitenDoki")
	@PageScope
	public Integer dspOrder;

	/**
	 * 来店動機名
	 */
	@PageScope
	public String raitenDokiNm;

	/**
	 * 表示・非表示
	 */
	@Required(target="doUpdateRaitenDoki")
	@PageScope
	public String dspKbn;

	/**
	 * 表示・非表示リスト
	 */
	@SubapplicationScope
	public List<FormListDto> dspKbnItems;

	/**
	 * 紹介フラグ(true:紹介、false:紹介以外)
	 */
	@SubapplicationScope
	public boolean introductionFlag;

	/**
	 * 新患数表示フラグ(true:表示、false:非表示)
	 */
	@SubapplicationScope
	public boolean newPatientDispFlag;

	/**
	 * 自賠責新規表示フラグ(true:表示、false:非表示)
	 */
	@SubapplicationScope
	public boolean carInsuranceNewDispFlag;

	/**
	 * 保険来院経路表示フラグ(true:表示、false:非表示)
	 */
	@SubapplicationScope
	public boolean insuranceRouteDispFlag;

	/**
	 * 自賠責来院経路表示フラグ(true:表示、false:非表示)
	 */
	@SubapplicationScope
	public boolean carInsuranceRouteDispFlag;

	/**
	 * true エクスパンド用
	 */
	@PageScope
	public boolean customizeEXPAND = false;

	/**
	 * true RINX用
	 */
	@PageScope
	public boolean customizeRINX = false;

	/**
	 * オフィスグループリスト
	 */
	@SubapplicationScope
	public List<OfficeDto> officeItems;

	/**
	 * オフィスグループ一覧のインデックス
	 */
	public int officeIndex;

	/**
	 * 店舗TBL Dao
	 */
	public OfficeDao officeDao;

	/**
	 * オフィス名
	 */
	@SubapplicationScope
	public String ofName;
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/**
	 * 来店動機リスト
	 */
	@SubapplicationScope
	public List<RaitenDokiGroupMappingDto> raitenItems;

	/**
	 *
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {

//		たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma09042Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

//		//有効機能の取得
//		if (appFunctionCds == null) {
//			appFunctionCds = hmma09042Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
//		}

		// 表示・非表示リストを取得する
		this.dspKbnItems = this.hmCommonLogic.getFormList( null, HmConst.HCD_DSP_KBN);

		// エクスパンド
		this.customizeEXPAND = this.isCustomizeExpand();

		// RINX
		this.customizeRINX = this.isCustomizeRinx();

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//select
		if(psmDto == null){
			this.psmDto = hmma09042Logic.selectOffice(this.getHansokuUserDto().getCompanyCd(),officeCd);

				if(psmDto != null && allSetSW == false){
					//初期値設定
					this.psmRaitenDouki = this.psmDto.isPsmRaitenDouki();
					if (this.psmRaitenDouki == null) this.psmRaitenDouki = false;
				}else{
					this.psmRaitenDouki = false;
				}
		}

		//店舗で取得
		if(!this.allSetSW){
			this.officeRaitenDokiItems = hmma09042Logic.selectListRaitenDoki(
					this.getHansokuUserDto().getCompanyCd(),officeCd);
		} else {
		//一括設定
			this.officeRaitenDokiItems = hmma09042Logic.selectRaitenDoki(
					this.getHansokuUserDto().getCompanyCd(), HmConst.HCD_RAITEN_CD);
		}
		return null;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 初回来店動機設定
	 */
	public Class<?> doUpdate() {
		int ret = 0;
		ret = this.hmma09042Logic.isCanEditPsmRaitenDouki(this);
		if (1 == ret) {
			throw new SRuntimeException("Eapp1940");
		}

		this.hmma09042Logic.updPsmRaitenDouki(this);

		return Hmma09041Page.class;
	}

	/**
	 * 店舗来店動機を更新
	 * @return
	 */
	public Class<?> doUpdateRaitenDoki() {

		//店舗ごとに設定
		if(!this.allSetSW){
			for(OfficeRaitenDokiDto raiten : this.officeRaitenDokiItems) {
				this.hmma09042Logic.updateOfficeRaitenDoki(raiten, this.getHansokuUserDto());
			}
		} else {
			//一括設定
			this.officeItems = this.hmma09042Logic.selectOfAll(this.getHansokuUserDto().getCompanyCd());

			for(OfficeDto o : this.officeItems) {
				for(OfficeRaitenDokiDto raiten : this.officeRaitenDokiItems) {

					raiten.setOfficeCd(o.getOfficeCd());
					this.hmma09042Logic.updateOfficeRaitenDoki(raiten, this.getHansokuUserDto());
				}
			}
		}
		return null;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getSgrowStyleClass() {

		String ret = HmConst.CLASS_CELL_RIGHT;

		//奇数行
		if((officeRaitenDokiIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		return ret;
	}
}
