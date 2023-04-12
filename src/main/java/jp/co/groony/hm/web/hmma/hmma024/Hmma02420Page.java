/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;



import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.GoodsSectionLogic;
import jp.co.groony.hm.logic.TenpoGroupLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 商品グループのメンテナンス
 * @author T.Anzawa
 *
 */
public class Hmma02420Page extends Hmma024Page {


/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 順序（追加用）
	 */
	@Required(target="doInsert")
	@NumberLength(integralMax=9, target="doInsert")
	@PageScope
	public Integer dspOrderForIns;
	/**
	 * 商品名（追加用）
	 */
	@Required(target="doInsert")
	@Length(maximum=100, target="doInsert")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doInsert")
	@PageScope
	public String itemNameForIns;

	/**
	 * 部門リスト（登録用）
	 */
	@PageScope
	public List<FormListDto> sectionCdForInsItems;

	/**
	 * 部門（登録用）
	 */
	@PageScope
	public Integer sectionCdForIns;

	/**
	 * LM背景色(#ffffff)（登録用）
	 */
	@PageScope
	public String lmBackgroundColorIns;

	/**
	 * LM文字色(#ffffff)（登録用）
	 */
	@PageScope
	public String lmFontColorIns;

	/**
	 * 売上分類CDリスト（登録用）
	 */
	@PageScope
	public List<FormListDto> salesGroupingCdForInsItems;

	/**
	 * 売上分類（登録用）
	 */
	@PageScope
	@Required(target="doInsert")
	public String salesGroupingCdForIns;

	/**
	 * true:帳票[スタッフ別入金ランキング]に人数を表示（登録用）
	 */
	@PageScope
	public boolean staffMoneyRankingHeadCountFlgForIns;

	// 2018/10/11 追加
	/**
	 * 商品グループ内での商品複数選択不可フラグ（登録用）
	 */
	@PageScope
	public boolean goodsGroupDoubleNoFlgIns;

	/**
	 * 商品グループリストインデックス
	 */
	@PageScope
	public int syohinGIndex;
	/**
	 * 商品グループリスト
	 */
	@PageScope
	public List<GoodsGroupDto> syohinGItems;
	/**
	 * 商品グループリスト項目（商品グループID）
	 */
	@PageScope
	public String itemCd;
	/**
	 * 商品グループリスト項目（商品名）
	 */
	@Required(target="doUpdate")
	@Length(maximum=100, target="doUpdate")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doUpdate")
	@PageScope
	public String itemName;
	/**
	 * 商品グループリスト項目（順序）
	 */
	@Required(target="doUpdate")
	@NumberLength(integralMax=9, target="doUpdate")
	@PageScope
	public Integer dspOrder;

	/**
	 * 商品グループ
	 */
	@PageScope
	public String goodsGroup;

	/**
	 * 商品グループ名
	 */
	@Required(target="doUpdate")
	@Length(maximum=100, target="doUpdate")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doUpdate")
	@PageScope
	public String goodsGroupName;

	/**
	 * 作業時間
	 */
	@Required(target="doUpdate")
	@TimestampConverter(pattern="HH:mm", target="doUpdate")
	@PageScope
	public Timestamp workingHours;

	/**
	 * 店舗グループ名
	 */
	@PageScope
	public String tenpoGroupName;

	/**
	 * 表示用店舗グループ名
	 */
	@PageScope
	public String tenpoGroupNameDisp;

	/**
	 * 売上分類リスト
	 */
	@PageScope
	public List<FormListDto> salesGroupingCdItems;

	/**
	 * 売上分類
	 */
	@PageScope
	@Required(target="doUpdate")
	public String salesGroupingCd;

	/**
	 * true:帳票[スタッフ別入金ランキング]に人数を表示
	 */
	@PageScope
	public boolean staffMoneyRankingHeadCountFlg;

	/**
	 * LM背景色(#ffffff)
	 */
	@PageScope
	public String lmBackgroundColor;

	/**
	 * LM文字色(#ffffff)
	 */
	@PageScope
	public String lmFontColor;

