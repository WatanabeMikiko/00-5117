/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma002;


import jp.co.groony.hm.dao.PrintUserTypeDao;
import jp.co.groony.hm.dto.PrintUserTypeDto;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * DMユーザ定義用紙更新画面
 * @author ikemoto
 *
 */
public class Hmma00211Logic extends Hmma002Logic {

	/**
	 * DMユーザ定義用紙テーブル共通DAO
	 */
	public PrintUserTypeDao printusertypedao;
	
	/**
	 * DMユーザ定義用紙取得
	 * @param
	 * @return
	 */
	public PrintUserTypeDto selectPutPage(Integer putNo, Integer companyCd){
	
		PrintUserTypeDto printUserTypeDto = this.printusertypedao.select(putNo, companyCd);
		/*
		//位置データに用紙描画開始位置加える。
        printUserTypeDto.setPutFormY(printUserTypeDto.getPutFormY()+HmConst.DM_PAPER_POS_Y); 									//'用紙縦サイズ';
        printUserTypeDto.setPutFormX(printUserTypeDto.getPutFormX()+HmConst.DM_PAPER_POS_X); 									//'用紙横サイズ';
        printUserTypeDto.setPutKouY(printUserTypeDto.getPutKouY()+HmConst.DM_PAPER_POS_Y); 										//'後納縦位置';
        printUserTypeDto.setPutKouX(printUserTypeDto.getPutKouX()+HmConst.DM_PAPER_POS_X); 										//'後納横位置';
        printUserTypeDto.setPutAddNoY(printUserTypeDto.getPutAddNoY()+HmConst.DM_PAPER_POS_Y); 									//'郵便番号縦位置';
        printUserTypeDto.setPutAddNoX(printUserTypeDto.getPutAddNoX()+HmConst.DM_PAPER_POS_X); 									//'郵便番号横位置';
        printUserTypeDto.setPutAtesakiY(printUserTypeDto.getPutAtesakiY()+HmConst.DM_PAPER_POS_Y); 								//'宛先縦位置';
        printUserTypeDto.setPutAtesakiX(printUserTypeDto.getPutAtesakiX()+HmConst.DM_PAPER_POS_X); 								//'宛先横位置';
        printUserTypeDto.setPutAtesakiAddY(printUserTypeDto.getPutAtesakiAddY()+HmConst.DM_PAPER_POS_Y); 						//'宛先住所縦位置';
        printUserTypeDto.setPutAtesakiAddX(printUserTypeDto.getPutAtesakiAddX()+HmConst.DM_PAPER_POS_X); 						//'宛先住所横位置';
        printUserTypeDto.setPutSashiY(printUserTypeDto.getPutSashiY()+HmConst.DM_PAPER_POS_Y); 									//'差出人縦位置';
        printUserTypeDto.setPutSashiX(printUserTypeDto.getPutSashiX()+HmConst.DM_PAPER_POS_X); 									//'差出人横位置';
        printUserTypeDto.setPutSashiAddY(printUserTypeDto.getPutSashiAddY()+HmConst.DM_PAPER_POS_Y); 							//'差出人住所縦位置';
        printUserTypeDto.setPutSashiAddX(printUserTypeDto.getPutSashiAddX()+HmConst.DM_PAPER_POS_X); 							//'差出人住所横位置';d
        printUserTypeDto.setPutSashiAddNoY(printUserTypeDto.getPutSashiAddNoY()+HmConst.DM_PAPER_POS_Y);
        printUserTypeDto.setPutSashiAddNoX(printUserTypeDto.getPutSashiAddNoX()+HmConst.DM_PAPER_POS_X);
        */
		return printUserTypeDto;
	}
	
