/**
 *
 */
package jp.co.groony.hm.web.hmmn.hmmn002;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KeiyakuHoukokuDto;
import jp.co.groony.hm.dto.KeiyakuOfficeFileSizeLimitDto;
import jp.co.groony.hm.dto.KeiyakuServiceDto;
import jp.co.groony.hm.dto.KounyuServiceDto;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;


/**
 * 追加・管理 登録画面
 * @author ootsubo
 *
 */
public class Hmmn00206Logic extends Hmmn002Logic {

	/**
	 * 追加アプリリスト
	 */
	public List<FormListDto> serviceAddList;

	/**
	 * 解約アプリリスト
	 */
	public List<FormListDto> serviceCancelList;

	/**
	 * POS区分
	 */
	public String kosPosKbn;

	/**
	 * 選択された利用会社の、現在の契約情報を取得
	 *
	 */
	public KeiyakuHoukokuDto getBeforeKeiyaku( final CompanyDto coDto ) {

		// 最新の契約情報を取得
		KeiyakuHoukokuDto khDto =
			this.keiyakuHoukokuDao.selectBeforeKeiyaku( coDto.getCompanyCd() );

		if( null != khDto ) {

			// 以前の契約内容が購入サービスに反映されていない場合は、
			// keiyaku_serviceの内容により、追加・解約対象の判断をする。
			if( false == khDto.isKhMonthlyFlg() ) {

				// 契約サービス取得
				List<KeiyakuServiceDto> ksList =
					this.keiyakuServiceDao.selectByMultiple( khDto.getCompanyCd(), khDto.getKhCd(), null );

				// 以前の契約が"新規"の場合
				if( true == HmConst.KH_SYUBETU_NEW.equals( khDto.getKhSyubetu() ) ) {
					// 契約"解約対象"サービス取得
					this.serviceCancelList =
						this.getCancelServiceListByKeiyakuService( ksList );
					// 契約"追加対象"サービス取得
					this.serviceAddList =
						this.getAddServiceListByKeiyakuService( ksList );
				} else {
					// 契約"解約対象"サービス取得
					this.serviceCancelList =
						this.getCancelServiceListByKeiyakuService3( khDto.getCompanyCd(), khDto.getKhCd(), ksList );
					// 契約"追加対象"サービス取得
					this.serviceAddList =
						this.getAddServiceListByKeiyakuService3( khDto.getCompanyCd(), khDto.getKhCd(), ksList );
				}

			} else {

				// 購入サービス取得
				List<KounyuServiceDto> khAddList =
					this.kounyuServiceDao.selectByComCd( coDto.getCompanyCd() );

				// 契約"解約対象"サービス取得
				this.serviceCancelList =
					this.getCancelServiceListByKounyuService( khAddList );
				// 契約"追加対象"サービス取得
				this.serviceAddList =
					this.getAddServiceListByKounyuService( khAddList );
			}
		}

		return khDto;
	}

