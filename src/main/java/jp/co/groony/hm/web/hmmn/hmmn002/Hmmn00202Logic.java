/**
 *
 */
package jp.co.groony.hm.web.hmmn.hmmn002;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;


/**
 * 新規契約報告 登録画面
 * @author ootsubo
 *
 */
public class Hmmn00202Logic extends Hmmn002Logic {

	/**
	 * 選択された利用会社のチェック
	 * @param companyCd　会社コード
	 */
	public void validateRefCom( final CompanyDto dto ) {

		// 選択された会社に既に契約情報が登録されているか判断
		int cnt =
			this.keiyakuHoukokuDao.selectNewKeiyakuOnCompany( dto.getCompanyCd(), null );

		if( cnt > 0) {
			Object[] args = { dto.getCoSyaMei() };
			throw new SRuntimeException( "Iapp2022", args );
		}
	}

	/**
	 * 契約報告新規登録データチェック
	 * @param  ページクラス
	 * @return
	 */
	public void validateInputData(final Hmmn00202Page page) throws SRuntimeException {

		// アプリケーション利用アカウント数の入力チェック
		if( null != page.coAppAccuntOver && 10 > page.coAppAccuntOver ) {
			throw new SRuntimeException( "Iapp2027" );
		} else if( null == page.coAppAccuntOver ) {
			if( null == page.coAppAccunt ) {
				throw new SRuntimeException( "Wapp2025" );
			}
		}

		// 追加選択された事を示すフラグ
		boolean addChkkokyaku = false;
		boolean addChkBunseki = false;
		boolean addChkMarketing = false;
		boolean addChkMailPro = false;
		boolean addChkMM = false;
		boolean addChkPOS = false;
		if( null != page.service ) {
			for (String srvCd : page.service) {

				// 顧客管理が選択されていたらフラグを立てる
				if( HmConst.SERVICE_CAT_CD_KOKYAKU.equals( srvCd ) ) {
					addChkkokyaku = true;
				}
				// 分析が選択されていたらフラグを立てる
				if( HmConst.SERVICE_CAT_CD_BUNSEKI.equals( srvCd ) ) {
					addChkBunseki = true;
				}
				// マーケティングが選択されていたらフラグを立てる
				if( HmConst.SERVICE_CAT_CD_MARKETING.equals( srvCd ) ) {
					addChkMarketing = true;
				}
				// ジョイントメールが選択されていたらフラグを立てる
				if( HmConst.SERVICE_CAT_CD_PRO.equals( srvCd ) ) {
					addChkMailPro = true;
				}
				// メルマガが選択されていたらフラグを立てる
				if( HmConst.SERVICE_CAT_CD_MM.equals( srvCd ) ) {
					addChkMM = true;
				}
				// POSが選択されていたらフラグを立てる
				if( HmConst.SERVICE_CAT_CD_POS.equals( srvCd ) ) {
					addChkPOS = true;
				}
			}
		}

		// 顧客管理は必ず選択されていなけらばならない
		if( false == addChkkokyaku ) {
			throw new SRuntimeException( "Iapp2026" );
		} else {
			if( null == page.coKokyakuRecordCnt ) {
				throw new SRuntimeException( "Wapp2021" );
			}
		}

		// 分析は、マーケティングが選択されていなければ選択できない
		if( true == addChkBunseki && false == addChkMarketing) {
			throw new SRuntimeException( "Iapp2028" );
		}

		// ジョイントメール契約時のチェック
		if( true == addChkMailPro ) {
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
		} else {
			page.coMailBoxSize = null;
			page.coMailBoxSizeName = null;
			page.coMailAppCnt = null;
			page.coMailAppCntName = null;
			page.coMailFolderCnt = null;
			page.coMailFolderCntName = null;
		}

		// メルマガ非契約の場合
		if( false == addChkMM ) {
			page.coMgKounyuCnt = null;
		}

		// POS契約の場合
		if( true == addChkPOS ) {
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

}
