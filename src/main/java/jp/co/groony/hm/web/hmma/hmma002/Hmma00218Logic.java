/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma002;


import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.KounyuOfficeFileSizeLimitDao;
import jp.co.groony.hm.dao.KounyuServiceDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.KounyuOfficeFileSizeLimitDto;
import jp.co.groony.hm.dto.KounyuServiceDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;

/**
 * アプリケーション契約追加画面
 * @author ikemoto
 *
 */
public class Hmma00218Logic extends HmmaLogic {

	/**
	 * 利用会社DAO
	 */
	public CompanyDao companyDao;

	/**
	 * 利用会社DAO
	 */
	public KounyuServiceDao kounyuServiceDao;

	/**
	 * 店舗ファイル容量制限（購入）DAO
	 */
	public KounyuOfficeFileSizeLimitDao kounyuOfficeFileSizeLimitDao;

	/**
	 * 利用会社データ取得
	 * @param
	 * @return
	 */
	public CompanyDto getCompanyInfo(final Integer companyCd){

		return this.companyDao.selectById(companyCd);
	}

	/**
	 * サービス購入判断
	 * @param
	 * @return
	 */
	public boolean isOwn(final Integer companyCd, String srvCd){

		KounyuServiceDto dto = this.kounyuServiceDao.selectById(companyCd, srvCd);

		if (dto == null) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * オプション変更有無
	 * @param
	 * @return 変更有 true
	 */
	public boolean isChanged(Hmma00218Page page){

		String str1 = "";
		String str2 = "";
		String mailTxt = "";

		//会社情報
		CompanyDto cDto = this.companyDao.selectById(page.getHansokuUserDto().getCompanyCd());

        //利用アカウント数
		if (page.coAppAccuntOver != null) {
			str1 = page.coAppAccuntOver + "人";
		} else {
			str1 = this.hmCommonLogic.getItemName(HmConst.HCD_APP_ACCUNT, page.coAppAccunt);
		}
		//9人以下
		if (cDto.getCoAppAccunt() <= 9) {
			str2 = this.hmCommonLogic.getItemName(HmConst.HCD_APP_ACCUNT, cDto.getCoAppAccunt().toString());
		} else {
		//10人以上
			str2 = cDto.getCoAppAccunt() + "人";
		}
		//変更された場合メールの本文に追加
		if (!str1.equals(str2)) {
			return true;
		}

        //顧客管理レコード数
		str2 = cDto.getCoKokyakuRecordCnt().toString();
		if (!str2.equals(page.coKokyakuRecordCnt.toString())) {
			return true;
		}
        //グループ企業用統合アプリケーション
		if (cDto.isCoAppGroup() != page.coAppGroup) {
			return true;
		}

		if (page.isMailProOwn()) {
            //メールBOXサイズ
			str2 = cDto.getCoMailBoxSize().toString();
			if (!str2.equals(page.coMailBoxSize.toString())) {
				return true;
			}
            //メールアプリケーション数
			str2 = cDto.getCoMailAppCnt().toString();
			if (!str2.equals(page.coMailAppCnt.toString())) {
				return true;
			}
            //メールフォルダ数
			//2010/09/02 ikemoto メールフォルダー数の削除
			/*
			str2 = cDto.getCoMailFolderCnt().toString();
			if (!str2.equals(page.coMailFolderCnt.toString())) {
				return true;
			}
			*/
		}
		if (page.isMailMagazineOwn()) {
			//メルマガ配信数追加購入数
			/*
			if (page.coMgKounyuCnt != null && page.coMgKounyuCnt > 0) {
				return true;
			}
			*/
			//2009/10/01 ikemoto 毎月追加に変更
			if( null == cDto.getCoMgMonthlyAddCnt() || cDto.getCoMgMonthlyAddCnt() == 0) {
				if( null != page.coMgAddMonthlyCnt ) {
					return true;
				}
			} else {
				str2 = cDto.getCoMgMonthlyAddCnt().toString();
				if( null != page.coMgAddMonthlyCnt ) {
					if (!str2.equals(page.coMgAddMonthlyCnt.toString())) {
						return true;
					}
				} else {
					return true;
				}
			}
		}

		//ファイル容量制限サイズリスト
		for (KounyuOfficeFileSizeLimitDto kounyuOfficeFileSizeLimitDto : page.kounyuOfficeFileSizeLimitDtoItems) {
			if (!kounyuOfficeFileSizeLimitDto.getSizeLimit().equals(kounyuOfficeFileSizeLimitDto.getPreSizeLimit())) {
				return true;
			}
		}

		return false;
	}

	/**
	 * 店舗ごとのファイル容量制限サイズを取得
	 *
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	public List<KounyuOfficeFileSizeLimitDto> getOfficeFileSizeLimit(Integer companyCd, Integer tenpoGroupNo) {

		return this.kounyuOfficeFileSizeLimitDao.selectByTenpoGroupNo(companyCd, tenpoGroupNo);
	}
}
