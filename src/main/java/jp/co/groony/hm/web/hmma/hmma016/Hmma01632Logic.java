/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.MailProDivideConditionDao;
import jp.co.groony.hm.dto.MailProDivideConditionDto;
import jp.co.groony.hm.dto.MailProDivideDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;



/**
 * ジョイントメール振分の設定画面
 * @author ootsubo
 *
 */
public class Hmma01632Logic extends Hmma016Logic {
	
	/**
	 * ジョイントメール振分条件テーブルDAO
	 */
	public MailProDivideConditionDao mailProDivideConditionDao; 
	
	/**
	 * ジョイントメール設定画面から振分条件リストを受け取る
	 * @return
	 */
	public List<MailProDivideDto> getMpdList( final Integer companyCd, final Integer mpaNo ) {
		
		List<MailProDivideDto> mpdList = this.mailProDivideDao.selectByCompanyCdMpaNo( companyCd, mpaNo );
		
		for( MailProDivideDto mpdDto : mpdList ) {
			
			List<MailProDivideConditionDto> mpdcList = 
				this.mailProDivideConditionDao.selectOnMpd(
						mpdDto.getCompanyCd(), mpdDto.getMpaNo(), mpdDto.getMpdNo() );
			
			mpdDto.setMpdcList( mpdcList );
		}

		return mpdList;
	}
	
	/**
	 * 入力値の重複チェック
	 * @param mpdList
	 * @param mpdName
	 * @param selectedIdx
	 */
	public void validateInputData
	( final List<MailProDivideDto> mpdList, final String mpdName, final String mpfDivide, 
			final List<MailProDivideConditionExpDto> mpdceList, final Integer selectedIdx ) {
		
		if( true == GrStr.isBlank( mpdName ) ) {
			throw new SRuntimeException( "Wapp1209" );
		}
		
		if( null == mpfDivide ) {
			throw new SRuntimeException( "Eapp1202" );
		}
		
		int i = 0;
		for( MailProDivideConditionExpDto mpdceDto : mpdceList ) {
			
			// 編集しているリスト内でのチェック
			int j = 0;
			for( MailProDivideConditionExpDto mpdceDto2 : mpdceList ) {
				if( i != j ) {
					// 条件区分がメールグループ以外の場合
					if( false == HmConst.MPD_COND_MAIL_GROUP.equals( mpdceDto.getMpdItem() ) ) {
						
						if( true == GrStr.isBlank( mpdceDto.getMpdText() ) ) {
							throw new SRuntimeException( "Eapp1201" );
						} else if( true == mpdceDto.getMpdItem().equals( mpdceDto2.getMpdItem() ) 
								&& true == mpdceDto.getMpdText().equals( mpdceDto2.getMpdText() ) ) {
							throw new SRuntimeException( "Wapp1207" );
						} 
					} else if( true == HmConst.MPD_COND_MAIL_GROUP.equals( mpdceDto.getMpdItem() )
							&& true == mpdceDto.getMailGrpCd().equals( mpdceDto2.getMailGrpCd() ) ) {
						throw new SRuntimeException( "Wapp1207" );
					}
				}
				j++;
			}
			
			// 既に追加されているリストとの比較
			int k = 0;
			for( MailProDivideDto mpdDto : mpdList ) {
				
				if( null == selectedIdx || k != selectedIdx ) {
					
					// 振分名称の重複チェック
					if( mpdDto.getMpdName().equals( mpdName ) ) {
						throw new SRuntimeException( "Wapp1206" );
					}
				}
				
				for( MailProDivideConditionDto mpdceDto3 : mpdDto.getMpdcList() ) {
					if( null == selectedIdx || k != selectedIdx ) {
						// 条件区分がメールグループ以外の場合
						if( false == HmConst.MPD_COND_MAIL_GROUP.equals( mpdceDto.getMpdItem() ) ) {
							
							if( true == GrStr.isBlank( mpdceDto.getMpdText() ) ) {
								throw new SRuntimeException( "Eapp1201" );
							} else if( true == mpdceDto.getMpdItem().equals( mpdceDto3.getMpdItem() ) 
									&& true == mpdceDto.getMpdText().equals( mpdceDto3.getMpdText() ) ) {
								Object[] args = { mpdDto.getMpdName() };
								throw new SRuntimeException( "Wapp1208", args );
							}
						} else if( true == HmConst.MPD_COND_MAIL_GROUP.equals( mpdceDto.getMpdItem() )
								&& true == mpdceDto.getMailGrpCd().equals( mpdceDto3.getMailGrpCd() ) ) {
							Object[] args = { mpdDto.getMpdName() };
							throw new SRuntimeException( "Wapp1208", args );
						}
					}
				}
				k++;
			}
			i++;
		}
	}
	
