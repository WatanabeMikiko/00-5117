package jp.co.groony.hm.batch.statical.hmmn.hmmn002;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.AppFunctionCtrlDao;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.ExcludeKounyuServiceDao;
import jp.co.groony.hm.dao.KeiyakuAnnounceMailAddressDao;
import jp.co.groony.hm.dao.KeiyakuHoukokuDao;
import jp.co.groony.hm.dao.KeiyakuServiceDao;
import jp.co.groony.hm.dao.KounyuOfficeFileSizeLimitDao;
import jp.co.groony.hm.dao.KounyuServiceHistoryDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KeiyakuAnnounceMailAddressDto;
import jp.co.groony.hm.dto.KeiyakuHoukokuDto;
import jp.co.groony.hm.dto.KeiyakuServiceDto;
import jp.co.groony.hm.dto.KounyuServiceDto;
import jp.co.groony.hm.dto.KounyuServiceHistoryDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.logic.HmKeiyakuHoukokuLogic;
import jp.co.groony.hm.logic.OutsideKokyakuRezeptLinkLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;
import org.seasar.dao.NotSingleRowUpdatedRuntimeException;




/**
 * 契約サービス追加・解約処理
 * ※10/10/27
 * 解約処理のみのバッチだったが、追加もここで処理するよう修正。
 *
 * @author ootsubo
 *
 */
public abstract class Hmmn00216STask extends HmSTask{

    private static Logger clog = Logger.getLogger(Hmmn00216STask.class);

	/**
	 * 解約(削除)対象サービスコード保持hashtable
	 */
	private Hashtable<String, Integer> htDelSrvCd;

	/**
	 * 会社テーブルDAO
	 */
	private CompanyDao companyDao;

	/**
	 * 契約報告テーブルDAO
	 */
	private KeiyakuHoukokuDao keiyakuHoukokuDao;

	/**
	 * 契約サービステーブルDAO
	 */
	private KeiyakuServiceDao keiyakuServiceDao;

	/**
	 * 購入サービス履歴テーブルDAO
	 */
	private KounyuServiceHistoryDao kounyuServiceHistoryDao;

	/**
	 * 契約報告共通ロジック
	 */
	public HmKeiyakuHoukokuLogic hmKeiyakuHoukokuLogic;

	/**
	 * 契約情報通知メール送信先TBL DAO
	 */
	public KeiyakuAnnounceMailAddressDao keiyakuAnnounceMailAddressDao;

	/**
	 * 除外サービステーブルDAO
	 */
	public ExcludeKounyuServiceDao excludeKounyuServiceDao;

	/**
	 * 有効機能テーブルDAO
	 */
	public AppFunctionCtrlDao appFunctionCtrlDao;

	/**
	 * 店舗ファイル容量制限（購入）テーブルDAO
	 */
	public KounyuOfficeFileSizeLimitDao kounyuOfficeFileSizeLimitDao;

	/**
	 * 店舗テーブルDAO
	 */
	public OfficeDao officeDao;

	/**
	 * 他社レセコン csv顧客連携ロジック
	 */
	public OutsideKokyakuRezeptLinkLogic outsideKokyakuRezeptLinkLogic;