	// 2018/10/11 追加
	/**
	 * 商品グループ内での商品複数選択不可フラグ
	 */
	@PageScope
	public boolean goodsGroupDoubleNoFlg;



/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 選択店舗グループ名
	 */
	@PageScope
	public String selectInsTenpoGroupName;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 店舗リスト
	 */
	@PageScope
	public List<FormListDto> insTenpoGroupItems;

	/**
	 * 店舗名
	 */
	@Required
	@PageScope
	public String insTenpoGroup;

	/**
	 * 店舗リスト
	 */
	@PageScope
	public List<FormListDto> tenpoGroupNoItems;

	/**
	 * 店舗グループ
	 */
	@PageScope
	@Required
	public Integer tenpoGroupNo;

	/**
	 * 店舗グループ(比較用)
	 */
	@PageScope
	public Integer tenpoGroupNoTemp;

	/**
	 * 店舗グループリスト
	 */
	@PageScope
	public List<GoodsGroupDto> tnpGrpList;

	/**
	 * 自分を除いた親店舗グループ格納リスト
	 */
	@SubapplicationScope
	public List<Integer> parentTenpoGroupList;

	/**
	 * 自分を含めた子店舗グループ格納リスト
	 */
	@PageScope
	public List<Integer> childTenpoGroupList;

	/**
	 * 店舗名
	 */
	@PageScope
	public String officeName;

	/**
	 * 作業時間(時)リスト
	 */
	@PageScope
	public List<HashMap<String, String>> workHhItems;

	/**
	 * 作業時間(分)リスト
	 */
	@PageScope
	public List<HashMap<String, String>> workMmItems;

	/**
	 * 作業時間(時)
	 */
	@Required(target="doUpdate")
	@PageScope
	public String workHh;

	/**
	 * 作業時間(分)
	 */
	@Required(target="doUpdate")
	@PageScope
	public String workMm;

	/**
	 * 部門リスト
	 */
	@PageScope
	public List<FormListDto> sectionCdItems;

	/**
	 * 部門ID
	 */
	@PageScope
	public Integer sectionCd;

	/**
	 * 部門名
	 */
	@PageScope
	public String sectionName;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02420Logic hmma02420Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02420";

	/**
	 * 店舗グループロジック
	 */
	public transient TenpoGroupLogic tenpoGroupLogic;

	/**
	 * 商品部門ロジック
	 */
	public transient GoodsSectionLogic goodsSectionLogic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma02420Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		this.famTenpoGroup();
		this.tenpoGroup(true);

		this.tenpoGroupNoItems =this.insTenpoGroupItems =
			this.tenpoGroupLogic.getTenpoGroupLis(
					this.getHansokuUserDto().getCompanyCd(),
					this.getHansokuUserDto().getHaUserId(), true, true, true);

		// 部門リスト取得
		this.sectionCdForInsItems = this.sectionCdItems =
			this.goodsSectionLogic.getFormList(this.hansokuUserDto.getCompanyCd());

		if(isCustomizeNotKeizAndJyusei()){
			// 売上分類リストを取得する
			this.salesGroupingCdForInsItems = hmma02420Logic.selectListSalesGrouping(this.hansokuUserDto.getCompanyCd());
			this.salesGroupingCdItems = this.salesGroupingCdForInsItems;
		}

		//有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = hmma02420Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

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
		//権限設定
		this.setAuthority();

		//商品グループの取得
		//自分を除いた親店舗のサイズが０＝全店　
		if(this.parentTenpoGroupList != null && this.parentTenpoGroupList.size() != 0)
		{
			this.syohinGItems
				= this.hmma02420Logic.selGoodsGroupByFamTgNo
									   (this.getHansokuUserDto().getCompanyCd(),
										this.childTenpoGroupList,
										this.parentTenpoGroupList);
		}else{
			this.syohinGItems
			= this.hmma02420Logic.selGoodsGroupByCoCd
								   (this.getHansokuUserDto().getCompanyCd());
		}
		if (GrStr.isBlank(this.insTenpoGroup)) {
			this.insTenpoGroup = this.getHansokuUserDto().getTenpoGroupNo().toString();
		}
		this.selectInsTenpoGroupName = this.selectTenpoGroupName;

