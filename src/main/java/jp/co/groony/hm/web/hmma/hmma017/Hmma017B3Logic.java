package jp.co.groony.hm.web.hmma.hmma017;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.KokyakuMileageDao;
import jp.co.groony.hm.dao.KokyakuMileageKokyakuGroupDao;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuMileageDto;
import jp.co.groony.hm.dto.KokyakuMileageKokyakuGroupDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.util.GrDate;

/**
 * ヘルプ設定 ロジック
 *
 * @author kyoya
 */
public class Hmma017B3Logic extends Hmma017Logic {

	// /*----------------------------------------------*/
	// /* メンバ変数 */
	// /*----------------------------------------------*/

	/**
	 * 店舗グループDAO
	 */
	public TenpoGroupDao tenpoGroupDao;

	/**
	 * ユーザ職種DAO
	 */
	public KokyakuMileageDao kokyakuMileageDao;

	/**
	 * 顧客マイレージ顧客グループDao
	 */
	public KokyakuMileageKokyakuGroupDao kokyakuMileageKokyakuGroupDao;

	public List<FormListDto> getTenpoGroupLis(final Hmma017B3Page page) {

		List<TenpoGroupDto> tenpoGroupLis = tenpoGroupDao.selectAllAndOneTenpo(
				page.getHansokuUserDto().getCompanyCd());

		//フォームリスト生成
		List <FormListDto> tgFormLis = new ArrayList<FormListDto>();
		//店舗リストをフォームリスト型に変換
		for( TenpoGroupDto dto : tenpoGroupLis ){
			String tenpoName = dto.getTenpoGroupName();
			if (HmConst.TENPO_GROUP_KBN_ONE.equals(dto.getTenpoGroupKbn())) {
				// 単独店舗の場合は略称の取得を試みる。
				List<OfficeDto> officeList = officeDao.selectByTenpoGroupNo(dto.getCompanyCd(), dto.getTenpoGroupNo());
				if (!officeList.isEmpty()) {
					if (!StringUtils.isEmpty(officeList.get(0).getOfNameShort())) {
						tenpoName = officeList.get(0).getOfNameShort();
					}
				}
			}
			tgFormLis.add(new FormListDto(tenpoName, dto.getTenpoGroupNo().toString()));
		}
		//フォーム型店舗リストを返す。
		return tgFormLis;

	}