	/**
	 * 画面情報をテーブルDTOに設定
	 * @param  ページクラス
	 * @return 登録件数
	 */
	private PrintUserTypeDto setTableDto(final Hmma00211Page page){

		PrintUserTypeDto printUserTypeDto = new PrintUserTypeDto();
		
		//位置データはすべて用紙描画開始位置を引いたものを登録する
		//（開始位置をそのままDBに登録すると、デザインで開始位置が変わった場合に登録されている値ではズレがでるため）
		printUserTypeDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());			//会社コード
		printUserTypeDto.setPutNo(page.putNo);											//用紙番号
        printUserTypeDto.setPutName(page.putName); 										//'用紙名';
        printUserTypeDto.setPutFormY(page.putFormY); 									//'用紙縦サイズ';
        printUserTypeDto.setPutFormX(page.putFormX); 									//'用紙横サイズ';
        printUserTypeDto.setPutPrintDest(page.putPrintDest); 							//'印刷向き';
        printUserTypeDto.setPutTextDest(page.putTextDest); 								//'テキスト向き';
        printUserTypeDto.setPutAddWaku(page.putAddWaku); 								//'郵便番号枠';
        printUserTypeDto.setPutPostCardStr(page.putPostCardStr); 						//'ポストカード上部記載文字';
        printUserTypeDto.setPutPostSp(page.putPostSp); 									//'切手スペース';
//        printUserTypeDto.setPutAtesaki(page.putAtesaki); 								//'宛先';
        printUserTypeDto.setPutAtesaki(true); 											//'宛先';
//        printUserTypeDto.setPutSashi(page.putSashi); 									//'差出人';
        printUserTypeDto.setPutSashi(true); 											//'差出人';
        printUserTypeDto.setPutKouY(page.putKouY); 										//'後納縦位置';
        printUserTypeDto.setPutKouX(page.putKouX); 										//'後納横位置';
        printUserTypeDto.setPutAddNoY(page.putAddNoY); 									//'郵便番号縦位置';
        printUserTypeDto.setPutAddNoX(page.putAddNoX); 									//'郵便番号横位置';
        printUserTypeDto.setPutAtesakiY(page.putAtesakiY); 								//'宛先縦位置';
        printUserTypeDto.setPutAtesakiX(page.putAtesakiX); 								//'宛先横位置';
        printUserTypeDto.setPutAtesakiAddY(page.putAtesakiAddY); 						//'宛先住所縦位置';
        printUserTypeDto.setPutAtesakiAddX(page.putAtesakiAddX); 						//'宛先住所横位置';
        printUserTypeDto.setPutSashiY(page.putSashiY); 									//'差出人縦位置';
        printUserTypeDto.setPutSashiX(page.putSashiX); 									//'差出人横位置';
        printUserTypeDto.setPutSashiAddY(page.putSashiAddY); 							//'差出人住所縦位置';
        printUserTypeDto.setPutSashiAddX(page.putSashiAddX); 							//'差出人住所横位置';d
        printUserTypeDto.setPutFont(page.putFont); 										//'フォント';
        printUserTypeDto.setPutAtesakiTextP(page.putAteTP); 							//'宛名テキスト表示位置';
        printUserTypeDto.setPutAtesakiAddTextP(page.putAteAddTP); 						//'宛名住所テキスト表示位置';
        printUserTypeDto.setPutSashiTextP(page.putSashiTP); 							//'差出人テキスト表示位置';
        printUserTypeDto.setPutSashiAddTextP(page.putSashiAddTP); 						//'差出人住所テキスト表示位置';
		printUserTypeDto.setPutSashiAddNoY(page.putSashiAddNoY);
		printUserTypeDto.setPutSashiAddNoX(page.putSashiAddNoX);
		
		printUserTypeDto.setSysInfo(
				page.regUser, page.regDate, page.getHansokuUserDto().getHaUserId(), page.updDate);

		return printUserTypeDto;
	}
	
	/**
	 * ユーザ定義用紙変更
	 * @param  ページクラス
	 * @return 更新データ
	 */
	public int doUpdate(final Hmma00211Page page){
		
		int cnt = 0;	//登録結果件数

		//引数のチェック
		if(null == page) return cnt;
		
		//画面情報をテーブルDTOにセット
		final PrintUserTypeDto dto = setTableDto(page);
		
		//更新
		try{
			cnt = this.printusertypedao.update(dto);
		}catch (NotSingleRowUpdatedRuntimeException e){
			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}
			
		return cnt;
	}

	/**
	 * ユーザ定義用紙削除
	 * @param
	 * @return
	 */
	public int deleteById(Hmma00211Page page){
	
		PrintUserTypeDto dto = new PrintUserTypeDto();
		dto.setPkey(page.getHansokuUserDto().getCompanyCd(), page.putNo);					//キー情報の設定
		dto.setSysInfo(page.regUser, page.regDate, page.updUser, page.updDate);	//排他情報の設定

		//削除
		int cnt = 0;
		try{
			cnt = this.printusertypedao.delete(dto);
		}catch (NotSingleRowUpdatedRuntimeException e){
    		//排他警告
			throw new SRuntimeException("Wapp0001");
    	}
		
		return cnt;
	}
	
}
