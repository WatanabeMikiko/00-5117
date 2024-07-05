/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.KoAtoneceTmpIndividualDao;
import jp.co.groony.hm.dao.KokyakuSKey;
import jp.co.groony.hm.dto.KoAtoneceTmpIndividualDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.util.GrDate;

import org.apache.log4j.Logger;
import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * 顧客一覧画面
 * @author matuda
 *
 */
public class Hmma01707Logic extends Hmma017Logic {

	/**
	 * logger
	 */
	private static Logger clog = Logger.getLogger(Hmma01707Logic.class);

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	public KoAtoneceTmpIndividualDao koAtoneceTmpIndividualDao;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 顧客管理グループデータ取得
	 */
	public KokyakuKanriGroupDto getKkgDto( Integer kokyakuGroupCode ){
		// 顧客管理グループ主キー検索
		return this.kokyakuKanriGroupDao.selectById(kokyakuGroupCode);

	}

	/**
	 * 更新対象テーブルに追加
	 * @param page
	 * @throws Exception
	 */
	public void addAjaxKokyakuAtonece(final Hmma01707Page page, String sessionId)throws Exception {
		if (sessionId == null) {
			return;
		}
		KoAtoneceTmpIndividualDto koaDto = this.koAtoneceTmpIndividualDao.selectById(page.selectedKokyakuCd, sessionId);
		if (koaDto == null) {
			if (page.blnTarget == true) {
				KoAtoneceTmpIndividualDto koaDto2 = new KoAtoneceTmpIndividualDto();
				koaDto2.setKokyakuCd(page.selectedKokyakuCd);
				koaDto2.setSessionId(sessionId);
				koaDto2.setRegUser(page.getHansokuUserDto().getHaUserId());
				koaDto2.setRegDate(GrDate.getSysTimestamp());
				koaDto2.setUpdUser(page.getHansokuUserDto().getHaUserId());
				koaDto2.setTimestamp(GrDate.getSysTimestamp());
				koAtoneceTmpIndividualDao.insert(koaDto2);
			}
		} else {
			if (page.blnTarget == true) {
				koaDto.setKokyakuCd(page.selectedKokyakuCd);
				koaDto.setSessionId(sessionId);
				koaDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
				koaDto.setTimestamp(GrDate.getSysTimestamp());
				koAtoneceTmpIndividualDao.update(koaDto);
			} else {
				koAtoneceTmpIndividualDao.delete(koaDto);
			}
		}
	}

	/**
	 * セッションIDで取得
	 * @param sessionId
	 * @return
	 */
	public List<KoAtoneceTmpIndividualDto> kTmpSelectBySessionId(String sessionId) {
		return this.koAtoneceTmpIndividualDao.selectBySessionId(sessionId);
	}

	/**
	 * セッションIDで削除
	 * @param sessionId
	 */
	public void initKokyakuAtonece(String sessionId) {
		this.koAtoneceTmpIndividualDao.deleteBySessionId(sessionId);
	}

	/**
	 * 検索条件から更新対象テーブルの初期レコード生成
	 * @param skey
	 * @param sortType
	 * @param dispCntFrom
	 * @param dispCnt
	 * @param sessionId
	 * @param userId
	 */
	public void makeKoAtOnece(KokyakuSKey skey, String sortType, String sessionId, String userId  ) {
		this.koAtoneceTmpIndividualDao.insertKokyakuList( skey, sortType, null, sessionId, userId);
	}


