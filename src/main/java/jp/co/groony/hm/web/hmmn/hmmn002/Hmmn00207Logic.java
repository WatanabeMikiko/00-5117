/**
 *
 */
package jp.co.groony.hm.web.hmmn.hmmn002;

import java.io.IOException;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KeiyakuHoukokuDto;
import jp.co.groony.hm.dto.KeiyakuOfficeFileSizeLimitDto;
import jp.co.groony.hm.dto.KeiyakuServiceDto;
import jp.co.groony.hm.dto.ServiceCategoryDto;
import jp.co.groony.hm.dto.ServiceMappingDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 追加・解約 登録確認画面
 * @author ootsubo
 *
 */
public class Hmmn00207Logic extends Hmmn002Logic {

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * DB登録処理
	 * @param  ページクラス
	 * @return 登録件数
	 */
	public int doInsert( final Hmmn00207Page page )
	throws SRuntimeException, IOException {

		// 契約報告テーブル登録
		int cnt = 0;
		cnt = this.insertKeiyakuHoukoku( page );

		// INSERTデータの契約報告コードを取得
		int currSeq = 0;
		currSeq = new Integer( this.keiyakuHoukokuDao.getCurrvalKhCdSeq() );

		// 契約サービス登録
		this.insertKeiyakuService( page, currSeq );

		//除外サービス、有効機能の設定
		setAppDetail(currSeq, page.companyRefCd, page.coPosTermCnt, page.excludeService, page.appFunctionCtrl);

		//店舗ファイル容量制限
		for( KeiyakuOfficeFileSizeLimitDto keiyakuOfficeFileSizeLimitDto : (List<KeiyakuOfficeFileSizeLimitDto>) page.keiyakuOfficeFileSizeLimitDtoItems ) {
			//契約報告コード
            keiyakuOfficeFileSizeLimitDto.setKhCd(currSeq);
            //登録ユーザ
            keiyakuOfficeFileSizeLimitDto.setRegUser(page.getTantouEigyouDto().getTaEigyoCd());
            //登録日付
            keiyakuOfficeFileSizeLimitDto.setRegDate(GrDate.getSysTimestamp());
            //更新ユーザ
            keiyakuOfficeFileSizeLimitDto.setUpdUser(page.getTantouEigyouDto().getTaEigyoCd());
            //更新日付
            keiyakuOfficeFileSizeLimitDto.setTimestamp(GrDate.getSysTimestamp());
		}
		this.keiyakuOfficeFileSizeLimitDao.insertBatch(page.keiyakuOfficeFileSizeLimitDtoItems);

		// 報告メール送信
//		this.mailSend( page );

		return cnt;
	}

	/**
	 * 契約報告登録
	 * @param page　ページクラス
	 * @return　　　登録結果件数
	 */
	private int insertKeiyakuHoukoku( final Hmmn00207Page page ) {

		// 画面情報をテーブルDTOにセット
		final KeiyakuHoukokuDto dto = setKhTableDto( page );

		// 登録
		int cnt = 0;
		cnt = this.keiyakuHoukokuDao.insert( dto );

		return cnt;
	}

	/**
	 * 契約サービス登録
	 * @param page　ページクラス
	 * @return　　　登録件数
	 */
	private int insertKeiyakuService( final Hmmn00207Page page, final int currSeq ) {

		// 登録結果件数
		int cnt = 0;

		// 追加アプリ登録
		for( ServiceCategoryDto srvCatDto : (List<ServiceCategoryDto>) page.serviceAddSelItems ) {

			List<ServiceMappingDto> srvMapList =
				this.serviceMappingDao.selectByServiceCatCd( srvCatDto.getServiceCatCd() );

			for( ServiceMappingDto srvMapDto : (List<ServiceMappingDto>) srvMapList ) {

				// 画面情報をテーブルDTOにセット
				final KeiyakuServiceDto keiSrvDto =
					setKsTableDto( page, srvMapDto, currSeq, HmConst.KEIYAKU_SERVICE_KBN_ADD );

				// 登録
				cnt += this.keiyakuServiceDao.insert( keiSrvDto );
			}
		}
		// 解約アプリ登録
		for( ServiceCategoryDto srvCatDto : (List<ServiceCategoryDto>) page.serviceCancelSelItems ) {

			List<ServiceMappingDto> srvMapList =
				this.serviceMappingDao.selectByServiceCatCd( srvCatDto.getServiceCatCd() );

			for( ServiceMappingDto srvMapDto : (List<ServiceMappingDto>) srvMapList ) {

				// 画面情報をテーブルDTOにセット
				final KeiyakuServiceDto keiSrvDto =
					setKsTableDto( page, srvMapDto, currSeq, HmConst.KEIYAKU_SERVICE_KBN_DEL );

				// 登録
				cnt += this.keiyakuServiceDao.insert( keiSrvDto );
			}
		}

		return cnt;
	}

