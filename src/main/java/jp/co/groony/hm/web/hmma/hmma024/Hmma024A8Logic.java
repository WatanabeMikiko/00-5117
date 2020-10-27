package jp.co.groony.hm.web.hmma.hmma024;

import java.sql.Time;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.GoodsReservationDatetimeDao;
import jp.co.groony.hm.dao.GoodsReservationDatetimeTempDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsReservationDatetimeTempDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.logic.TenpoGroupLogic;
import jp.co.groony.util.GrDate;

import org.seasar.teeda.extension.util.FacesMessageHelper;

/**
 * 商品予約可能日時登録 Logicクラス
 * @author kakuta
 */
public class Hmma024A8Logic extends Hmma024Logic {

	/**
	 * 店舗TBL DAO
	 */
	public OfficeDao officeDao;

	/**
	 * 商品TBL DAO
	 */
	public transient GoodsDao goodsDao;

	/**
	 * 商品予約可能日時 DAO
	 */
	public transient GoodsReservationDatetimeDao goodsReservationDatetimeDao;

	/**
	 * 商品予約可能日時テンポラリ DAO
	 */
	public transient GoodsReservationDatetimeTempDao goodsReservationDatetimeTempDao;

	/**
	 * 店舗グループテキスト共通ロジック
	 */
	public transient TenpoGroupLogic tenpoGroupLogic;

	/**
	 * バリデーション違反を検出した場合に メッセージを設定するためのヘルパー
	 */
	public transient FacesMessageHelper facesMessageHelper;

	/**
	 * 
	 * @author kakuta
	 * 
	 * @param page
	 * @return
	 */
	public int selectGoodsReservationDatetimeTempCount(Hmma024A8Page page) {
		return this.goodsReservationDatetimeTempDao.selectCountByCompanyCd(
				page.request.getRequestedSessionId(), page.getHansokuUserDto().getCompanyCd(),
				page.schOfficeCd, page.schGoodsName);
	}

	/**
	 * 
	 * @author kakuta
	 * 
	 * @param page
	 * @return
	 */
	public List<GoodsReservationDatetimeTempDto> selectGoodsReservationDatetimeTempList(Hmma024A8Page page) {
		return this.goodsReservationDatetimeTempDao.selectByCompanyCd(
				page.request.getRequestedSessionId(), page.getHansokuUserDto().getCompanyCd(),
				page.schOfficeCd, page.schGoodsName,
				(page.dispCntFrom-1), (page.dispCntTo-page.dispCntFrom+1));
	}

	/**
	 * 
	 * @author kakuta
	 * 
	 * @param page
	 */
	public void makeGoodsReservationDatetimeTemp(Hmma024A8Page page) {
		//同じセッションIDのデータが残っていた場合、削除
		this.goodsReservationDatetimeTempDao.deleteByCompanyCd(
				page.request.getRequestedSessionId(), page.getHansokuUserDto().getCompanyCd());
		//一時データを作成する
		this.goodsReservationDatetimeTempDao.insertGoodsReservationDatetime(
				page.request.getRequestedSessionId(), page.getHansokuUserDto().getCompanyCd());
	}

	/**
	 * 時リスト取得
	 * @return 時リスト
	 */
	public List<FormListDto> getHourList() {
		List<FormListDto> hourList = new ArrayList<FormListDto>();
		for (int i =0; i < 24; i++) {
			String ho = String.format("%02d",i);
			hourList.add(new FormListDto(ho, ho));
		}
		return hourList;
	}

	/**
	 * 分リスト取得
	 * @return 分時リスト
	 */
	public List<FormListDto> getMinList() {
		List<FormListDto> minList = new ArrayList<FormListDto>();
		for (int i =0; i < 60; i++) {
			String min = String.format("%02d",i);
			minList.add(new FormListDto(min, min));
		}
		return minList;
	}

