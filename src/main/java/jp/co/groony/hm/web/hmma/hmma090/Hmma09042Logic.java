package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.OfficeRaitenDokiDao;
import jp.co.groony.hm.dao.RaitenDokiGroupMappingDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.OfficeRaitenDokiDto;
import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.util.GrDate;

public class Hmma09042Logic extends Hmma090Logic {

	/**
	 * 店舗来店動機Dao
	 */
	public OfficeRaitenDokiDao officeRaitenDokiDao;

	/**
	 * 来店動機グループマッピングDao
	 */
	public RaitenDokiGroupMappingDao raitenDokiGroupMappingDao;
	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * ポイントシステムをselect
	 */
	public PosSystemManageDto selectOffice(Integer companyCd,Integer officeCd){

		return this.posSystemManageDao.selectByCoOfId(companyCd,officeCd);
	}

	/*----------------------------------*/
	/* エラーメッセージの種類を判断する */
	/*----------------------------------*/

	/**
	 * 初回来店動機設定変更不可のエラーメッセージ表示
	 *
	 */
	public int isCanEditPsmRaitenDouki(Hmma09042Page page) {

		//以下の条件に全て当てはまったらエラー
		//・来店動機入力を必須にする
		//・来店動機が1つも設定されていない
		if(page.psmRaitenDouki && page.raitenItems.size() == 0) {
			return 1;
		}

		return 0;
	}

	/**
	 * 初回来店動機設定の更新
	 */
	public int updPsmRaitenDouki(final Hmma09042Page page) {
		List<OfficeDto> officeDto = selectOfAll(page.getHansokuUserDto().getCompanyCd());
		PosSystemManageDto psmDto = new PosSystemManageDto();

		int cnt=0;
		if(page.allSetSW == true){
			//全店舗を更新
			for(int i=0;i<officeDto.size();i++){
				psmDto = selectOffice(page.getHansokuUserDto().getCompanyCd(),officeDto.get(i).getOfficeCd());
				psmDto.setPsmRaitenDouki(page.psmRaitenDouki);
				//システム情報
				psmDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
				try{
					cnt=this.posSystemManageDao.update(psmDto);
				}catch (NotSingleRowUpdatedRuntimeException e){
					//排他エラー
					throw new SRuntimeException("Wapp0001");
				}
			}
		} else {
			//該当店舗のみ更新
			psmDto = page.psmDto;
			psmDto.setPsmRaitenDouki(page.psmRaitenDouki);
			//システム情報
			psmDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
			try{
				cnt=this.posSystemManageDao.update(psmDto);
			}catch (NotSingleRowUpdatedRuntimeException e){
				//排他エラー
				throw new SRuntimeException("Wapp0001");
			}
		}
		return cnt;
	}

	/**
	 * 店舗TBL Dao
	 */
	public OfficeDao officeDao;

	public List<OfficeDto> selectOfAll(Integer companyCd){

		return this.officeDao.selectByCoCd(companyCd);
	}

