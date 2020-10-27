/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma020;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.security.Security;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import javax.mail.AuthenticationFailedException;
import javax.mail.MessagingException;
import javax.mail.NoSuchProviderException;
import javax.mail.Session;
import javax.mail.Store;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.MpaUserDao;
import jp.co.groony.hm.dao.ReceiptMailDataDao;
import jp.co.groony.hm.dao.SaveSendMailDao;
import jp.co.groony.hm.dao.SendMailDataDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.MailProDivideConditionDto;
import jp.co.groony.hm.dto.MailProDivideDto;
import jp.co.groony.hm.dto.MailProDivideRowDto;
import jp.co.groony.hm.dto.MailProFolderDto;
import jp.co.groony.hm.dto.MailProFolderRowDto;
import jp.co.groony.hm.dto.MailProStatDto;
import jp.co.groony.hm.dto.MailProStatRowDto;
import jp.co.groony.hm.dto.MpaUserDto;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;
import jp.co.groony.hm.web.hmma.dto.HansokuUserRowDto;
import jp.co.groony.mail.GrAuthentication;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;


/**
 * 各種設定-ジョイントメールの設定
 * @author ootsubo
 *
 */
public class Hmma02000Logic extends Hmma020Logic {

//	/**
//	 * SMTPポート（標準）
//	 */
//	private final String SMTP_PORT_DEFAULT = "25";

	/**
	 * 物理ファイル削除の判断区分(アプリ削除)
	 */
	public static final String DEL_APP = "1";

	/**
	 * 物理ファイル削除の判断区分(フォルダ削除)
	 */
	public static final String DEL_FOLDER = "2";

	/**
	 * HmDynamicTaskLogic
	 */
	public HmDynamicTaskLogic hmDynamicTaskLogic;

	/**
	 * 新規作成ジョイントメールフォルダリスト
	 */
	private List<MailProFolderDto> newMpfList;

	/**
	 * 受信メールデータテーブルDAO
	 */
	public ReceiptMailDataDao receiptMailDataDao;

	/**
	 * 送信メールデータテーブルDAO
	 */
	public SendMailDataDao sendMailDataDao;

	/**
	 * 未送信メールデータテーブルDAO
	 */
	public SaveSendMailDao saveSendMailDao;

	/**
	 * 販促ユーザテーブルDAO
	 */
	public HansokuUserDao hansokuUserDao;

	/**
	 * メールアプリ単位のユーザ権限テーブル DAO
	 */
	public MpaUserDao mpaUserDao;

	/**
	 * そのアプリに対する権限を持たないユーザが
	 * 存在することを示すフラグ
	 */
	private boolean notAllFlg;

	/**
	 * ジョイントメールアプリ一覧取得
	 * @param companyCd
	 * @return
	 */
	public List<MailProAppExpDto> getMailAppList( final Integer companyCd, final String haUserId ) {

		List<MailProAppExpDto> mpaeList =
			this.mailProAppExpDao.selectByCompanyCd( companyCd );

		// メールアプリ単位の情報取得
		for( MailProAppExpDto dto : mpaeList ) {

			// 状況リスト取得
			List<MailProStatRowDto> mpsRowList =
				this.getMpsRowList( dto.getCompanyCd(), dto.getMpaNo() );
			dto.setMpsRowList( mpsRowList );
			// フォルダリスト取得
			List<MailProFolderRowDto> mpfRowList =
				this.getMpfRowList( dto.getCompanyCd(), dto.getMpaNo() );
			dto.setMpfRowList( mpfRowList );
			// 振分リスト取得
			List<MailProDivideRowDto> mpdRowList =
				this.getMpdRowList( dto.getCompanyCd(), dto.getMpaNo() );
			dto.setMpdRowList( mpdRowList );
			// 販促ユーザリスト取得
			this.notAllFlg = false;
			List<HansokuUserRowDto> haUserRowList =
				this.getHaUserRowList( dto.getCompanyCd(), dto.getMpaNo() );
			dto.setHaUserRowList( haUserRowList );
			if( false == this.notAllFlg ) {
				dto.setAllUserCheck( true );
			}
		}

		return mpaeList;
	}

	/**
	 * 追加登録可能アプリ数取得
	 * @param addedAppCnt
	 * @return
	 */
	public int getBalaceAppCnt( final Integer companyCd, final int mailAppCnt ) {

		// 登録上限メールアプリ数
		int appCnt = 0;
		CompanyDto comDto =
			this.companyDao.selectById( companyCd );
		if( null != comDto ) {
			appCnt = this.getMailAppAccunt( comDto.getCoMailAppCnt() );
		}

		return appCnt - mailAppCnt;
	}

