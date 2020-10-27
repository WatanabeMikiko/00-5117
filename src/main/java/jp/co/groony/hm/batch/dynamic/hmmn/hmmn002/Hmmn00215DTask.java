package jp.co.groony.hm.batch.dynamic.hmmn.hmmn002;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Hashtable;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.dynamic.HmDTask;
import jp.co.groony.hm.dao.AppFunctionCtrlDao;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.DmSenderDao;
import jp.co.groony.hm.dao.DynamicTaskDao;
import jp.co.groony.hm.dao.EnqueteDao;
import jp.co.groony.hm.dao.ExcludeKounyuServiceDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.KeiyakuHoukokuDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.KounyuServiceDao;
import jp.co.groony.hm.dao.KounyuServiceHistoryDao;
import jp.co.groony.hm.dao.MailMagazineDao;
import jp.co.groony.hm.dao.MailProAppDao;
import jp.co.groony.hm.dao.MailProTemplateDao;
import jp.co.groony.hm.dao.MgTemplateDao;
import jp.co.groony.hm.dao.ServiceDao;
import jp.co.groony.hm.dao.ServiceFuncMapDao;
import jp.co.groony.hm.dao.UserServiceDao;
import jp.co.groony.hm.dao.UserServicePartDao;
import jp.co.groony.hm.dao.UserSrvGroupDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.DynamicTaskDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KeiyakuHoukokuDto;
import jp.co.groony.hm.dto.KounyuServiceDto;
import jp.co.groony.hm.dto.KounyuServiceHistoryDto;
import jp.co.groony.hm.dto.ServiceDto;
import jp.co.groony.hm.dto.ServiceFuncMapDto;
import jp.co.groony.hm.dto.UserServiceDto;
import jp.co.groony.hm.dto.UserServicePartDto;
import jp.co.groony.hm.dto.UserSrvGroupDto;
import jp.co.groony.hm.logic.HmSendMailDataLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

import org.apache.log4j.Logger;
import org.seasar.dao.NotSingleRowUpdatedRuntimeException;


/**
 * 契約アプリ情報一括更新タスク
 * (作業進捗画面から契約情報が削除される際の処理)
 *
 * ※HmTaskを継承する。
 * ※タスククラスはスレッドです。スレッドセーフな設計にする必要があります。
 * ※sleep/wait/joinを使いたい場合は、T.Anzawaまで。
 *
 * @author ootsubo
*/
public class Hmmn00215DTask extends HmDTask{

	//子クラス用のロガー
    private static Logger clog = Logger.getLogger(Hmmn00215DTask.class);

    /**
	 * システム共通プロパティファイルのインスタンス
	 */
	public static HmProp hmProp = new HmProp();

	/**
	 * 解約(削除)対象サービスコード保持hashtable
	 */
	private Hashtable<String, Integer> htDelSrvCd;

	/**
	 * ダイナミックタスク制御テーブルDAO
	 */
	private DynamicTaskDao dtDao;

	/**
	 * 契約報告テーブルDAO
	 */
	private KeiyakuHoukokuDao khDao;

	/**
	 * 購入サービステーブルDAO
	 */
	private KounyuServiceDao kouSrvDao;

	/**
	 * 購入サービス履歴テーブルDAO
	 */
	private KounyuServiceHistoryDao kouSrvHistDao;

//	/**
//	 * 販促ユーザテーブルDAO
//	 */
//	private HansokuUserDao hUserDao;

	/**
	 * 会社テーブルDAO
	 */
	private CompanyDao comDao;

	/**
	 * メールマガジンテーブルDAO
	 */
	private MailMagazineDao mailMagazineDao;

	/**
	 * メルマガテンプレートテーブルDAO
	 */
	private MgTemplateDao mgTemplateDao;

	/**
	 * DM送信テーブルDAO
	 */
	private DmSenderDao dmSenderDao;

	/**
	 * アンケートテーブルDAO
	 */
	private EnqueteDao enqueteDao;

	/**
	 * ジョイントメールテンプレートテーブルDAO
	 */
	private MailProTemplateDao mailProTemplateDao;

	/**
	 * ジョイントメールアプリテーブルDAO
	 */
	private MailProAppDao mailProAppDao;

	/**
	 * 顧客テーブルDAO
	 */
	private KokyakuDao kokyakuDao;

	/**
	 * サービステーブルDAO
	 */
	private ServiceDao srvDao;

	/**
	 * 販促ユーザテーブルDAO
	 */
	private HansokuUserDao haUserDao;

	/**
	 * サービス権限テーブルDAO
	 */
	private ServiceFuncMapDao sfmDao;

	/**
	 * ユーザサービステーブルDAO
	 */
	private UserServiceDao usDao;

	/**
	 * ユーザサービスグループテーブルDAO
	 */
	private UserSrvGroupDao usgDao;

	/**
	 * ユーザサービス権限テーブルDAO
	 */
	private UserServicePartDao uspDao;

