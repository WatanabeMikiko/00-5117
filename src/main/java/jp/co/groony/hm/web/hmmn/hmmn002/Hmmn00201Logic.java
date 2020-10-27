/**
 *
 */
package jp.co.groony.hm.web.hmmn.hmmn002;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.DynamicTaskDao;
import jp.co.groony.hm.dao.KeiyakuAnnounceMailAddressDao;
import jp.co.groony.hm.dao.KounyuServiceHistoryDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KeiyakuAnnounceMailAddressDto;
import jp.co.groony.hm.dto.KeiyakuHoukokuDto;
import jp.co.groony.hm.dto.KeiyakuServiceDto;
import jp.co.groony.hm.dto.KounyuServiceHistoryDto;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;
import jp.co.groony.hm.logic.HmKeiyakuHoukokuLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * 契約-作業進捗画面
 * @author ootsubo
 *
 */
public class Hmmn00201Logic extends Hmmn002Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 契約報告共通ロジック
	 */
	public HmKeiyakuHoukokuLogic hmKeiyakuHoukokuLogic;
	
	/**
	 * 購入アプリサービス履歴テーブル共通DAO
	 */
	public KounyuServiceHistoryDao kounyuServiceHistoryDao;

	/**
	 * HmDynamicTaskLogic
	 */
	public HmDynamicTaskLogic hmDynamicTaskLogic;

	/**
	 * タスク制御テーブルDAO
	 */
	public DynamicTaskDao dynamicTaskDao;
	
	/**
	 * 契約情報通知メール送信先TBL DAO
	 */
	public KeiyakuAnnounceMailAddressDao keiyakuAnnounceMailAddressDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 契約全件数取得
	 * @return
	 */
	public int selectCntByInputCond(final Hmmn00201Page page) {

		return this.keiyakuHoukokuDao.selectCntByInputCond(
				page.khStatCond,
				page.khSyubetuCond,
				page.coTaEigyoCdCond);
	}

	/**
	 * 契約一覧取得
	 * @param
	 * @return
	 */
	public List<KeiyakuHoukokuDto> selectByInputCond(final Hmmn00201Page page){

		return this.keiyakuHoukokuDao.selectByInputCond(
				page.khStatCond,
				page.khSyubetuCond,
				page.coTaEigyoCdCond,
				page.sortType00201,
				(page.dispCntFrom-1),
				(page.dispCntTo-page.dispCntFrom+1));
	}

	/**
	 * 削除対象チェックボックスの入力制御設定
	 * @param khDto
	 * @return チェックボックスのdisabledの値
	 */
	public boolean settingDelflgDisabled( final KeiyakuHoukokuDto khDto ) {

		// バッチ処理中の場合は入力不可
		if( HmConst.KH_BATCH_STAT_UPD.equals(khDto.getKhBatchStat())
				|| HmConst.KH_BATCH_STAT_DEL.equals(khDto.getKhBatchStat()) ) {
			return true;
		}

		// 会社コードをキーに、最新の契約情報のデータ数を取得する
		int retCnt =
			this.keiyakuHoukokuDao.selectNewKeiyakuOnCompany(
					khDto.getCompanyCd(),
					khDto.getKhCd() );

		// その契約が最新の場合falseを返す
		if( retCnt > 0 ) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 契約情報の更新処理
	 * @param khDto
	 * @param taDto
	 * @return
	 */
	public void doUpdate( final KeiyakuHoukokuDto khDto, final String taEigyoCd ) throws IOException {

		if( null == khDto ) return;

		// 10/10/26 解約処理は、指定した期日または即反映に修正(どちらもバッチにより処理される)。
		try {
			// 購入サービステーブルの登録・削除
			// 作業者・経理共に確認が行われた場合のみ処理を行う
			if( true == (khDto.isKhSagyoKakunin() && khDto.isKhKeiriKakunin()) ) {
				
				// 10/10/25 ootsubo 
				// 利用開始日が未来日の場合は、ここでは購入サービスへの登録・削除は行わない。
				// →　登録・削除は全てバッチにより処理されるよう修正済み。
				// 利用開始日を必須入力にしたが、一応nullチェックをしとく。
				//（nullの場合は即時反映とする。）

				// 契約通知メール送信フラグがtrueの場合のみ、メール送信を行う。
				if( true == khDto.isKhMailSendFlg() ) {
					if( ( null == khDto.getKhRiyouDate() ) 
							|| ( 0 >= khDto.getKhRiyouDate().compareTo( GrDate.getSysTimestamp() ) ) ) {
						
						// no operation
						// 即時の場合はバッチ処理後にメール送信を行う。
					
					} else {
						
						// 契約通知メール送信
						// 利用開始日が本日以前(本日含む)からの場合
						// 宛先
						List<KeiyakuAnnounceMailAddressDto> keiyakuAnnounceMailAddressDtoList = 
							this.keiyakuAnnounceMailAddressDao.selectByCompanyCd( khDto.getCompanyCd() ); 
						List<String> mailRecList = new ArrayList<String>();
						for( KeiyakuAnnounceMailAddressDto keiyakuAnnounceMailAddressDto : keiyakuAnnounceMailAddressDtoList ) {
							mailRecList.add( keiyakuAnnounceMailAddressDto.getKamaMailAddress() );
						}
						CompanyDto companyDto = this.companyDao.selectById( khDto.getCompanyCd() );
						HansokuUserDto hansokuUserDto = this.hansokuUserDao.selectAdminUser( khDto.getCompanyCd() );
						
						if( HmConst.KH_SYUBETU_NEW.equals( khDto.getKhSyubetu() ) ) {
							
							// 新規契約の場合
							this.hmKeiyakuHoukokuLogic.mailSendKeiyakuInfo(
									mailRecList,
									companyDto.getCoSyaMei(),
									companyDto.getCoLoginUrl(),
									hansokuUserDto.getHaUserId(),
									hansokuUserDto.getHaPass(),
									GrDate.timestampToStr( khDto.getKhRiyouDate(), "yyyy年MM月dd日" ),
									HmConst.KEIYAKU_NEW_MAIL_SUBJECT,
									HmConst.KEIYAKU_NEW_MAIL_BODY,
									null,
									companyDto.getCompanyCd()
									);
						} else {
							
							// 契約アプリリストを取得
							List<KeiyakuServiceDto> keiSrvList =
								keiyakuServiceDao.selectByMultiple(
										khDto.getCompanyCd(),
										khDto.getKhCd(),
										null );
							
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
							
							// 追加契約の場合
							this.hmKeiyakuHoukokuLogic.mailSendKeiyakuInfo(
									mailRecList,
									companyDto.getCoSyaMei(),
									companyDto.getCoLoginUrl(),
									hansokuUserDto.getHaUserId(),
									hansokuUserDto.getHaPass(),
									GrDate.timestampToStr( khDto.getKhRiyouDate(), "yyyy年MM月dd日" ),
									HmConst.KEIYAKU_ADD_MAIL_SUBJECT,
									HmConst.KEIYAKU_ADD_MAIL_BODY,
									addAppNameList,
									companyDto.getCompanyCd()
									);
							
							// 解約の場合
							this.hmKeiyakuHoukokuLogic.mailSendKeiyakuInfo(
									mailRecList,
									companyDto.getCoSyaMei(),
									companyDto.getCoLoginUrl(),
									hansokuUserDto.getHaUserId(),
									hansokuUserDto.getHaPass(),
									GrDate.timestampToStr( khDto.getKhRiyouDate(), "yyyy年MM月dd日" ),
									HmConst.KEIYAKU_KAIYAKU_MAIL_SUBJECT,
									HmConst.KEIYAKU_KAIYAKU_MAIL_BODY,
									kaiyakuAppNameList,
									companyDto.getCompanyCd()
									);
						}
					}
				}
			}
			
			// 契約テーブルの更新
			this.updateKeiyaku( khDto, taEigyoCd );

		} catch( NotSingleRowUpdatedRuntimeException e ) {
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		return;
	}

	/**
	 * 契約削除
	 * @param
	 * @return
	 */
	public void doDelete
	( final List<KeiyakuHoukokuDto> khList, final String taEigyoCd ) throws IOException {

		// バッチ実行前にデータチェック
		int delTargetCnt = 0;
		String paramStr = null;		// バッチに引数として渡す契約コード(","区切り)
		for( KeiyakuHoukokuDto khDto : (List<KeiyakuHoukokuDto>) khList ) {

        	if( false == khDto.isDelflg() ) {
        		continue;
        	} else {
        		delTargetCnt++;
        	}

        	if( GrStr.isBlank( paramStr ) ) {
        		paramStr = khDto.getKhCd().toString();
        	} else {
        		paramStr += "," + khDto.getKhCd().toString();
        	}

			// 以前の契約の中で、
			// 作業者・経理共に確認が行われている契約情報を取得する
			String khCondition = "kh_cd < '"+khDto.getKhCd()+"' ";
			KeiyakuHoukokuDto khBefDto =
				this.keiyakuHoukokuDao.selectOtherKeiyaku(
						khDto.getCompanyCd(),
						khCondition,
						true, true);

			if( null != khBefDto ) {
				// 以前の契約情報のvalidation このデータチェックのみはバッチ実行前に行う必要がある。
				this.validateBeforeAppData( khBefDto );
			}

			// 処理状況を更新
			KeiyakuHoukokuDto dto =
				this.keiyakuHoukokuDao.selectById( khDto.getKhCd() );
			dto.setKhBatchStat( HmConst.KH_BATCH_STAT_DEL );
			try {
				this.keiyakuHoukokuDao.update( dto );
			} catch( NotSingleRowUpdatedRuntimeException e ) {
				// 排他エラー
				throw new SRuntimeException("Wapp0001");
			}
        }

		 // 削除対象が無い場合は何もせずに終了
		 if( 0 == delTargetCnt ) {
			return;
		}

		// バッチにて削除処理実行
		List<String> paramList = new ArrayList<String>();
		paramList.add( paramStr );
		hmDynamicTaskLogic.txRegistNonDelayDTask("hmmn00215", HmConst.DTASK_CONST_COMPANY_CD, "契約削除", paramList, taEigyoCd);

		return;
	}

	/**
	 * サービスオプションに関するデータチェック
	 * @return
	 */
	public void validateBeforeAppData( final KeiyakuHoukokuDto khDto ) throws SRuntimeException, IOException {

		// アプリケーション利用アカウント数のチェック
		this.validateAppAccunt( khDto.getCompanyCd(), khDto.getCoAppAccunt(), null );

		// 一つ前の契約の購入アプリ履歴リストを取得
		List<KounyuServiceHistoryDto> kouSrvHList =
			this.kounyuServiceHistoryDao.selectSrvByKhCd( khDto.getKhCd() );

		for ( KounyuServiceHistoryDto kouSrvHistDto : kouSrvHList ) {

			// サービスカテゴリコード取得
			String srvCatCd =
				this.serviceMappingDao.selectCategoryByServiceCd( kouSrvHistDto.getServiceCd() );

			// 顧客管理のチェック
			if( HmConst.SERVICE_CAT_CD_KOKYAKU.equals( srvCatCd ) ) {

				this.validateKokyakuRecordCnt( khDto.getCompanyCd(), khDto.getCoKokyakuRecordCnt() );
			}

			// ジョイントメールに関するオプションデータチェック
			if( HmConst.SERVICE_CAT_CD_PRO.equals( srvCatCd ) ) {

				// メールディスク容量チェック
				this.validateMailBoxSize( khDto.getCompanyCd(), khDto.getCoMailBoxSize() );

				// メールAPP数チェック
				this.validateMailAppCnt( khDto.getCompanyCd(), khDto.getCoMailAppCnt() );

				// メールフォルダ数チェック
				//2010/09/02 ikemoto メールフォルダー数の削除
				//this.validateMailFolderCnt( khDto.getCompanyCd(), khDto.getCoMailFolderCnt() );
			}
		}
	}

	/**
	 * 契約テーブルの更新処理
	 *
	 */
	private int updateKeiyaku( final KeiyakuHoukokuDto khDto, final String updUser ) {

		// 作業者・経理共に確認が行われた場合
		if( khDto.isKhSagyoKakunin()
				&& khDto.isKhKeiriKakunin() ) {

			khDto.setKhStat( HmConst.KH_WORK_STAT_END );		// 契約状態を"処理済"に設定
			khDto.setKhSyoriDate( GrDate.getSysTimestamp() );	// 契約処理日付に現在日付を設定
			// バッチ処理ステータス更新
			khDto.setKhBatchStat( HmConst.KH_BATCH_STAT_WAIT );
			
		// 作業者のみ確認を行った場合
		} else if( khDto.isKhSagyoKakunin()
				&& !khDto.isKhKeiriKakunin() ) {

			khDto.setKhStat( HmConst.KH_WORK_STAT_MID );		// 契約状態を"処理中"に設定
			khDto.setKhSyoriDate( null );						// 契約処理日付にnullを設定
		// 経理のみ確認を行った場合
		} else if( !khDto.isKhSagyoKakunin()
				&& khDto.isKhKeiriKakunin() ) {

			khDto.setKhStat( HmConst.KH_WORK_STAT_YET );		// 契約状態を"未処理"に設定
			khDto.setKhSyoriDate( null );						// 契約処理日付にnullを設定
		// 作業者・経理共に確認されなかった場合
		} else if( !khDto.isKhSagyoKakunin()
				&& !khDto.isKhKeiriKakunin() ) {

			khDto.setKhStat( HmConst.KH_WORK_STAT_YET );		// 契約状態を"未処理"に設定
			khDto.setKhSyoriDate( null );						// 契約処理日付にnullを設定
		}

		// 更新ユーザ設定
		khDto.setUpdUser( updUser );

		// 更新処理
		int cnt = 0;
		cnt = this.keiyakuHoukokuDao.update( khDto );
		// 排他エラー時、呼び出し元メソッドで例外をキャッチする。

		return cnt;
	}
}