	/**
	 * 追加アプリデータチェック
	 * @param  ページクラス
	 * @return
	 */
	public void validateInputData(final Hmmn00206Page page) throws SRuntimeException, IOException {

		// アプリケーション利用アカウント数の入力チェック
		if( null != page.coAppAccuntOver && 10 > page.coAppAccuntOver ) {
			throw new SRuntimeException( "Iapp2027" );
		} else if( null == page.coAppAccuntOver ) {
			if( null == page.coAppAccunt ) {
				throw new SRuntimeException( "Wapp2025" );
			}
		}
		this.validateAppAccunt( page.companyRefCd, page.coAppAccunt, page.coAppAccuntOver );

		/*************** 追加についての入力チェック ***************/
		// 追加対象を示すフラグ
		boolean addTarBunseki = false;
		boolean addTarMarketing = false;
		boolean addTarMM = false;
		// 追加選択された事を示すフラグ
		boolean addChkBunseki = false;
		boolean addChkMarketing = false;
		boolean addChkMailPro = false;
		boolean addChkMM = false;
		boolean addChkKokyaku = false;
		boolean addChkPos = false;
		for (FormListDto flAddDto : page.serviceAddItems) {

			// 分析が追加対象の場合フラグを立てる
			if( HmConst.SERVICE_CAT_CD_BUNSEKI.equals( flAddDto.getValue() ) ) {
				addTarBunseki = true;
			}
			// マーケティングが追加対象の場合フラグを立てる
			if( HmConst.SERVICE_CAT_CD_MARKETING.equals( flAddDto.getValue() ) ) {
				addTarMarketing = true;
			}
			// メルマガが追加対象の場合フラグを立てる
			if( HmConst.SERVICE_CAT_CD_MM.equals( flAddDto.getValue() ) ) {
				addTarMM = true;
			}
		}
		if( null != page.serviceAdd ) {
			for (String srvCd : page.serviceAdd) {

				// ジョイントメールが追加選択された際の必須入力チェック
				if( HmConst.SERVICE_CAT_CD_PRO.equals( srvCd ) ) {
					addChkMailPro = true;
				}
				// 分析が追加選択されていたらフラグを立てる
				if( HmConst.SERVICE_CAT_CD_BUNSEKI.equals( srvCd ) ) {
					addChkBunseki = true;
				}
				// マーケティングが追加選択されていたらフラグを立てる
				if( HmConst.SERVICE_CAT_CD_MARKETING.equals( srvCd ) ) {
					addChkMarketing = true;
				}
				// メルマガが追加選択されていたらフラグを立てる
				if( HmConst.SERVICE_CAT_CD_MM.equals( srvCd ) ) {
					addChkMM = true;
				}
				// 顧客管理が追加選択されていたらフラグを立てる
				if( HmConst.SERVICE_CAT_CD_KOKYAKU.equals( srvCd ) ) {
					addChkKokyaku = true;
				}
				// POSが追加選択されていたらフラグを立てる
				if( HmConst.SERVICE_CAT_CD_POS.equals( srvCd ) ) {
					addChkPos = true;
				}
			}
		}

		/*************** 解約についての入力チェック ***************/
		// 解約対象を示すフラグ
		boolean cancelTarBunseki = false;
		boolean cancelTarMarketing = false;
		boolean cancelTarMailPro = false;
		boolean cancelTarKokyaku = false;
		boolean cancelTarPos = false;
		// 解約選択された事を示すフラグ
		boolean cancelChkBunseki = false;
		boolean cancelChkMarketing = false;
		boolean cancelChkMailPro = false;
		boolean cancelChkMM = false;
		boolean cancelChkKokyaku = false;
		boolean cancelChkPos = false;
		for (FormListDto flAddDto : page.serviceCancelItems) {

			// 分析が解約対象の場合フラグを立てる
			if( HmConst.SERVICE_CAT_CD_BUNSEKI.equals( flAddDto.getValue() ) ) {
				cancelTarBunseki = true;
			}
			// マーケティングが解約対象の場合フラグを立てる
			if( HmConst.SERVICE_CAT_CD_MARKETING.equals( flAddDto.getValue() ) ) {
				cancelTarMarketing = true;
			}
			// ジョイントメールが解約対象の場合フラグを立てる
			if( HmConst.SERVICE_CAT_CD_PRO.equals( flAddDto.getValue() ) ) {
				cancelTarMailPro = true;
			}
			// 顧客管理が解約対象の場合フラグを立てる
			if( HmConst.SERVICE_CAT_CD_KOKYAKU.equals( flAddDto.getValue() ) ) {
				cancelTarKokyaku = true;
			}
			// POSが解約対象の場合フラグを立てる
			if( HmConst.SERVICE_CAT_CD_POS.equals( flAddDto.getValue() ) ) {
				cancelTarPos = true;
			}
		}
		if( null != page.serviceCancel ) {
			for (String srvCd : page.serviceCancel) {

				// ジョイントメールが解約選択された際の必須入力チェック
				if( HmConst.SERVICE_CAT_CD_PRO.equals( srvCd ) ) {
					cancelChkMailPro = true;
				}
				// 分析が解約選択されていたらフラグを立てる
				if( HmConst.SERVICE_CAT_CD_BUNSEKI.equals( srvCd ) ) {
					cancelChkBunseki = true;
				}
				// マーケティングが解約選択されていたらフラグを立てる
				if( HmConst.SERVICE_CAT_CD_MARKETING.equals( srvCd ) ) {
					cancelChkMarketing = true;
				}
				// メルマガが解約選択されていたらフラグを立てる
				if( HmConst.SERVICE_CAT_CD_MM.equals( srvCd ) ) {
					cancelChkMM = true;
				}
				// 顧客管理が解約選択されていたらフラグを立てる
				if( HmConst.SERVICE_CAT_CD_KOKYAKU.equals( srvCd ) ) {
					cancelChkKokyaku = true;
				}
				// POSが解約選択されていたらフラグを立てる
				if( HmConst.SERVICE_CAT_CD_POS.equals( srvCd ) ) {
					cancelChkPos = true;
				}
			}
		}

		// 顧客管理が解約選択された場合はエラー
		// →　08/12/30 仕変により必須ではなくなった。
//		if( true == cancelChkKokyaku ) {
//			throw new SRuntimeException( "Iapp2021" );
//		}
		// 顧客管理契約時のチェック
		if( ( true == addChkKokyaku ) || ( true == cancelTarKokyaku && false == cancelChkKokyaku ) ) {
			if( null == page.coKokyakuRecordCnt ) {
				throw new SRuntimeException( "Wapp2021" );
			} else {
				// 顧客レコード数チェック
				this.validateKokyakuRecordCnt( page.companyRefCd, page.coKokyakuRecordCnt );
			}
		} else {
			page.coKokyakuRecordCnt = null;
			page.coKokyakuRecordCntName = null;
		}

		// 『マーケティング』が追加選択されず、『分析』のみが追加選択された場合はエラー
		if( ( true == addTarMarketing && true == addChkBunseki ) && ( true == addTarBunseki && false == addChkMarketing ) ) {
			throw new SRuntimeException( "Iapp2028" );
		}
		// 『分析』が解約選択されず、『マーケティング』のみが解約選択された場合はエラー
		if( ( true == cancelTarBunseki && false == cancelChkBunseki ) && ( true == cancelTarMarketing && true == cancelChkMarketing ) ) {
			throw new SRuntimeException( "Iapp2029" );
		}

		// ジョイントメール契約時のチェック
		if( (true == addChkMailPro) || ( true == cancelTarMailPro && false == cancelChkMailPro ) ) {

			// オプションの必須チェック
			//2010/09/02 ikemoto メールフォルダー数の削除
			/*
			if( null == page.coMailBoxSize
					|| null == page.coMailAppCnt
					|| null == page.coMailFolderCnt ) {
			*/
			if( null == page.coMailBoxSize
					|| null == page.coMailAppCnt ) {
				throw new SRuntimeException( "Wapp2022" );
			}

			// メールディスク容量チェック
			this.validateMailBoxSize( page.companyRefCd, page.coMailBoxSize );
			// メールAPP数チェック
			this.validateMailAppCnt( page.companyRefCd, page.coMailAppCnt );
			// メールフォルダ数チェック
			//2010/09/02 ikemoto メールフォルダー数の削除
			//this.validateMailFolderCnt( page.companyRefCd, page.coMailFolderCnt );
		} else {
			page.coMailBoxSize = null;
			page.coMailBoxSizeName = null;
			page.coMailAppCnt = null;
			page.coMailAppCntName = null;
			page.coMailFolderCnt = null;
			page.coMailFolderCntName = null;
		}

		// メルマガ非契約の場合
		if( (true == addTarMM && false == addChkMM) || ( true == cancelChkMM ) ) {
			page.coMgKounyuCnt = null;
			page.coMgAddMonthlyCnt = null;
		}

		// POS契約の場合
		if( (true == addChkPos) || (true == cancelTarPos && false == cancelChkPos) ) {
			if( null == page.coTenpoCnt
					|| null == page.coPosTermCnt
					|| null == page.kosPosKbn ) {

				throw new SRuntimeException( "Wapp2028" );
			}
		} else {
			page.coTenpoCnt = null;
			page.coPosTermCnt = null;
			page.kosPosKbn = null;
			page.kosPosKbnName = null;
		}

		//他社レセコン連携でOCR有無が未選択
		if (!GrStr.isBlank(page.outsideRezeptCd) && GrStr.isBlank(page.outsideOcr)) {
			Object[] args = {"他社レセコン連携 OCR有無を選択してください。"};
			throw new SRuntimeException("Eapp0051", args);
		} else if (!GrStr.isBlank(page.outsideOcr) && GrStr.isBlank(page.outsideRezeptCd)) {
			Object[] args = {"他社レセコン連携 機種を選択してください。"};
			throw new SRuntimeException("Eapp0051", args);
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

		return this.keiyakuOfficeFileSizeLimitDao.selectExistsOfficeByKhCd(companyCd, khCd);
	}
}
