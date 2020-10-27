/**
 * 商品管理
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 作業時間設定 画面
 * @author abe
 *
 */
public class Hmma02425Page extends Hmma024Page {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02425";

	/**
	 * 画面ロジック
	 */
	public transient Hmma02425Logic hmma02425Logic;

	/**
	 * 商品明細 Dao
	 */
	public transient GoodsDetailsDao goodsDetailsDao;

	/**
	 * 初期化フラグ
	 */
	@SubapplicationScope
	public boolean blnInitFlg;

	/**
	 * オフィス名
	 */
	@PageScope
	public String ofName;

	/**
	 * 表示用オフィス名
	 */
	@PageScope
	public String ofNameDisp;

	/**
	 * 画面表示用 作業時間 Dto
	 */
	public class WorkTimeDto {
		public Integer companyCd;				// 会社コード
		public Integer officeCd;				// オフィスコード
		public String ofName;					// 店舗名
		public String ofNameDisp;				// 表示用店舗名
		public String gddGoodsId;				// 商品ID

		public Timestamp workingHours;			// 作業時間
		public Timestamp gddLastReservationTime;			// 最終予約可能時間
		public Timestamp groupWorkingHours;		// 商品グループ作業時間

		public String workHh;					// 作業時間(時)デフォルト値設定
		public List<HashMap<String, String>> workHhItems;	// 作業時間(時)
		public String workMm;					// 作業時間(時)デフォルト値設定
		public List<HashMap<String, String>> workMmItems;	// 作業時間(分)

		public String lastReservationHh;					// 最終予約可能時間(時)デフォルト値設定
		public List<HashMap<String, String>> lastReservationHhItems;	// 最終予約可能時間(時)
		public String lastReservationMm;					//最終予約可能時間(時)デフォルト値設定
		public List<HashMap<String, String>> lastReservationMmItems;	// 最終予約可能時間(分)
	}

	/**
	 * 作業時間 Dto
	 */
	@PageScope
	public List<WorkTimeDto> workTimeDtoItems;

	/**
	 * 作業時間リストIndex
	 */
	@PageScope
	public int workTimeDtoIndex;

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
	@Required(target="doSetValue")
	@PageScope
	public String workHh;

	/**
	 * 作業時間(分)
	 */
	@Required(target="doSetValue")
	@PageScope
	public String workMm;

	/**
	 * 最終予約可能時間(時)リスト
	 */
	@PageScope
	public List<HashMap<String, String>> lastReservationHhItems;

	/**
	 * 最終予約可能時間(分)リスト
	 */
	@PageScope
	public List<HashMap<String, String>> lastReservationMmItems;

	/**
	 * 最終予約可能時間(時)
	 */
	@Required(target="doSetValue")
	@PageScope
	public String lastReservationHh;

	/**
	 * 最終予約可能時間(分)
	 */
	@Required(target="doSetValue")
	@PageScope
	public String lastReservationMm;

	/**
	 * 商品グループ作業時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp groupWorkingTime;

	/**
	 * 商品グループ名
	 */
	@PageScope
	public String groupName;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期化処理
	 * @return Class
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		GoodsGroupDto goodsGroupDto = this.hmma02425Logic.selectGoodsGroupWorkingHours(this.getHansokuUserDto().getCompanyCd(), this.goodsGroup);
		this.groupWorkingTime = goodsGroupDto.getWorkingHours();
		this.groupName = goodsGroupDto.getGoodsGroupName();

		this.blnInitFlg = true;

		//所属店舗グループが変更された場合に店舗一覧を取り直す
		if ((this.tenpoGroup != null && this.tenpoGroupHid != null && !tenpoGroupHid.equals(tenpoGroup)) || goodsDetailsItems == null) {
			this.goodsDetailsItems =
				goodsDetailsDao.selectByTenpoGroupNo(Integer.valueOf(this.tenpoGroup));
		}

		// 画面表示用データ作成
		SimpleDateFormat hhSdf = new SimpleDateFormat("HH");
		SimpleDateFormat mmSdf = new SimpleDateFormat("mm");