	/**
	 * 店舗来店動機リストを取得する
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public List<OfficeRaitenDokiDto> selectListRaitenDoki(Integer companyCd, Integer officeCd) {
		return officeRaitenDokiDao.selectListByOffice(companyCd, officeCd, HmConst.HCD_RAITEN_CD);
	}

	/**
	 * 店舗来店動機を更新する
	 * @param dto
	 * @return
	 */
	public int updateOfficeRaitenDoki(OfficeRaitenDokiDto dto, final HansokuUserDto huDto) {
		OfficeRaitenDokiDto dtoUpd = officeRaitenDokiDao.selectById(
				dto.getCompanyCd(), dto.getOfficeCd(), dto.getHanyouCd(), dto.getItemCd());
		if(null == dtoUpd) return 0;

		int nCnt = 0;
		dtoUpd.setDspKbn(HmConst.DSP_KBN_OFF);
		if(dtoUpd.getDspFlag()) dtoUpd.setDspKbn(HmConst.DSP_KBN_ON);
		if(!(dtoUpd.getDspKbn().equals(dto.getDspKbn())
				&& dtoUpd.getDspOrder().equals(dto.getDspOrder()))) {
			// 更新
			dtoUpd.setDspOrder(dto.getDspOrder());
			if(dto.getDspKbn().equals(HmConst.DSP_KBN_ON)) {
				dtoUpd.setDspFlag(true);
			} else {
				dtoUpd.setDspFlag(false);
			}
			dtoUpd.setUpdDate(GrDate.getSysTimestamp());
			dtoUpd.setUpdUser(huDto.getHaUserId());
			//紹介フラグ(true:紹介、false:紹介以外)
			if(dtoUpd.isIntroductionFlag()){
				if(dtoUpd.isIntroductionFlag() != dto.isIntroductionFlag()) {
					dtoUpd.setIntroductionFlag(false);
				}
			} else {
				if(dtoUpd.isIntroductionFlag() != dto.isIntroductionFlag()) {
					dtoUpd.setIntroductionFlag(true);
				}

			}
			//新患数表示フラグ(true:表示、false:非表示)
			if(dtoUpd.isNewPatientDispFlag()){
				if(dtoUpd.isNewPatientDispFlag() != dto.isNewPatientDispFlag()) {
					dtoUpd.setNewPatientDispFlag(false);
				}
			} else {
				if(dtoUpd.isNewPatientDispFlag() != dto.isNewPatientDispFlag()) {
					dtoUpd.setNewPatientDispFlag(true);
				}

			}
			//自賠責新規表示フラグ(true:表示、false:非表示)
			if(dtoUpd.isCarInsuranceNewDispFlag()){
				if(dtoUpd.isCarInsuranceNewDispFlag() != dto.isCarInsuranceNewDispFlag()) {
					dtoUpd.setCarInsuranceNewDispFlag(false);
				}
			} else {
				if(dtoUpd.isCarInsuranceNewDispFlag() != dto.isCarInsuranceNewDispFlag()) {
					dtoUpd.setCarInsuranceNewDispFlag(true);
				}

			}
			//保険来院経路表示フラグ(true:表示、false:非表示)
			if(dtoUpd.isInsuranceRouteDispFlag()){
				if(dtoUpd.isInsuranceRouteDispFlag() != dto.isInsuranceRouteDispFlag()) {
					dtoUpd.setInsuranceRouteDispFlag(false);
				}
			} else {
				if(dtoUpd.isInsuranceRouteDispFlag() != dto.isInsuranceRouteDispFlag()) {
					dtoUpd.setInsuranceRouteDispFlag(true);
				}

			}
			//自賠責来院経路表示フラグ(true:表示、false:非表示)
			if(dtoUpd.isCarInsuranceRouteDispFlag()){
				if(dtoUpd.isCarInsuranceRouteDispFlag() != dto.isCarInsuranceRouteDispFlag()) {
					dtoUpd.setCarInsuranceRouteDispFlag(false);
				}
			} else {
				if(dtoUpd.isCarInsuranceRouteDispFlag() != dto.isCarInsuranceRouteDispFlag()) {
					dtoUpd.setCarInsuranceRouteDispFlag(true);
				}

			}
			nCnt = officeRaitenDokiDao.update(dtoUpd);
		} else {
			//紹介フラグ(true:紹介、false:紹介以外)
			if(dtoUpd.isIntroductionFlag()){
				if(dtoUpd.isIntroductionFlag() != dto.isIntroductionFlag()) {
					dtoUpd.setIntroductionFlag(false);
				}
			} else {
				if(dtoUpd.isIntroductionFlag() != dto.isIntroductionFlag()) {
					dtoUpd.setIntroductionFlag(true);
				}

			}
			//新患数表示フラグ(true:表示、false:非表示)
			if(dtoUpd.isNewPatientDispFlag()){
				if(dtoUpd.isNewPatientDispFlag() != dto.isNewPatientDispFlag()) {
					dtoUpd.setNewPatientDispFlag(false);
				}
			} else {
				if(dtoUpd.isNewPatientDispFlag() != dto.isNewPatientDispFlag()) {
					dtoUpd.setNewPatientDispFlag(true);
				}

			}
			//自賠責新規表示フラグ(true:表示、false:非表示)
			if(dtoUpd.isCarInsuranceNewDispFlag()){
				if(dtoUpd.isCarInsuranceNewDispFlag() != dto.isCarInsuranceNewDispFlag()) {
					dtoUpd.setCarInsuranceNewDispFlag(false);
				}
			} else {
				if(dtoUpd.isCarInsuranceNewDispFlag() != dto.isCarInsuranceNewDispFlag()) {
					dtoUpd.setCarInsuranceNewDispFlag(true);
				}

			}
			//保険来院経路表示フラグ(true:表示、false:非表示)
			if(dtoUpd.isInsuranceRouteDispFlag()){
				if(dtoUpd.isInsuranceRouteDispFlag() != dto.isInsuranceRouteDispFlag()) {
					dtoUpd.setInsuranceRouteDispFlag(false);
				}
			} else {
				if(dtoUpd.isInsuranceRouteDispFlag() != dto.isInsuranceRouteDispFlag()) {
					dtoUpd.setInsuranceRouteDispFlag(true);
				}

			}
			//自賠責来院経路表示フラグ(true:表示、false:非表示)
			if(dtoUpd.isCarInsuranceRouteDispFlag()){
				if(dtoUpd.isCarInsuranceRouteDispFlag() != dto.isCarInsuranceRouteDispFlag()) {
					dtoUpd.setCarInsuranceRouteDispFlag(false);
				}
			} else {
				if(dtoUpd.isCarInsuranceRouteDispFlag() != dto.isCarInsuranceRouteDispFlag()) {
					dtoUpd.setCarInsuranceRouteDispFlag(true);
				}

			}
			nCnt = officeRaitenDokiDao.update(dtoUpd);
		}
		return nCnt;
	}

	/**
	 * 来店動機リストを取得する
	 * @param companyCd
	 * @param hanyouCd
	 * @return
	 */
	public List<OfficeRaitenDokiDto> selectRaitenDoki(final Integer companyCd, final String hanyouCd) {
		return officeRaitenDokiDao.selectByHanyouCd(companyCd, hanyouCd);
	}
}
