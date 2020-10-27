/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma002;


import javax.servlet.http.HttpSession;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.PrintUserTypeDao;
import jp.co.groony.hm.dto.PrintUserTypeDto;
import jp.co.groony.util.GrDate;

import org.seasar.framework.exception.SRuntimeException;

/**
 * DMユーザ定義用紙登録画面
 * @author ikemoto
 *
 */
public class Hmma00210Logic extends Hmma002Logic {

	/**
	 * DMユーザ定義用紙テーブル共通DAO
	 */
	public PrintUserTypeDao printUserTypeDao;
	
	/**
	 * HttpSession
	 */
	public HttpSession session;
	
	/**
	 * メルマガテンプレート新規登録
	 * @param  ページクラス
	 * @return 登録件数
	 */
	public int doInsert(final Hmma00210Page page)
	throws SRuntimeException{
		
		int cnt = 0;	//登録結果件数

		//画面情報をテーブルDTOにセット
		final PrintUserTypeDto dto = setTableDto(page);
		
		//登録
		cnt = this.printUserTypeDao.insert(dto);

		return cnt;
	}

	
	/**
	 * 画面情報をテーブルDTOに設定
	 * @param  ページクラス
	 * @return 登録件数
	 */
	private PrintUserTypeDto setTableDto(final Hmma00210Page page){
		
//		PrintUserTypeDto printUserTypeDto = new PrintUserTypeDto();
//		
//		//位置データはすべて用紙描画開始位置を引いたものを登録する
//		//（開始位置をそのままDBに登録すると、デザインで開始位置が変わった場合に登録されている値ではズレがでるため）
//		printUserTypeDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());			//会社コード
//        printUserTypeDto.setPutName(page.putName); 										//'用紙名';
//        printUserTypeDto.setPutFormY(page.putFormY-HmConst.DM_PAPER_POS_Y); 									//'用紙縦サイズ';
//        printUserTypeDto.setPutFormX(page.putFormX-HmConst.DM_PAPER_POS_X); 									//'用紙横サイズ';
//        printUserTypeDto.setPutPrintDest(page.putPrintDest); 							//'印刷向き';
//        printUserTypeDto.setPutTextDest(page.putTextDest); 								//'テキスト向き';
//        printUserTypeDto.setPutAddWaku(page.putAddWaku); 								//'郵便番号枠';
//        printUserTypeDto.setPutPostSp(page.putPostSp); 									//'切手スペース';
//        printUserTypeDto.setPutAtesaki(page.putAtesaki); 								//'宛先';
//        printUserTypeDto.setPutSashi(page.putSashi); 									//'差出人';
//        printUserTypeDto.setPutKouY(page.putKouY-HmConst.DM_PAPER_POS_Y); 										//'後納縦位置';
//        printUserTypeDto.setPutKouX(page.putKouX-HmConst.DM_PAPER_POS_X); 										//'後納横位置';
//        printUserTypeDto.setPutAddNoY(page.putAddNoY-HmConst.DM_PAPER_POS_Y); 									//'郵便番号縦位置';
//        printUserTypeDto.setPutAddNoX(page.putAddNoX-HmConst.DM_PAPER_POS_X); 									//'郵便番号横位置';
//        printUserTypeDto.setPutAtesakiY(page.putAtesakiY-HmConst.DM_PAPER_POS_Y); 								//'宛先縦位置';
//        printUserTypeDto.setPutAtesakiX(page.putAtesakiX-HmConst.DM_PAPER_POS_X); 								//'宛先横位置';
//        printUserTypeDto.setPutAtesakiAddY(page.putAtesakiAddY-HmConst.DM_PAPER_POS_Y); 						//'宛先住所縦位置';
//        printUserTypeDto.setPutAtesakiAddX(page.putAtesakiAddX-HmConst.DM_PAPER_POS_X); 						//'宛先住所横位置';
//        printUserTypeDto.setPutSashiY(page.putSashiY-HmConst.DM_PAPER_POS_Y); 									//'差出人縦位置';
//        printUserTypeDto.setPutSashiX(page.putSashiX-HmConst.DM_PAPER_POS_X); 									//'差出人横位置';
//        printUserTypeDto.setPutSashiAddY(page.putSashiAddY-HmConst.DM_PAPER_POS_Y); 								//'差出人住所縦位置';
//        printUserTypeDto.setPutSashiAddX(page.putSashiAddX-HmConst.DM_PAPER_POS_X); 								//'差出人住所横位置';
//        printUserTypeDto.setPutFont(page.putFont); 										//'フォント';
//        printUserTypeDto.setPutAtesakiTextP(page.putAteTP); 										//'宛名テキスト表示位置';
//        printUserTypeDto.setPutAtesakiAddTextP(page.putAteAddTP); 										//'宛名住所テキスト表示位置';
//        printUserTypeDto.setPutSashiTextP(page.putSashiTP); 										//'差出人テキスト表示位置';
//        printUserTypeDto.setPutSashiAddTextP(page.putSashiAddTP); 										//'差出人住所テキスト表示位置';
//        printUserTypeDto.setPutSashiAddNoY(page.putSashiAddNoY-HmConst.DM_PAPER_POS_Y);
//        printUserTypeDto.setPutSashiAddNoX(page.putSashiAddNoX-HmConst.DM_PAPER_POS_X);
//        
//		printUserTypeDto.setSysInfo(
//				page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(), page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());


		PrintUserTypeDto printUserTypeDto = new PrintUserTypeDto();
		
		int sideMenuOpenflg = 0;
		Object obj = this.session.getAttribute( HmConst.SIDE_MENU_STS );
		if( null != obj ) {
			sideMenuOpenflg = (Integer)this.session.getAttribute( HmConst.SIDE_MENU_STS );
		} else {
			sideMenuOpenflg = 0;
		}
		
		
		double menuWidth = 0;
		double menuWidthSashi = 0;
		/*
		if( 1 == sideMenuOpenflg ) {
			menuWidth = 64.205554962158;
			menuWidthSashi = 64.205551147461;
		}
		*/
		
		//位置データはすべて用紙描画開始位置を引いたものを登録する
		//（開始位置をそのままDBに登録すると、デザインで開始位置が変わった場合に登録されている値ではズレがでるため）
		printUserTypeDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());			//会社コード
        printUserTypeDto.setPutName(page.putName); 										//'用紙名';
        printUserTypeDto.setPutFormY(page.putFormY); 									//'用紙縦サイズ';
        printUserTypeDto.setPutFormX(page.putFormX); 									//'用紙横サイズ';
        printUserTypeDto.setPutPrintDest(page.putPrintDest); 							//'印刷向き';
        printUserTypeDto.setPutTextDest(page.putTextDest); 								//'テキスト向き';
        printUserTypeDto.setPutAddWaku(page.putAddWaku); 								//'郵便番号枠';
        printUserTypeDto.setPutPostCardStr(page.putPostCardStr); 						//'ポストカード上部記載文字';
        printUserTypeDto.setPutPostSp(page.putPostSp); 									//'切手スペース';
//        printUserTypeDto.setPutAtesaki(page.putAtesaki); 								//'宛先';
        printUserTypeDto.setPutAtesaki(true);			 								//'宛先';
//        printUserTypeDto.setPutSashi(page.putSashi); 									//'差出人';
        printUserTypeDto.setPutSashi(true);			 									//'差出人';
        printUserTypeDto.setPutKouY(page.putKouY); 										//'後納縦位置';
        printUserTypeDto.setPutKouX(page.putKouX + menuWidth); 							//'後納横位置';
        printUserTypeDto.setPutAddNoY(page.putAddNoY); 									//'郵便番号縦位置';
        printUserTypeDto.setPutAddNoX(page.putAddNoX + menuWidth); 						//'郵便番号横位置';
        printUserTypeDto.setPutAtesakiY(page.putAtesakiY); 								//'宛先縦位置';
        printUserTypeDto.setPutAtesakiX(page.putAtesakiX + menuWidth);					//'宛先横位置';
        printUserTypeDto.setPutAtesakiAddY(page.putAtesakiAddY); 						//'宛先住所縦位置';
        printUserTypeDto.setPutAtesakiAddX(page.putAtesakiAddX + menuWidth); 			//'宛先住所横位置';
        printUserTypeDto.setPutSashiY(page.putSashiY); 									//'差出人縦位置';
        printUserTypeDto.setPutSashiX(page.putSashiX + menuWidth); 						//'差出人横位置';
        printUserTypeDto.setPutSashiAddY(page.putSashiAddY); 							//'差出人住所縦位置';
        printUserTypeDto.setPutSashiAddX(page.putSashiAddX + menuWidthSashi); 			//'差出人住所横位置';
        printUserTypeDto.setPutFont(page.putFont); 										//'フォント';
        printUserTypeDto.setPutAtesakiTextP(page.putAteTP); 							//'宛名テキスト表示位置';
        printUserTypeDto.setPutAtesakiAddTextP(page.putAteAddTP); 						//'宛名住所テキスト表示位置';
        printUserTypeDto.setPutSashiTextP(page.putSashiTP); 							//'差出人テキスト表示位置';
        printUserTypeDto.setPutSashiAddTextP(page.putSashiAddTP); 						//'差出人住所テキスト表示位置';
        printUserTypeDto.setPutSashiAddNoY(page.putSashiAddNoY);
        printUserTypeDto.setPutSashiAddNoX(page.putSashiAddNoX + menuWidthSashi);
        
		printUserTypeDto.setSysInfo(
				page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(), page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());


		return printUserTypeDto;
	}
	
}