	/**
     * バッチ処理の実行
     * @throws Exception
     */
    public void executeTask() throws Exception {

		clog.info("[executeTask]タスクのメイン処理を開始します。 ");
		clog.info("■■■■■契約追加・解約処理START■■■■■");

		boolean wBootFlg = false;
		@SuppressWarnings("static-access")
		String wbootFilePath = this.hmKeiyakuHoukokuLogic.hmProp.rPropStr( "keiyaku.operation.wbootfile.path" );

   		// 契約追加・解約バッチの２重起動制御ファイルの確認
		if( true == GrFile.isExistFile( wbootFilePath ) ) {
			clog.error( "契約追加・解約バッチの２重起動制御ファイル[" + wbootFilePath + "]が存在します。⇒プロセス終了" );
			wBootFlg = true;
			clog.info("■■■■■契約追加・解約バッチ処理END■■■■■");
			return;		//プロセス終了
		} else {
			//２重起動制御ファイルの生成
			Writer fw = new OutputStreamWriter( new FileOutputStream( wbootFilePath ), "UTF-8" );
			fw.write( GrDate.getSysDateTimeStr( "yyyy/MM/dd HH:mm" ) );
			fw.close();
			clog.info( "２重起動制御ファイル[" + wbootFilePath + "]を生成しました。" );
		}

		// 削除対象サービスコード保持Hashtable
		this.htDelSrvCd = new Hashtable<String, Integer>();

		try {
			// DB更新
			this.txUpdKeiyaku();

			// APP関連ファイル削除
			this.hmKeiyakuHoukokuLogic.delAppRelateFile( this.htDelSrvCd );

		} catch (NotSingleRowUpdatedRuntimeException notSingleExeption) {
			clog.error("この情報は他のユーザによって更新されています。");
			this.exceptionPrint(notSingleExeption);
		} catch (Exception e) {
			this.exceptionPrint(e);
		} finally {

	        //２重起動制御ファイルの削除
	        if(false == wBootFlg){
				try {
		    		clog.info("２重起動制御ファイルを削除開始。"+GrDate.getSysDateTimeStr( "yyyy/MM/dd HH:mm" ));
		    		GrFile.del(wbootFilePath);
		    		clog.info("２重起動制御ファイルを削除しました。");
				} catch (IOException e) {
					exceptionPrint(e);
				}
	        }
		}

		clog.info("■■■■■契約追加・解約バッチ処理END■■■■■");
		clog.info("[executeTask]タスクのメイン処理を終了します。 ");
    }


	/**
	 * 契約情報更新
	 * @throws InterruptedException
	 *
	 */
	public void txUpdKeiyaku() throws IOException, InterruptedException {

		// 更新対象の契約データを取得
		List<KeiyakuHoukokuDto> khDtoList =	this.keiyakuHoukokuDao.selectWaitAddCancel( GrDate.getSysTimestamp() );

		for( KeiyakuHoukokuDto khDto : khDtoList ) {

			//除外サービスの更新
			excludeKounyuServiceDao.deleteByCompanyCd(khDto.getCompanyCd());
			excludeKounyuServiceDao.insertByKhCd(khDto.getKhCd());
			//有効サービスの更新
			appFunctionCtrlDao.deleteByCompanyCd(khDto.getCompanyCd());
			appFunctionCtrlDao.insertByKhCd(khDto.getKhCd());
			//店舗ファイル容量制限
			kounyuOfficeFileSizeLimitDao.deleteByCompanyCd(khDto.getCompanyCd());
			kounyuOfficeFileSizeLimitDao.insertByKhCd(khDto.getCompanyCd(), khDto.getKhCd());

			boolean ytKaiyakuFlg = false;

			// 購入サービステーブルの登録・削除
			if( true == HmConst.KH_SYUBETU_NEW.equals( khDto.getKhSyubetu() ) ) {
				// 新規の場合
				updKounyuSrvOnNew( khDto, HmConst.BATCH_SYSTEM_USERID );
			} else {
				// 追加・解約の場合
				ytKaiyakuFlg = updKounyuSrvOnEdit( khDto, HmConst.BATCH_SYSTEM_USERID );
			}

			// 契約テーブルの更新
			if( false == ytKaiyakuFlg ) {
				this.updateKeiyaku( khDto, HmConst.BATCH_SYSTEM_USERID );
			}
			// 会社テーブルの更新
			this.updCompany( khDto, HmConst.BATCH_SYSTEM_USERID );

		}
	}