	/**
	 * 商品取得
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	public GoodsDto selectGoods(Integer companyCd, String goodsId) {
		return this.goodsDao.selectById2(companyCd, goodsId);
	}

	/**
	 * 商品予約可能日時を追加
	 * @author kakuta
	 * 
	 * @param page
	 * @throws ParseException 
	 */
	public void addGoodsReservationDatetimeTemp(Hmma024A8Page page) throws ParseException {

		boolean errflg = false;

		if (!page.insWeeklyFlg && !page.insFirstFlg && !page.insSecondFlg && !page.insThirdFlg && !page.insFourthFlg && !page.insFifthFlg) {
			facesMessageHelper.addErrorMessage("includeChildBody:hmma024A8Form:insWeeklyFlg", "Eapp1283");
			errflg = true;
		}

		if (!page.insSunday && !page.insMonday && !page.insTuesday && !page.insWednesday && !page.insThursday && !page.insFriday && !page.insSaturday) {
			facesMessageHelper.addErrorMessage("includeChildBody:hmma024A8Form:insMonday", "Eapp1284");
			errflg = true;
		}

		if (page.grdTimeItems == null || page.grdTimeItems.size() == 0) {
			facesMessageHelper.addErrorMessage("includeChildBody:hmma024A8Form:grdTimeItems", "Eapp1285");
			errflg = true;
		} else {
			int idx = 0;
			for (GrdTimeDto grdTime:  page.grdTimeItems) {
				if (grdTime.getInsStartHour().equals("00") && grdTime.getInsStartMinute().endsWith("00") 
						&& grdTime.getInsStartHour().equals("00") && grdTime.getInsStartMinute().endsWith("00")) {
					facesMessageHelper.addErrorMessage("includeChildBody:hmma024A8Form:grdTimeItems:" + idx + ":insStartHour", "Eapp1285");
					errflg = true;
				}
				idx++;
			}
		}

		if (page.insGrdDateStart != null && page.insGrdDateStart.compareTo(GrDate.addMonth(GrDate.getSysDate(), 6)) >= 0) {
			facesMessageHelper.addErrorMessage("includeChildBody:hmma024A8Form:insGrdDateStart", "Eapp1281");
			errflg = true;
		} else if (page.insGrdDateEnd != null && page.insGrdDateEnd.compareTo(GrDate.addMonth(GrDate.getSysDate(), 6)) >= 0) {
			facesMessageHelper.addErrorMessage("includeChildBody:hmma024A8Form:insGrdDateEnd", "Eapp1281");
			errflg = true;
		}

		if (errflg) return;

		List<Integer> officeCdList = new ArrayList<Integer>();
		Time grdStartTime = null;
		Time grdEndTime = null;
		List<Integer> weekList = new ArrayList<Integer>();
		List<Integer> dowList = new ArrayList<Integer>();
		
		if (page.insTenpoGroup != null && page.insTenpoGroup > 0) {
			officeCdList.add(this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(page.insTenpoGroup));
		} else {
			GoodsDto gDto = this.goodsDao.selectByGoodsId(page.getHansokuUserDto().getCompanyCd(), page.insGoodsId);
			if (gDto == null) {
				facesMessageHelper.addErrorMessage("includeChildBody:hmma024A8Form:insGoodsId", "Eapp1282");
				return;
			}
			List<OfficeDto> OfficeDtoList = this.officeDao.selectByTenpoGroupNo(page.getHansokuUserDto().getCompanyCd(), gDto.getTenpoGroupNo());
			if (OfficeDtoList != null) {
				for (OfficeDto officeDto : OfficeDtoList) {
					officeCdList.add(officeDto.getOfficeCd());
				}
			}
		}

		weekList.add(0);
		if (page.insWeeklyFlg) {
			weekList.add(1);
			weekList.add(2);
			weekList.add(3);
			weekList.add(4);
			weekList.add(5);
		} else {
			if (page.insFirstFlg) weekList.add(1);
			if (page.insSecondFlg) weekList.add(2);
			if (page.insThirdFlg) weekList.add(3);
			if (page.insFourthFlg) weekList.add(4);
			if (page.insFifthFlg) weekList.add(5);
		}

		dowList.add(0);
		if (page.insSunday) dowList.add(1);
		if (page.insMonday) dowList.add(2);
		if (page.insTuesday) dowList.add(3);
		if (page.insWednesday) dowList.add(4);
		if (page.insThursday) dowList.add(5);
		if (page.insFriday) dowList.add(6);
		if (page.insSaturday) dowList.add(7);

		for (GrdTimeDto grdTime:  page.grdTimeItems) {
			grdStartTime = GrDate.cnvStr2Time(grdTime.getInsStartHour() + ":" + grdTime.getInsStartMinute(), "HH:mm");
			grdEndTime = GrDate.cnvStr2Time(grdTime.getInsEndHour() + ":" + grdTime.getInsEndMinute(), "HH:mm");
			this.goodsReservationDatetimeTempDao.insertDate(
					page.request.getRequestedSessionId(), 
					page.getHansokuUserDto().getCompanyCd(), 
					officeCdList, 
					page.insGoodsId,
					page.insGrdDateStart, page.insGrdDateEnd, 
					grdStartTime, grdEndTime, weekList, dowList);
		}
		
		//同一(商品ID・商品予約可能日付・商品予約可能開始時刻・商品予約可能終了時刻)レコードを削除
		this.goodsReservationDatetimeTempDao.deleteOverlapRecord(
				page.request.getRequestedSessionId(), page.getHansokuUserDto().getCompanyCd());
	}