	/**
	 * ジョイントメール状況リスト取得
	 * @param companyCd
	 * @param mpaNo
	 * @return
	 */
	public List<MailProStatRowDto> getMpsRowList( final Integer companyCd, final Integer mpaNo ) {

		List<MailProStatDto> mpsList =
			this.mailProStatDao.selectByCompanyCdMpaNo( companyCd, mpaNo, null );

		return this.setMpsRowList( mpsList );
	}

	/**
	 * ジョイントメールフォルダリスト取得
	 * @param companyCd
	 * @param mpaNo
	 * @return
	 */
	public List<MailProFolderRowDto> getMpfRowList
	( final Integer companyCd, final Integer mpaNo ) {

		List<MailProFolderDto> mpfList =
			this.mailProFolderDao.selectByCompanyCdMpaNo( companyCd, mpaNo, null, false );

		return this.setMpfRowList( mpfList );
	}

	/**
	 * ジョイントメール振分リスト取得
	 * @param companyCd
	 * @param mpaNo
	 * @return
	 */
	public List<MailProDivideRowDto> getMpdRowList( final Integer companyCd, final Integer mpdNo ) {

		List<MailProDivideDto> mpdList =
			this.mailProDivideDao.selectByCompanyCdMpaNo( companyCd, mpdNo );

		for( MailProDivideDto mpdDto : mpdList ) {

			List<MailProDivideConditionDto> mpdcList =
				this.mailProDivideConditionDao.selectOnMpd(
						mpdDto.getCompanyCd(), mpdDto.getMpaNo(), mpdDto.getMpdNo() );

			mpdDto.setMpdcList( mpdcList );
		}

		return this.setMpdRowList( mpdList );
	}

	/**
	 * 販促ユーザリスト取得
	 * @param companyCd
	 * @param mpaNo
	 * @return
	 */
	public List<HansokuUserRowDto> getHaUserRowList( final Integer companyCd, final Integer mpaNo ) {

		List<HansokuUserDto> haUserList =
			this.hansokuUserDao.selectByCompanyCd( companyCd, null );

		List<MpaUserDto> mpauList =
			this.mpaUserDao.selectByCompanyCd( companyCd );

		int selectCnt = 0;
		for( MpaUserDto mpauDto : mpauList ) {
			for( HansokuUserDto haUserDto : haUserList ) {
				if( true == mpauDto.getHaUserId().equals( haUserDto.getHaUserId() )
						&& true == mpauDto.getMpaNo().equals( mpaNo ) ) {
					haUserDto.setUserSelected( true );
					selectCnt++;
				}
			}
		}
		if( haUserList.size() != selectCnt ) {
			this.notAllFlg = true;
		}

		return this.setHaUserRowList( haUserList );
	}

	/**
	 * 販促ユーザリスト取得
	 * @param companyCd
	 * @param mpaNo
	 * @return
	 */
	public List<HansokuUserRowDto> getHaUserRowList( final Integer companyCd ) {

		List<HansokuUserDto> haUserList =
			this.hansokuUserDao.selectByCompanyCd( companyCd, null );

		return this.setHaUserRowList( haUserList );
	}

	/**
	 * 新規追加したメールアプリに初期値として割り振られる名称を取得
	 * @param mpaeList
	 * @return
	 */
	public String getNewMpaName( List<MailProAppExpDto> mpaeList ) {

		Integer max = null;
		for( MailProAppExpDto mpaeDto : mpaeList ) {

			if( -1 < mpaeDto.getMpaName().indexOf( HmConst.MP_NAME_FIRST ) ) {

				String numStr =
					mpaeDto.getMpaName().substring( HmConst.MP_NAME_FIRST.length() );

				if( GrStr.isBlank( numStr ) ) {
					max = 0;
					continue;
				}

				// 新規登録時のアプリの初期表示する固定名称『新しい名称』の後ろの文字が数値以外の場合は、無視する。
				// (マイナスや少数以下も無視)
				if( true == GrStr.isMatchRegularExpression( numStr, "^[0-9]+$" ) ) {

					if( null == max || max < Integer.valueOf( numStr ) ) {
						max = Integer.valueOf( numStr );
					}
				}
			}
		}

		String mpaName = HmConst.MP_NAME_FIRST;

		if( null != max ) {
			max++;
			mpaName += max.toString();
		}

		return mpaName;
	}