	/**
	 * 購入サービステーブルの登録・削除(新規契約データ)
	 *
	 */
	private void updKounyuSrvOnNew
	( final KeiyakuHoukokuDto khDto, final String updUser ) throws IOException {

		clog.info("■■■■■購入サービステーブル更新START■■■■■");

		// 購入アプリ履歴リストを取得
		final List<KounyuServiceHistoryDto> kouSrvHList =
			this.kounyuServiceHistoryDao.selectSrvByKhCd( khDto.getKhCd() );
		// 契約アプリリストを取得
		final List<KeiyakuServiceDto> keiSrvList =
			this.keiyakuServiceDao.selectByMultiple(
					khDto.getCompanyCd(),
					khDto.getKhCd(),
					HmConst.KEIYAKU_SERVICE_KBN_ADD );

		// 追加
		// 契約アプリ分ループ
		for( KeiyakuServiceDto keiSrvDto : (List<KeiyakuServiceDto>) keiSrvList ) {
			boolean match = false;
			// 履歴アプリ分ループ
			for( KounyuServiceHistoryDto kouSrvHDto : (List<KounyuServiceHistoryDto>) kouSrvHList ) {
				if( kouSrvHDto.getServiceCd().equals( keiSrvDto.getServiceCd() ) ) {
					match = true;
					break;
				}
			}
			// 一致しなかった場合
			if( false == match ) {
				// 既に存在している場合登録は行わない(有り得ないが)
				KounyuServiceDto dto =
					this.hmKeiyakuHoukokuLogic.kounyuServiceDao.selectById( keiSrvDto.getCompanyCd(), keiSrvDto.getServiceCd() );
				if( null != dto ) continue;

				// 購入アプリ登録情報設定
				KounyuServiceDto kounyuServiceDto =
					this.hmKeiyakuHoukokuLogic.setKounyuServiceDto( keiSrvDto, updUser );
				// 購入アプリ登録
				this.hmKeiyakuHoukokuLogic.kounyuServiceDao.insert( kounyuServiceDto );

				// データが存在していたら登録は行わない(有り得ないが)
				KounyuServiceHistoryDto kouSrvHisDto =
					this.kounyuServiceHistoryDao.selectById( khDto.getKhCd(), keiSrvDto.getServiceCd() );
				if( null != kouSrvHisDto ) continue;

				// 購入アプリ履歴登録情報設定
				KounyuServiceHistoryDto kshDto =
					this.hmKeiyakuHoukokuLogic.setKounyuServiceHistoryDto(khDto.getKhCd(), keiSrvDto, updUser);
				// 購入アプリ履歴登録
				this.kounyuServiceHistoryDao.insert( kshDto );

				// 10/09/27 ootsubo 送信メール番号・未送信メール番号シーケンス作成
				if( true == HmConst.SERVICE_CD_PRO.equals( keiSrvDto.getServiceCd() ) ) {
					this.hmKeiyakuHoukokuLogic.hmSendMailDataLogic.createSmdNoSeq( keiSrvDto.getCompanyCd() );
					this.hmKeiyakuHoukokuLogic.hmSendMailDataLogic.createSsmNoSeq( keiSrvDto.getCompanyCd() );
				}
			}
		}

		// 削除
		// 履歴アプリ分ループ
		for( KounyuServiceHistoryDto kshDto : (List<KounyuServiceHistoryDto>) kouSrvHList ) {
			boolean match = false;
			// 契約アプリ分ループ
			for( KeiyakuServiceDto ksDto : (List<KeiyakuServiceDto>) keiSrvList ) {
				if( kshDto.getServiceCd().equals( ksDto.getServiceCd() ) ) {
					match = true;
					break;
				}
			}
			// 一致しなかった場合
			if( false == match ) {

				// その後の契約で追加されている場合は何もしない
				int cnt =
					this.keiyakuServiceDao.selectAddService( khDto.getCompanyCd(), khDto.getKhCd(), kshDto.getServiceCd() );
				if( 0 < cnt ) {
					continue;
				}

				this.hmKeiyakuHoukokuLogic.kounyuServiceDao.deleteById( kshDto.getCompanyCd(), kshDto.getServiceCd() );
				// 排他エラー時、呼び出し元メソッド(executeTask)で例外をキャッチする。

				// 関連DBデータ削除
				this.htDelSrvCd =
					this.hmKeiyakuHoukokuLogic.delAppRelateDBData( kshDto.getCompanyCd(), kshDto.getServiceCd(), this.htDelSrvCd );

				this.kounyuServiceHistoryDao.deleteById( kshDto.getKhCd(), kshDto.getServiceCd() );
				// 排他エラー時、呼び出し元メソッド(executeTask)で例外をキャッチする。
			}
		}

		// 管理者にサービスの使用権限を持たせる
		 HansokuUserDto hansokuUserDto =
			 this.hmKeiyakuHoukokuLogic.hansokuUserDao.selectAdminUser( khDto.getCompanyCd() );
		this.hmKeiyakuHoukokuLogic.insUserService( khDto.getCompanyCd(), hansokuUserDto.getHaUserId() );

		// 契約通知メール送信
		this.sendKeiyakuMail( keiSrvList, khDto, hansokuUserDto );

		clog.info("■■■■■購入サービステーブル更新END■■■■■");
	}