	/**
	 * 除外サービステーブルDAO
	 */
	public ExcludeKounyuServiceDao excludeKounyuServiceDao;

	/**
	 * 有効機能テーブルDAO
	 */
	public AppFunctionCtrlDao appFunctionCtrlDao;

	/**
	 * 送信メールデータに関する共通ロジック
	 */
	private HmSendMailDataLogic hmSendMailDataLogic;

	/**
	 * コンストラクタ
	 * ※S2コンテナからタスクコンポーネントを取得する際にコールされます。自分でコールしないで下さい。
	 * 　引数はdiconに設定したダミー値がとりあえず設定されます。
	 *
	 * @param name	：スレッド名称
	 * @param companyCd　：　会社コード
	 */
	public Hmmn00215DTask(String name) {

		//スレッド名称を設定
		super(name);
	}


	/**
	 * タスク処理
	 *
	 * ※タスク停止指示があった場合に、タスクを途中停止したい箇所に以下のコードを挿入する。
	 * 	 if(this.taskStopCheck()) return false;
	 *
	 * @return
	 * 　true : 正常終了
	 * 	 false : タスク停止指示の検知
	 *
	 * @throws
	 * 	・任意の例外
	 * 	・InterruptedException : sleep/wait/joinを使用しない場合はスローされることは無い。
	 *
	 */
	public boolean executeTask() throws Exception{

		clog.info("[executeTask]タスクのメイン処理を開始します。 ");

		this.htDelSrvCd = new Hashtable<String, Integer>();

		boolean error = false;
		try{
			// DB更新
			this.txDelKeiyaku();

			// APP関連ファイル削除
			this.delAppRelateFile();

		} catch (NotSingleRowUpdatedRuntimeException notSingleExeption) {
			clog.error("この情報は他のユーザによって更新されています。");
			this.exceptionPrint(notSingleExeption);
			error = true;
		} catch (Exception e) {
			this.exceptionPrint(e);
			error = true;
		}

		if( true == error ) {
			this.txUpdKhBatchStat( HmConst.KH_BATCH_STAT_DELERROR );
		}

		clog.info("[executeTask]タスクのメイン処理を終了します。 ");

		return true;
	}

	/**
	 * 契約情報削除
	 *
	 */
	public void txDelKeiyaku() throws IOException {

		final DynamicTaskDto dtDto =
			this.dtDao.selectById(this.dtaskId);
		final List<String> khCdList =
			Arrays.asList( dtDto.getDtParam1().split(",") );

		// 登録・更新ユーザ名
		final String updUser =
			HmConst.BATCH_SYSTEM_USERID + dtDto.getDtaskId().toString();

		int delCnt = 0;
		for( String khCdStr : khCdList ) {

			final Integer khCd = Integer.valueOf( khCdStr );

			KeiyakuHoukokuDto khDto =
				this.khDao.selectById( khCd );

			// 以前の契約の中で、
			// 作業者・経理共に確認が行われている契約情報を取得する
			String khCondition = "kh_cd < '"+khDto.getKhCd()+"' ";
			KeiyakuHoukokuDto khBefDto =
				this.khDao.selectOtherKeiyaku(
						khDto.getCompanyCd(),
						khCondition,
						true, true);

			if( null == khBefDto ) {

    			//除外サービスを削除
    			excludeKounyuServiceDao.deleteByCompanyCd(khDto.getCompanyCd());
    			//有効サービスを削除
    			appFunctionCtrlDao.deleteByCompanyCd(khDto.getCompanyCd());

				// 販促ユーザ削除
//				this.hUserDao.deleteByCompanyCd( khDto.getCompanyCd(), null );

				// サービス関連データ削除
				List<KounyuServiceDto> kouSrvList =
					this.kouSrvDao.selectByComCd( khDto.getCompanyCd() );
				for( KounyuServiceDto kouSrvDto : (List<KounyuServiceDto>) kouSrvList ) {

					// 関連DBデータ削除
					this.delAppRelateDBData( kouSrvDto.getCompanyCd(), kouSrvDto.getServiceCd() );
				}

				// 購入アプリ・購入履歴削除
				clog.info("■■■■■購入サービステーブル削除START■■■■■");
				this.kouSrvDao.deleteById( khDto.getCompanyCd(), null );
				// kouSrvHistDao.deleteById( khDto.getKhCd(), null );
				// ↑(cascadeにより契約を削除すると購入サービス履歴も消去される)
				// 排他エラー時、呼び出し元メソッド(executeTask)で例外をキャッチする。
				clog.info("■■■■■購入サービステーブル削除END■■■■■");

				// 会社テーブルの更新
				this.updCompany( null, khDto.getCompanyCd(), updUser, khDto.getCoMgKounyuCnt() );

			} else {

    			//除外サービスを前契約の状態に戻す
    			excludeKounyuServiceDao.deleteByCompanyCd(khBefDto.getCompanyCd());
    			excludeKounyuServiceDao.insertByKhCd(khBefDto.getKhCd());
    			//有効サービスを前契約の状態に戻す
    			appFunctionCtrlDao.deleteByCompanyCd(khBefDto.getCompanyCd());
    			appFunctionCtrlDao.insertByKhCd(khBefDto.getKhCd());

				// 購入サービス削除
				this.updKounyuSrvByDelete( khDto.getKhCd(), khBefDto, updUser );

				// 会社テーブルの更新
				this.updCompany( khBefDto, khDto.getCompanyCd(), updUser, khDto.getCoMgKounyuCnt() );
			}

			// 契約サービス削除 (cascadeにより契約を削除すると契約サービスデータも消去される)
			// this.keiyakuServiceDao.deleteById( khDto.getKhCd() );
			// 契約削除
			clog.info("■■■■■契約報告テーブル削除START■■■■■");
			this.khDao.delete( khDto );
			delCnt++;
			// 削除件数初期化
			delCnt = 0;
			// 排他エラー時、呼び出し元メソッド(executeTask)で例外をキャッチする。
			clog.info("■■■■■契約報告テーブル削除END■■■■■");

			// 管理者にサービスの使用権限を持たせる 08/11/12
			this.insUserService( khDto.getCompanyCd(), updUser );
        }

	}