		this.syohinGItems = this.hmma02420Logic.getGoodsAndTenpo(this.syohinGItems);

		// 画面表示用データ作成
		SimpleDateFormat hhSdf = new SimpleDateFormat("HH");
		SimpleDateFormat mmSdf = new SimpleDateFormat("mm");

		for (GoodsGroupDto ggDto : this.syohinGItems) {
			// 現在の設定値（時）
			if(null == ggDto.getWorkingHours())
				ggDto.setWorkHh(null);
			else
				ggDto.setWorkHh(hhSdf.format(GrDate.calendarToTimestamp(GrDate.cnvTimestamp2Calendar(ggDto.getWorkingHours()))));

			// 作業時間（時）のリストボックス表示データ(select の option)作成
			ggDto.setWorkHhItems(new ArrayList<HashMap<String, String>>());
			HashMap<String, String> hashMap = new HashMap<String, String>();
			hashMap.put("label", "－");
			hashMap.put("value", "-1");
			ggDto.getWorkHhItems().add(hashMap);
			for(int i=0; i < 21; i++) {
				hashMap = new HashMap<String, String>();
				String dspStr = String.format("%1$02d", i);
				hashMap.put("label", dspStr);
				hashMap.put("value", dspStr);
				ggDto.getWorkHhItems().add(hashMap);
			}

			// 現在の設定値（分）
			if(null == ggDto.getWorkingHours())
				ggDto.setWorkMm(null);
			else
				ggDto.setWorkMm(mmSdf.format(GrDate.calendarToTimestamp(GrDate.cnvTimestamp2Calendar(ggDto.getWorkingHours()))));

			// 作業時間（分）のリストボックス表示データ(select の option)作成
			ggDto.setWorkMmItems(new ArrayList<HashMap<String, String>>());
			hashMap = new HashMap<String, String>();
			hashMap.put("label", "－");
			hashMap.put("value", "-1");
			ggDto.getWorkMmItems().add(hashMap);
			for(int i=0; i < 60; i+=5) {
				hashMap = new HashMap<String, String>();
				String dspStr = String.format("%1$02d", i);
				hashMap.put("label", dspStr);
				hashMap.put("value", dspStr);
				ggDto.getWorkMmItems().add(hashMap);
			}
		}