	/**
	 * 顧客マイレージの登録
	 */
	public int updateKokyakuMileage(final Hmma017B3Page page) {

		KokyakuMileageDto kokyakuMileageDto = new KokyakuMileageDto();

		// 売上高・来店数・顧客グループ未入力チェック
		if (page.kmSalesUriS == null && page.kmSalesUriE == null &&
				page.kmComeCountS == null && page.kmComeCountE == null &&
				(page.kokyakuGroup == null || page.kokyakuGroup.length == 0)) {
			throw new SRuntimeException("Eapp117i");
		}

		// 売上高大小チェック
		if (page.kmSalesUriS != null && page.kmSalesUriE != null) {
			if (page.kmSalesUriS > page.kmSalesUriE) {
				throw new SRuntimeException("Eapp117g");
			}
		}

		// 来店数大小チェック
		if (page.kmComeCountS != null && page.kmComeCountE != null) {
			if (page.kmComeCountS > page.kmComeCountE) {
				throw new SRuntimeException("Eapp117h");
			}
		}

		// 同じ店舗、優先度のレコードがないかチェック
		if (kokyakuMileageDao.selCntBySchKey(
				page.getHansokuUserDto().getCompanyCd(),
				page.tenpoGroupNo,
				page.mileagePriority,
				page.targetKokyakuMileageDto.getKyaMileageNo()) > 0) {
			throw new SRuntimeException("Eapp117f");
		}

		// 登録
		kokyakuMileageDto.setKyaMileageNo(page.targetKokyakuMileageDto.getKyaMileageNo());
		kokyakuMileageDto.setKyaMileageName(page.kyaMileageName);
		kokyakuMileageDto.setMileageTerm(page.mileageTerm);
		kokyakuMileageDto.setTenpoGroupNo(page.tenpoGroupNo);
		kokyakuMileageDto.setMileagePriority(page.mileagePriority);
		kokyakuMileageDto.setKmSalesKbn(page.kmSalesKbn);
		kokyakuMileageDto.setKmSalesUriS(page.kmSalesUriS);
		kokyakuMileageDto.setKmSalesUriE(page.kmSalesUriE);
		kokyakuMileageDto.setKmComeCountS(page.kmComeCountS);
		kokyakuMileageDto.setKmComeCountE(page.kmComeCountE);
		kokyakuMileageDto.setKmDiscountFlg(page.kmDiscountFlg);
		if (Boolean.TRUE.equals(page.kmDiscountFlg)) {
			if (Hmma017B3Page.KM_DISCOUNT_SELECT_PRICE
					.equals(page.kmDiscountSelect)) {
				kokyakuMileageDto.setKmDiscountPrice(page.kmDiscountPrice == null ? 0 : page.kmDiscountPrice);
			} else if (Hmma017B3Page.KM_DISCOUNT_SELECT_PERCENT
					.equals(page.kmDiscountSelect)) {
				kokyakuMileageDto
						.setKmDiscountPercent(page.kmDiscountPercent == null ? 0 : page.kmDiscountPercent);
			}
		}
		kokyakuMileageDto.setKmPointFlg(page.kmPointFlg);
		if (Boolean.TRUE.equals(page.kmPointFlg)) {
			if (Hmma017B3Page.KM_POINT_SELECT_MULTI.equals(page.kmPointSelect)) {
				kokyakuMileageDto.setKmPointMulti(page.kmPointMulti == null ? 0 : page.kmPointMulti);
			} else if (Hmma017B3Page.KM_POINT_SELECT_FIX
					.equals(page.kmPointSelect)) {
				kokyakuMileageDto.setKmPointFix(page.kmPointFix == null ? 0 : page.kmPointFix);
			}
		}
		kokyakuMileageDto.setSyncKeyDate(new Timestamp(System
				.currentTimeMillis()));
		kokyakuMileageDto.setSyncKbn("0");
		kokyakuMileageDto.setRegUser(page.targetKokyakuMileageDto.getRegUser());
		kokyakuMileageDto.setRegDate(page.targetKokyakuMileageDto.getRegDate());
		kokyakuMileageDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		kokyakuMileageDto.setUpdDate(GrDate.getSysTimestamp());
		kokyakuMileageDto.setCompanyCd(page.targetKokyakuMileageDto.getCompanyCd());

		int cnt;

		try {
			cnt = kokyakuMileageDao.update(kokyakuMileageDto);
		} catch (NotSingleRowUpdatedRuntimeException e) {
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		//登録されている顧客グループを全て削除
		this.kokyakuMileageKokyakuGroupDao.deleteByKyaMileageNo(kokyakuMileageDto.getCompanyCd(), kokyakuMileageDto.getKyaMileageNo());

		//画面から設定された顧客グループ追加
		KokyakuMileageKokyakuGroupDto kmkg = null;
		if(page.kokyakuGroup != null && page.kokyakuGroup.length > 0) {
			for(Integer kokyakuGroupCode : page.kokyakuGroup) {
				kmkg = new KokyakuMileageKokyakuGroupDto();
				kmkg.setCompanyCd(kokyakuMileageDto.getCompanyCd());
				kmkg.setKyaMileageNo(kokyakuMileageDto.getKyaMileageNo());
				kmkg.setKokyakuGroupCode(kokyakuGroupCode);
				kmkg.setRegUser(page.getHansokuUserDto().getHaUserId());
				kmkg.setRegDate(GrDate.getSysTimestamp());
				kmkg.setUpdUser(page.getHansokuUserDto().getHaUserId());
				kmkg.setTimestamp(GrDate.getSysTimestamp());
				this.kokyakuMileageKokyakuGroupDao.insert(kmkg);
			}
		}

		return cnt;
	}

}