	/**
	 * 会社テーブルのAPPオプションに関する情報を更新
	 * @param khDto
	 * @param updUser
	 */
	private void updCompany
	( final KeiyakuHoukokuDto khDto, final Integer companyCd, final String updUser, final Integer nowMgCnt ) {

		clog.info("■■■■■会社テーブル更新START■■■■■");

		// 更新対象の会社情報取得
		CompanyDto comDto =
			this.comDao.selectById( companyCd );

		// 10/12/02 ootsubo 会社データが既に存在しない契約情報もある。
		if( null == comDto ) {
			clog.info("■■■■■既に会社データが存在しない。■■■■■");
			return;
		}

		if( null != khDto ) {
			comDto.setCoAppAccunt( khDto.getCoAppAccunt() );
			comDto.setCoMailBoxSize( khDto.getCoMailBoxSize() );
			comDto.setCoMailAppCnt( khDto.getCoMailAppCnt() );
//			comDto.setCoMailFolderCnt( khDto.getCoMailFolderCnt() );
			comDto.setCoAppGroup( khDto.isCoAppGroup() );
			comDto.setCoMgKounyuCnt( khDto.getCoMgLatestTotal() != null ? khDto.getCoMgLatestTotal() : 0 );
			comDto.setCoMgMonthlyAddCnt(khDto.getCoMgMonthlyAddCnt());
			comDto.setCoKokyakuRecordCnt( khDto.getCoKokyakuRecordCnt() );
			// ジョイントメールが以前の契約に無かったらメールボックス使用容量サイズ初期化
			KounyuServiceHistoryDto kouSrvHistDto =
				this.kouSrvHistDao.selectById( khDto.getKhCd(), HmConst.SERVICE_CD_PRO );
			if( null == kouSrvHistDto ) {
				comDto.setCoMailBoxUsedSize( BigDecimal.valueOf(0) );
			}
			comDto.setCoTenpoCnt( khDto.getCoTenpoCnt() );
			comDto.setCoPosTermCnt( khDto.getCoPosTermCnt() );
			comDto.setCoPosKbn( khDto.getCoPosKbn() );

		// 契約情報が無い場合全て初期化
		} else {
			comDto.setCoAppAccunt( 0 );
			comDto.setCoMailBoxSize( 0 );
			comDto.setCoMailAppCnt( 0 );
//			comDto.setCoMailFolderCnt( 0 );
			comDto.setCoAppGroup( false );
			comDto.setCoMgKounyuCnt( 0 );
			comDto.setCoMgMonthlyAddCnt( 0 );
			comDto.setCoKokyakuRecordCnt( 0 );
			comDto.setCoMailBoxUsedSize( BigDecimal.valueOf(0) );
			comDto.setCoTenpoCnt( 0 );			//店舗数
			comDto.setCoPosTermCnt( 0 );		//POS端末数
			comDto.setCoPosKbn( null );			//POS区分
		}
		comDto.setSysInfo(
				comDto.getRegUser(),
				comDto.getRegDate(),
				updUser,
				comDto.getTimestamp());

		this.comDao.update( comDto );
		// 排他エラー時、呼び出し元メソッド(executeTask)で例外をキャッチする。

		clog.info("■■■■■会社テーブル更新END■■■■■");
	}