	/**
	 * 商品予約可能日時を保存
	 * @author kakuta
	 * 
	 * @param page
	 */
	public void saveGoodsReservationDatetime(Hmma024A8Page page) {
		
		this.goodsReservationDatetimeDao.insertGoodsReservationDatetimeTemp(
				page.request.getRequestedSessionId(), page.getHansokuUserDto().getCompanyCd(), page.getHansokuUserDto().getHaUserId());
		
		this.goodsReservationDatetimeDao.deleteGoodsReservationDatetimeTemp(
				page.request.getRequestedSessionId(), page.getHansokuUserDto().getCompanyCd());

		//同一(商品ID・商品予約可能日付・商品予約可能開始時刻・商品予約可能終了時刻)レコードを削除
		this.goodsReservationDatetimeDao.deleteOverlapRecord(page.getHansokuUserDto().getCompanyCd());

		this.goodsReservationDatetimeTempDao.deleteByCompanyCd(
				page.request.getRequestedSessionId(), page.getHansokuUserDto().getCompanyCd());
		
		//一時データを作成する
		this.goodsReservationDatetimeTempDao.insertGoodsReservationDatetime(
				page.request.getRequestedSessionId(), page.getHansokuUserDto().getCompanyCd());
	}

	/**
	 * 商品予約可能日時を削除
	 * @author kakuta
	 * 
	 * @param page
	 */
	public void deleteGoodsReservationDatetimeTemp(Hmma024A8Page page) {
		
		for (GoodsReservationDatetimeTempDto grdtDto: page.goodsReservationDatetimeTempItems) {
			if (grdtDto.isDelchk()) {
				this.goodsReservationDatetimeTempDao.updateDelFlg(
						grdtDto.getSessionId(), grdtDto.getCompanyCd(), grdtDto.getOfficeCd(), grdtDto.getGoodsId(), grdtDto.getGrdNo());
			}
		}
	}

	/**
	 * 会社に紐付く店舗をすべて取得
	 *
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> getSchOfficeList(Integer companyCd) {

		List<OfficeDto> OfficeDtoList = officeDao.selectByCompanyCd(companyCd);

		if (OfficeDtoList == null) {
			return null;
		}
		List<FormListDto> list = new ArrayList<FormListDto>();
		for (OfficeDto officeDto : OfficeDtoList) {
			list.add(new FormListDto(officeDto.getOfNameDisp(), officeDto.getOfficeCd().toString()));
		}

		return list;
	}
}