	/**
	 * 購入サービステーブルの登録・削除(追加・解約データ)
	 *
	 */
	private boolean updKounyuSrvOnEdit
	( final KeiyakuHoukokuDto khDto, final String updUser ) throws IOException {

		clog.info("■■■■■購入サービステーブル更新START■■■■■");

		// 契約アプリリストを取得
		List<KeiyakuServiceDto> keiSrvList =
			keiyakuServiceDao.selectByMultiple(
					khDto.getCompanyCd(),
					khDto.getKhCd(),
					null );

		boolean ytKaiyakuFlg = false;

		// 契約アプリ分ループ
		for( KeiyakuServiceDto keiSrvDto : (List<KeiyakuServiceDto>) keiSrvList ) {

			if( HmConst.KEIYAKU_SERVICE_KBN_ADD.equals( keiSrvDto.getKsKbn() ) ) {

				// データが存在していたら登録は行わない
				KounyuServiceDto kouSrvDto =
					this.hmKeiyakuHoukokuLogic.kounyuServiceDao.selectById( keiSrvDto.getCompanyCd(), keiSrvDto.getServiceCd() );
				if( null != kouSrvDto ) continue;

				// 購入アプリ登録情報設定
				KounyuServiceDto kounyuServiceDto = this.hmKeiyakuHoukokuLogic.setKounyuServiceDto( keiSrvDto, updUser );
				// 購入アプリ登録
				this.hmKeiyakuHoukokuLogic.kounyuServiceDao.insert( kounyuServiceDto );

				// 10/09/27 ootsubo 送信メール番号・未送信メール番号シーケンス作成
				if( true == HmConst.SERVICE_CD_PRO.equals( keiSrvDto.getServiceCd() ) ) {
					this.hmKeiyakuHoukokuLogic.hmSendMailDataLogic.createSmdNoSeq( keiSrvDto.getCompanyCd() );
					this.hmKeiyakuHoukokuLogic.hmSendMailDataLogic.createSsmNoSeq( keiSrvDto.getCompanyCd() );
				}

			} else {

//				// その後の契約で追加されている場合は何もしない
				// 10/11/02 ootsubo ここでkounyu_serviceから削除しないとhistoryに登録されてしまう。
				// 後の契約で追加されている場合は、改めてその契約の処理時にkounyu_serviceへ登録する。
//				int cnt =
//					this.keiyakuServiceDao.selectAddService( khDto.getCompanyCd(), khDto.getKhCd(), keiSrvDto.getServiceCd() );
//				if( 0 < cnt ) {
//					continue;
//				}

				// 10/11/17 ootsubo 解約の場合は、解約予定日当日は利用できるよう修正。
				// 解約データはここでは、解約予定テーブルに登録するのみにし、
				// 日次のバッチを作成し、解約予定テーブルに存在する全てのデータを解約処理するよう修正？
//				if( ( 0 >= khDto.getKhRiyouDate().compareTo( GrDate.getSysTimestamp() ) ) ) {
				if( 0 >= GrDate.getBetweenDaysTS( khDto.getKhRiyouDate(), GrDate.getSysTimestamp() ) ) {
					ytKaiyakuFlg = true;
					continue;
				}

				this.hmKeiyakuHoukokuLogic.kounyuServiceDao.deleteById( keiSrvDto.getCompanyCd(), keiSrvDto.getServiceCd() );
				// 排他エラー時、呼び出し元メソッド(executeTask)で例外をキャッチする。

				// 関連DBデータ削除
				this.htDelSrvCd =
					this.hmKeiyakuHoukokuLogic.delAppRelateDBData( keiSrvDto.getCompanyCd(), keiSrvDto.getServiceCd(), this.htDelSrvCd );
			}
		}

		// 購入履歴テーブル削除
		this.kounyuServiceHistoryDao.deleteById( khDto.getKhCd(), null );
		// 排他エラー時、呼び出し元メソッド(executeTask)で例外をキャッチする。

		// 購入アプリリストを取得
		List<KounyuServiceDto> kouSrvList =
			this.hmKeiyakuHoukokuLogic.kounyuServiceDao.selectByComCd( khDto.getCompanyCd() );

		// 契約アプリ分ループ
		for( KounyuServiceDto kouSrvDto : (List<KounyuServiceDto>) kouSrvList ) {

			// データが存在していたら登録は行わない(有り得ないが)
			KounyuServiceHistoryDto kouSrvHisDto =
				this.kounyuServiceHistoryDao.selectById( khDto.getKhCd(), kouSrvDto.getServiceCd() );
			if( null != kouSrvHisDto ) continue;

			// 購入アプリ履歴登録情報設定
			KounyuServiceHistoryDto kshDto =
				this.hmKeiyakuHoukokuLogic.setKounyuServiceHistoryDto( khDto.getKhCd(), kouSrvDto, updUser );
			// 購入アプリ履歴登録
			this.kounyuServiceHistoryDao.insert( kshDto );
		}

		// 管理者にサービスの使用権限を持たせる
		HansokuUserDto hansokuUserDto =
			this.hmKeiyakuHoukokuLogic.hansokuUserDao.selectAdminUser( khDto.getCompanyCd() );
		this.hmKeiyakuHoukokuLogic.insUserService( khDto.getCompanyCd(), hansokuUserDto.getHaUserId() );

		// 契約通知メール送信
		this.sendKeiyakuMail( keiSrvList, khDto, hansokuUserDto );

		clog.info("■■■■■購入サービステーブル更新END■■■■■");

		return ytKaiyakuFlg;
	}

