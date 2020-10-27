/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn004;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.web.hmmn.HmmnLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * 職業一覧画面
 * @author matuda
 *
 */
public class Hmmn00401Logic extends HmmnLogic {
	
	/**
	 * 汎用マスタ共通DAO
	 */
	public HanyouMastDao hanyouMastDao;
	
	/**
	 * 顧客テーブルDAO
	 */
	public KokyakuDao kokyakuDao;
	
	/**
	 * 職業取得
	 * @return
	 */
	public List<HanyouMastDto> getJobLis(){
				
		return this.hanyouMastDao.selectByHanyouCdSyokugyoDelFlg(HmConst.HCD_JOB_CD);
		
	}
	
	/**
	 * 職業削除
	 * @param　職業リスト
	 * @return　削除件数
	 */
	public int deleteJob(final List<HanyouMastDto> jobItems) {

		int delCnt = 0;
		//引数のチェック
		if(null == jobItems ) return delCnt;
		//ＤＢ処理
		for (HanyouMastDto hmDto : (List<HanyouMastDto>) jobItems) {
			//DB登録済の削除チェック処理(itemCdでDB登録済み判断)(項目入力のみ判断)
			if (true == hmDto.isDelflg() && !GrStr.isBlank(hmDto.getItemCd()) && !GrStr.isBlank(hmDto.getItemName())) {
//				//顧客マスターでの職業で使用チェック  2008-12-19 使用データかのチェック機能削除
//				if (this.kokyakuDao.selectBySyokugyoCd(hmDto.getItemCd()).size() > 0) {
//					List<Object> olist = new ArrayList<Object>();
//					olist.add(hmDto.getItemName());
//					throw new SRuntimeException("Eapp2044", olist.toArray());
//				}
				try {
					this.hanyouMastDao.delete(hmDto);
					delCnt++;
				} catch (NotSingleRowUpdatedRuntimeException e) {
					// 排他エラー
					delCnt = 0; // 初期化
					throw new SRuntimeException("Wapp0001");
				}
			}
		}
	
		// 画面表示リスト処理
		HanyouMastDto hmDto = new HanyouMastDto();
		for (int i = 0; i < jobItems.size(); i++) {
			hmDto = jobItems.get(i);
			// 削除フラグ選択時画面から削除
			if (true == hmDto.isDelflg()) {
				if (!GrStr.isBlank(hmDto.getItemCd())&& GrStr.isBlank(hmDto.getItemName())) {
					//ＤＢ登録済みデータは何を削除したか解るよう職業名空白で削除の場合はデータ復活
					hmDto = this.hanyouMastDao.selectById(HmConst.HCD_JOB_CD,hmDto.getItemCd());
					jobItems.set(i, hmDto);
				} else {
					jobItems.remove(i);
					i--;
				}
			}
		}

		return delCnt;
	}
	
	/**
	 * 職業変更
	 * @param  職業リスト
	 * @param　ログイン者ID
	 * @return 新規登録件数
	 */
	public int doUpdate(final List<HanyouMastDto> jobItems, final String taEigyoCd ){
		
		int cnt = 0;	//登録結果件数
		
		//引数のチェック
		if(null == jobItems ) return cnt;
		
		for (HanyouMastDto hmDto : (List<HanyouMastDto>) jobItems) {
			//職業名入力されているデータのみ処理
			if( !GrStr.isBlank(hmDto.getItemName()) ){
				
				//同じ職業名のチェック
				if(this.hanyouMastDao.selectByItemName(HmConst.HCD_JOB_CD, hmDto.getItemCd(), hmDto.getItemName()).size() > 0 ){
					List<Object> olist = new ArrayList<Object>();
					olist.add(hmDto.getItemName());
					throw new SRuntimeException("Eapp2045", olist.toArray());
				}
				//アイテムコードで新規と既存データ判断
				if( GrStr.isBlank(hmDto.getItemCd()) ){	
					//画面情報をテーブルDTOにセット(新規)
					final HanyouMastDto dto = setInsTableDto(hmDto, taEigyoCd);
					//登録
					this.hanyouMastDao.insert(dto);
					cnt++;
				}else{
					//画面情報をテーブルDTOにセット(更新)
					final HanyouMastDto dto = setUpdTableDto(hmDto, taEigyoCd);
					//更新
					try{
						this.hanyouMastDao.update(dto);
					}catch (NotSingleRowUpdatedRuntimeException e){
						//排他エラー
						throw new SRuntimeException("Wapp0001");
					}
				
				}
			}

		}
		
		return cnt;
	}
	
	/**
	 * 画面情報をテーブルDTOに設定(新規)
	 * @param  汎用マスター(職業)
	 * @param　ログイン者ID
	 * @return 
	 */
	private HanyouMastDto setInsTableDto(final HanyouMastDto hmDto, final String taEigyoCd){

		HanyouMastDto hanyouMastDto = new HanyouMastDto();
		//表示順未入力時デフォルト0セット
		if(hmDto.getDspOrder() == null )hmDto.setDspOrder(0);
		
		hanyouMastDto.setHanyouCd(HmConst.HCD_JOB_CD);											//汎用コード(職業)
		hanyouMastDto.setItemCd(String.valueOf( hanyouMastDao.getNextvalJobItemCdSeq()));		//アイテムコード(シーケンス)	
		hanyouMastDto.setItemName(hmDto.getItemName());											//アイテムネーム(職業名)
		hanyouMastDto.setDspOrder(hmDto.getDspOrder());											//表示順
		hanyouMastDto.setSysInfo(
				taEigyoCd, GrDate.getSysTimestamp(), taEigyoCd, GrDate.getSysTimestamp());
		
		return hanyouMastDto;
	}
	
	/**
	 * 画面情報をテーブルDTOに設定(更新)
	 * @param  汎用マスター(職業)
	 * @param　ログイン者ID
	 * @return 
	 */
	private HanyouMastDto setUpdTableDto(final HanyouMastDto hmDto, final String taEigyoCd ){

		HanyouMastDto hanyouMastDto = new HanyouMastDto();
		//表示順未入力時デフォルト0セット
		if(hmDto.getDspOrder() == null )hmDto.setDspOrder(0);
		
		hanyouMastDto.setHanyouCd(HmConst.HCD_JOB_CD);											//汎用コード(職業)
		hanyouMastDto.setItemCd(hmDto.getItemCd() );											//アイテムコード	
		hanyouMastDto.setItemName(hmDto.getItemName());											//アイテムネーム(職業名)
		hanyouMastDto.setDspOrder(hmDto.getDspOrder());											//表示順
		hanyouMastDto.setSysInfo(
				hmDto.getRegUser(), hmDto.getRegDate(), taEigyoCd, hmDto.getTimestamp());
		
		return hanyouMastDto;
	}
	
}
