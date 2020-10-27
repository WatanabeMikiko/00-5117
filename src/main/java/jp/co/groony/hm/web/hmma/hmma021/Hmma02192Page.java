/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.SalesStaffDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.util.GrDate;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 売上分配（担当変更）
 * @author ikemoto
 */
public class Hmma02192Page extends Hmma021Page {

	/*----------------------------------------------*/
	/* 画面表示									*/
	/*----------------------------------------------*/

	/**
	 * 担当者（検索条件）
	 */
	@SubapplicationScope
	public String schHaUserId;

	/**
	 * 売上日付（検索条件）
	 */
	@SubapplicationScope
	public Timestamp schOpenDate;

	/**
	 * 分配済みフラグ（検索条件）
	 */
	@SubapplicationScope
	public Boolean schAllotmentFlg;

	/**
	 * 店舗コード（検索条件）
	 */
	@SubapplicationScope
	public Integer officeCd;

	/**
	 * 売上スタッフリスト
	 */
	@SubapplicationScope
	public List<SalesStaffDto> salesStaffDtoItems;

	/**
	 * 売上スタッフインデックス
	 */
	@SubapplicationScope
	public int salesStaffDtoIndex;

	/**
	 * 売上の売上営業日
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Timestamp salOpenDate;

	/**
	 * 売上の予約開始時間
	 */
	@PageScope
	@DateTimeConverter(pattern = "HH:mm")
	public Timestamp reservationStartTime;

	/**
	 * 予売上の約終了時間
	 */
	@PageScope
	@DateTimeConverter(pattern = "HH:mm")
	public Timestamp reservationEndTime;

	/**
	 * 売上の顧客名
	 */
	@PageScope
	public String salKyaName;

	/**
	 * スタッフ売上スタッフ名
	 */
	@PageScope
	public String haUserName;

	/**
	 * スタッフ売上スタッフ職種
	 */
	@PageScope
	public String userRoleName;


	/**
	 * 入力基準
	 */
	@SubapplicationScope
	public String inputStandard;

	/**
	 * ユーザ一覧
	 */
	@PageScope
	public List<HansokuUserDto> hansokuUserDtoItems;
	@PageScope
	public int hansokuUserDtoIndex;

	/**
	 * 選択ユーザ一覧
	 */
	@SubapplicationScope
	public List<SalesStaffDto> selectedSalesStaffDtoItems;
	@PageScope
	public int selectedSalesStaffDtoIndex;
	/*----------------------------------------------*/
	/* 制御									*/
	/*----------------------------------------------*/

	/**
	 * 保存した売上No（保存した後、ページ遷移した後も未分配リストに出力させるために保持。カンマ区切りで複数）
	 */
	@SubapplicationScope
	public String savedSalesNos;

	/**
	 * submit後のスクロール位置（担当者変更で編集前の売上位置に移動させる。）
	 */
	@SubapplicationScope
	public Integer scrollX;

	/**
	 * submit後のスクロール位置（担当者変更で編集前の売上位置に移動させる。）
	 */
	@SubapplicationScope
	public Integer scrollY;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma02191";

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/**
	 * 編集中の売上No
	 */
	@SubapplicationScope
	public Integer editSalesNo;

	/**
	 * 担当者変更で選択された売上の最初のDTO
	 */
	@PageScope
	public SalesStaffDto listTopSalesStaffDto;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/**
	 * リスト件数
	 * 担当者変更に遷移して、この画面に戻ったときに再検索させないが
	 * ページ遷移用のリンクを表示させるために保持
	 */
	@SubapplicationScope
	public Integer hmma02192PageAllDataCnt;

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 店舗グループ用Dao
	 */
	public TenpoGroupDao tenpoGroupDao;

	/**
	 * 画面ロジック
	 */
	public transient Hmma02192Logic hmma02192Logic;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class initialize() throws IOException, Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		// 画面入力パラメータチェック
		if (null == this.hansokuUserDto.getCompanyCd())
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//店舗グループセット
		this.initTenpoGroup(false);