	/**
	 * 契約通知メール送信
	 * @param keiSrvList
	 * @param khDto
	 * @param hansokuUserDto
	 * @throws IOException
	 */
	private void sendKeiyakuMail
	( final List<KeiyakuServiceDto> keiSrvList, final KeiyakuHoukokuDto khDto, final HansokuUserDto hansokuUserDto ) throws IOException {

		if( false == khDto.isKhMailSendFlg() ) {
			// 契約通知メール送信フラグがfalseの場合は、
			// メール送信を行わない。
			return;
		}

		List<String> addAppNameList = new ArrayList<String>();
		List<String> kaiyakuAppNameList = new ArrayList<String>();
		// 追加アプリ・解約アプリをそれぞれListに格納する
		for( KeiyakuServiceDto keiyakuServiceDto : keiSrvList ) {

			if( true == HmConst.KEIYAKU_SERVICE_KBN_ADD.equals( keiyakuServiceDto.getKsKbn() ) ) {
				addAppNameList.add( "[" + keiyakuServiceDto.getServiceName() + "]" );
			} else {
				kaiyakuAppNameList.add( "[" + keiyakuServiceDto.getServiceName() + "]" );
			}
		}
		// 宛先
		List<KeiyakuAnnounceMailAddressDto> keiyakuAnnounceMailAddressDtoList =
			this.keiyakuAnnounceMailAddressDao.selectByCompanyCd( khDto.getCompanyCd() );
		List<String> mailRecList = new ArrayList<String>();
		for( KeiyakuAnnounceMailAddressDto keiyakuAnnounceMailAddressDto : keiyakuAnnounceMailAddressDtoList ) {
			mailRecList.add( keiyakuAnnounceMailAddressDto.getKamaMailAddress() );
		}
		CompanyDto companyDto = this.companyDao.selectById( khDto.getCompanyCd() );
		this.hmKeiyakuHoukokuLogic.mailSendKeiyakuInfo(
				mailRecList,
				companyDto.getCoSyaMei(),
				companyDto.getCoLoginUrl(),
				hansokuUserDto.getHaUserId(),
				hansokuUserDto.getHaPass(),
				HmConst.KEIYAKU_MAIL_DATE_TODAY,
				HmConst.KEIYAKU_ADD_MAIL_SUBJECT,
				HmConst.KEIYAKU_ADD_MAIL_BODY,
				addAppNameList,
				companyDto.getCompanyCd()
				);
	}

