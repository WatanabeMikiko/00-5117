/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import javax.faces.internal.FacesMessageUtil;
import javax.faces.validator.Validator;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.util.GrNumeric;
import jp.co.groony.util.GrStr;

/**
 * 担当者休日設定 - 担当者一覧
 * @author kakuta
 *
 */
public class Hmma09081Page extends Hmma090Page {

/*----------------------------------------------*/
/* 定数											*/
/*----------------------------------------------*/
	/**
	 * スタッフ 性別 スタイル 男性
	 */
	private static final String ICO_SEX_EP_MAN = "icoManEP";
	/**
	 * スタッフ 性別 スタイル 女性
	 */
	private static final String ICO_SEX_EP_WOMAN = "icoWomanEP";
	/**
	 * スタッフ 性別 スタイル その他
	 */
	private static final String ICO_SEX_EP_OTHER = "icoOthersexEP";

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 選択肢
	 */
	@PageScope
	public List<FormListDto> tenpoGroupItems;
	/**
	 * 店舗コード
	 *
	 * 部門との紐付け画面に渡される
	 */
	@RedirectScope
	public Integer tenpoGroup;
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit09081Items;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * １ページのデータ件数リストインデックス
	 */
	@PageScope
	public int pageLimit09081Index;

	/**
	 * 店舗グループ一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit09081;
/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page09081;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg09081;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum09081;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg09081;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg09081;

	/**
	 * ページ番号
	 */
	@SubapplicationScope
	public int pageNum09081;
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 担当者一覧
	 */
	@SubapplicationScope
	public List<HansokuUserDto> hansokuUserItems;

	/**
	 * 担当者一覧（全件）
	 */
	@SubapplicationScope
	public List<HansokuUserDto> hansokuUserFullItems;

	/**
	 * 担当者Index
	 */
	@PageScope
	public Integer hansokuUserIndex;

	/**
	 * ユーザ名
	 */
	@PageScope
	public String haUserName;

	/**
	 * 所属店舗
	 */
	@PageScope
	public String tenpoGroupName;

	/**
	 * 表示用所属店舗
	 */
	@PageScope
	public String tenpoGroupNameDisp;

	/**
	 * 販促ユーザDTO
	 * 部門との紐付け画面に選択スタッフとして渡す
	 */
	@RedirectScope
	public HansokuUserDto targetHansokuUserDto;

	/**
	 * 予約対応可能人数
	 */
	@Required(target="doUpdate")
	@PageScope
	public Integer reservationCapacity;

	/**
	 * 予約対応可能人数入力時のエラーメッセージ
	 */
	@PageScope
	public String reservationCapacityErMsg;

	/**
	 * WEB予約可能人数
	 */
	@PageScope
	public Integer reservationCapacityWeb;

	/**
	 * WEB予約可能人数入力時のエラーメッセージ
	 */
	@PageScope
	public String reservationCapacityWebErMsg;

	/**
	 * 性別
	 */
	@PageScope
	public String haUserSex;

	/**
	 * 職種コード
	 */
	@PageScope
	public Integer userRoleCd;

	/**
	 * WEB予約優先順位
	 */
	@PageScope
	@LongRange(minimum = 1, maximum = 99999)
	public Integer reservationWebPriority;

	/**
	 * WEB予約優先順位の入力時のエラーメッセージ
	 */
	@PageScope
	public String reservationWebPriorityErMsg;

	/**
	 * 施術可能フラグ
	 */
	@PageScope
	public Boolean treatmentAvailableFlg;

	/**
	 * 予約対応可能人数リスト(select用データ)
	 */
	@PageScope
	public List<HashMap<String, String>> reservationCapacityItems;

	/**
	 * 予約対応可能人数リスト(select用データ)
	 */
	@PageScope
	public Integer reservationCapacityIndex;

	/**
	 * WEB予約可能人数リスト(select用データ)
	 */
	@PageScope
	public List<HashMap<String, String>> reservationCapacityWebItems;

	/**
	 * WEB予約可能人数リスト(select用データ)
	 */
	@PageScope
	public Integer reservationCapacityWebIndex;

	/**
	 * 職種リスト
	 */
	@PageScope
	public List<FormListDto> userRoleCdItems;