	/**
	 * 購入サービステーブルの登録・削除
	 *
	 */
	private void updKounyuSrvByDelete
	( final Integer nowKhCd, final KeiyakuHoukokuDto khDto, final String updUser ) throws IOException {

		clog.info("■■■■■購入サービステーブル更新START■■■■■");

		// 削除対象の契約の購入アプリサービス履歴削除
		this.kouSrvHistDao.deleteById( nowKhCd, null );
		// 排他エラー時、呼び出し元メソッド(executeTask)で例外をキャッチする。

		// 一つ前の契約の購入アプリ履歴リストを取得
		List<KounyuServiceHistoryDto> kouSrvHList =
			this.kouSrvHistDao.selectSrvByKhCd( khDto.getKhCd() );

		// 登録
		for( KounyuServiceHistoryDto kouSrvHDto : (List<KounyuServiceHistoryDto>) kouSrvHList ) {

			// データが存在していたら登録は行わない
			KounyuServiceDto dto =
				this.kouSrvDao.selectById( kouSrvHDto.getCompanyCd(), kouSrvHDto.getServiceCd() );
			if( null != dto ) continue;

			// 購入アプリ登録情報設定
			KounyuServiceDto kouSrvDto = setKounyuServiceDto( kouSrvHDto, updUser );
			// 購入アプリ登録
			this.kouSrvDao.insert( kouSrvDto );

			// 10/09/27 ootsubo 送信メール番号・未送信メール番号シーケンス作成
			if( true == HmConst.SERVICE_CD_PRO.equals( kouSrvHDto.getServiceCd() ) ) {
				this.hmSendMailDataLogic.createSmdNoSeq( kouSrvHDto.getCompanyCd() );
				this.hmSendMailDataLogic.createSsmNoSeq( kouSrvHDto.getCompanyCd() );
			}
		}
		// 削除
		// 購入サービスTBLに存在し、購入履歴TBLに存在しないサービスのみを削除する
		List<KounyuServiceDto> kouSrvList =
			this.kouSrvDao.selectByComCd( khDto.getCompanyCd() );
		for( KounyuServiceDto kouSrvDto : (List<KounyuServiceDto>) kouSrvList ) {

			boolean match = false;
			for( KounyuServiceHistoryDto kouSrvHDto : (List<KounyuServiceHistoryDto>) kouSrvHList ) {
				if( kouSrvDto.getServiceCd().equals( kouSrvHDto.getServiceCd() ) ) {
					match = true;
					break;
				}
			}

			if( false == match ) {
				this.kouSrvDao.deleteById( kouSrvDto.getCompanyCd(), kouSrvDto.getServiceCd() );
				// 排他エラー時、呼び出し元メソッド(executeTask)で例外をキャッチする。

				// 関連DBデータ削除
				this.delAppRelateDBData( kouSrvDto.getCompanyCd(), kouSrvDto.getServiceCd() );
			}
		}

		clog.info("■■■■■購入サービステーブル更新END■■■■■");
	}

