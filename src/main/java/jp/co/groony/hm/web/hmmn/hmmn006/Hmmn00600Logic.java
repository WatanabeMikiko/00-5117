/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn006;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.PrintRegularType2Dao;
import jp.co.groony.hm.dto.PrintRegularType2Dto;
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
public class Hmmn00600Logic extends HmmnLogic {
	
	/**
	 * 宛名シールDAO
	 */
	public PrintRegularType2Dao printRegularType2Dao;
	
	/**
	 * 顧客テーブルDAO
	 */
	public KokyakuDao kokyakuDao;
	
	/**
	 * 宛名シール取得
	 * @return
	 */
	public List<PrintRegularType2Dto> getSheeruLis(){
				
		return this.printRegularType2Dao.selectByPrt1No(HmConst.DM_SHIIRU);
		
	}
	
	/**
	 * 宛名シール削除
	 * @param　宛名シールリスト
	 * @return　削除件数
	 */
	public int deleteSheeru(final List<PrintRegularType2Dto> sheeruItems) {

		int delCnt = 0;
		//引数のチェック
		if(null == sheeruItems ) return delCnt;
		//ＤＢ処理
		for (PrintRegularType2Dto dto : (List<PrintRegularType2Dto>) sheeruItems) {
			//DB登録済の削除チェック処理(itemCdでDB登録済み判断)(項目入力のみ判断)
			if (true == dto.isDelflg() && !GrStr.isBlank(dto.getPrt2No()) && !GrStr.isBlank(dto.getPrt2Name())) {
				try {
					this.printRegularType2Dao.delete(dto);
					delCnt++;
				} catch (NotSingleRowUpdatedRuntimeException e) {
					// 排他エラー
					delCnt = 0; // 初期化
					throw new SRuntimeException("Wapp0001");
				}
			}
		}
	
		// 画面表示リスト処理
		PrintRegularType2Dto dto = new PrintRegularType2Dto();
		for (int i = 0; i < sheeruItems.size(); i++) {
			dto = sheeruItems.get(i);
			// 削除フラグ選択時画面から削除
			if (true == dto.isDelflg()) {
				if (!GrStr.isBlank(dto.getPrt2No())&& GrStr.isBlank(dto.getPrt2Name())) {
					//ＤＢ登録済みデータは何を削除したか解るよう職業名空白で削除の場合はデータ復活
					dto = this.printRegularType2Dao.selectById(HmConst.DM_SHIIRU,dto.getPrt2No());
					sheeruItems.set(i, dto);
				} else {
					sheeruItems.remove(i);
					i--;
				}
			}
		}

		return delCnt;
	}
	
	/**
	 * 宛名シール変更
	 * @param  宛名シールリスト
	 * @param　ログイン者ID
	 * @return 新規登録件数
	 */
	public int doUpdate(final List<PrintRegularType2Dto> sheeruItems, final String taEigyoCd ){
		
		int cnt = 0;	//登録結果件数
		
		//引数のチェック
		if(null == sheeruItems ) return cnt;
		
		for (PrintRegularType2Dto dto : (List<PrintRegularType2Dto>) sheeruItems) {
			//宛名シール名入力されているデータのみ処理
			if( !GrStr.isBlank(dto.getPrt2Name()) ){
				
				//アイテムコードで新規と既存データ判断
				if( GrStr.isBlank(dto.getPrt2No()) ){	
					//画面情報をテーブルDTOにセット(新規)
					final PrintRegularType2Dto iDto = setInsTableDto(dto, taEigyoCd);
					//登録
					this.printRegularType2Dao.insert(iDto);
					cnt++;
				}else{
					//画面情報をテーブルDTOにセット(更新)
					final PrintRegularType2Dto uDto = setUpdTableDto(dto, taEigyoCd);
					//更新
					try{
						this.printRegularType2Dao.update(uDto);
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
	private PrintRegularType2Dto setInsTableDto(final PrintRegularType2Dto dto, final String taEigyoCd){

		PrintRegularType2Dto printRegularType2Dto = new PrintRegularType2Dto();
		
		printRegularType2Dto.setPrt1No(HmConst.DM_SHIIRU);
        printRegularType2Dto.setPrt2No(String.valueOf(printRegularType2Dao.getNextvalNoSeq()));
        printRegularType2Dto.setPrt2Name(dto.getPrt2Name());
      	printRegularType2Dto.setRegUser(taEigyoCd);
      	printRegularType2Dto.setRegDate(GrDate.getSysTimestamp());
      	printRegularType2Dto.setUpdUser(taEigyoCd);
      	printRegularType2Dto.setTimestamp(GrDate.getSysTimestamp());
      	printRegularType2Dto.setUeYohaku(dto.getUeYohaku());
      	printRegularType2Dto.setHidariYohaku(dto.getHidariYohaku());
      	printRegularType2Dto.setSheYoko(dto.getSheYoko());
      	printRegularType2Dto.setSheTate(dto.getSheTate());
      	printRegularType2Dto.setLabelCnt(dto.getLabelCnt());
      	printRegularType2Dto.setHorizonSP(dto.getHorizonSP());
      	printRegularType2Dto.setVerticalSP(dto.getVerticalSP());
      
		return printRegularType2Dto;
	}
	
	/**
	 * 画面情報をテーブルDTOに設定(更新)
	 * @param  汎用マスター(職業)
	 * @param　ログイン者ID
	 * @return 
	 */
	private PrintRegularType2Dto setUpdTableDto(final PrintRegularType2Dto dto, final String taEigyoCd ){

		PrintRegularType2Dto printRegularType2Dto = new PrintRegularType2Dto();
		
		printRegularType2Dto.setPrt1No(HmConst.DM_SHIIRU);
        printRegularType2Dto.setPrt2No(dto.getPrt2No());
        printRegularType2Dto.setPrt2Name(dto.getPrt2Name());
      	printRegularType2Dto.setRegUser(dto.getRegUser());
      	printRegularType2Dto.setRegDate(dto.getRegDate());
      	printRegularType2Dto.setUpdUser(taEigyoCd);
      	printRegularType2Dto.setTimestamp(dto.getTimestamp());
      	printRegularType2Dto.setUeYohaku(dto.getUeYohaku());
      	printRegularType2Dto.setHidariYohaku(dto.getHidariYohaku());
      	printRegularType2Dto.setSheYoko(dto.getSheYoko());
      	printRegularType2Dto.setSheTate(dto.getSheTate());
      	printRegularType2Dto.setLabelCnt(dto.getLabelCnt());
      	printRegularType2Dto.setHorizonSP(dto.getHorizonSP());
      	printRegularType2Dto.setVerticalSP(dto.getVerticalSP());
      
		return printRegularType2Dto;
	}
	
}