		this.workTimeDtoItems = new ArrayList<WorkTimeDto>();
		for (GoodsDetailsDto gdDto : this.goodsDetailsItems) {

			WorkTimeDto workTimeData = new WorkTimeDto();
			workTimeData.companyCd = gdDto.getCompanyCd();
			workTimeData.officeCd = gdDto.getOfficeCd();
			workTimeData.ofName = gdDto.getOfName();
			workTimeData.ofNameDisp = gdDto.getOfNameDisp();

			workTimeData.gddGoodsId = gdDto.getGddGoodsId();
			workTimeData.workingHours = gdDto.getWorkingHours();
			workTimeData.groupWorkingHours = gdDto.getGroupWorkingHours();
			workTimeData.gddLastReservationTime = gdDto.getGddLastReservationTime();

			// 現在の設定値（時）
			if(null == workTimeData.workingHours)
				workTimeData.workHh = null;
			else
				workTimeData.workHh = hhSdf.format(GrDate.calendarToTimestamp(GrDate.cnvTimestamp2Calendar(workTimeData.workingHours)));

			// 作業時間（時）のリストボックス表示データ(select の option)作成
			workTimeData.workHhItems = new ArrayList<HashMap<String, String>>();
			HashMap<String, String> hashMap = new HashMap<String, String>();
			hashMap.put("label", "－");
			hashMap.put("value", "-1");
			workTimeData.workHhItems.add(hashMap);
			for(int i=0; i < 21; i++) {
				hashMap = new HashMap<String, String>();
				String dspStr = String.format("%1$02d", i);
				hashMap.put("label", dspStr);
				hashMap.put("value", dspStr);
				workTimeData.workHhItems.add(hashMap);
			}

			// 現在の設定値（分）
			if(null == workTimeData.workingHours)
				workTimeData.workMm = null;
			else
				workTimeData.workMm = mmSdf.format(GrDate.calendarToTimestamp(GrDate.cnvTimestamp2Calendar(workTimeData.workingHours)));

			// 作業時間（分）のリストボックス表示データ(select の option)作成
			workTimeData.workMmItems = new ArrayList<HashMap<String, String>>();
			hashMap = new HashMap<String, String>();
			hashMap.put("label", "－");
			hashMap.put("value", "-1");
			workTimeData.workMmItems.add(hashMap);
			for(int i=0; i < 60; i+=5) {
				hashMap = new HashMap<String, String>();
				String dspStr = String.format("%1$02d", i);
				hashMap.put("label", dspStr);
				hashMap.put("value", dspStr);
				workTimeData.workMmItems.add(hashMap);
			}

			// 最終予約可能時間　現在の設定値（時）
			if(null == workTimeData.gddLastReservationTime)
				workTimeData.lastReservationHh = null;
			else
				workTimeData.lastReservationHh = hhSdf.format(GrDate.calendarToTimestamp(GrDate.cnvTimestamp2Calendar(workTimeData.gddLastReservationTime)));

			// 最終予約可能時間（時）のリストボックス表示データ(select の option)作成
			workTimeData.lastReservationHhItems = new ArrayList<HashMap<String, String>>();
			hashMap = new HashMap<String, String>();
			hashMap.put("label", "－");
			hashMap.put("value", "-1");
			workTimeData.lastReservationHhItems.add(hashMap);
			for(int i=0; i < 24; i++) {
				hashMap = new HashMap<String, String>();
				String dspStr = String.format("%1$02d", i);
				hashMap.put("label", dspStr);
				hashMap.put("value", dspStr);
				workTimeData.lastReservationHhItems.add(hashMap);
			}

			//　最終予約可能時間 現在の設定値（分）
			if(null == workTimeData.gddLastReservationTime)
				workTimeData.lastReservationMm = null;
			else
				workTimeData.lastReservationMm = mmSdf.format(GrDate.calendarToTimestamp(GrDate.cnvTimestamp2Calendar(workTimeData.gddLastReservationTime)));

			// 最終予約可能時間（分）のリストボックス表示データ(select の option)作成
			workTimeData.lastReservationMmItems = new ArrayList<HashMap<String, String>>();
			hashMap = new HashMap<String, String>();
			hashMap.put("label", "－");
			hashMap.put("value", "-1");
			workTimeData.lastReservationMmItems.add(hashMap);
			for(int i=0; i < 60; i+=5) {
				hashMap = new HashMap<String, String>();
				String dspStr = String.format("%1$02d", i);
				hashMap.put("label", dspStr);
				hashMap.put("value", dspStr);
				workTimeData.lastReservationMmItems.add(hashMap);
			}

			this.workTimeDtoItems.add(workTimeData);
		}

		return null;
	}

	/**
	 * 描画前処理
	 * @return Class
	 */
	public Class<?> prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}



	/**
	 * 設定ボタン処理
	 * @return Class
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809 + ",blnInitFlg")
	public Class<?> doSetValue() {

		//自前データチェック
		if(this.hmma02425Logic.myValidate(this)) return null;

		for (WorkTimeDto wtData : this.workTimeDtoItems) {
			for (GoodsDetailsDto gdDto : this.goodsDetailsItems) {
				if(wtData.companyCd == gdDto.getCompanyCd() && wtData.officeCd == gdDto.getOfficeCd() && wtData.gddGoodsId == gdDto.getGddGoodsId()) {
					if(!GrStr.isBlank(wtData.workHh) && !GrStr.isBlank(wtData.workMm) && !wtData.workHh.equals("-1") && !wtData.workMm.equals("-1"))
						gdDto.setWorkingHours(GrDate.strToTimestamp( wtData.workHh + ":" + wtData.workMm, "HH:mm"));
					else
						gdDto.setWorkingHours(null);

					// 最終予約可能時間
					if(!GrStr.isBlank(wtData.lastReservationHh) && !GrStr.isBlank(wtData.lastReservationMm) && !wtData.lastReservationHh.equals("-1") && !wtData.lastReservationMm.equals("-1"))
						gdDto.setGddLastReservationTime(GrDate.strToTimestamp( wtData.lastReservationHh + ":" + wtData.lastReservationMm, "HH:mm"));
					else
						gdDto.setGddLastReservationTime(null);
					break;
				}
			}
		}

		//遷移元画面に遷移
		Class<?> page = null;
		if (this.editKbn == 0) {
			page = Hmma02401Page.class;
		} else if (this.editKbn == 1) {
			page = Hmma02403Page.class;
		}

		return page;
	}

	/**
	 * 遷移元画面に遷移
	 * @return Class
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809 + ",blnInitFlg")
	public Class<?> doBack() {

		// 遷移元画面に遷移
		if (this.editKbn == null) {
			return null;
		} else if (this.editKbn == 0) {
			return Hmma02401Page.class;
		} else if (this.editKbn == 1) {
			return Hmma02403Page.class;
		}

		return null;
	}


	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String getworkTimeRowsClass() {

		String ret = (workTimeDtoIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;

		return ret;
	}

	/*----------------------------------------------*/
	/* レイアウト									*/
	/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return レイアウトHTML名
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

}