	/**
	 * 担当者自動振分設定フラグ
	 */
	@PageScope
	public boolean autoStaffAssignSettingFlg;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma09081Logic hmma09081Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma09081";
	/**
	 * 販促ユーザDAO
	 */
	public transient HansokuUserDao hansokuUserDao;

	/**
	 * 店舗グループ用Dao
	 */
	public TenpoGroupDao tenpoGroupDao;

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

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma09081Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());


		//保持データ取得
		if (this.hansokuUserFullItems == null) {
			if(isSpredUserDispOrder()) {
				this.hansokuUserFullItems =
					this.hmma09081Logic.getHansokuUserListCst(this.getHansokuUserDto().getCompanyCd(), this.tenpoGroup, null, null);
			}else {
				this.hansokuUserFullItems =
					this.hmma09081Logic.getHansokuUserList(this.getHansokuUserDto().getCompanyCd(), this.tenpoGroup, null, null);
			}

		}

		//職種リスト取得
		userRoleCdItems = this.hmma09081Logic.getUserRoleList(this.getHansokuUserDto().getCompanyCd());

		//店舗の設定
		if (this.tenpoGroupItems == null) {
			this.tenpoGroupItems = this.tenpoGroupLogic.getTenpoGroupLis(
					this.hansokuUserDto.getCompanyCd(),
					this.hansokuUserDto.getHaUserId(), true, true, true);
		}

		//担当者自動振分設定フラグ
		this.autoStaffAssignSettingFlg
				= HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMMA090_AUTO_STAFF_ASSIGN_SETTING));

		this.serch(false);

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


		// 予約対応可能人数リスト設定
		for(HansokuUserDto huDto : this.hansokuUserItems) {
			List<HashMap<String, String>> huListItems = this.createListBoxData();
			huDto.setReservationCapacityItems(huListItems);
			huDto.setReservationCapacityWebItems(huListItems);
		}

		return null;
	}

	/**
	 * 検索
	 * @param initPageFlg
	 */
	public void serch(final boolean initPageFlg) {

		// 入力内容の保存
		this.saveInputValue();

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit09081Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 表示データ件数取得
		this.allDataCnt = this.hmma09081Logic.getHansokuUserCount(this.getHansokuUserDto().getCompanyCd(), this.tenpoGroup);

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 表示データ取得
		if(isSpredUserDispOrder()) {
			this.hansokuUserItems =
				this.hmma09081Logic.getHansokuUserListCst(this.getHansokuUserDto().getCompanyCd(), this.tenpoGroup, this.dispCntFrom, this.dispCntTo);
		}else {
			this.hansokuUserItems =
					this.hmma09081Logic.getHansokuUserList(this.getHansokuUserDto().getCompanyCd(), this.tenpoGroup, this.dispCntFrom, this.dispCntTo);
		}

		// 入力内容の取得
		this.loadInputValue();

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);
	}

	/**
	 * pagerによる画面遷移時の入力内容を保存
	 */
	public void saveInputValue() {
		if (this.hansokuUserItems != null) {
			for (HansokuUserDto dto : (List<HansokuUserDto>) this.hansokuUserItems) {
				for (HansokuUserDto dtoSave : (List<HansokuUserDto>) this.hansokuUserFullItems) {
					if (dto.getHaUserId().equals(dtoSave.getHaUserId())) {
						dtoSave.setReservationCapacity(dto.getReservationCapacity());
						dtoSave.setReservationCapacityErMsg(dto.getReservationCapacityErMsg());
						dtoSave.setUserRoleCd(dto.getUserRoleCd());
						dtoSave.setReservationCapacityWeb(dto.getReservationCapacityWeb());
						dtoSave.setReservationCapacityWebErMsg(dto.getReservationCapacityWebErMsg());
						dtoSave.setTreatmentAvailableFlg(dto.getTreatmentAvailableFlg());
						dtoSave.setReservationWebPriority(dto.getReservationWebPriority());
						dtoSave.setReservationWebPriorityErMsg(dto.getReservationWebPriorityErMsg());
					}
				}
			}
		}
	}

	/**
	 * pagerによる画面遷移時の入力内容の取得
	 */
	public void loadInputValue() {
		if (this.hansokuUserItems != null) {
			for (HansokuUserDto dto : (List<HansokuUserDto>) this.hansokuUserItems) {
				for (HansokuUserDto dtoSave : (List<HansokuUserDto>) this.hansokuUserFullItems) {
					if (dto.getHaUserId().equals(dtoSave.getHaUserId())) {
						dto.setReservationCapacity(dtoSave.getReservationCapacity());
						dto.setReservationCapacityErMsg(dtoSave.getReservationCapacityErMsg());
						dto.setUserRoleCd(dtoSave.getUserRoleCd());
						dto.setReservationCapacityWeb(dtoSave.getReservationCapacityWeb());
						dto.setReservationCapacityWebErMsg(dtoSave.getReservationCapacityWebErMsg());
						dto.setTreatmentAvailableFlg(dtoSave.getTreatmentAvailableFlg());
						dto.setReservationWebPriority(dtoSave.getReservationWebPriority());
						dto.setReservationWebPriorityErMsg(dtoSave.getReservationWebPriorityErMsg());
					}
				}
			}
		}
	}

	public Validator getReservationCapacityValidator() {


		return null;
	}

	/**
	 * 通常検索ボタン処理
	 */
	public Class<?> doSerchTenpo() {

		// 入力内容の保存
		this.saveInputValue();

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit09081Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 表示データ件数取得
		this.allDataCnt = this.hmma09081Logic.getHansokuUserCount(this.getHansokuUserDto().getCompanyCd(), this.tenpoGroup);

		//ページ遷移情報を設定
		this.setPageMoveInfo(false);

		// 表示データ取得
		if(isSpredUserDispOrder()) {
			this.hansokuUserItems =
				this.hmma09081Logic.getHansokuUserListCst(this.getHansokuUserDto().getCompanyCd(), this.tenpoGroup, this.dispCntFrom, this.dispCntTo);
		}else {
			this.hansokuUserItems =
				this.hmma09081Logic.getHansokuUserList(this.getHansokuUserDto().getCompanyCd(), this.tenpoGroup, this.dispCntFrom, this.dispCntTo);
		}

		// 入力内容の取得
		this.loadInputValue();

		//ページ遷移情報を設定
		this.setPageMoveInfo(false);


		return null;
	}

	/**
	 * 更新処理
	 * @return
	 * @throws IOException
	 */
	public Class<?> doUpdate() throws IOException {
		this.saveInputValue();

		boolean blnChk = true;
		if (this.hansokuUserFullItems == null) {
			blnChk = false;
		}

		boolean blnChkWeb = false;

		//LiveMembers予約優先順位入力必須チェックフラグ
		boolean blnChkReservationWebPriorityRequired = false;
		//LiveMembers予約優先順位重複フラグ
		boolean blnChkReservationWebPriorityOverlap = false;

		//重複を行うためのLiveMembers予約優先順位毎のユーザリストを作成する
		Map<Integer, List<HansokuUserDto>> reservationWebPriorityUserListMap = new TreeMap<Integer, List<HansokuUserDto>>();
		for (HansokuUserDto hansokuUserDto : (List<HansokuUserDto>) this.hansokuUserFullItems) {
			Integer reservationWebPriorityTemp = hansokuUserDto.getReservationWebPriority();
			if(reservationWebPriorityTemp != null) {
				List<HansokuUserDto> userListTemp;
				if(reservationWebPriorityUserListMap.containsKey(reservationWebPriorityTemp)) {
					userListTemp = reservationWebPriorityUserListMap.get(reservationWebPriorityTemp);
				}else {
					userListTemp = new ArrayList<HansokuUserDto>();
				}
				userListTemp.add(hansokuUserDto);
				reservationWebPriorityUserListMap.put(reservationWebPriorityTemp, userListTemp);
			}
		}

		for (HansokuUserDto dtoSave : (List<HansokuUserDto>) this.hansokuUserFullItems) {
			if (dtoSave.getReservationCapacity() == null) {
				dtoSave.setReservationCapacityErMsg("半角数字で入力してください。");
				blnChk = false;
			} else if (!this.isCustomizeReservationCapacity() && (dtoSave.getReservationCapacity() < 0 || dtoSave.getReservationCapacity() > 5)) {
				dtoSave.setReservationCapacityErMsg("０～５が有効範囲です。");
				blnChk = false;
			} else if (this.isCustomizeReservationCapacity() && (dtoSave.getReservationCapacity() < 0 || dtoSave.getReservationCapacity() > 100)) {
				dtoSave.setReservationCapacityErMsg("0～100が有効範囲です。");
				blnChk = false;
			} else {
				dtoSave.setReservationCapacityErMsg("");
			}

			//WEB予約可能人数が対応可能人数を超える
			if (dtoSave.getReservationCapacityWeb() != null && dtoSave.getReservationCapacityWeb() > dtoSave.getReservationCapacity()) {
				dtoSave.setReservationCapacityWebErMsg("対応可能人数を超えています。");
				blnChk = false;
				blnChkWeb = true;
			}

			if(this.autoStaffAssignSettingFlg) {
				//LiveMembers予約優先順位のエラーメッセージクリア
				dtoSave.setReservationWebPriorityErMsg("");
				//LiveMembers予約優先順位が入力されていない
				Integer reservationWebPriority = dtoSave.getReservationWebPriority();
				if(reservationWebPriority == null) {
					blnChk = false;
					blnChkReservationWebPriorityRequired = true;
					dtoSave.setReservationWebPriorityErMsg("値を入力してください。");
				}else {
					//LiveMembers予約優先順位が重複している
					List<HansokuUserDto> reservationWebPriorityUserList = reservationWebPriorityUserListMap.get(reservationWebPriority);
					if(reservationWebPriorityUserList != null && reservationWebPriorityUserList.size() > 1) {
						blnChk = false;
						blnChkReservationWebPriorityOverlap = true;
						dtoSave.setReservationWebPriorityErMsg("重複しています。");
					}
				}
			}

		}

		//WEB予約可能人数のエラーが無ければ消す
		if (!blnChkWeb) {
			for (HansokuUserDto dtoSave : (List<HansokuUserDto>) this.hansokuUserFullItems) {
				dtoSave.setReservationCapacityWebErMsg("");
			}
		}

		this.loadInputValue();
		if (blnChk == true) {
			this.hmma09081Logic.doReservationCapacityUpdate(this.getHansokuUserDto().getCompanyCd(),this.hansokuUserFullItems);
			FacesMessageUtil.addInfoMessage("Iapp1917");


		} else {
			if (blnChkWeb) {
				throw new SRuntimeException("Eapp1943");
			} else if(blnChkReservationWebPriorityRequired) {
				throw new SRuntimeException("Eapp1986");
			} else if(blnChkReservationWebPriorityOverlap) {
				StringBuilder message = new StringBuilder();
				message.append("<table>");
				for(Map.Entry<Integer, List<HansokuUserDto>> entry : reservationWebPriorityUserListMap.entrySet()) {
					List<HansokuUserDto> overlapUserList = entry.getValue();
					if(overlapUserList != null && overlapUserList.size() > 1) {
						message.append("<tr>");
						message.append("<td align=\"right\">");
						message.append(entry.getKey().toString());
						message.append("</td>");
						message.append("<td>");
						message.append(":");
						message.append(Integer.valueOf(overlapUserList.size()).toString());
						message.append("個");
						message.append("（");
						boolean firstFlag = true;
						for(HansokuUserDto overlapUser : overlapUserList) {
							if(firstFlag) {
								firstFlag = false;
							}else {
								message.append("、");
							}
							message.append(overlapUser.getHaUserName());
						}
						message.append("）");
						message.append("</td>");
						message.append("</tr>");
					}
				}
				message.append("</table>");
				throw new SRuntimeException("Eapp1987", new String[]{message.toString()});
			} else {
				throw new SRuntimeException("Eapp1913");
			}
		}
		return null;
	}


	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma09081Page.class;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page09081 == null ? 0 : this.page09081;
		this.clkPrevFlg = this.clkPrevFlg09081 == null ? false : this.clkPrevFlg09081;
		this.clkNextFlg = this.clkNextFlg09081 == null ? false : this.clkNextFlg09081;
		this.clkLastFlg = this.clkLastFlg09081 == null ? false : this.clkLastFlg09081;
		this.lastPageNum = this.lastPageNum09081 == null ? 0 : this.lastPageNum09081;

		this.page09081 = null;
		this.clkPrevFlg09081 = null;
		this.clkNextFlg09081 = null;
		this.clkLastFlg09081 = null;
		this.lastPageNum09081 = null;
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage090('09081','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage090('09081','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}


	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit09081Items.get( this.pageLimit09081Index );

		if( null == this.pageLimit09081 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit09081 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit09081Items.get( this.pageLimit09081Index );

		this.pageLimit09081 = formListDto.getValue();

		//再検索
		this.serch(false);

		return null;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma09081Form:pageLimit09081Items:" + this.pageLimit09081Index + ":doSelectPageLimit');";
	}

	/**
	 * 商品部門との紐付けボタンオンクリックイベント
	 * @return
	 */
	public String getDoHmma090B9LinkOnclick() {
		return 	"linkSubmit('includeChildBody:hmma09081Form:hansokuUserItems:" + this.hansokuUserIndex + ":doHmma090B9');";
	}

	/**
	 * 設定するボタンオンクリックイベント
	 * @return
	 */
	public String getDoHmma09082LinkOnclick() {
		return 	"linkSubmit('includeChildBody:hmma09081Form:hansokuUserItems:" + this.hansokuUserIndex + ":doHmma09082');";
	}

	/**
	 * 施術時間調整ボタンオンクリックイベント
	 * @return
	 */
	public String getDoHmma090D2LinkOnclick() {
		return 	"linkSubmit('includeChildBody:hmma09081Form:hansokuUserItems:" + this.hansokuUserIndex + ":doHmma090D2');";
	}

	/**
	 * ヘルプ設定ボタンオンクリックイベント
	 * @return
	 */
	public String getDoHmma090A5LinkOnclick() {
		return 	"linkSubmit('includeChildBody:hmma09081Form:hansokuUserItems:" + this.hansokuUserIndex + ":doHmma090A5');";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getTempoGrouprowsStyleClass() {
		return (this.hansokuUserIndex + 1) % 2 == 0 ? "" : HmConst.CLASS_TABLE_ALT;
	}


	/**
	 * 性別 ICON 切替 ダイナミックプロパティ
	 * @return cssクラス名
	 */
	public String getIcoSexStyleClass() {

		if(GrStr.isBlank(this.haUserSex)) {
			return ICO_SEX_EP_OTHER;
		} else if(HmConst.SEX_MAN.equals(this.haUserSex)) {
			return ICO_SEX_EP_MAN;
		} else if(HmConst.SEX_WOMAN.equals(this.haUserSex)) {
			return ICO_SEX_EP_WOMAN;
		} else {
			return ICO_SEX_EP_OTHER;
		}
	}

	/**
	 * ヘルプ設定ボタン 活性・不活性化によるクラス指定
	 * @return
	 */
	public String getDoHmma090A5LinkClass() {

		if (HmConst.TENPO_GROUP_KBN_ALL.equals(this.hansokuUserItems.get(this.hansokuUserIndex).getTenpoGroupKbn())) {
			return "btn btn_4c_disabled mr10";
		} else {
			TenpoGroupDto tenpoGroupDto = tenpoGroupDao.selectById(this.hansokuUserItems.get(this.hansokuUserIndex).getTenpoGroupNo());
			if(tenpoGroupDto != null && tenpoGroupDto.getOyaTenpoGroupNo() == null) {
				return "btn btn_4c mr10";
			} else {
				return "btn btn_4c_disabled mr10";
			}
		}
	}

	/**
	 * 対応不可商品設定ボタン 活性・不活性化によるクラス指定
	 * @return
	 */
	public String getDoHmma09082LinkClass() {

		TenpoGroupDto tenpoGroupDto = tenpoGroupDao.selectById(this.hansokuUserItems.get(this.hansokuUserIndex).getTenpoGroupNo());
		if(tenpoGroupDto != null && tenpoGroupDto.getOyaTenpoGroupNo() == null) {
			return "btn btn_4c mr10";
		} else {
			return "btn btn_4c_disabled mr10";
		}
	}

	/**
	 * ヘルプ設定ボタン使用可/不可
	 * @return
	 */
	public boolean getDoHmma090A5Disabled(){

		if (HmConst.TENPO_GROUP_KBN_ALL.equals(this.hansokuUserItems.get(this.hansokuUserIndex).getTenpoGroupKbn())) {
			return true;
		} else {
			TenpoGroupDto tenpoGroupDto = tenpoGroupDao.selectById(this.hansokuUserItems.get(this.hansokuUserIndex).getTenpoGroupNo());
			if(tenpoGroupDto != null && tenpoGroupDto.getOyaTenpoGroupNo() == null) {
				return false;
			} else {
				return true;
			}
		}
	}

	/**
	 * 対応不可商品設定ボタン使用可/不可
	 * @return
	 */
	public boolean getDoHmma09082Disabled(){

		TenpoGroupDto tenpoGroupDto = tenpoGroupDao.selectById(this.hansokuUserItems.get(this.hansokuUserIndex).getTenpoGroupNo());
		if(tenpoGroupDto != null && tenpoGroupDto.getOyaTenpoGroupNo() == null) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 担当者休日設定画面遷移
	 * @return
	 */
	public Class<?> doHmma09082() {
		this.targetHansokuUserDto = this.hansokuUserItems.get(this.hansokuUserIndex);
		return Hmma09082Page.class;
	}

	/**
	 * 施術時間調整画面遷移
	 * @return
	 */
	public Class<?> doHmma090D2() {
		this.targetHansokuUserDto = this.hansokuUserItems.get(this.hansokuUserIndex);
		return Hmma090D2Page.class;
	}

	/**
	 * ヘルプ設定画面遷移
	 * @return
	 */
	public Class<?> doHmma090A5() {
		this.targetHansokuUserDto = this.hansokuUserItems.get(this.hansokuUserIndex);
		return Hmma090A5Page.class;
	}

	/**
	 * スタッフと商品部門の紐付け
	 * @return
	 */
	public Class<?> doHmma090B9() {
		this.targetHansokuUserDto = this.hansokuUserItems.get(this.hansokuUserIndex);

		return Hmma090B9Page.class;
	}


	/**
	 * 予約対応可能人数リスト(select用データ)作成
	 * @return 予約対応可能人数リスト
	 */
	private List<HashMap<String, String>> createListBoxData() {

		List<HashMap<String, String>> tmpListBoxItems = new ArrayList<HashMap<String, String>>();

		HashMap<String, String> hashMap = new HashMap<String, String>();
		hashMap.put("label", "0");
		hashMap.put("value", "0");
		tmpListBoxItems.add(hashMap);

		hashMap = new HashMap<String, String>();
		hashMap.put("label", "1");
		hashMap.put("value", "1");
		tmpListBoxItems.add(hashMap);

		hashMap = new HashMap<String, String>();
		hashMap.put("label", "2");
		hashMap.put("value", "2");
		tmpListBoxItems.add(hashMap);

		hashMap = new HashMap<String, String>();
		hashMap.put("label", "3");
		hashMap.put("value", "3");
		tmpListBoxItems.add(hashMap);

		hashMap = new HashMap<String, String>();
		hashMap.put("label", "4");
		hashMap.put("value", "4");
		tmpListBoxItems.add(hashMap);

		hashMap = new HashMap<String, String>();
		hashMap.put("label", "5");
		hashMap.put("value", "5");
		tmpListBoxItems.add(hashMap);

		return tmpListBoxItems;
	}


	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum09081 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum09081;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit09081;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit09081 = pageLimit;
	}

	public boolean isWindows() {
		return this.hmCommonLogic.isWindows();
	}

	public Integer getHmmkReservMarginValue() {
		return GrNumeric.n2z(this.hmCommonLogic.getIntegerParam(this.hansokuUserDto.getCompanyCd(), null, "hmmk.reserv.margin.value"));
	}

	public Integer getHmmlReservMarginValue() {
		return GrNumeric.n2z(this.hmCommonLogic.getIntegerParam(this.hansokuUserDto.getCompanyCd(), null, "hmml.reserv.margin.value"));
	}

	/**
	 * 対応可能人数カスタマイズ
	 * @return
	 */
	public boolean isCustomizeReservationCapacity() {

		String customizeReservationCapacity =
			this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMML_CUSTOMIZE_RESERVATION_CAPACITY);

		if (this.isCustomizeHotyoga() || HmConst.HM_CUSTOMIZE_ON.equals(customizeReservationCapacity)) {
			return true;
		}

		return false;
	}
	/**
	 * スタッフ表示順カスタマイズ
	 * @return
	 */
	public boolean isSpredUserDispOrder() {
		return HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.SPREAD_USER_DISP_ORDER));
	}

}
