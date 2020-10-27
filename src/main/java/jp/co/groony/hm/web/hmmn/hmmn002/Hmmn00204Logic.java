/**
 *
 */
package jp.co.groony.hm.web.hmmn.hmmn002;

import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;


/**
 * 新規契約報告編集画面
 * @author ootsubo
 *
 */
public class Hmmn00204Logic extends Hmmn002Logic {

	/**
	 * 新規契約報告編集データチェック
	 * @param  ページクラス
	 * @return
	 */
	public void validateInputData(final Hmmn00204Page page) throws SRuntimeException, IOException {

		// アプリケーション利用アカウント数の入力チェック
		if( null != page.coAppAccuntOver && 10 > page.coAppAccuntOver ) {
			throw new SRuntimeException( "Iapp2027" );
		} else if( null == page.coAppAccuntOver ) {
			if( null == page.coAppAccunt ) {
				throw new SRuntimeException( "Wapp2025" );
			}
		}
		this.validateAppAccunt( page.companyCd, page.coAppAccunt, page.coAppAccuntOver );

		// 追加選択された事を示すフラグ
		boolean kokyakuChk = false;
		boolean bunsekiChk = false;
		boolean marketingChk = false;
		boolean mailProChk = false;
		boolean mailMagazineChk = false;
		boolean addChkPOS = false;
		if( null != page.service ) {
			for (String srvCd : page.service) {

				// 顧客管理が選択されていたらフラグを立てる
				if( HmConst.SERVICE_CAT_CD_KOKYAKU.equals( srvCd ) ) {
					kokyakuChk = true;
				}
				// 分析が選択されていたらフラグを立てる
				if( HmConst.SERVICE_CAT_CD_BUNSEKI.equals( srvCd ) ) {
					bunsekiChk = true;
				}
				// マーケティングが選択されていたらフラグを立てる
				if( HmConst.SERVICE_CAT_CD_MARKETING.equals( srvCd ) ) {
					marketingChk = true;
				}
				// ジョイントメールが選択されていたらフラグを立てる
				if( HmConst.SERVICE_CAT_CD_PRO.equals( srvCd ) ) {
					mailProChk = true;
				}
				// メルマガが選択されていたらフラグを立てる
				if( HmConst.SERVICE_CAT_CD_MM.equals( srvCd ) ) {
					mailMagazineChk = true;
				}
				// POSが選択されていたらフラグを立てる
				if( HmConst.SERVICE_CAT_CD_POS.equals( srvCd ) ) {
					addChkPOS = true;
				}
			}
		}

		// 顧客管理は必ず選択されていなけらばならない
		if( false == kokyakuChk ) {
			throw new SRuntimeException( "Iapp2026" );
		} else {
			if( null == page.coKokyakuRecordCnt ) {
				throw new SRuntimeException( "Wapp2021" );
			}
		}
		// 顧客レコード数チェック
		this.validateKokyakuRecordCnt( page.companyCd, page.coKokyakuRecordCnt );

		// 分析は、マーケティングが選択されていなければ選択できない
		if( true == bunsekiChk && false == marketingChk) {
			throw new SRuntimeException( "Iapp2028" );
		}

		// ジョイントメール契約時のチェック
		if( true == mailProChk ) {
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
			this.validateMailBoxSize( page.companyCd, page.coMailBoxSize );
			// メールAPP数チェック
			this.validateMailAppCnt( page.companyCd, page.coMailAppCnt );
			// メールフォルダ数チェック
			//2010/09/02 ikemoto メールフォルダー数の削除
			//this.validateMailFolderCnt( page.companyCd, page.coMailFolderCnt );
		} else {
			page.coMailBoxSize = null;
			page.coMailBoxSizeName = null;
			page.coMailAppCnt = null;
			page.coMailAppCntName = null;
			page.coMailFolderCnt = null;
			page.coMailFolderCntName = null;
		}

		// メルマガ非契約の場合
		if( false == mailMagazineChk ) {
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