	/**
     * アプリの関連DBデータを削除する
     * @param keiSrvDto
     */
    private void delAppRelateDBData( final Integer companyCd, final String serviceCd ) throws IOException {

		// メルマガ
		if( HmConst.SERVICE_CD_MM.equals( serviceCd ) ) {

			if( null == this.htDelSrvCd.get(serviceCd) ) {
				this.htDelSrvCd.put( serviceCd, companyCd );
			}

			// DBデータ削除
			clog.info("■■■■■メルマガテーブル削除START■■■■■");
			this.mailMagazineDao.deleteByCompanyCd( companyCd );
			clog.info("■■■■■メルマガテーブル削除END■■■■■");
			clog.info("■■■■■メルマガテンプレートテーブル削除START■■■■■");
			this.mgTemplateDao.deleteByCompanyCd( companyCd );
			clog.info("■■■■■メルマガテンプレートテーブル削除END■■■■■");

		// DM差出人
		} else if( HmConst.SERVICE_CD_DM.equals( serviceCd ) ) {

			// DBデータ削除
			clog.info("■■■■■DM差出人テーブル削除START■■■■■");
			this.dmSenderDao.deleteByCompanyCd( companyCd );
			clog.info("■■■■■DM差出人テーブル削除END■■■■■");

		// POP作成
		} else if( HmConst.SERVICE_CD_POP.equals( serviceCd ) ) {

			// no operation

		// アンケート
		} else if( HmConst.SERVICE_CD_ENQ.equals( serviceCd ) ) {

			// DBデータ削除
			clog.info("■■■■■アンケートテーブル削除START■■■■■");
			this.enqueteDao.deleteByCompanyCd( companyCd );
			clog.info("■■■■■アンケートテーブル削除END■■■■■");

		// ジョイントメール
		} else if( HmConst.SERVICE_CD_PRO.equals( serviceCd ) ) {

			if( null == this.htDelSrvCd.get(serviceCd) ) {
				this.htDelSrvCd.put( serviceCd, companyCd );
			}

			// DBデータ削除
			clog.info("■■■■■ジョイントメールテンプレートテーブル削除START■■■■■");
			this.mailProTemplateDao.deleteByCompanyCd( companyCd );
			clog.info("■■■■■ジョイントメールテンプレートテーブル削除END■■■■■");
			clog.info("■■■■■ジョイントメールアプリテーブル削除START■■■■■");
			this.mailProAppDao.deleteByCompanyCd( companyCd );
			clog.info("■■■■■ジョイントメールアプリテーブル削除END■■■■■");

			// 販促ユーザ JMに関する情報を初期化
			this.haUserDao.updateClearJMData( companyCd );

			// 10/09/27 ootsubo 送信メール番号・未送信メール番号シーケンス削除
			this.hmSendMailDataLogic.removeSmdNoSeq( companyCd );
			this.hmSendMailDataLogic.removeSsmNoSeq( companyCd );

    	// 顧客管理　08/10/03現在 解約されることは無いが、契約そのものが削除される場合はもちろんある
		// 08/12/30 解約できるように変更された
		} else if( HmConst.SERVICE_CD_KOKYAKU.equals( serviceCd ) ) {

			if( null == this.htDelSrvCd.get(serviceCd) ) {
				this.htDelSrvCd.put( serviceCd, companyCd );
			}

			// DBデータ削除
			clog.info("■■■■■顧客テーブル削除START■■■■■");
			this.kokyakuDao.deleteByCompanyCd( companyCd );
			clog.info("■■■■■顧客テーブル削除END■■■■■");
		}

		// 以下コメント部分のサービスは廃案となった 09/03/11 ootsubo
//		// 商品・サービス管理
//		} else if( HmConst.SERVICE_CD_SHOUHIN.equals( serviceCd ) ) {
//
//			// DBデータ削除
//			clog.info("■■■■■商品テーブル削除START■■■■■");
//			this.goodsDao.deleteByCompanyCd( companyCd );
//			clog.info("■■■■■商品テーブル削除END■■■■■");
//
//		// 取引先管理
//		} else if( HmConst.SERVICE_CD_TORIHIKISAKI.equals( serviceCd ) ) {
//
//			// DBデータ削除
//			clog.info("■■■■■取引先テーブル削除START■■■■■");
//			this.partnerDao.deleteByCompanyCd( companyCd );
//			clog.info("■■■■■取引先テーブル削除END■■■■■");
//
//		// 売上管理
//		} else if( HmConst.SERVICE_CD_URIAGE.equals( serviceCd ) ) {
//
//			// DBデータ削除
//			clog.info("■■■■■売上テーブル削除START■■■■■");
//			this.uriageDao.deleteByCompanyCd( companyCd );
//			clog.info("■■■■■売上テーブル削除END■■■■■");
//		}
    }

