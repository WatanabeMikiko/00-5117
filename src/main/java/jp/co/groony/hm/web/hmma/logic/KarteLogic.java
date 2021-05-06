package jp.co.groony.hm.web.hmma.logic;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.ServiceOfficeDao;
import jp.co.groony.hm.dao.TenpoGroupMappingDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ServiceOfficeDto;
import jp.co.groony.hm.dto.TenpoGroupMappingDto;
import jp.co.groony.util.GrDate;

/**
 * 電子カルテ用共通ロジック
 */
public class KarteLogic {

	/**
	 * 支店Dao
	 */
	public OfficeDao officeDao;

	/**
	 * 店舗グループマッピングDAO
	 */
	public TenpoGroupMappingDao tenpoGroupMappingDao;

	/**
	 * サービス店舗DAO
	 */
	public ServiceOfficeDao serviceOfficeDao;

	/**
	 * サービスに対する権限の店舗保有有無
	 *
	 * @param tenpoGroupNo 店舗グループ
	 * @param serviceCd サービスコード
	 * @return
	 *  true  : 権限あり
	 *  false : 権限なし
	 */
	public boolean isHaveAuthority(final Integer tenpoGroupNo, final String serviceCd) {

		int cnt = this.tenpoGroupMappingDao.countServiceMapping(serviceCd, tenpoGroupNo);

		return cnt > 0 ? true : false;
	}

	/**
	 * POSを使わない店舗を取得 店舗グループ
	 * @param tenpoGroupNo
	 * @return
	 */
	public int getPosUnUsed(Integer tenpoGroupNo) {

		// POSを使わない店舗を取得（電子カルテの権限のみ）
		List<TenpoGroupMappingDto> tenpoGroupMappingList =
				this.tenpoGroupMappingDao.selectByServiceSimple(HmConst.SERVICE_CD_TABLET, tenpoGroupNo);

		if (tenpoGroupMappingList != null) {
			return tenpoGroupMappingList.size();
		} else {
			return 0;
		}
	}

	/**
	 * 電子カルテの権限を保有している店舗件数を取得
	 *
	 * @return
	 */
	public int selectToOfficeCnt(Integer tenpoGroupNo) {
		return this.tenpoGroupMappingDao.countServiceMapping(HmConst.SERVICE_CD_TABLET, tenpoGroupNo);
	}

	/**
	 * 電子カルテの権限を保有している店舗リスト取得
	 *
	 * @param page	Hmma090F0Pageクラス
	 * @return		営業所DTOのリスト
	 */
	public List<OfficeDto> selectToOffice(Integer tenpoGroupNo, int from, int to) {
		List<OfficeDto> officeList = new ArrayList<OfficeDto>();

		List<TenpoGroupMappingDto> tenpoGroupMappingList =
				this.tenpoGroupMappingDao.selectByServiceMapping(HmConst.SERVICE_CD_TABLET,
						tenpoGroupNo, (from - 1), (to - from + 1));

		for (TenpoGroupMappingDto tenpoGroupMappingDto : tenpoGroupMappingList) {
			OfficeDto dto = this.officeDao.selectTabletTerm(tenpoGroupMappingDto.getOfficeCd());
			dto.setServiceAccount(tenpoGroupMappingDto.getServiceAccount());
			officeList.add(dto);
		}

		return officeList;
	}

	/**
	 * 電子カルテの店舗毎の端末上限値を取得
	 *
	 * @param serviceCompanyCd 会社コード
	 * @param serviceOfficeCd 店舗コード
	 * @return 上限値
	 */
	public int getLimit(Integer serviceCompanyCd, Integer serviceOfficeCd) {

		ServiceOfficeDto dto = this.serviceOfficeDao.selectByOffice(HmConst.SERVICE_CD_TABLET, serviceCompanyCd, serviceOfficeCd);
		Timestamp sysDate = GrDate.rdownTimestamp(GrDate.getSysTimestamp(), GrDate.HOUR);

		if (dto != null && Boolean.TRUE.equals(dto.getUsedFlag())
				&& (dto.getStartDate() == null || sysDate.compareTo(dto.getStartDate()) >= 0)
				&& (dto.getEndDate() == null || sysDate.compareTo(dto.getEndDate()) <= 0)) {
			return dto.getServiceAccount();
		} else {
			return 0;
		}
	}

	/**
	 * 店舗グループリスト取得（フォームリストタイプ）
	 * @param companyCd			会社コード
	 * @param haUserId			販促ユーザＩＤ
	 * @param kengenGroupFlg	所属権限グループ表示
	 * @param groupTenpoFlg		権限内店舗グループ表示
	 * @param oneTenpoFlg		権限内単独店舗表示
	 * @return　List<FormListDto>店舗グループリスト
	 */
	public List<FormListDto> getServiceTenpoGroupLis(
			Integer companyCd,
			Integer tenpoGroup,
			String serviceCd) {

		//ユーザーの権限用店舗グループを取得
		List<TenpoGroupMappingDto> list = this.tenpoGroupMappingDao.selectByServiceMapping(serviceCd, tenpoGroup, null,
				null);

		//フォームリスト生成
		List<FormListDto> tgFormLis = new ArrayList<FormListDto>();

		//店舗リストをフォームリスト型に変換
		for (TenpoGroupMappingDto dto : list) {
			tgFormLis.add(new FormListDto(dto.getOfName(), dto.getOfficeCd().toString()));
		}
		//フォーム型店舗リストを返す。
		return tgFormLis;
	}
}