	/**
	 * 顧客一括登録（selectFlg=trueの顧客のみ）
	 */
//	public List<KokyakuDto> setting( final Hmma01707Page page ){
//		List<KokyakuDto> selKokyakuList = new ArrayList<KokyakuDto>();
//
//		//メルマガ購読顧客基本情報セット
//		MgIndividualDto mrbDto = new MgIndividualDto();
//		mrbDto.setMgNo( page.mgNo );									//メルマガ番号（読者グループ）
//		mrbDto.setRegUser( page.getHansokuUserDto().getHaUserId() );	//登録ユーザ
//		mrbDto.setRegDate( GrDate.getSysTimestamp() );					//登録日付
//		mrbDto.setUpdUser( page.getHansokuUserDto().getHaUserId() );	//更新ユーザ
//		mrbDto.setTimestamp( GrDate.getSysTimestamp() );				//更新日付
//
//		//顧客管理グループリンク登録基本情報セット
//		KokyakuKanriGroupLinkDto kkglDto = new KokyakuKanriGroupLinkDto();
//		kkglDto.setKokyakuGroupCode( page.kokyakuGroupCode );			//顧客グループコード
//		kkglDto.setRegUser( page.getHansokuUserDto().getHaUserId() );	//登録ユー
//		kkglDto.setRegDate( GrDate.getSysTimestamp() );					//登録日付
//		kkglDto.setUpdUser( page.getHansokuUserDto().getHaUserId() );	//更新ユーザ
//		kkglDto.setTimestamp( GrDate.getSysTimestamp() );				//更新日付
//
//		int cnt = 0;
//        for(KokyakuDto kyaDto : (List<KokyakuDto>) page.kokyakuItems){
//        	//選択顧客
//        	if(true == kyaDto.isSelectFlg()){
//
//        		//選択顧客の保持
//        		selKokyakuList.add(kyaDto.clone());
//
//        		//[顧客グループ]を設定
//        		if (page.setKokyakuGroupCodeFlg) {
//            		if(page.kokyakuGroupCode != null){
//                		try{
//                			//顧客管理グループリンク取得
//                			KokyakuKanriGroupLinkDto dto = this.kokyakuKanriGroupLinkDao.selectById( page.kokyakuGroupCode, kyaDto.getKokyakuCd());
//                			if( null == dto ){//データの存在が無い場合
//        	        			//顧客コードセット
//        	        			kkglDto.setKokyakuCd( kyaDto.getKokyakuCd() );
//        	        			//顧客管理グループリンク登録
//        	        			this.kokyakuKanriGroupLinkDao.insert(kkglDto);
//                			}
//                			cnt++;
//                		}catch (NotSingleRowUpdatedRuntimeException e){
//        	    			List<Object> olist = new ArrayList<Object>();
//        	    			olist.add( kyaDto.getKyaName() );
//        	    			throw new SRuntimeException("Eapp0001", olist.toArray());
//        	    		}
//
//            		} else {
//                		try{
//                			//顧客管理グループリンク削除
//                			cnt = cnt + this.kokyakuKanriGroupLinkDao.deleteById( page.kokyakuGroupCode, kyaDto.getKokyakuCd());
//                		}catch (NotSingleRowUpdatedRuntimeException e){
//        	    			List<Object> olist = new ArrayList<Object>();
//        	    			olist.add( kyaDto.getKyaName() );
//        	    			throw new SRuntimeException("Eapp0001", olist.toArray());
//        	    		}
//
//            		}
//        		}
//
//        		//[読者グループ]を設定
//        		if (page.setMgNoFlg) {
//        			if(page.mgNo != null){
//                		try{
//                			//メルマガ購読顧客取得
//                			MgIndividualDto dto = this.mgIndividualDao.selectById( page.getHansokuUserDto().getCompanyCd(), page.mgNo, kyaDto.getKokyakuCd());
//                			//2010/10/26 ikemoto 更新条件にメールアドレスの必須、メルマガ購読フラグも追加。メルマガ解約は一覧取得時の条件ではじかれるので、ここで考慮する必要なし
//                			//if( null == dto ){//データの存在が無い場合
//                			if( null == dto && !GrStr.isBlank(kyaDto.getKyaMailAddress()) && kyaDto.isMgFlg()){//データの存在が無い場合
//        	        			//会社コードセット
//        	        			mrbDto.setCompanyCd( kyaDto.getCompanyCd() );
//        	        			//顧客コードセット
//        	        			mrbDto.setKokyakuCd( kyaDto.getKokyakuCd() );
//        	        			//メルマガ購読顧客登録
//        	        			this.mgIndividualDao.insert(mrbDto);
//                			}
//                		}catch (NotSingleRowUpdatedRuntimeException e){
//        	    			List<Object> olist = new ArrayList<Object>();
//        	    			olist.add( kyaDto.getKyaName() );
//        	    			throw new SRuntimeException("Eapp0001", olist.toArray());
//        	    		}
//
//        			} else {
//                		try{
//                			//メルマガ購読顧客削除
//                			cnt = cnt + this.mgIndividualDao.deleteById( page.getHansokuUserDto().getCompanyCd(), page.mgNo, kyaDto.getKokyakuCd());
//                		}catch (NotSingleRowUpdatedRuntimeException e){
//        	    			List<Object> olist = new ArrayList<Object>();
//        	    			olist.add( kyaDto.getKyaName() );
//        	    			throw new SRuntimeException("Eapp0001", olist.toArray());
//        	    		}
//
//        			}
//        		}
//        		//[メルマガ配信の対象者とする]を設定
//        		if (page.setKyaMgFlg) {
//
//        			boolean mgFlg = false;
//        			if ("1".equals(page.kyaMgFlg)) {
//        				mgFlg = true;
//        			} else {
//        				mgFlg = false;
//        			}
//            		try{
//            			//メルマガ読者フラグ
//            			this.kokyakuDao.updateMgFlg( page.getHansokuUserDto().getCompanyCd(), kyaDto.getKokyakuCd(), mgFlg, page.getHansokuUserDto().getHaUserId());
//            			cnt++;
//            		}catch (NotSingleRowUpdatedRuntimeException e){
//    	    			List<Object> olist = new ArrayList<Object>();
//    	    			olist.add( kyaDto.getKyaName() );
//    	    			throw new SRuntimeException("Eapp0001", olist.toArray());
//    	    		}
//
//        		}
//        		//[アンケート通知の対象者とする]を設定
//        		if (page.setKyaEnqFlg) {
//        			boolean enqFlg = false;
//        			if ("1".equals(page.kyaEnqFlg)) {
//        				enqFlg = true;
//        			} else {
//        				enqFlg = false;
//        			}
//            		try{
//            			//メルマガ読者フラグ
//            			this.kokyakuDao.updateEnqFlg( page.getHansokuUserDto().getCompanyCd(), kyaDto.getKokyakuCd(), enqFlg, page.getHansokuUserDto().getHaUserId());
//            			cnt++;
//            		}catch (NotSingleRowUpdatedRuntimeException e){
//    	    			List<Object> olist = new ArrayList<Object>();
//    	    			olist.add( kyaDto.getKyaName() );
//    	    			throw new SRuntimeException("Eapp0001", olist.toArray());
//    	    		}
//
//        		}
//        		//[担当者]を設定
//        		if (page.setKyaTantouCdFlg) {
//            		try{
//            			//担当者コード取得
//            			cnt = cnt + this.kokyakuDao.updateKyaTantouCd(page.getHansokuUserDto().getCompanyCd(), kyaDto.getKokyakuCd(), page.kyaTantouCd, page.getHansokuUserDto().getHaUserId());
//            		}catch (NotSingleRowUpdatedRuntimeException e){
//    	    			List<Object> olist = new ArrayList<Object>();
//    	    			olist.add( kyaDto.getKyaName() );
//    	    			throw new SRuntimeException("Eapp0001", olist.toArray());
//    	    		}
//        		}
//
//        	}
//        }
//
//		return selKokyakuList;
//	}