	/**
     * アプリの関連ファイルを削除する
     * @param keiSrvDto
     */
    private void delAppRelateFile() throws IOException {

		// メルマガ
    	if( null != this.htDelSrvCd.get( HmConst.SERVICE_CD_MM ) ) {

    		Integer companyCd =
    			this.htDelSrvCd.get( HmConst.SERVICE_CD_MM );

			// 関連ファイル保管ディレクトリ削除
    		clog.info("■■■■■メルマガテンプレートフォルダ削除START■■■■■");
			String mmtDir =
				hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY)
				+ File.separator
				+ HmConst.COMPANY_FOLDER_NAME
				+ File.separator
				+ companyCd
				+ File.separator
				+ HmConst.MGT_FOLDER_NAME;
			GrFile.del( mmtDir );
			clog.debug(mmtDir);
			clog.info("■■■■■メルマガテンプレートフォルダ削除END■■■■■");

			clog.info("■■■■■メルマガフォルダ削除START■■■■■");
			String mgDir =
				hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY)
				+ File.separator
				+ HmConst.COMPANY_FOLDER_NAME
				+ File.separator
				+ companyCd
				+ File.separator
				+ HmConst.MG_FOLDER_NAME;
			GrFile.del( mgDir );
			clog.debug(mgDir);
			clog.info("■■■■■メルマガフォルダ削除END■■■■■");
		}

    	// ジョイントメール
    	if( null != this.htDelSrvCd.get( HmConst.SERVICE_CD_PRO ) ) {

    		Integer companyCd =
    			this.htDelSrvCd.get( HmConst.SERVICE_CD_PRO );

			// 関連ファイル保管ディレクトリ削除
    		clog.info("■■■■■ジョイントメールフォルダ削除START■■■■■");
			String mailDir =
				hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY)
				+ File.separator
				+ HmConst.COMPANY_FOLDER_NAME
				+ File.separator
				+ companyCd
				+ File.separator
				+ HmConst.MAIL_FOLDER_NAME;
			GrFile.del( mailDir );
			clog.debug(mailDir);
			clog.info("■■■■■ジョイントメールフォルダ削除END■■■■■");
    	}

    	// 顧客管理　08/10/03現在 解約されることは無いが、契約そのものが削除される場合はもちろんある
    	if( null != this.htDelSrvCd.get( HmConst.SERVICE_CD_KOKYAKU ) ) {

    		Integer companyCd =
    			this.htDelSrvCd.get( HmConst.SERVICE_CD_MM );

    		// 関連ファイル保管ディレクトリ削除
    		clog.info("■■■■■顧客管理フォルダ削除START■■■■■");
			String kkanriDir =
				hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY)
				+ File.separator
				+ companyCd
				+ File.separator
				+ HmConst.KKANRI_FOLDER_NAME;
			GrFile.del( kkanriDir );
			clog.debug(kkanriDir);
			clog.info("■■■■■顧客管理フォルダ削除END■■■■■");
    	}
    }

	/**
	 * 契約情報 バッチ処理状況更新
	 *
	 */
	public void txUpdKhBatchStat( String batchStat ) {

		final DynamicTaskDto dtDto =
			this.dtDao.selectById(this.dtaskId);

		final List<String> khCdList =
			Arrays.asList( dtDto.getDtParam1().split(",") );
		for( String khCdStr : khCdList ) {

			final Integer khCd =
				Integer.valueOf( khCdStr );
			KeiyakuHoukokuDto khDto =
				this.khDao.selectById( khCd );

			if( null == khDto ) {
				return;
			}

			khDto.setKhBatchStat( batchStat );

			this.khDao.update( khDto );
		}

		// 排他エラー時、呼び出し元メソッド(executeTask)で例外をキャッチする。
	}

	/**
	 * 購入アプリ登録情報設定
	 * (購入履歴テーブルのデータを参照する)
	 * @param kouSrvHDto
	 * @param taDto
	 * @return
	 */
	private KounyuServiceDto setKounyuServiceDto
	( final KounyuServiceHistoryDto kouSrvHDto, final String updUser ) {

		// 購入アプリ登録情報設定
		KounyuServiceDto kouSrvDto = new KounyuServiceDto();
		kouSrvDto.setCompanyCd( kouSrvHDto.getCompanyCd() );				// 会社コード
		kouSrvDto.setServiceCd( kouSrvHDto.getServiceCd() );				// サービスコード
		kouSrvDto.setSrvGrpCd( kouSrvHDto.getSrvGrpCd() );					// サービスグループコード
		kouSrvDto.setRegUser( updUser );									// 登録ユーザ
		kouSrvDto.setRegDate( GrDate.getSysTimestamp() );					// 登録日付
		kouSrvDto.setUpdUser( updUser );									// 更新ユーザ
		kouSrvDto.setTimestamp( GrDate.getSysTimestamp() );					// 更新日付
		kouSrvDto.setKosSyoriDate( kouSrvHDto.getKshSyoriDate() );			// 処理済日付

		return kouSrvDto;
	}

	/**
	 * 契約会社の管理者に購入サービスに対する全権限を登録する
	 * @param companyCd
	 * @param serviceCd
	 */
	private void insUserService( final Integer companyCd, final String updUser ) {

		clog.info("■■■■■購入サービスに対する全権限を管理者に登録するSTART■■■■■");

		// 会社の管理者取得
		List<HansokuUserDto> haUserList =
			this.haUserDao.selectByRoleKbn( companyCd, HmConst.USER_ROLE_ADMIN, true );
		// 購入サービス取得
		List<KounyuServiceDto> kouSrvList =
			this.kouSrvDao.selectByCompanyCd( companyCd );

		// 管理者数分ループ（通常1会社に管理者は一人しか存在しない仕様だが、仕変等で増えたら困るのでループ）
		for( HansokuUserDto haUserDto : haUserList ) {

			// 購入サービス分ループ
			for( KounyuServiceDto kouSrvDto : kouSrvList ) {

				// サービスグループ取得
				ServiceDto serviceDto =
					this.srvDao.selectById( kouSrvDto.getServiceCd() );
				if( null == serviceDto ) {
					continue;
				}
				String srvGrpCd = serviceDto.getSrvGrpCd();

				// ユーザ個別サービス登録
				this.insertUserService(
						haUserDto.getHaUserId(),
						companyCd,
						kouSrvDto.getServiceCd(),
						srvGrpCd,
						updUser );
				// ユーザ個別サービスグループ登録
				this.insertUserSrvGroup(
						haUserDto.getHaUserId(),
						companyCd,
						kouSrvDto.getServiceCd(),
						srvGrpCd,
						updUser );

				// 権限リスト取得
				List<ServiceFuncMapDto> srvFuncMapList =
					this.sfmDao.selectByServiceCd( kouSrvDto.getServiceCd() );

				// サービス権限数分ループ
				for( ServiceFuncMapDto sfmDto : srvFuncMapList ) {

					// ユーザ個別サービス権限登録
					this.insertUserSrvPart(
							haUserDto.getHaUserId(),
							companyCd,
							kouSrvDto.getServiceCd(),
							sfmDto.getFuncCd(),
							updUser );
				}
			}
		}

		clog.info("■■■■■購入サービスに対する全権限を管理者に登録するEND■■■■■");
	}

	/**
	 * ユーザ個別使用サービステーブル登録
	 * @param page
	 * @param haUserDto
	 * @return
	 */
	private int insertUserService
	( final String haUserId, final Integer companyCd, final String serviceCd, final String srvGrpCd, final String updUser ) {

		UserServiceDto dto =
			this.usDao.selectById( haUserId, companyCd, serviceCd );
		// 既に登録されている場合は何もしない
		if( null != dto ) {
			return 0;
		}

		// 一番優先度が低い表示順序を取得
		int dispOrder =
			this.usDao.selectMaxDispOrderByCompanyCd( haUserId, companyCd, srvGrpCd );

		UserServiceDto userSrvDto =
			this.setUserSrvTableDto( haUserId, companyCd, serviceCd, srvGrpCd, dispOrder, updUser );

		int cnt = this.usDao.insert( userSrvDto );

		return cnt;
	}

	/**
	 * ユーザ個別使用サービスグループテーブル登録
	 * @param page
	 * @param haUserDto
	 * @return
	 */
	private int insertUserSrvGroup
	( final String haUserId, final Integer companyCd, final String serviceCd, final String srvGrpCd, final String updUser ) {

		UserSrvGroupDto dto =
			this.usgDao.selectById( haUserId, companyCd, srvGrpCd );
		// 既に登録されている場合は何もしない
		if( null != dto ) {
			return 0;
		}

		// 一番優先度が低い表示順序を取得
		int dispOrder =
			this.usgDao.selectMaxDispOrderByCompanyCd( haUserId, companyCd );

		UserSrvGroupDto userSrvGroupDto =
			this.setUserSrvGrpTableDto( haUserId, companyCd, serviceCd, srvGrpCd, dispOrder, updUser );

		int cnt = this.usgDao.insert( userSrvGroupDto );

		return cnt;
	}

	/**
	 * ユーザ個別使用サービス権限テーブル登録
	 * @param page
	 * @param haUserDto
	 * @return
	 */
	private int insertUserSrvPart
	( final String haUserId, final Integer companyCd, final String serviceCd, final String funcCd, final String updUser ) {

		UserServicePartDto dto =
			this.uspDao.selectById( haUserId, companyCd, serviceCd, funcCd );
		// 既に登録されている場合は何もしない
		if( null != dto ) {
			return 0;
		}

		// テーブルDTOに登録情報を設定
		UserServicePartDto userSrvPartDto =
			this.setUserSrvPartTableDto(
					haUserId,
					companyCd,
					serviceCd,
					funcCd,
					updUser );
		// 登録
		int cnt = this.uspDao.insert( userSrvPartDto );

		return cnt;
	}

	/**
	 * 登録情報をユーザ個別使用サービステーブルDTOに設定
	 * @param  ページクラス
	 * @return ユーザ個別使用サービステーブルDTO
	 */
	private UserServiceDto setUserSrvTableDto
	( final String haUserId, final Integer companyCd,
			final String serviceCd, final String srvGrpCd, final int dispOrder, final String updUser ) {

		UserServiceDto userSrvDto = new UserServiceDto();

		userSrvDto.setHaUserId( haUserId );
		userSrvDto.setCompanyCd( companyCd );
		userSrvDto.setServiceCd( serviceCd );
		userSrvDto.setSrvGrpCd( srvGrpCd );
		userSrvDto.setActive( true );
		userSrvDto.setUsDispOrder( dispOrder + 1 );
		userSrvDto.setRegUser( updUser );
		userSrvDto.setRegDate( GrDate.getSysTimestamp() );
		userSrvDto.setUpdUser( updUser );
		userSrvDto.setTimestamp( GrDate.getSysTimestamp() );

		return userSrvDto;
	}

	/**
	 * 登録情報をユーザ個別使用サービスグループテーブルDTOに設定
	 * @param  ページクラス
	 * @return ユーザ個別使用サービスグループテーブルDTO
	 */
	private UserSrvGroupDto setUserSrvGrpTableDto
	( final String haUserId, final Integer companyCd,
			final String serviceCd, final String srvGrpCd, final int dispOrder, final String updUser ) {

		UserSrvGroupDto userSrvGroupDto = new UserSrvGroupDto();

		userSrvGroupDto.setHaUserId( haUserId );
		userSrvGroupDto.setCompanyCd( companyCd );
		userSrvGroupDto.setSrvGrpCd( srvGrpCd );
		userSrvGroupDto.setDispOrder( dispOrder + 1 );
		userSrvGroupDto.setRegUser( updUser );
		userSrvGroupDto.setRegDate( GrDate.getSysTimestamp() );
		userSrvGroupDto.setUpdUser( updUser );
		userSrvGroupDto.setTimestamp( GrDate.getSysTimestamp() );

		return userSrvGroupDto;
	}

	/**
	 * 登録情報をユーザ個別使用サービス権限テーブルDTOに設定
	 * @param  ページクラス
	 * @return ユーザ個別使用サービス権限テーブルDTO
	 */
	private UserServicePartDto setUserSrvPartTableDto
	( final String haUserId, final Integer companyCd,
			final String serviceCd, final String funcCd, final String updUser ) {

		UserServicePartDto userSrvPartDto = new UserServicePartDto();

		userSrvPartDto.setHaUserId( haUserId );
		userSrvPartDto.setCompanyCd( companyCd );
		userSrvPartDto.setServiceCd( serviceCd );
		userSrvPartDto.setFuncCd( funcCd );
		userSrvPartDto.setRegUser( updUser );
		userSrvPartDto.setRegDate( GrDate.getSysTimestamp() );
		userSrvPartDto.setUpdUser( updUser );
		userSrvPartDto.setTimestamp( GrDate.getSysTimestamp() );

		return userSrvPartDto;
	}

	/**
	 * @param khDao 設定する khDao
	 */
	public void setKhDao(KeiyakuHoukokuDao khDao) {
		this.khDao = khDao;
	}


	/**
	 * @param kouSrvDao 設定する kouSrvDao
	 */
	public void setKouSrvDao(KounyuServiceDao kouSrvDao) {
		this.kouSrvDao = kouSrvDao;
	}