	/**
	 * メールアプリ削除
	 * @param mpaeList
	 * @param delMpaNo 削除対象リストボックスから選択されたアプリ番号
	 */
	public void doDelete
	( final List<MailProAppExpDto> mpaeList, final String delMpaNo, final HansokuUserDto haUserDto )
	throws IOException {

		int idx = 0;
		for( MailProAppExpDto mpaeDto : mpaeList ) {

			// 既存の情報の場合
			if( false == GrStr.isMatchRegularExpression( delMpaNo, "^kari[0-9]+$" )
					&& true == GrStr.isMatchRegularExpression( delMpaNo, "^[0-9]+$" ) ) {

				if( mpaeDto.getMpaNo().equals( Integer.valueOf( delMpaNo ) ) ) {

					// テンプレのカテゴリとして登録されている場合、
					// そのテンプレのカテゴリを共通にする。
					this.mailProTemplateDao.updateMptCategory( haUserDto.getCompanyCd(), mpaeDto.getMpaNo() );

					// 削除
					// 削除時のカスケード指定により、以下のテーブルも自動で削除
					// 状況・フォルダ・振分・受信メール・送信メール-宛先(TO・CC・BCC)

					// 10/12/22 ootsubo 論理削除に変更
//					this.mailProAppDao.delete( mpaeDto );
					// アカウントデータ論理削除
					this.mailProAppDao.updateCompDelFlg( mpaeDto.getCompanyCd(), mpaeDto.getMpaNo() );
					// フォルダデータ論理削除
					this.mailProFolderDao.updateCompDelFlg( mpaeDto.getCompanyCd(), mpaeDto.getMpaNo(), null );
					// 受信データ論理削除
					this.receiptMailDataDao.updateCompDelFlg( mpaeDto.getCompanyCd(), mpaeDto.getMpaNo(), null, null );
					// 送信データ論理削除
					this.sendMailDataDao.updateCompDelFlg( mpaeDto.getCompanyCd(), mpaeDto.getMpaNo(), null, null );
					// 未送信データ論理削除
					this.saveSendMailDao.updateCompDelFlg( mpaeDto.getCompanyCd(), mpaeDto.getMpaNo(), null );

					// リストから削除
					mpaeList.remove(idx);

					// 物理フォルダは日時バッチによって削除される。

					break;
				}

			// DBに登録する前の情報の場合
			} else if( true == GrStr.isMatchRegularExpression( delMpaNo, "^kari[0-9]+$" ) ) {

				// 登録前のアプリはリストからの削除のみ
				if( null != mpaeDto.getKariMpaNo()
						&& mpaeDto.getKariMpaNo().equals( delMpaNo ) ) {

					mpaeList.remove(idx);
					break;
				}
			}

			idx++;
		}
	}

	/**
	 * ジョイントメール情報設定
	 * @return
	 */
	public void doSetting
	( final List<MailProAppExpDto> mpaeList, final HansokuUserDto huDto )
	throws Exception {

		try {

			//TODO チケット#3520により一時的に削除
			/*
			for( MailProAppExpDto mpaeDto : mpaeList ) {
				// アカウントの存在チェック
				this.validateMailApp( mpaeDto );
			}
			*/
			for( MailProAppExpDto mpaeDto : mpaeList ) {

				// 新規
				if( true == mpaeDto.isNewFlg() ) {

					// メールアプリ登録
					this.settingMpa( mpaeDto, huDto );
					// アプリ番号のカレント取得
					int currentMpaNo =
						this.mailProAppDao.getCurrvalMpaNoCdSeq();
					// メール状況登録
					this.settingMps( mpaeDto.getMpsRowList(), huDto, currentMpaNo );
					// メールフォルダ登録
					this.settingMpf( mpaeDto.getMpfRowList(), huDto, currentMpaNo );
					// アプリに対するユーザ毎の権限登録
					this.settingMpau( mpaeDto.getHaUserRowList(), huDto, currentMpaNo );
				// 既存
				} else {

					// メールアプリ更新
					this.settingMpa( mpaeDto, huDto );
					// アプリに対するユーザ毎の権限登録
					this.settingMpau( mpaeDto.getHaUserRowList(), huDto, mpaeDto.getMpaNo() );
				}
			}

			// 物理フォルダ・Luceneのインデックス等は日時バッチによって削除される。
			// (Luceneインデックスは、日時バッチの時点では論理削除)

		} catch ( Exception ex ) {

			// エラーが発生した場合、新規作成したメールフォルダを削除する
			if( null != this.newMpfList ) {
				for( MailProFolderDto mpfDto : this.newMpfList ) {
					this.delMpfFolder( mpfDto );
				}
			}

			throw ex;
		}
	}