	/**
	 * 会社テーブルのAPPオプションに関する情報を更新
	 * @param khDto
	 * @param updUser
	 * @throws IOException
	 * @throws InterruptedException
	 */
	private void updCompany
	( final KeiyakuHoukokuDto khDto, final String updUser ) throws IOException, InterruptedException {

		// 更新対象の会社情報取得
		CompanyDto comDto =
			this.companyDao.selectById( khDto.getCompanyCd() );

		if( null != khDto ) {
			comDto.setCoAppAccunt( khDto.getCoAppAccunt() );

			// JM
			if( null == this.htDelSrvCd.get( HmConst.SERVICE_CD_PRO ) ) {
				comDto.setCoMailBoxSize( khDto.getCoMailBoxSize() );
				comDto.setCoMailAppCnt( khDto.getCoMailAppCnt() );
				//2010/09/02 ikemoto メールフォルダー数の削除
				//comDto.setCoMailFolderCnt( khDto.getCoMailFolderCnt() );
			} else {
				comDto.setCoMailBoxSize( 0 );
				comDto.setCoMailAppCnt( 0 );
				//2010/09/02 ikemoto メールフォルダー数の削除
				//comDto.setCoMailFolderCnt( 0 );
				comDto.setCoMailBoxUsedSize( BigDecimal.valueOf(0) );
			}
			comDto.setCoAppGroup( khDto.isCoAppGroup() );
			// 顧客
			if( null == this.htDelSrvCd.get( HmConst.SERVICE_CD_KOKYAKU ) ) {
				comDto.setCoKokyakuRecordCnt( khDto.getCoKokyakuRecordCnt() );
			} else {
				// 顧客が解約されても顧客データは残す
//				comDto.setCoKokyakuRecordCnt( 0 );
			}

			// メルマガ配信数総購入数の計算
			if( null == this.htDelSrvCd.get( HmConst.SERVICE_CD_MM ) ) {
				// 新規の場合
				if( HmConst.KH_SYUBETU_NEW.equals( khDto.getKhSyubetu() ) ) {

					khDto.setCoMgLatestTotal( khDto.getCoMgKounyuCnt() );	// その契約時での確定総数
					khDto.setExCoMgKounyuCnt( khDto.getCoMgKounyuCnt() );	// その契約時での確定追加数
					comDto.setCoMgKounyuCnt( khDto.getCoMgKounyuCnt() != null ? khDto.getCoMgKounyuCnt() : 0 );	// 総数

				// 追解の場合
				} else {

					if( null != khDto.getCoMgKounyuCnt() ) {
						if( null != comDto.getCoMgKounyuCnt() ) {
							int diffCnt = 0;
							if( true == khDto.isKhEditedFlg() && null != khDto.getExCoMgKounyuCnt() ) {
								diffCnt = comDto.getCoMgKounyuCnt() - khDto.getExCoMgKounyuCnt() + khDto.getCoMgKounyuCnt();
							} else {
								diffCnt = comDto.getCoMgKounyuCnt() + khDto.getCoMgKounyuCnt();
							}
							comDto.setCoMgKounyuCnt( diffCnt );
						} else {
							comDto.setCoMgKounyuCnt( khDto.getCoMgKounyuCnt() );
						}
						khDto.setCoMgLatestTotal( comDto.getCoMgKounyuCnt() != null ? comDto.getCoMgKounyuCnt() : 0 );
						khDto.setExCoMgKounyuCnt( khDto.getCoMgKounyuCnt() );
					} else {
						int diffCnt = 0;
						if( true == khDto.isKhEditedFlg() && null != khDto.getExCoMgKounyuCnt() ) {
							diffCnt = comDto.getCoMgKounyuCnt() - khDto.getExCoMgKounyuCnt();
							comDto.setCoMgKounyuCnt( diffCnt );
							khDto.setExCoMgKounyuCnt( null );
							khDto.setCoMgLatestTotal( diffCnt );
						}
					}
				}

				//メルマガ毎月配信追加数
				comDto.setCoMgMonthlyAddCnt( khDto.getCoMgMonthlyAddCnt() != null ? khDto.getCoMgMonthlyAddCnt() : 0 );
			} else {
				comDto.setCoMgKounyuCnt( 0 );
				//メルマガ毎月配信追加数
				comDto.setCoMgMonthlyAddCnt( 0 );
			}

			//POS
			if( null == this.htDelSrvCd.get( HmConst.SERVICE_CD_POS ) ) {
				//店舗数
				comDto.setCoTenpoCnt( khDto.getCoTenpoCnt() != null ? khDto.getCoTenpoCnt() : 0 );
				//POS端末数
				comDto.setCoPosTermCnt( khDto.getCoPosTermCnt() != null ? khDto.getCoPosTermCnt() : 0 );
				//POS区分
				comDto.setCoPosKbn( khDto.getCoPosKbn() != null ? khDto.getCoPosKbn() : null );
			} else {
				comDto.setCoTenpoCnt( 0 );
				comDto.setCoPosTermCnt( 0 );
			}

			//他社レセコン連携
			if (GrStr.isBlank(comDto.getOutsideRezeptCd()) && !GrStr.isBlank(khDto.getOutsideRezeptCd())) {
				//既存店舗に対して以下の項目を設定
				//会社・店舗識別子（csvフォルダ）：会社コード-店舗コード-yyyyMMddhhmmssSSS+連番
				//パスワード：16桁のランダム
				List<OfficeDto> officeDtoList = this.officeDao.selectSimpleOutsideRezeptByCompanyCd(khDto.getCompanyCd());
				if (officeDtoList != null) {
					int i = 0;

					String OUTSIDE_REZEPT_DATA = this.outsideKokyakuRezeptLinkLogic.getOutsideRezeptCsvFolder(khDto.getOutsideRezeptCd());
					String csvDir = "";

					@SuppressWarnings("static-access")
					String hmLoginRoot = this.hmKeiyakuHoukokuLogic.hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY);

					for (OfficeDto officeDto : officeDtoList) {
						//未設定の場合のみ
						if (GrStr.isBlank(officeDto.getOutsideRezeptCsvDir())) {
							csvDir = officeDto.getCompanyCd() + "-" + officeDto.getOfficeCd() + "-" +GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + i;
							this.officeDao.updateOutsideRezept(officeDto.getCompanyCd(), officeDto.getOfficeCd(),
									csvDir, GrStr.makeRandomString(16), updUser);

							GrFile.makeDirectory(OUTSIDE_REZEPT_DATA + File.separator  + csvDir);

							//csv連携フォルダ(pk用)
							GrFile.makeDirectory(OUTSIDE_REZEPT_DATA + File.separator  + csvDir + File.separator  + "pk");
							GrFile.makeDirectory(OUTSIDE_REZEPT_DATA + File.separator  + csvDir + File.separator  + "pk" + File.separator  + "tmp");
							GrFile.makeDirectory(OUTSIDE_REZEPT_DATA + File.separator  + csvDir + File.separator  + "pk" + File.separator  + "customers");
							GrFile.makeDirectory(OUTSIDE_REZEPT_DATA + File.separator  + csvDir + File.separator  + "pk" + File.separator  + "visit");
							GrFile.makeDirectory(OUTSIDE_REZEPT_DATA + File.separator  + csvDir + File.separator  + "pk" + File.separator  + "linkage_key");
							GrFile.makeDirectory(OUTSIDE_REZEPT_DATA + File.separator  + csvDir + File.separator  + "pk" + File.separator  + "customers_err");
							GrFile.makeDirectory(OUTSIDE_REZEPT_DATA + File.separator  + csvDir + File.separator  + "pk" + File.separator  + "visit_err");
							GrFile.makeDirectory(OUTSIDE_REZEPT_DATA + File.separator  + csvDir + File.separator  + "pk" + File.separator  + "linkage_key_err");

							//csv連携フォルダ(rezept用)
							GrFile.makeDirectory(OUTSIDE_REZEPT_DATA + File.separator  + csvDir + File.separator  + "rezept");
							GrFile.makeDirectory(OUTSIDE_REZEPT_DATA + File.separator  + csvDir + File.separator  + "rezept" + File.separator  + "customers");
							GrFile.makeDirectory(OUTSIDE_REZEPT_DATA + File.separator  + csvDir + File.separator  + "rezept" + File.separator  + "customers_err");

							//OCRアプリ用（取込内容の生データ）
							GrFile.makeDirectory(OUTSIDE_REZEPT_DATA + File.separator  + csvDir + File.separator  + "ocr");
							GrFile.makeDirectory(OUTSIDE_REZEPT_DATA + File.separator  + csvDir + File.separator  + "ocr" + File.separator + "pk");
							GrFile.makeDirectory(OUTSIDE_REZEPT_DATA + File.separator  + csvDir + File.separator  + "ocr" + File.separator + "pk"+ File.separator + "customers");
							GrFile.makeDirectory(OUTSIDE_REZEPT_DATA + File.separator  + csvDir + File.separator  + "ocr" + File.separator + "rezept");
							GrFile.makeDirectory(OUTSIDE_REZEPT_DATA + File.separator  + csvDir + File.separator  + "ocr" + File.separator + "rezept"+ File.separator + "customers");
							GrFile.makeDirectory(OUTSIDE_REZEPT_DATA + File.separator  + csvDir + File.separator  + "ocr" + File.separator + "rezept"+ File.separator + "customers_err");

							//OCR取込フォーマット済みデータフォルダ
							GrFile.makeDirectory(OUTSIDE_REZEPT_DATA + File.separator  + csvDir + File.separator  + "pk" + File.separator  + "ocr_data");
							GrFile.makeDirectory(OUTSIDE_REZEPT_DATA + File.separator  + csvDir + File.separator  + "rezept" + File.separator  + "ocr_data");

							//パーミッションの変更
							if ("http://localhost:8080/".equals(hmLoginRoot)) {
								// Windows環境下でのテスト用
							} else {
								// Linux環境下
								 Runtime runtime = Runtime.getRuntime();
								 Process process = runtime.exec("chmod -R 777 " + OUTSIDE_REZEPT_DATA + File.separator  + csvDir);
								 process.waitFor();
								 process.destroy();
							}

							i++;
						}
					}
				}

				if (GrStr.isBlank(comDto.getOutsideRezeptLinkKey())) {
					//他社連携レセコン 会社識別子
					comDto.setOutsideRezeptLinkKey(GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + GrStr.makeRandomString(8));
				}

			//連携有→無し
			} else if (!GrStr.isBlank(comDto.getOutsideRezeptCd()) && GrStr.isBlank(khDto.getOutsideRezeptCd())) {

				List<OfficeDto> officeDtoList = this.officeDao.selectSimpleOutsideRezeptByCompanyCd(khDto.getCompanyCd());
				if (officeDtoList != null) {

					String OUTSIDE_REZEPT_DATA = this.outsideKokyakuRezeptLinkLogic.getOutsideRezeptCsvFolder(comDto.getOutsideRezeptCd());
					for (OfficeDto officeDto : officeDtoList) {
						//フォルダ有
						if (!GrStr.isBlank(officeDto.getOutsideRezeptCsvDir())) {
							this.officeDao.updateOutsideRezept(officeDto.getCompanyCd(), officeDto.getOfficeCd(),
									null, null, updUser);

							//csv連携フォルダ削除
							GrFile.del(OUTSIDE_REZEPT_DATA + File.separator  + officeDto.getOutsideRezeptCsvDir());
						}
					}
				}

				//顧客の保険者情報は消さない
			}
			comDto.setOutsideRezeptCd(khDto.getOutsideRezeptCd());
			comDto.setOutsideOcrFlg(khDto.isOutsideOcrFlg());
		}