//	/**
//	 * @param userDao 設定する hUserDao
//	 */
//	public void setHUserDao(HansokuUserDao userDao) {
//		hUserDao = userDao;
//	}


	/**
	 * @param dtDao 設定する dtDao
	 */
	public void setDtDao(DynamicTaskDao dtDao) {
		this.dtDao = dtDao;
	}


	/**
	 * @param comDao 設定する comDao
	 */
	public void setComDao(CompanyDao comDao) {
		this.comDao = comDao;
	}


	/**
	 * @param kouSrvHistDao 設定する kouSrvHistDao
	 */
	public void setKouSrvHistDao(KounyuServiceHistoryDao kouSrvHistDao) {
		this.kouSrvHistDao = kouSrvHistDao;
	}


	/**
	 * @param mailMagazineDao 設定する mailMagazineDao
	 */
	public void setMailMagazineDao(MailMagazineDao mailMagazineDao) {
		this.mailMagazineDao = mailMagazineDao;
	}


	/**
	 * @param mgTemplateDao 設定する mgTemplateDao
	 */
	public void setMgTemplateDao(MgTemplateDao mgTemplateDao) {
		this.mgTemplateDao = mgTemplateDao;
	}


	/**
	 * @param dmSenderDao 設定する dmSenderDao
	 */
	public void setDmSenderDao(DmSenderDao dmSenderDao) {
		this.dmSenderDao = dmSenderDao;
	}


	/**
	 * @param enqueteDao 設定する enqueteDao
	 */
	public void setEnqueteDao(EnqueteDao enqueteDao) {
		this.enqueteDao = enqueteDao;
	}


	/**
	 * @param mailProTemplateDao 設定する mailProTemplateDao
	 */
	public void setMailProTemplateDao(MailProTemplateDao mailProTemplateDao) {
		this.mailProTemplateDao = mailProTemplateDao;
	}


	/**
	 * @param mailProAppDao 設定する mailProAppDao
	 */
	public void setMailProAppDao(MailProAppDao mailProAppDao) {
		this.mailProAppDao = mailProAppDao;
	}


	/**
	 * @param kokyakuDao 設定する kokyakuDao
	 */
	public void setKokyakuDao(KokyakuDao kokyakuDao) {
		this.kokyakuDao = kokyakuDao;
	}


	/**
	 * @param haUserDao 設定する haUserDao
	 */
	public void setHaUserDao(HansokuUserDao haUserDao) {
		this.haUserDao = haUserDao;
	}


	/**
	 * @param sfmDao 設定する sfmDao
	 */
	public void setSfmDao(ServiceFuncMapDao sfmDao) {
		this.sfmDao = sfmDao;
	}


	/**
	 * @param usDao 設定する usDao
	 */
	public void setUsDao(UserServiceDao usDao) {
		this.usDao = usDao;
	}


	/**
	 * @param usgDao 設定する usgDao
	 */
	public void setUsgDao(UserSrvGroupDao usgDao) {
		this.usgDao = usgDao;
	}


	/**
	 * @param uspDao 設定する uspDao
	 */
	public void setUspDao(UserServicePartDao uspDao) {
		this.uspDao = uspDao;
	}


	/**
	 * @param srvDao 設定する srvDao
	 */
	public void setSrvDao(ServiceDao srvDao) {
		this.srvDao = srvDao;
	}


	/**
	 * @param hmSendMailDataLogic セットする hmSendMailDataLogic
	 */
	public void setHmSendMailDataLogic(HmSendMailDataLogic hmSendMailDataLogic) {
		this.hmSendMailDataLogic = hmSendMailDataLogic;
	}
}