	/**
	 * メールアプリ登録・更新
	 * @param mpaeDto
	 * @param huDto
	 */
	private void settingMpa( final MailProAppExpDto mpaeDto, final HansokuUserDto huDto ) {

		// 新規
		if( true == mpaeDto.isNewFlg() ) {

			mpaeDto.setCompanyCd( huDto.getCompanyCd() );
			mpaeDto.setRegUser( huDto.getHaUserId() );
			mpaeDto.setRegDate( GrDate.getSysTimestamp() );
			mpaeDto.setUpdUser( huDto.getHaUserId() );
			mpaeDto.setTimestamp( GrDate.getSysTimestamp() );
			if( true == GrStr.isBlank( mpaeDto.getSmtpAccount() ) ) {
				mpaeDto.setSmtpAccount( null );
			}
			if( true == GrStr.isBlank( mpaeDto.getSmtpPassword() ) ) {
				mpaeDto.setSmtpPassword( null );
			}

			if( true == GrStr.isBlank( mpaeDto.getSmtpPort() ) ) {
//				mpaeDto.setSmtpPort( null );
				mpaeDto.setSmtpPort( "25" );
			}
			if( true == GrStr.isBlank( mpaeDto.getPop3Port() ) ) {
//				mpaeDto.setPop3Port( null );
				mpaeDto.setPop3Port( "110" );
			}

			this.mailProAppDao.insert( mpaeDto );

			mpaeDto.setMpaNo( this.mailProAppDao.getCurrvalMpaNoCdSeq() );
			mpaeDto.setNewFlg( false );

		// 更新
		} else {

			mpaeDto.setUpdUser( huDto.getHaUserId() );
			if( true == GrStr.isBlank( mpaeDto.getSmtpAccount() ) ) {
				mpaeDto.setSmtpAccount( null );
			}
			if( true == GrStr.isBlank( mpaeDto.getSmtpPassword() ) ) {
				mpaeDto.setSmtpPassword( null );
			}
			if( false == mpaeDto.isSaveRecMail()
					|| false == mpaeDto.isMpaTermDeleteFlg() ) {
				mpaeDto.setMpaTermDeleteDays( null );
			}

			if( true == GrStr.isBlank( mpaeDto.getSmtpPort() ) ) {
//				mpaeDto.setSmtpPort( null );
				mpaeDto.setSmtpPort( "25" );
			}
			if( true == GrStr.isBlank( mpaeDto.getPop3Port() ) ) {
//				mpaeDto.setPop3Port( null );
				mpaeDto.setPop3Port( "110" );
			}

			this.mailProAppDao.update( mpaeDto );
		}
	}

	/**
	 * メール状況登録・更新
	 * @param mpsRowList
	 */
	private void settingMps
	( final List<MailProStatRowDto> mpsRowList, final HansokuUserDto huDto, final Integer mpaNo ) {

		for( MailProStatRowDto mpsRowDto : mpsRowList ) {

			for( MailProStatDto mpsDto : mpsRowDto.getMpsColItems() ) {

				// 新規
				if( true == mpsDto.isNewFlg() ) {

					mpsDto.setCompanyCd( huDto.getCompanyCd() );
					mpsDto.setMpaNo( mpaNo );
					mpsDto.setRegUser( huDto.getHaUserId() );
					mpsDto.setRegDate( GrDate.getSysTimestamp() );
					mpsDto.setUpdUser( huDto.getHaUserId() );
					mpsDto.setTimestamp( GrDate.getSysTimestamp() );

					this.mailProStatDao.insert( mpsDto );

				// 更新
				} else {

					mpsDto.setUpdUser( huDto.getHaUserId() );

					this.mailProStatDao.update( mpsDto );
				}
			}
		}
	}

	/**
	 * メールフォルダ登録・更新
	 * @param mpfList
	 */
	private void settingMpf
	( final List<MailProFolderRowDto> mpfList, final HansokuUserDto huDto, final Integer mpaNo )
	throws IOException {

		for( MailProFolderRowDto mpfRowDto : mpfList ) {

			for( MailProFolderDto mpfDto : mpfRowDto.getMpfColItems() ) {

				// 新規
				if( true == mpfDto.isNewFlg() ) {

					mpfDto.setCompanyCd( huDto.getCompanyCd() );
					mpfDto.setMpaNo( mpaNo );
					mpfDto.setMpfStorageRecvName( HmConst.RECV_MAIL_FOLDER_NAME );
					mpfDto.setMpfStorageRecvCnt( 0 );
					mpfDto.setMpfStorageSendName( HmConst.SEND_MAIL_FOLDER_NAME );
					mpfDto.setMpfStorageSendCnt( 0 );
					mpfDto.setRegUser( huDto.getHaUserId() );
					mpfDto.setRegDate( GrDate.getSysTimestamp() );
					mpfDto.setUpdUser( huDto.getHaUserId() );
					mpfDto.setTimestamp( GrDate.getSysTimestamp() );

					this.mailProFolderDao.insert( mpfDto );

					mpfDto.setMpfNo( this.mailProFolderDao.getCurrvalMpfNoCdSeq() );

					// 途中で例外が発生した場合、
					// 新規作成したメールフォルダを削除するため、リストに保持する。
					if( null == this.newMpfList ) {
						this.newMpfList = new ArrayList<MailProFolderDto>();
					}
					this.newMpfList.add( mpfDto );

					// フォルダ作成
					this.makeMpfFolder( mpfDto );

				// 更新
				} else {

					mpfDto.setUpdUser( huDto.getHaUserId() );

					this.mailProFolderDao.update( mpfDto );
				}
			}
		}
	}

