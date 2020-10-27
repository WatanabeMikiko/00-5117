/**
 *
 */
package jp.co.groony.hm.web.hmmn.hmmn002;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.KeiyakuHoukokuDto;
import jp.co.groony.hm.dto.KeiyakuOfficeFileSizeLimitDto;
import jp.co.groony.hm.dto.ServiceCategoryDto;

/**
 * 追加・解約 詳細画面
 * @author ootsubo
 *
 */
public class Hmmn00213Logic extends Hmmn002Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 追加契約アプリコード
	 */
	public String[] serviceAddCdArray;

	/**
	 * 追加契約アプリ一覧リスト
	 */
	public List<ServiceCategoryDto> serviceAddList;

	/**
	 * 解約契約アプリコード
	 */
	public String[] serviceCancelCdArray;

	/**
	 * 解約契約アプリ一覧リスト
	 */
	public List<ServiceCategoryDto> serviceCancelList;

	/**
	 * POS区分
	 */
	public String kosPosKbn;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 契約報告情報取得
	 * @param companyCd 会社コード
	 * @param khCd		 契約報告コード
	 */
	public KeiyakuHoukokuDto getKeiyakuInfo( final Integer companyCd, final Integer khCd ) {

		// 契約情報取得
		KeiyakuHoukokuDto khDto =
			this.keiyakuHoukokuDao.selectById( khCd );

		// 追加契約サービス情報取得
		this.serviceAddList =
			this.serviceCategoryDao.selectKeiyakuCategory( khCd, HmConst.KEIYAKU_SERVICE_KBN_ADD );

		this.serviceAddCdArray = new String[this.serviceAddList.size()];
		if( null != khDto ) {
			int i = 0;
			for( ServiceCategoryDto dto : this.serviceAddList ) {

				this.serviceAddCdArray[i] = dto.getServiceCatCd();
				i++;
			}
		}

		// 解約契約サービス情報取得
		this.serviceCancelList =
			this.serviceCategoryDao.selectKeiyakuCategory( khCd, HmConst.KEIYAKU_SERVICE_KBN_DEL );

		this.serviceCancelCdArray = new String[this.serviceCancelList.size()];
		if( null != khDto ) {
			int i = 0;
			for( ServiceCategoryDto dto : this.serviceCancelList ) {

				this.serviceCancelCdArray[i] = dto.getServiceCatCd();
				i++;
			}
		}

		return khDto;
	}

	/**
	 * 編集ボタンの入力制御設定
	 * @param keiyakuHoukokuDto
	 * @return 編集ボタンのdisabledの値
	 */
	public boolean settingDelflgDisabled( final Integer companyCd, final Integer khCd ) {

		// 会社が存在しない場合は編集不可
		CompanyDto companyDto = this.companyDao.selectById( companyCd );
		if( null == companyDto ) {
			return true;
		}

		KeiyakuHoukokuDto khDto =
			this.keiyakuHoukokuDao.selectById(khCd);
		// バッチ処理中の場合
		if( HmConst.KH_BATCH_STAT_UPD.equals(khDto.getKhBatchStat())
				|| HmConst.KH_BATCH_STAT_DEL.equals(khDto.getKhBatchStat()) ) {
			return true;
		}

		// 会社コードをキーに、以降の契約情報のデータ数を取得する
		int retCnt =
			this.keiyakuHoukokuDao.selectNewKeiyakuOnCompany(
					companyCd,
					khCd );

		// その契約が最新の場合falseを返す
		if( retCnt > 0 ) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 店舗ごとのファイル容量制限サイズを取得
	 *
	 * @param companyCd
	 * @param khCd
	 * @return
	 */
	public List<KeiyakuOfficeFileSizeLimitDto> getOfficeFileSizeLimit(Integer companyCd, Integer khCd) {

		return this.keiyakuOfficeFileSizeLimitDao.selectByKhCd(companyCd, khCd);
	}
}