		return null;
	}

	/**
	 * 親店舗グループNO・子店舗グループNO取得
	 *
	 * @return
	 */
	public Class<?> famTenpoGroup(){

		//親店舗用リスト
		this.parentTenpoGroupList = new ArrayList<Integer>();
		//子店舗用リスト
		this.childTenpoGroupList = new ArrayList<Integer>();

		//自分を含めた親店舗一覧を取得する。
		List<TenpoGroupDto> tnpList = this.tenpoGroupLogic.getUpTenpoGroupList(this.getHansokuUserDto().getTenpoGroupNo());

		for(TenpoGroupDto tgDto:tnpList){
			//自分を除いた親店舗情報を追加する。
			if(!tgDto.getTenpoGroupNo().equals(this.hansokuUserDto.getTenpoGroupNo())){
				this.parentTenpoGroupList.add(tgDto.getTenpoGroupNo());
			}
		}

		//自店舗の権限内にある店舗一覧を取得する。
		List<TenpoGroupDto> tgList =
			this.tenpoGroupLogic.getTenpoGroup(
					this.getHansokuUserDto().getCompanyCd(),
					this.getHansokuUserDto().getHaUserId(), true, true, true);

		for(TenpoGroupDto tgDto:tgList){
			this.childTenpoGroupList.add(tgDto.getTenpoGroupNo());
		}

		return null;
	}


	/**
	 * 追加
	 * @return
	 */
	public Class<?> doInsert(){

		this.tenpoGroup(true);
		//登録（汎用マスタ）
		this.hmma02420Logic.insGoodsGroupIns(this);

		//入力領域のクリア
		this.dspOrderForIns = null;
		this.itemNameForIns = null;
		this.salesGroupingCdForIns = null;
		this.sectionCdForIns = null;
		this.staffMoneyRankingHeadCountFlgForIns = false;
		this.lmBackgroundColorIns = null;
		this.lmFontColorIns = null;

		// 2018/10/11 追加
		// 商品グループ内での商品複数選択不可フラグ（登録用）
		this.goodsGroupDoubleNoFlgIns = false;

		return null;
	}

	/**
	 * 更新
	 * @return
	 */
	public Class<?> doUpdate() {

		this.tenpoGroup(true);

		for (GoodsGroupDto ggDto : this.syohinGItems) {
			if (ggDto.isEditFlg()) {
				if(!GrStr.isBlank(ggDto.getWorkHh()) && !GrStr.isBlank(ggDto.getWorkMm()) && !"-1".equals(ggDto.getWorkHh()) && !"-1".equals(ggDto.getWorkMm()))
					ggDto.setWorkingHours(GrDate.strToTimestamp( ggDto.getWorkHh() + ":" + ggDto.getWorkMm(), "HH:mm"));
				else
					ggDto.setWorkingHours(null);

				//更新
				this.hmma02420Logic.updGoodsGroup(ggDto, this.getHansokuUserDto());
				this.hmma02420Logic.updGoodsByTenpoGroupNo(ggDto, this.getHansokuUserDto());
			}
		}
		return null;
	}

	/**
	 * 削除
	 * @return
	 */
	public Class<?> doDelete() {

		this.tenpoGroup(true);
		//削除
		this.hmma02420Logic.delSyohinGroup(this.syohinGItems.get(this.syohinGIndex));

		return null;
	}

	/**
	 * 業務商品グループへ遷移
	 * @return
	 */
	public Class doHmma02426(){
		return Hmma02426Page.class;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/**
	 * 店舗グループ処理
	 *
	 * @param groupFlg	店舗単独時：false  店舗グループ時：true
	 * @author shimajiri;2010/07/27
	 */
	protected void tenpoGroup(boolean groupFlg){
		//店舗グループリスト取得
		this.insTenpoGroupItems =
			this.tenpoGroupLogic.getTenpoGroupLis(
					this.getHansokuUserDto().getCompanyCd(),	//会社コード
					this.getHansokuUserDto().getHaUserId(),		//販促ユーザＩＤ
					groupFlg,									//所属権限グループ表示（グループ単位の時true）
					groupFlg, 									//権限内店舗グループ表示（グループ単位の時true）
					true);										//権限内単独店舗表示
		//店舗グループ初期値セット(リスト存在する場合)
		if( GrStr.isBlank(this.insTenpoGroup) && this.insTenpoGroupItems.size() >= 1 )
			this.insTenpoGroup = this.insTenpoGroupItems.get(0).getValue();
		//選択店舗グループ名取得
		if( !GrStr.isBlank(this.insTenpoGroup) )
			this.selectTenpoGroupName =
				this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.insTenpoGroup)).getTenpoGroupName();
		//権限店舗グループ区分セット
		if( this.insTenpoGroupItems.size() >= 1 )
			this.kengenTenpoGroupKbn = this.tenpoGroupLogic.kengenTnpoGroupDto.getTenpoGroupKbn();
		this.famTenpoGroup();
	}




	// 2018/10/11 追加(start)
	// 商品二重選択可否フラグ（フラグが存在する場合に二重化不可とする）
	// PC側、Mobile側、いずれかまたは両方のLiveMembersが有効時に許可する（管理画面のみ２種類チェック）
	public boolean isReservationGoodsDoubleFlg() {
		Integer companyCd = this.hansokuUserDto.getCompanyCd();
		String hmReservationGoodsDoubleFlg = this.hmCommonLogic.getStrParam(companyCd, null, HmConst.HMMK_RESERVATION_GOODS_GROUP_NOT_DOUBLE);
		if(hmReservationGoodsDoubleFlg != null && !hmReservationGoodsDoubleFlg.trim().equals("")){
			if(HmConst.HM_CUSTOMIZE_ON.equals(hmReservationGoodsDoubleFlg)){
				return true;
			} else {
				String[] office_list = hmReservationGoodsDoubleFlg.split("[, :;\\.]");
				for (String s : office_list) {
					if(chkOfficeCdNumber(s)){
						return true;
					}
				}
			}
		}

		hmReservationGoodsDoubleFlg = this.hmCommonLogic.getStrParam(companyCd, null, HmConst.HMML_RESERVATION_GOODS_GROUP_NOT_DOUBLE);
		if(hmReservationGoodsDoubleFlg != null && !hmReservationGoodsDoubleFlg.trim().equals("")){
			if(HmConst.HM_CUSTOMIZE_ON.equals(hmReservationGoodsDoubleFlg)){
				return true;
			} else {
				String[] office_list = hmReservationGoodsDoubleFlg.split("[, :;\\.]");
				for (String s : office_list) {
					if(chkOfficeCdNumber(s)){
						return true;
					}
				}
			}
		}

		return false;
	}


	// 数字か判定（正の整数のみ）
	public boolean chkOfficeCdNumber(String officeCd) {
		boolean flgDigit = true;

		for (int i = 0; i < officeCd.length(); i++) {
			flgDigit = Character.isDigit(officeCd.charAt(i));
			if (!flgDigit) {
				break;
			}
		}

		return flgDigit;
	}
	// 2018/10/11 追加(end)



	/*----------------------------------------------*/
	/* 画面遷移メソッド								*/
	/*----------------------------------------------*/

	/**
	 * 商品一覧
	 * @return
	 */
	public Class<?> doHmma02400() {

		return Hmma02400Page.class;
	}
	/**
     *月会費制-購入一覧画面遷移
     * @return
     */
    public Class<?> doHmma024E5() {
        return Hmma024E5Page.class;
    }
	/**
	 * よく使う商品
	 * @return Class
	 */
	public Class<?> doGoodsFrequently() {

		return Hmma02460Page.class;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getSgrowStyleClass() {
		return (this.syohinGIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : "";
	}

//	/**
//	 * 更新
//	 * @author shimajiri;2010/07/26
//	 * @return
//	 */
//	public String getupdateLinkOnclick(){
//		return "checkWorkTime('includeChildBody:hmma02420Form:syohinGItems:"+this.syohinGIndex+":doUpdate');";
//	}

	/**
	 * 削除
	 * @author shimajiri;2010/07/26
	 * @return
	 */
	public String getdeleteLinkOnclick(){
		return "linkSubmit('includeChildBody:hmma02420Form:syohinGItems:"+this.syohinGIndex+":doDelete');";
	}

//	/**
//	 * 更新ボタン
//	 * @author shimajiri;2010/07/26
//	 * @return
//	 */
//	public String getdoUpdateOnclick(){
//		return "return updateConfirm02420(" + this.syohinGIndex + ");";
//	}

	/**
	 * 店舗編集の可能フラグ
	 */
	public boolean isTenpoGroupEditFlg() {
		return this.syohinGItems.get(this.syohinGIndex).isEditFlg();
	}

	/**
	 * 店舗編集の不可フラグ
	 */
	public boolean isNotTenpoGroupEditFlg() {
		return !this.syohinGItems.get(this.syohinGIndex).isEditFlg();
	}

	/**
	 * 店舗切り替えボタン表示可否
	 * @return 単独店舗権限以外表示
	 */
	public boolean getTenpoGroup(){

		if( !HmConst.TENPO_GROUP_KBN_ONE.equals(this.kengenTenpoGroupKbn) ){
			//表示
			return true;
		}else{
			//非表示
			return false;
		}

	}


	public String gettenpoSelectOnclick(){
		return "openTenpoGroupDialog(true,'"+this.syohinGIndex+"',true);";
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

	/**
	 * 商品グループ0件の場合true、それ以外false
	 * @return
	 */
	public boolean isSyohinGItemsZero(){
		if(this.syohinGItems == null || this.syohinGItems.size() == 0)return true;
		return false;
	}

}
