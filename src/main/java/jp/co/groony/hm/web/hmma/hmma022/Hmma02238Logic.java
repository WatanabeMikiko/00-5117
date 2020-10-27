/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.AfterFollowMailDao;
import jp.co.groony.hm.dao.AfterFollowMailSendDao;
import jp.co.groony.hm.dao.AfterFollowMailTemplateDao;
import jp.co.groony.hm.dao.MailSenderDao;
import jp.co.groony.hm.dto.AfterFollowMailDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.MailSenderDto;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;
import jp.co.groony.util.GrDate;

/**
 * アフターフォロー分析
 * 送信内容の確認
 * 
 * @author kakuta
 *
 */
public class Hmma02238Logic extends Hmma022Logic {
	
	/**
	 * アフターフォローメール送信タスク機能ID
	 */
	public static final String DTASK_AFM_FID = "hmma02252";
	
	/**
	 * アフターフォローメールDAO
	 */
	public AfterFollowMailDao afterFollowMailDao;
	
	/**
	 * アフターフォローメール送信リストDAO
	 */
	public AfterFollowMailSendDao afterFollowMailSendDao;

	/**
	 * アフターフォローメールテンプレートDAO
	 */
	public AfterFollowMailTemplateDao afterFollowMailTemplateDao;

	/**
	 * アフターフォローメール送信元履歴DAO
	 */
	public MailSenderDao mailSenderDao;	

	/**
	 * ダイナミックタスク制御用共通ロジック（API）
	 */
	public transient HmDynamicTaskLogic hmDynamicTaskLogic;

	/**
	 * INSERTデータのアフターフォローメール番号
	 */
	private Integer insAfmNo;
	
	/**
	 * アフターフォローメール新規登録
	 * @param  ページクラス
	 * @return 登録件数
	 */
	public int doInsert(final Hmma02238Page page) {
		
		int cnt = 0;	//登録結果件数

		//画面情報をテーブルDTOにセット
		final AfterFollowMailDto dto = setTableDto(page);
		
		//アフターフォローメール登録
		cnt = this.afterFollowMailDao.insert(dto);

		//INSERTデータのアフターフォローメール番号をメンバに設定
		this.insAfmNo = new Integer(this.afterFollowMailDao.getCurrvalAfmNoSeq());

		//アフターフォローメール送信リスト登録
		cnt = this.afterFollowMailSendDao.insertTempData(
				dto.getCompanyCd(), this.insAfmNo, page.request.getRequestedSessionId(), 
				page.getHansokuUserDto().getHaUserId());

		//アフターフォロー分析で選択した顧客をクリア
		this.afterFollowMailSendTempDao.deleteAllSelect(page.request.getRequestedSessionId());

		return cnt;
	}

	/**
	 * 画面情報をテーブルDTOに設定
	 * @param  ページクラス
	 * @return 登録件数
	 */
	private AfterFollowMailDto setTableDto(final Hmma02238Page page) {
		
		AfterFollowMailDto afmDto = new AfterFollowMailDto();
		
		//データ設定
		afmDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		afmDto.setTenpoGroupNo(Integer.valueOf(page.schTenpoGroup));
		afmDto.setAfmTitle(page.afmTitle);
		afmDto.setAfmText(page.afmText);
		afmDto.setAfmSign(page.afmSign);
		afmDto.setAfmFromMadd(page.afmFromMadd);
		afmDto.setAfmFromName(page.afmFromName);
		afmDto.setAfmTextFormat(page.afmTextFormat);
		afmDto.setRegUser(page.getHansokuUserDto().getHaUserId());
		afmDto.setRegDate(GrDate.getSysTimestamp());
		afmDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		afmDto.setTimestamp(GrDate.getSysTimestamp());
		
		if(null != page.attachFileNameItems && page.attachFileNameItems.size() > 0) afmDto.setAfmFileFlag(true);
		
		return afmDto;
	}

	/**
	 * 本文と署名を更新
	 * @param afmNo   アフターフォローメール番号
	 * @param afmText 本文
	 * @param afmSign 署名
	 * @throws IOException 
	 */
	public void updateAfterFollowMail(final Integer afmNo, String afmText, String afmSign) throws IOException{
		
		this.afterFollowMailDao.updateTextAndSign(afmNo, afmText, afmSign);
	}

	/**
	 * 送信元アドレス保存
	 * @param msMailAddress 
	 * @param msSenderName  
	 * @param huDto         販売促進ユーザDTO
	 * @return
	 */
	public void insertAfterFollowMailSender(String msMailAddress, String msSenderName, HansokuUserDto huDto){
		//送信元アドレスを履歴テーブルに保存する
		//入力項目と一致するデータがなければ登録
		List<MailSenderDto> senderList = 
			mailSenderDao.selectByAddressAndName(huDto.getCompanyCd(), msMailAddress, msSenderName);
		if (senderList == null || senderList.size() == 0) {
			MailSenderDto afmDto = new MailSenderDto();
			afmDto.setCompanyCd(huDto.getCompanyCd());
			afmDto.setMsMailAddress(msMailAddress);
			afmDto.setMsSenderName(msSenderName);
			afmDto.setRegDate(GrDate.getSysTimestamp());
			afmDto.setRegUser(huDto.getHaUserId());
			afmDto.setTimestamp(GrDate.getSysTimestamp());
			afmDto.setUpdUser(huDto.getHaUserId());
			mailSenderDao.insert(afmDto);
		}
	}

	/**
	 * 配信タスクの登録
	 * @throws IOException 
	 */
	public void registSendAfterFollowMail(final Integer insAfmNo, final HansokuUserDto huDto) throws IOException{

		//配信タスクの登録
		List<String> dtParamList = new ArrayList<String>();
		dtParamList.add(insAfmNo.toString());	//配信メルマガ番号
		dtParamList.add(huDto.getCompanyCd().toString());	//会社コード
		Integer dtaskId = null;	//タスクID
		//即時起動
		dtaskId = this.hmDynamicTaskLogic.registNonDelayDTask(
						DTASK_AFM_FID, huDto.getCompanyCd(),
						null, dtParamList, huDto.getHaUserId());
		//配信メルマガTBLにダイナミックタスクIDを登録
		this.afterFollowMailDao.updateDtaskId(huDto.getCompanyCd(), insAfmNo, dtaskId, huDto.getHaUserId());
	}

	/**
	 * INSERTデータのアフターフォローメール番号を取得
	 * @return insAfmNo
	 */
	public Integer getInsAfmNo() {
		return insAfmNo;
	}
}