	/**
	 * メールフォルダ作成
	 *
	 */
	private void makeMpfFolder( final MailProFolderDto mpfDto )
	throws IOException {

		// メールフォルダ
		String mpfDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			mpfDto.getCompanyCd() +
			File.separator +
			HmConst.MAIL_FOLDER_NAME +
			File.separator +
			mpfDto.getMpaNo() +
			File.separator +
			mpfDto.getMpfNo();

		// フォルダ作成
		GrFile.makeDirectory( mpfDir );
	}

	/**
	 * メールフォルダ削除
	 *
	 */
	private void delMpfFolder( final MailProFolderDto mpfDto )
	throws IOException {

		// メールフォルダ
		String mpfDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			mpfDto.getCompanyCd() +
			File.separator +
			HmConst.MAIL_FOLDER_NAME +
			File.separator +
			mpfDto.getMpaNo() +
			File.separator +
			mpfDto.getMpfNo();

		// フォルダ削除
		GrFile.del( mpfDir );
	}

	/**
	 * アプリに対するユーザ権限登録・更新
	 */
	private void settingMpau
	( final List<HansokuUserRowDto> haUserRowList, final HansokuUserDto loginUserDto, final Integer mpaNo ) {

		for( HansokuUserRowDto haUserRowDto : haUserRowList ) {

			for( HansokuUserDto haUserDto : haUserRowDto.getHaUserColItems() ) {

				MpaUserDto mpaUserDto =
					this.mpaUserDao.selectById( loginUserDto.getCompanyCd(), mpaNo, haUserDto.getHaUserId() );

				if( false == haUserDto.isUserSelected() ) {

					// チェックされていない場合は削除する。
					if( null != mpaUserDto ) {
						this.mpaUserDao.delete( mpaUserDto );
					}

				} else {

					if( null == mpaUserDto ) {

						int maxDispOrder =
							this.mpaUserDao.selectMaxDispOrder( loginUserDto.getCompanyCd(), haUserDto.getHaUserId() );

						// 新規登録
						MpaUserDto insMpaUserDto = new MpaUserDto();
						insMpaUserDto.setCompanyCd( loginUserDto.getCompanyCd() );
						insMpaUserDto.setMpaNo( mpaNo );
						insMpaUserDto.setHaUserId( haUserDto.getHaUserId() );
						insMpaUserDto.setDispOrder( maxDispOrder + 1 );
						insMpaUserDto.setRegUser( loginUserDto.getHaUserId() );
						insMpaUserDto.setRegDate( GrDate.getSysTimestamp() );
						insMpaUserDto.setUpdUser( loginUserDto.getHaUserId() );
						insMpaUserDto.setTimestamp( GrDate.getSysTimestamp() );

						this.mpaUserDao.insert( insMpaUserDto );

					} else {
						// 既に存在する場合は何もしない。
					}
				}
			}
		}
	}

	/**
	 * 入力値の重複チェック
	 * @param mpaeList
	 * @param mpaMailAddress
	 * @param mpaName
	 * @param selectedIdx
	 */
	public void validateInputData
	( final Integer companyCd, final List<MailProAppExpDto> mpaeList, final String mpaMailAddress, final String mpaName, final int selectedIdx ) {

		int i = 0;
		for( MailProAppExpDto mpaeDto : mpaeList ) {

			if( i != selectedIdx ) {

				// メールアドレスの重複チェック
				if( mpaeDto.getMpaMailAddress().equals( mpaMailAddress ) ) {
					Object[] args = { mpaeDto.getMpaName(), mpaeDto.getMpaMailAddress() };
					throw new SRuntimeException( "Wapp1201", args );
				}

				// メールアプリ名称の重複チェック
				if( mpaeDto.getMpaName().equals( mpaName ) ) {
					throw new SRuntimeException( "Wapp1202" );
				}
			}

			// メールアドレスの重複チェック(他会社のアカウントとの比較)
			int cnt = this.mailProAppDao.selectByAddress( companyCd, mpaMailAddress );
			if( 0 < cnt ) {
				Object[] args = { mpaMailAddress };
				throw new SRuntimeException( "Iapp1203", args );
			}

			i++;
		}
	}