		comDto.setSysInfo(
				comDto.getRegUser(),
				comDto.getRegDate(),
				updUser,
				comDto.getTimestamp());

		this.companyDao.update( comDto );
		// 排他エラー時、呼び出し元メソッドで例外をキャッチする。
	}

	/**
	 * 契約テーブルの更新処理
	 *
	 */
	private int updateKeiyaku( final KeiyakuHoukokuDto khDto, final String updUser ) {

		khDto.setKhMonthlyFlg( true );		// 追加・解約処理済みフラグ
		khDto.setKhBatchStat( null );		// バッチ処理状況

		// 更新処理
		int cnt = 0;
		cnt = this.keiyakuHoukokuDao.update( khDto );
		// 排他エラー時、呼び出し元メソッドで例外をキャッチする。

		return cnt;
	}

	/**
     * 例外ログ出力
     */
    protected void exceptionPrint( Exception e ){
    	clog.error("############################################################");
    	clog.error(e);
        StackTraceElement elements[] = e.getStackTrace();
        for (int i=0, n=elements.length; i<n; i++) {
        	clog.error(elements[i].getFileName() + ":" + elements[i].getLineNumber() + " ==> " +
                elements[i].getMethodName()+"()");
        }
        clog.error("############################################################");
    }

	/**
	 * @param companyDao 設定する companyDao
	 */
	public void setCompanyDao(CompanyDao companyDao) {
		this.companyDao = companyDao;
	}


	/**
	 * @param keiSrvDao 設定する keiSrvDao
	 */
	public void setKeiSrvDao(KeiyakuServiceDao keiSrvDao) {
		this.keiyakuServiceDao = keiSrvDao;
	}


	/**
	 * @param khDao 設定する khDao
	 */
	public void setKhDao(KeiyakuHoukokuDao khDao) {
		this.keiyakuHoukokuDao = khDao;
	}


	/**
	 * @param kouSrvHistDao 設定する kouSrvHistDao
	 */
	public void setKouSrvHistDao(KounyuServiceHistoryDao kouSrvHistDao) {
		this.kounyuServiceHistoryDao = kouSrvHistDao;
	}
}