	/**
	 * 画面情報を契約テーブルDTOに設定
	 * @param  ページクラス
	 * @return 契約報告テーブルDTO
	 */
	private KeiyakuHoukokuDto setKhTableDto( final Hmmn00207Page page ) {

		KeiyakuHoukokuDto keiyakuHoukokuDto = new KeiyakuHoukokuDto();

		keiyakuHoukokuDto.setCoSyaMei( page.coSyaMeiRef );				// 社名
		keiyakuHoukokuDto.setCompanyCd( page.companyRefCd );			// 会社コード
		keiyakuHoukokuDto.setTaEigyoCd( page.coTaEigyoCd );				// 担当営業コード
		keiyakuHoukokuDto.setTaEigyoName( page.coTaName );				// 担当営業名
		keiyakuHoukokuDto.setKhKeiyakuSyubetu( page.khKeiyakuSyubetu ); // 契約種別
		keiyakuHoukokuDto.setKhKeiyakuDate( page.khKeiyakuDate );		// 契約日付
		keiyakuHoukokuDto.setKhRiyouDate( page.khRiyouDate );			// 利用開始日付
		keiyakuHoukokuDto.setKhShihaDate( page.khShihaDate );			// 支払日付
		keiyakuHoukokuDto.setKhShiharaiKbn( page.khShiharaiKbn );		// 支払形態
		keiyakuHoukokuDto.setKhSeikyuMei( page.khSeikyuMei );			// 請求書の宛名
		keiyakuHoukokuDto.setKhSeikyuAddress( page.khSeikyuAddress );	// 請求先住所
		keiyakuHoukokuDto.setKhHiwariKin( page.khHiwariKin );			// 日割金額
		keiyakuHoukokuDto.setKhGoukeiKin( page.khGoukeiKin );			// 合計金額
		keiyakuHoukokuDto.setKhBikou( page.khBikou );					// 備考
		keiyakuHoukokuDto.setKhStat( HmConst.KH_WORK_STAT_YET );		// 作業状態
		keiyakuHoukokuDto.setKhSyubetu( HmConst.KH_SYUBETU_EDIT );		// 契約種別
		keiyakuHoukokuDto.setSysInfo( 									// 登録･更新ユーザ、日付
				page.getTantouEigyouDto().getTaEigyoCd(),
				page.khRegDate,
				page.getTantouEigyouDto().getTaEigyoCd(),
				page.khRegDate);

		// アプリケーション利用アカウント数
		if( null != page.coAppAccuntOver && 10 <= page.coAppAccuntOver ) {
			keiyakuHoukokuDto.setCoAppAccunt( page.coAppAccuntOver );
		} else {
			if( null != page.coAppAccunt ) {
				keiyakuHoukokuDto.setCoAppAccunt( page.coAppAccunt );
			}
		}
		keiyakuHoukokuDto.setCoMailBoxSize( page.coMailBoxSize );			// メールBOXサイズ
		keiyakuHoukokuDto.setCoMailAppCnt( page.coMailAppCnt );				// メールアプリケーション

		//2010/09/02 ikemoto メールフォルダー数の削除
		//keiyakuHoukokuDto.setCoMailFolderCnt( page.coMailFolderCnt );		// メールフォルダ
		keiyakuHoukokuDto.setCoAppGroup( page.coAppGroup );					// グループ
		keiyakuHoukokuDto.setCoMgKounyuCnt( page.coMgKounyuCnt );			// メルマガ配信数追加購入数
//		keiyakuHoukokuDto.setExCoMgKounyuCnt( page.coMgKounyuCnt );			// メルマガ配信数追加購入数(編集前) バッチで更新
		keiyakuHoukokuDto.setCoMgMonthlyAddCnt(page.coMgAddMonthlyCnt);		// メルマガ毎月配信追加数
		keiyakuHoukokuDto.setCoMgLatestTotal( page.coMgLatestTotal );
		keiyakuHoukokuDto.setCoKokyakuRecordCnt( page.coKokyakuRecordCnt );	// 顧客管理レコード
		keiyakuHoukokuDto.setCoTenpoCnt( page.coTenpoCnt );					// 店舗数
		keiyakuHoukokuDto.setCoPosTermCnt( page.coPosTermCnt );				// POS端末数
		keiyakuHoukokuDto.setCoPosKbn( page.kosPosKbn );					// POS区分

		keiyakuHoukokuDto.setKhMonthlyFlg( false );							// 月次処理済みフラグ
		keiyakuHoukokuDto.setKhMailSendFlg( page.khMailSendFlg );			// 契約通知メール送信フラグ

		//他社レセコン連携
		keiyakuHoukokuDto.setOutsideRezeptCd(page.outsideRezeptCd);

		//他社レセコン連携 OCR有無
		keiyakuHoukokuDto.setOutsideOcrFlg(page.isOutsideOcrFlg());

		return keiyakuHoukokuDto;
	}