	/**
	 * 汎用マスタのリストを取得
	 * @return
	 */
	public List<HanyouMastDto> getHmList( final String hanyouCd ) {

		return this.hanyouMastDao.selectByHanyouCd( hanyouCd );
	}

	/**
	 * メールアカウント有効性チェック
	 * @throws MessagingException
	 * @throws IOException
	 */
	public void validateMailApp( MailProAppExpDto mpaeDto )
	throws MessagingException, IOException {

		if( false == mpaeDto.isSmtpsFlg() ) {
			// SMTP
			this.validateMailAppSmtp( mpaeDto );

		} else {
			// SMTPS
			this.validateMailAppSmtpS( mpaeDto );
		}

		if( false == mpaeDto.isPop3sFlg() ) {
			// POP3
			this.validateMailAppPop3( mpaeDto );

		} else {
			// POP3S
			this.validateMailAppPop3S( mpaeDto );
		}
	}

	/**
	 * メールアカウント有効性チェック (SMTP)
	 * @throws MessagingException
	 * @throws IOException
	 */
	public void validateMailAppSmtp( MailProAppExpDto mpaeDto )
	throws IOException {

//		// 現在のシステムプロパティを決定
//		Properties props = System.getProperties();
//
//		// SMTPサーバーのアドレスを指定
//		props.setProperty( "mail.smtp.host", mpaeDto.getSmtpServer() );
//		// SMTPポート
//		props.setProperty( "mail.smtp.port" , GrStr.isBlank( mpaeDto.getSmtpPort() ) == true ? SMTP_PORT_DEFAULT : mpaeDto.getSmtpPort() );
//		// デバッグの有無
//		props.setProperty( "mail.debug", "false" );
//		// 認証を行うかどうか
//		props.setProperty( "mail.smtp.auth", mpaeDto.isSmtpAuth() == false ? "false" : "true" );
//		// MAILコマンドのパラメタ(envelope-from)に使われるアドレス。JavaMail 1.1.2以前は"mail.smtp.user"。
//		props.setProperty( "mail.smtp.from", mpaeDto.getMpaMailAddress() );
//		// セッションオブジェクトの取得
//		Session session;
//		if( true == mpaeDto.isSmtpAuth() ) {
//		    session = Session.getInstance(
//		    		props,
//		    		new GrAuthentication( mpaeDto.getSmtpAccount(), mpaeDto.getSmtpPassword() ) );
//		} else {
//			session = Session.getDefaultInstance( props, null );
//		}
//
//		props = null;
//        session = null;
	}

	/**
	 * メールアカウント有効性チェック (POP3)
	 * @throws MessagingException
	 * @throws IOException
	 */
	public void validateMailAppPop3( MailProAppExpDto mpaeDto )
	throws MessagingException, IOException {

		// パラメータ設定
		// 11/02/08 Systemプロパティを書き換えると、
		// 複数のアカウントを処理するJVMではメールの設定が上書きされる為、newするよう修正。
//		Properties props = System.getProperties();
		Properties props = new Properties( System.getProperties() );
		props.setProperty( "mail.pop3.socketFactory.class", "" );
		props.setProperty( "mail.pop3.socketFactory.fallback", "" );
		props.setProperty( "mail.pop3.host", mpaeDto.getPop3Server() );						// POP3ホスト
		props.setProperty( "mail.pop3.port", mpaeDto.getPop3Port() );						// POP3ポート
		props.setProperty( "mail.pop3.connectiontimeout", this.hmCommonLogic.getStrParam( null, null, "pop3.connection.timeout" ) );	// POP3コネクションタイムアウト
        props.setProperty( "mail.pop3.timeout", this.hmCommonLogic.getStrParam( null, null, "pop3.timeout" ) );	// POP3タイムアウト
        props.setProperty( "mail.debug", "false" );											// デバッグ設定

        // セッション取得
        Session session = Session.getInstance(
        		props,
        		new GrAuthentication( mpaeDto.getMpaAccount(), mpaeDto.getMpaPassword() ) );

        Store store = null;
        try {
        	// ストア取得
        	try {
    			store = session.getStore( "pop3" );

        	} catch( NoSuchProviderException e ) {
                throw e;
            }

        	// サーバ接続
            try {
                store.connect();
            } catch( AuthenticationFailedException e ) {
            	Object[] args = { mpaeDto.getMpaName() };
				throw new SRuntimeException( "Iapp1204", args );
            } catch( MessagingException e ) {
            	Object[] args = { mpaeDto.getMpaName() };
				throw new SRuntimeException( "Iapp1204", args );
            }

		} finally {
        	// ストアのクローズ
            if( null != store ) {
                try {
                    store.close();
//                    props.clear();
                    store = null;
                    props = null;
                    session = null;
                } catch( MessagingException e ) {
                	store = null;
                	props = null;
                	session = null;
                    throw e;
                }
            }
        }
	}