		//対象店舗の担当者リスト
		List<HansokuUserDto> tempHansokuUserDtoItems = hmma02192Logic.getHansokuUserList(this.hansokuUserDto.getCompanyCd(), officeCd);
		hansokuUserDtoItems = new ArrayList<HansokuUserDto>() ;
		for(HansokuUserDto hansokuUserDto : tempHansokuUserDtoItems)
		{
			TenpoGroupDto tenpoGroupDto = tenpoGroupDao.selectById(hansokuUserDto.getTenpoGroupNo());
			if(tenpoGroupDto != null && tenpoGroupDto.getOyaTenpoGroupNo() == null) {
				hansokuUserDtoItems.add(hansokuUserDto);
			}
		}

		//選択売上の先頭
		listTopSalesStaffDto = salesStaffDtoItems.get(salesStaffDtoIndex);

		//選択済み担当者リスト（最初の明細の担当者）
		selectedSalesStaffDtoItems = new ArrayList<SalesStaffDto>();
		for (int i = salesStaffDtoIndex; i < salesStaffDtoItems.size(); i++) {
			//明細が変わるまで
			if (!(listTopSalesStaffDto.getSalSalesNo().equals(salesStaffDtoItems.get(i).getSalSalesNo()) &&
					listTopSalesStaffDto.getSadSalesDetailsNo().equals(salesStaffDtoItems.get(i).getSadSalesDetailsNo()) &&
					listTopSalesStaffDto.getSctSalesCourseTicketsNo().equals(salesStaffDtoItems.get(i).getSctSalesCourseTicketsNo()) &&
					listTopSalesStaffDto.getSctSalesRoundNo().equals(salesStaffDtoItems.get(i).getSctSalesRoundNo()))) {
				break;
			}
			if (salesStaffDtoItems.get(i).getHaUserId() != null) {
				selectedSalesStaffDtoItems.add(salesStaffDtoItems.get(i));
			}
		}

    	//売上の売上営業日
    	salOpenDate = listTopSalesStaffDto.getSalOpenDate();
    	reservationStartTime = listTopSalesStaffDto.getReservationStartTime();
    	reservationEndTime = listTopSalesStaffDto.getReservationEndTime();

    	//売上の顧客名
    	salKyaName = listTopSalesStaffDto.getSalKyaName();


		//予約変更履歴カスタマイズ判定
		this.reservationChangeLogFlg = this.hmCommonLogic.isCustomizeReservationChangeLog(this.hansokuUserDto.getCompanyCd());

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 担当者の選択
	 */
	public Class doSelectHaUser() {

		SalesStaffDto salesStaffDto = new SalesStaffDto();

        //スタッフ売上スタッフ名
        salesStaffDto.setHaUserName(hansokuUserDtoItems.get(hansokuUserDtoIndex).getHaUserName());
        //スタッフ売上スタッフ職種
        salesStaffDto.setUserRoleName(hmma02192Logic.getUserRoleName(listTopSalesStaffDto.getCompanyCd(), hansokuUserDtoItems.get(hansokuUserDtoIndex).getUserRoleCd()));
        //スタッフ売上スタッフID
        salesStaffDto.setHaUserId(hansokuUserDtoItems.get(hansokuUserDtoIndex).getHaUserId());
        //スタッフ売上NO
        salesStaffDto.setSalesStaffNo(null);
        //登録区分
        salesStaffDto.setRegistKbn("0");
        //スタッフ売上配分率
        salesStaffDto.setAllotmentRate(0.0);
        //スタッフ売上施術時間
        salesStaffDto.setWorkingMins(GrDate.minuteToTimestamp(0));
        //スタッフ売上売上金額
        salesStaffDto.setSaleProceeds(0);
        //分配済みフラグ
        salesStaffDto.setAllotmentFlg(false);
        //性別
        salesStaffDto.setHaUserSex(hansokuUserDtoItems.get(hansokuUserDtoIndex).getHaUserSex());
        //スコア
        salesStaffDto.setWorkPoint(0.0F);

		//選択済みに追加
		selectedSalesStaffDtoItems.add(salesStaffDto);


		return null;
	}