	/**
	 * 顧客一括更新 テンポラリテーブルに存在している顧客のみ
	 */
	public void setting( final Hmma01707Page page, String sessionId){
		//[顧客グループ]を設定
		if (page.setKokyakuGroupCodeFlg) {
			clog.info("[顧客グループ]を設定");
    		if(page.kokyakuGroupCode != null){
    			// 顧客管理グループに登録
    			try {
        			this.kokyakuKanriGroupLinkDao.insertAtonece(sessionId, page.kokyakuGroupCode, page.getHansokuUserDto().getHaUserId());
				} catch (NotSingleRowUpdatedRuntimeException e) {
	    			throw new SRuntimeException("Eapp0001");
				}
    		} else {
        		try{
        			//顧客管理グループリンク削除
        			this.kokyakuKanriGroupLinkDao.deleteByAtonece(sessionId, page.getHansokuUserDto().getCompanyCd());
        		}catch (NotSingleRowUpdatedRuntimeException e){
	    			throw new SRuntimeException("Eapp0001");
	    		}
    		}
		}
		//[メルマガ/ステップメール配信の対象者とする]を設定
		if (page.setKyaMgFlg) {
			clog.info("[メルマガ/ステップメール配信の対象者とする]を設定");
			boolean mgFlg = false;
			if ("1".equals(page.kyaMgFlg)) {
				mgFlg = true;
			} else {
				mgFlg = false;
			}
    		try{
    			//メルマガ/ステップメール読者フラグ
    			this.kokyakuDao.updateMgFlgAtonece(page.getHansokuUserDto().getCompanyCd(), sessionId, mgFlg, page.getHansokuUserDto().getHaUserId());
    		}catch (NotSingleRowUpdatedRuntimeException e){
    			throw new SRuntimeException("Eapp0001");
    		}
		}
		//[アフターフォローメール配信の対象者とする]を設定
		if (page.setKyaAfmailFlg) {
			clog.info("[アフターフォローメール配信の対象者とする]を設定");
			boolean afmailFlg = false;
			if ("1".equals(page.kyaAfmailFlg)) {
				afmailFlg = true;
			} else {
				afmailFlg = false;
			}
    		try{
    			//アフターフォローメール読者フラグ
    			this.kokyakuDao.updateAfmailFlgAtonece(page.getHansokuUserDto().getCompanyCd(), sessionId, afmailFlg, page.getHansokuUserDto().getHaUserId());
    		}catch (NotSingleRowUpdatedRuntimeException e){
    			throw new SRuntimeException("Eapp0001");
    		}
		}
		//[ニュースレター配信の対象者とする]を設定
		if (page.setKyaNlmailFlg) {
			clog.info("[ニュースレター配信の対象者とする]を設定");
			boolean nlmailFlg = false;
			if ("1".equals(page.kyaNlmailFlg)) {
				nlmailFlg = true;
			} else {
				nlmailFlg = false;
			}
    		try{
    			//ニュースレター読者フラグ
    			this.kokyakuDao.updateNlmailFlgAtonece(page.getHansokuUserDto().getCompanyCd(), sessionId, nlmailFlg, page.getHansokuUserDto().getHaUserId());
    		}catch (NotSingleRowUpdatedRuntimeException e){
    			throw new SRuntimeException("Eapp0001");
    		}
		}
		//[アンケート通知の対象者とする]を設定
		if (page.setKyaEnqFlg) {
			clog.info("[アンケート通知の対象者とする]を設定");
			boolean enqFlg = false;
			if ("1".equals(page.kyaEnqFlg)) {
				enqFlg = true;
			} else {
				enqFlg = false;
			}
    		try{
    			//メルマガ読者フラグ
    			this.kokyakuDao.updateEnqFlgAtonece( page.getHansokuUserDto().getCompanyCd(), sessionId, enqFlg, page.getHansokuUserDto().getHaUserId());
    		}catch (NotSingleRowUpdatedRuntimeException e){
    			throw new SRuntimeException("Eapp0001");
    		}
		}
		//[担当者]を設定
		if (page.setKyaTantouCdFlg) {
			clog.info("[担当者]を設定");
    		try{
    			//担当者コード取得
    			this.kokyakuDao.updateKyaTantouCdAtonece(page.getHansokuUserDto().getCompanyCd(), sessionId, page.kyaTantouCd, page.getHansokuUserDto().getHaUserId());
    		}catch (NotSingleRowUpdatedRuntimeException e){
    			throw new SRuntimeException("Eapp0001");
    		}
		}
		//[所属店舗]を設定
		if (page.setKokyakuOfficeItemsFlg) {
			clog.info("[所属店舗]を設定");
    		try{
    			//顧客所属店舗マッピング登録
    			for (OfficeDto oDto: page.kokyakuOfficeItems) {
    				if (oDto.isKomFlg()) {
		    			this.kokyakuOfficeMappingDao.insertKokyakuOfficeItemsAtonece(
		    					page.getHansokuUserDto().getCompanyCd(), oDto.getOfficeCd(), sessionId,
		    					page.getHansokuUserDto().getHaUserId());
	    			} else {
		    			this.kokyakuOfficeMappingDao.deleteKokyakuOfficeItemsAtonece(
		    					page.getHansokuUserDto().getCompanyCd(), oDto.getOfficeCd(), sessionId);
	    			}
    			}
    		}catch (NotSingleRowUpdatedRuntimeException e){
    			throw new SRuntimeException("Eapp0001");
    		}
		}
//****************************************************************************************************
//所属店舗だけ更新した場合でも顧客が更新されてしまう。顧客大量同期が発生する原因になるので止めます。
//****************************************************************************************************
//		// 対象ユーザの簡易登録顧客を無効にする
//		try{
//			this.kokyakuDao.updateKyaSimpleRegFlgAtonece(page.getHansokuUserDto().getCompanyCd(), sessionId, false , page.getHansokuUserDto().getHaUserId());
//		}catch (NotSingleRowUpdatedRuntimeException e){
//			throw new SRuntimeException("Eapp0001");
//		}


		//[会員ランク]を設定
		if (page.setMemberRankFlg) {

			//ランク無し
			if (HmConst.MEMBER_RANK_UNSET_CODE.equals(String.valueOf(page.memberRankCd))) {

				this.kokyakuMemberRankDao.deleteBundle(page.getHansokuUserDto().getCompanyCd(), sessionId);

			//ランク有
			} else {

				if (!page.selectMemberRankLimitFlg) {
					page.rankLimitStartDate = null;
					page.rankLimitEndDate = null;
				}

				//既存のレコードを更新
				this.kokyakuMemberRankDao.updateBundle(page.getHansokuUserDto().getCompanyCd(), sessionId,
						page.memberRankCd, page.rankLimitStartDate,page.rankLimitEndDate, page.getHansokuUserDto().getHaUserId());
				//存在しないレコードを登録
				this.kokyakuMemberRankDao.insertBundle(page.getHansokuUserDto().getCompanyCd(), sessionId,
						page.memberRankCd, page.rankLimitStartDate,page.rankLimitEndDate, page.getHansokuUserDto().getHaUserId());
			}
		}


	}

	/**
	 * 検索結果にないレコードを削除
	 * @param sessionId
	 */
	public void deleteUnmatchKokyakuCd(String sessionId, KokyakuSKey skey) {
		this.koAtoneceTmpIndividualDao.deleteUnmatchKokyakuCd(sessionId, skey, null);
	}
}