	/**
	 * メールアカウント有効性チェック (SMTPS)
	 * @throws MessagingException
	 * @throws IOException
	 */
	public void validateMailAppSmtpS( MailProAppExpDto mpaeDto )
	throws MessagingException, IOException {


//		// パラメータ設定
//		Properties props = System.getProperties();
//		props.setProperty( "mail.smtp.host", mpaeDto.getSmtpServer() );						// SMTPホスト
//		props.setProperty( "mail.smtp.port", mpaeDto.getSmtpPort() );						// SMTPポート
//		props.setProperty( "mail.pop3.host", mpaeDto.getPop3Server() );						// POP3ホスト
//		props.setProperty( "mail.pop3.port", mpaeDto.getPop3Port() );						// POP3ポート
//		props.setProperty( "mail.pop3.connectiontimeout", this.hmCommonLogic.getStrParam( null, null, "pop3.connection.timeout" ) );	// POP3コネクションタイムアウト
//        props.setProperty( "mail.pop3.timeout", this.hmCommonLogic.getStrParam( null, null, "pop3.timeout" ) );	// POP3タイムアウト
//        props.setProperty( "mail.smtp.auth", "true" );		 								// SMTP認証（reply時に必要）
//        props.setProperty( "mail.debug", "false" );											// デバッグ設定
//
//    	// 正しくはこちら
////    	props.setProperty("mail.pop3.socketFactory.class","javax.net.ssl.SSLSocketFactory");
//    	// 証明書を無視するダミークラスをセット
////        props.setProperty("mail.pop3s.socketFactory.class","net.nippontele.crane.mail.DummySSLSocketFactory");
//        if( true == "995".equals( mpaeDto.getPop3Port() ) ) {
//	        props.setProperty("mail.pop3.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
//	        props.setProperty("mail.pop3.socketFactory.fallback", "false");
//	//        props.setProperty("mail.pop3.socketFactory.port", "995");
//	        props.setProperty("mail.pop3.socketFactory.port", mpaeDto.getPop3Port());
//        }
//
////        String protocol = "995".equals( mpaeDto.getPop3Port() ) == true ? "pop3s" : "pop3" ;
////        URLName urln = new URLName( protocol, mpaeDto.getPop3Server(), Integer.parseInt( mpaeDto.getSmtpPort() ), null, mpaeDto.getMpaAccount(), mpaeDto.getMpaPassword() );
//
//        // セッション取得
//        Session session = Session.getInstance(
//        		props,
//        		new GrAuthentication( mpaeDto.getMpaAccount(), mpaeDto.getMpaPassword() ) );
//
//        Store store = null;
//        try {
//        	// ストア取得
//        	try {
//        		if( false == "995".equals( mpaeDto.getPop3Port() ) ) {
//        			store = session.getStore( "pop3" );
//        		} else {
//        			store = session.getStore( "pop3s" );
//        		}
////        		store = session.getStore( urln );
//
//        	} catch( NoSuchProviderException e ) {
//                throw e;
//            }
//
//        	// サーバ接続
//            try {
//                store.connect();
//            } catch( AuthenticationFailedException e ) {
//            	Object[] args = { mpaeDto.getMpaName() };
//				throw new SRuntimeException( "Iapp1204", args );
//            } catch( MessagingException e ) {
//            	Object[] args = { mpaeDto.getMpaName() };
//				throw new SRuntimeException( "Iapp1204", args );
//            }
//
//		} finally {
//        	// ストアのクローズ
//            if( null != store ) {
//                try {
//                    store.close();
//                    props.clear();
//                    store = null;
//                    props = null;
//                    session = null;
//                } catch( MessagingException e ) {
//                	store = null;
//                	props = null;
//                	session = null;
//                    throw e;
//                }
//            }
//        }
	}