	/**
	 * 担当者の指名変更
	 * @return
	 */
	public Class doChangeDesignateHaUser() {
		return null;
	}

	/**
	 * 担当者取消
	 * @return
	 */
	public Class doDeleteHaUser() {

		//選択済みから削除
		for (int i = 0; i < selectedSalesStaffDtoItems.size(); i++) {
			if (selectedSalesStaffDtoItems.get(selectedSalesStaffDtoIndex).getHaUserId().equals(selectedSalesStaffDtoItems.get(i).getHaUserId())) {
				selectedSalesStaffDtoItems.remove(i);
				break;
			}
		}

		return null;
	}

	/**
	 * 設定
	 * @return
	 */
	public Class doSetUp() {

		//担当者未設定
		if (selectedSalesStaffDtoItems.size() == 0) {
			FacesMessageUtil.addInfoMessage("Iapp1214");
			return null;
		}

		//編集中の売上No
		editSalesNo = listTopSalesStaffDto.getSalSalesNo();

		return Hmma02191Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	public Class doBack() {

		//編集中の売上No
		editSalesNo = listTopSalesStaffDto.getSalSalesNo();

		//選択担当者のクリア
		selectedSalesStaffDtoItems = null;

		return Hmma02191Page.class;
	}

	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/

	/**
	 * 担当者の選択
	 */
	public String getdoSelectHaUserLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma02192Form:hansokuUserDtoItems:" + hansokuUserDtoIndex + ":doSelectHaUser')";
	}

	/**
	 * すでに選択されている担当者
	 * @return
	 */
	public boolean isSelectedUser() {

        for(SalesStaffDto salesStaffDto : (List<SalesStaffDto>) selectedSalesStaffDtoItems) {

    		if (hansokuUserDtoItems.get(hansokuUserDtoIndex).getHaUserId().equals(salesStaffDto.getHaUserId())) {
    			return true;
    		}
		}

		return false;
	}

	/**
	 * 店舗担当者のアイコン
	 * @return
	 */
	public String gethaUserIconStyleClass() {

		if (HmConst.SEX_MAN.equals(hansokuUserDtoItems.get(hansokuUserDtoIndex).getHaUserSex())) {
			return "icoManEP";

		} else if (HmConst.SEX_WOMAN.equals(hansokuUserDtoItems.get(hansokuUserDtoIndex).getHaUserSex())) {
			return "icoWomanEP";
		} else {
			return "icoOthersexEP";
		}
	}

	/**
	 * 担当スタッフのアイコン
	 * @return
	 */
	public String getstaffIconStyleClass() {

		if (HmConst.SEX_MAN.equals(selectedSalesStaffDtoItems.get(selectedSalesStaffDtoIndex).getHaUserSex())) {
			return "mb2 mr1";

		} else if (HmConst.SEX_WOMAN.equals(selectedSalesStaffDtoItems.get(selectedSalesStaffDtoIndex).getHaUserSex())) {
			return "mb2 mr1";
		} else {
			return "mb3 mr1";
		}
	}

	/**
	 * 担当スタッフのアイコン
	 * @return
	 */
	public String getstaffIconSrc() {

		if (HmConst.SEX_MAN.equals(selectedSalesStaffDtoItems.get(selectedSalesStaffDtoIndex).getHaUserSex())) {
			return "../../../img/hmma/icon/bis_man.png";

		} else if (HmConst.SEX_WOMAN.equals(selectedSalesStaffDtoItems.get(selectedSalesStaffDtoIndex).getHaUserSex())) {
			return "../../../img/hmma/icon/bis_women.png";
		} else {
			return "../../../img/hmma/icon/bis_other.png";
		}
	}

	/**
	 * 担当者取消
	 * @return
	 */
	public String getdoDeleteHaUserLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma02192Form:selectedSalesStaffDtoItems:" + selectedSalesStaffDtoIndex + ":doDeleteHaUser')";
	}

	/**
	 * 予約時間の有無
	 *
	 * @return
	 */
	public boolean isExistsReservationTime() {

		if (reservationStartTime != null && reservationEndTime != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

}
