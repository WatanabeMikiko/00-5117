/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn003;

import jp.co.groony.hm.dao.ReceiptMailDao;
import jp.co.groony.hm.dao.TantouEigyouDao;
import jp.co.groony.hm.dto.ReceiptMailDto;
import jp.co.groony.hm.dto.TantouEigyouDto;
import jp.co.groony.hm.web.hmmn.HmmnLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

import org.seasar.framework.exception.SRuntimeException;

/**
 * 担当営業新規登録
 * @author matuda
 *
 */
public class Hmmn00301Logic extends HmmnLogic {
	
	/**
	 * 担当営業テーブル共通DAO
	 */
	public TantouEigyouDao tantouEigyouDao;
	
	/**
	 * 担当営業テーブル共通DAO
	 */
	public ReceiptMailDao receiptMailDao;
	
	/**
	 * 担当営業新規登録データチェック
	 * @param  ページクラス
	 * @return 登録件数
	 */
	public void validateData(final Hmmn00301Page page)
	throws SRuntimeException{
		//アップロード画像ファイルのヴァリデーション
		this.hmCommonLogic.validateUploadImg(page.uploadedFile);
		
	}
	
	/**
	 * 担当営業新規登録
	 * @param  ページクラス
	 * @return 登録件数
	 */
	public int doInsert(final Hmmn00301Page page)
	throws SRuntimeException{
		
		int cnt = 0;	//登録結果件数

		//画面情報をテーブルDTOにセット
		final TantouEigyouDto dto = setTableDto(page);
		
		//登録
		cnt = this.tantouEigyouDao.insert(dto);
		
		//メール受信区分登録
		setReceiptMail(page);
		
		return cnt;
	}
	
	/**
	 * 画面情報をテーブルDTOに設定
	 * @param  ページクラス
	 * @return 登録件数
	 */
	private TantouEigyouDto setTableDto(final Hmmn00301Page page){

		TantouEigyouDto tantouEigyouDto = new TantouEigyouDto();
		
		tantouEigyouDto.setTaName(page.taName);											//名前
		tantouEigyouDto.setTaRole(page.taRole);											//役割
		tantouEigyouDto.setTaEigyoCd(page.taEigyoCd);									//担当営業コード(ログインＩＤ)
		tantouEigyouDto.setTaPass(page.taPass);											//パスワード
		tantouEigyouDto.setTaMail(page.taMail);											//メールアドレス
		tantouEigyouDto.setTaTel1(page.taTel1);											//電話番号(市外局番)
//		tantouEigyouDto.setTaTel2(page.taTel2);											//電話番号(市内局番)
//		tantouEigyouDto.setTaTel3(page.taTel3);											//電話番号(加入者番号)
		tantouEigyouDto.setTaMTel1(page.taMTel1);										//携帯電話番号(1から3桁)
//		tantouEigyouDto.setTaMTel2(page.taMTel2);										//携帯電話番号(4から7桁)
//		tantouEigyouDto.setTaMTel3(page.taMTel3);										//携帯電話番号(8から11桁)
		tantouEigyouDto.setTaPostNo1(page.taPostNo1);									//郵便番号1
//		tantouEigyouDto.setTaPostNo2(page.taPostNo2);									//郵便番号2
		tantouEigyouDto.setTaAddCd(page.taAddCd);										//都道府県コード
		tantouEigyouDto.setTaAddress1(page.taAddress1);									//住所1
		tantouEigyouDto.setTaAddress2(page.taAddress2);									//住所2
		tantouEigyouDto.setTaAddress3(page.taAddress3);									//住所3
		
		if(null != page.uploadedFile){
			tantouEigyouDto.setTaImage(GrFile.getFileName(page.uploadedFile.getName()));//イメージファイル
		}
		tantouEigyouDto.setTaBikou(page.taBikou);										//備考
		tantouEigyouDto.setSysInfo(
				page.getTantouEigyouDto().getTaEigyoCd(), GrDate.getSysTimestamp(), page.getTantouEigyouDto().getTaEigyoCd(), GrDate.getSysTimestamp());

		return tantouEigyouDto;
	}
	

	
	/**
	 * メール区分を登録
	 * @param  ページクラス
	 * @return 登録件数
	 */
	private void setReceiptMail(final Hmmn00301Page page){

		if(page.taMailKbn.length != 0 ){
			for (int i = 0; i < page.taMailKbn.length; i++) {
				
				ReceiptMailDto receiptMailDto = new ReceiptMailDto();
				
				receiptMailDto.setTaEigyoCd(page.taEigyoCd);						//担当営業コード(ログインＩＤ)
				receiptMailDto.setRecMailApp(String.valueOf(page.taMailKbn[i]));	//メール受信区分
				receiptMailDto.setSysInfo(
						page.getTantouEigyouDto().getTaEigyoCd(), GrDate.getSysTimestamp(), page.getTantouEigyouDto().getTaEigyoCd(), GrDate.getSysTimestamp());

				this.receiptMailDao.insert(receiptMailDto);
			}
			
		}
		
	}


	
}