	/**
	 * メールアカウント有効性チェック (POP3S)
	 * @throws MessagingException
	 * @throws IOException
	 */
	public void validateMailAppPop3S( MailProAppExpDto mpaeDto )
	throws MessagingException, IOException {

		Security.addProvider(new com.sun.net.ssl.internal.ssl.Provider());
		final String SSL_FACTORY = "javax.net.ssl.SSLSocketFactory";
//		final String SSL_FACTORY = "jp.co.groony.util.GrSSLSocketFactory";

		/* Get a Properties object */
		// 11/02/08 Systemプロパティを書き換えると、
		// 複数のアカウントを処理するJVMではメールの設定が上書きされる為、newするよう修正。
//		Properties props = System.getProperties();
		Properties props = new Properties( System.getProperties() );
		props.setProperty( "mail.pop3.socketFactory.class", SSL_FACTORY);
		props.setProperty( "mail.pop3.socketFactory.fallback", "false" );
		props.setProperty( "mail.pop3.host", mpaeDto.getPop3Server() );
		props.setProperty( "mail.pop3.port", mpaeDto.getPop3Port() );
		props.setProperty( "mail.pop3.socketFactory.port", mpaeDto.getPop3Port() );
		props.setProperty( "mail.pop3.connectiontimeout", this.hmCommonLogic.getStrParam( null, null, "pop3.connection.timeout" ) );	// POP3コネクションタイムアウト
	    props.setProperty( "mail.pop3.timeout", this.hmCommonLogic.getStrParam( null, null, "pop3.timeout" ) );	// POP3タイムアウト
	    props.setProperty( "mail.debug", "false" );											// デバッグ設定
//	    props.setProperty("mail.smtp.starttls.enable", "true");

		Session session = Session.getInstance(
        		props,
        		new GrAuthentication( mpaeDto.getMpaAccount(), mpaeDto.getMpaPassword() ) );

		Store store = null;
        try {
        	// ストア取得
        	try {
        		store = session.getStore( "pop3s" );
        	} catch( NoSuchProviderException e ) {
                throw e;
            }

        	// サーバ接続
            try {
                store.connect( mpaeDto.getPop3Server(), Integer.parseInt( mpaeDto.getPop3Port() ), mpaeDto.getMpaAccount(), mpaeDto.getMpaPassword() );
            } catch( AuthenticationFailedException e ) {
            	Object[] args = { mpaeDto.getMpaName() };
				throw new SRuntimeException( "Iapp1204", args );
            } catch( MessagingException e ) {
            	Object[] args = { mpaeDto.getMpaName() };
				throw new SRuntimeException( "Iapp1204", args );
            }

		} finally {
        	// ストアのクローズ
            if( null != store ) {
                try {
                    store.close();
//                    props.clear();
                    store = null;
                    props = null;
                    session = null;
                } catch( MessagingException e ) {
                	store = null;
                	props = null;
                	session = null;
                    throw e;
                }
            }
        }
	}

	/**
	 * 現在使用しているメールボックスの容量取得
	 * @return
	 */
	public String getMailBoxUsedSize( final Integer companyCd ) {

		final CompanyDto companyDto =
			this.companyDao.selectById( companyCd );

		if( null == companyDto ) {
			return "0B";
		}

		final BigDecimal mailBoxsizeBd = companyDto.getCoMailBoxUsedSize();

		if( null == mailBoxsizeBd ) {
			return "0B";
		}

		long mailBoxsizeLong = mailBoxsizeBd.longValue();
		String retStr = "0B";

		if( 1099511627776L <= mailBoxsizeLong ) {
			// T
			BigDecimal result = mailBoxsizeBd.divide( BigDecimal.valueOf( 1024L ), BigDecimal.ROUND_UP );
			result = result.divide( BigDecimal.valueOf( 1024L ), BigDecimal.ROUND_UP );
			result = result.divide( BigDecimal.valueOf( 1024L ), BigDecimal.ROUND_UP );
			result = result.divide( BigDecimal.valueOf( 1024L ), 1, BigDecimal.ROUND_UP );
			retStr = String.valueOf( result ) + "TB";
		} else if( 1073741824L <= mailBoxsizeLong ) {
			// G
			BigDecimal result = mailBoxsizeBd.divide( BigDecimal.valueOf( 1024L ), BigDecimal.ROUND_UP );
			result = result.divide( BigDecimal.valueOf( 1024L ), BigDecimal.ROUND_UP );
			result = result.divide( BigDecimal.valueOf( 1024L ), 1, BigDecimal.ROUND_UP );
			retStr = String.valueOf( result ) + "GB";
		} else if( 1048576L <= mailBoxsizeLong ) {
			// M
			BigDecimal result = mailBoxsizeBd.divide( BigDecimal.valueOf( 1024L ), BigDecimal.ROUND_UP );
			result = result.divide( BigDecimal.valueOf( 1024L ), 1, BigDecimal.ROUND_UP );
			retStr = String.valueOf( result ) + "MB";
		} else if( 1024L <= mailBoxsizeLong ) {
			// K
			BigDecimal result = mailBoxsizeBd.divide( BigDecimal.valueOf( 1024L ), 1, BigDecimal.ROUND_UP );
			retStr = String.valueOf( result ) + "KB";
		} else {
			retStr = String.valueOf( mailBoxsizeLong ) + "KB";
		}

		return retStr;
	}
}