	/**
	 * 振分ルール登録
	 *
	 */
	public void insertMpd( final MailProDivideDto mpdDto ) {
		
		this.mailProDivideDao.insert( mpdDto );
		
		mpdDto.setMpdNo( this.mailProDivideDao.getCurrvalMpdNoCdSeq() );
		mpdDto.setNewFlg( false );
		
		// 振分条件の登録・更新
		this.settingMpdc( mpdDto, mpdDto.getCompanyCd(), mpdDto.getRegUser(), mpdDto.getMpdNo() );
	}
	
	/**
	 * 振分ルール更新
	 *
	 */
	public int updateMpd( final MailProDivideDto mpdDto ) {
		
		int cnt = this.mailProDivideDao.update( mpdDto );
		
		// 振分条件の登録・更新
		this.settingMpdc( mpdDto, mpdDto.getCompanyCd(), mpdDto.getRegUser(), mpdDto.getMpdNo() );
		
		return cnt;
	}
	
	/**
	 * 振分ルール削除
	 * @param mpsDto
	 * @return
	 */
	public int deleteMpd( final MailProDivideDto mpdDto ) {
		
		return this.mailProDivideDao.delete( mpdDto );
	}
	
	/**
	 * 振分条件登録
	 *
	 */
	public void insertMpdc( final MailProDivideConditionDto mpdcDto ) {
		
		this.mailProDivideConditionDao.insert( mpdcDto );
	}
	
	/**
	 * 振分条件更新
	 *
	 */
	public int updateMpdc( final MailProDivideConditionDto mpdcDto ) {
		
		return this.mailProDivideConditionDao.update( mpdcDto );
	}
	
	/**
	 * 振分条件削除
	 * @param mpsDto
	 * @return
	 */
	public int deleteMpdc( final MailProDivideConditionDto mpdcDto ) {
		
		return this.mailProDivideConditionDao.delete( mpdcDto );
	}
	
	/**
	 * メール振分条件登録・更新
	 */
	private void settingMpdc
	( final MailProDivideDto mpdDto, final Integer companyCd, final String haUserId, final Integer currMpdNo ) {
		
		for( MailProDivideConditionDto mpdcDto : mpdDto.getMpdcList() ) {
			
			// 新規
			if( true == mpdcDto.isNewFlg() ) {
				
				mpdcDto.setCompanyCd( companyCd );
				mpdcDto.setMpaNo( mpdDto.getMpaNo() );
				mpdcDto.setMpdNo( currMpdNo );
				if( false == HmConst.MPD_COND_MAIL_GROUP.equals( mpdcDto.getMpdItem() ) ) {
					mpdcDto.setMailGrpCd( null );
				} else if( true == HmConst.MPD_COND_MAIL_GROUP.equals( mpdcDto.getMpdItem() ) ) {
					mpdcDto.setMpdText( null );
				}
				mpdcDto.setRegUser( haUserId );
				mpdcDto.setRegDate( GrDate.getSysTimestamp() );
				mpdcDto.setUpdUser( haUserId );
				mpdcDto.setTimestamp( GrDate.getSysTimestamp() );
				
				this.mailProDivideConditionDao.insert( mpdcDto );
				
			// 更新
			} else {
				
				if( false == HmConst.MPD_COND_MAIL_GROUP.equals( mpdcDto.getMpdItem() ) ) {
					mpdcDto.setMailGrpCd( null );
				} else if( true == HmConst.MPD_COND_MAIL_GROUP.equals( mpdcDto.getMpdItem() ) ) {
					mpdcDto.setMpdText( null );
				}
				mpdcDto.setUpdUser( haUserId );
				
				this.mailProDivideConditionDao.update( mpdcDto );
			}
		}
	}
}