	/**
	 * 画面情報を契約サービステーブルDTOに設定
	 * @param  ページクラス
	 * @return 契約サービステーブルDTO
	 */
	private KeiyakuServiceDto setKsTableDto
	( final Hmmn00207Page page, final ServiceMappingDto srvMapDto, final int currSeq, final String ksKbn ) {

		KeiyakuServiceDto keiyakuServiceDto = new KeiyakuServiceDto();

		keiyakuServiceDto.setCompanyCd( page.companyRefCd );			// 会社コード
		keiyakuServiceDto.setKhCd( currSeq );							// 契約報告コード
		keiyakuServiceDto.setServiceCd( srvMapDto.getServiceCd() );		// サービスコード
		keiyakuServiceDto.setKsKbn( ksKbn );							// 契約サービス区分

		keiyakuServiceDto.setSysInfo( 									// 登録･更新ユーザ、日付
				page.getTantouEigyouDto().getTaEigyoCd(),
				GrDate.getSysTimestamp(),
				page.getTantouEigyouDto().getTaEigyoCd(),
				GrDate.getSysTimestamp());

		return keiyakuServiceDto;
	}

	/**
	 * メール送信
	 *
	 */
	public void mailSend( final Hmmn00207Page page ) throws IOException {

		// サーバ情報設定
		this.hmMailSender.setSmtpSvrInfo();

		// 宛先となるアドレスを取得
		List<String> mailRecList =
			this.receiptMailDao.selectByRecMailApp( HmConst.TA_MAIL_KBN_KEIYAKU );

		//契約報告先が設定されていないときはメール送信しない。
		if (mailRecList == null || mailRecList.size() == 0) return;

		// 本文設定
		String text =
			String.format(
					this.hmCommonLogic.getStrParam(null, null, "mail.text.kh"),
					page.coSyaMeiRef,
					GrDate.timestampToStr(page.khKeiyakuDate, "yyyy/MM/dd"),
					page.coTaName,
					GrStr.nullChanged( page.khBikou, "" )
			);

		// 送信情報を設定
		this.hmMailSender.setSendMailInfo(
				this.hmCommonLogic.getStrParam(null, null, "mail.subject.kh.edit.ins"),	// 件名
				text,																		// 内容
				mailRecList, 																// 宛先(TO)
				null,																		// 宛先(CC)
				null,																		// 宛先(BCC)
				this.hmCommonLogic.getStrParam(null, null, "webmaster.address"), 			// 送信者アドレス
				this.hmCommonLogic.getStrParam(null, null, "mail.sender.kh"), 				// 送信者名
				null,																		// 添付ファイル
				null,
				false,
				null,
				null
				);

		// 送信
		this.hmMailSender.send();
	}
}
