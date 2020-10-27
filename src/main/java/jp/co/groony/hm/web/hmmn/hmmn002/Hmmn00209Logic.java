/**
 *
 */
package jp.co.groony.hm.web.hmmn.hmmn002;

import java.io.IOException;
import java.util.List;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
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
 * 追加・解約 編集確認画面
 * @author ootsubo
 *
 */
public class Hmmn00209Logic extends Hmmn002Logic {

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * DB更新処理
	 * @param  ページクラス
	 * @return 更新件数
	 */
	public int doUpdate( final Hmmn00209Page page )
	throws SRuntimeException, IOException {

		// 契約報告テーブル更新
		int cnt = 0;
		cnt = this.updateKeiyakuHoukoku( page );

		// 契約サービス登録
		this.insertKeiyakuService( page );

		//除外サービス、有効機能の設定
		setAppDetail(page.khCd, page.companyCd, page.coPosTermCnt, page.excludeService, page.appFunctionCtrl);

		//店舗ファイル容量制限
		this.keiyakuOfficeFileSizeLimitDao.deleteByKhCd(page.companyCd, page.khCd);
		for( KeiyakuOfficeFileSizeLimitDto keiyakuOfficeFileSizeLimitDto : (List<KeiyakuOfficeFileSizeLimitDto>) page.keiyakuOfficeFileSizeLimitDtoItems ) {
			//契約報告コード
            keiyakuOfficeFileSizeLimitDto.setKhCd(page.khCd);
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
		this.mailSend( page );

		return cnt;
	}

	/**
	 * 契約報告更新
	 * @param page　ページクラス
	 * @return　　　更新結果件数
	 */
	private int updateKeiyakuHoukoku( final Hmmn00209Page page ) {

		// 画面情報をテーブルDTOにセット
		final KeiyakuHoukokuDto dto = setKhTableDto( page );

		// 更新
		int cnt = 0;
		try{
			cnt = this.keiyakuHoukokuDao.update(dto);
		}catch (NotSingleRowUpdatedRuntimeException e){
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		return cnt;
	}

	/**
	 * 契約サービス登録
	 * @param page　ページクラス
	 * @return　　　登録件数
	 */
	private int insertKeiyakuService( final Hmmn00209Page page ) {

		// 契約サービス削除
		try {
			this.keiyakuServiceDao.deleteById( page.khCd );
		} catch (NotSingleRowUpdatedRuntimeException e) {
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		// 登録結果件数
		int cnt = 0;

		// 追加アプリ登録
		for( ServiceCategoryDto srvCatDto : (List<ServiceCategoryDto>) page.serviceAddSelItems ) {

			List<ServiceMappingDto> srvMapList =
				this.serviceMappingDao.selectByServiceCatCd( srvCatDto.getServiceCatCd() );

			for( ServiceMappingDto srvMapDto : (List<ServiceMappingDto>) srvMapList ) {

				// 画面情報をテーブルDTOにセット
				final KeiyakuServiceDto keiSrvDto =
					setKsTableDto( page, srvMapDto, HmConst.KEIYAKU_SERVICE_KBN_ADD );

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
					setKsTableDto( page, srvMapDto, HmConst.KEIYAKU_SERVICE_KBN_DEL );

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
	private KeiyakuHoukokuDto setKhTableDto( final Hmmn00209Page page ) {

		KeiyakuHoukokuDto keiyakuHoukokuDto = new KeiyakuHoukokuDto();

		keiyakuHoukokuDto.setCoSyaMei( page.coSyaMei );					// 社名
		keiyakuHoukokuDto.setKhCd( page.khCd );							// 契約コード
		keiyakuHoukokuDto.setCompanyCd( page.companyCd );				// 会社コード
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
		keiyakuHoukokuDto.setKhSagyoKakunin( false );					// 作業者確認
		keiyakuHoukokuDto.setKhKeiriKakunin( false );					// 経理確認
		keiyakuHoukokuDto.setKhSyoriDate( null );						// 処理済日付
		keiyakuHoukokuDto.setKhEditedFlg( true );						// 編集されたことを示すフラグ
		keiyakuHoukokuDto.setSysInfo( 									// 登録･更新ユーザ、日付
				page.regUser,
				page.regDate,
				page.getTantouEigyouDto().getTaEigyoCd(),
				page.timestamp);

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
		keiyakuHoukokuDto.setCoMgMonthlyAddCnt(page.coMgAddMonthlyCnt);		// メルマガ毎月配信追加数
		keiyakuHoukokuDto.setExCoMgKounyuCnt( page.exCoMgKounyuCnt );
		keiyakuHoukokuDto.setCoMgLatestTotal( page.coMgLatestTotal );
		keiyakuHoukokuDto.setCoTenpoCnt( page.coTenpoCnt );					// 店舗数
		keiyakuHoukokuDto.setCoPosTermCnt( page.coPosTermCnt );				// POS端末数
		keiyakuHoukokuDto.setCoPosKbn( page.kosPosKbn );					// POS区分
		keiyakuHoukokuDto.setCoKokyakuRecordCnt( page.coKokyakuRecordCnt );	// 顧客管理レコード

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
	( final Hmmn00209Page page, final ServiceMappingDto srvMapDto, final String ksKbn ) {

		KeiyakuServiceDto keiyakuServiceDto = new KeiyakuServiceDto();

		keiyakuServiceDto.setCompanyCd( page.companyCd );				// 会社コード
		keiyakuServiceDto.setKhCd( page.khCd );							// 契約報告コード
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
	public void mailSend( final Hmmn00209Page page ) throws IOException {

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
					page.coSyaMei,
					GrDate.timestampToStr(page.khKeiyakuDate, "yyyy/MM/dd"),
					page.coTaName,
					GrStr.nullChanged( page.khBikou, "" )
			);

		// 送信情報を設定
		this.hmMailSender.setSendMailInfo(
				this.hmCommonLogic.getStrParam(null, null, "mail.subject.kh.edit.upd"),	// 件名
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
