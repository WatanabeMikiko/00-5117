/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn003;

import java.io.File;
import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.KeiyakuHoukokuDao;
import jp.co.groony.hm.dao.ReceiptMailDao;
import jp.co.groony.hm.dao.TantouEigyouDao;
import jp.co.groony.hm.dto.ReceiptMailDto;
import jp.co.groony.hm.dto.TantouEigyouDto;
import jp.co.groony.hm.web.hmmn.HmmnLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * 担当営業新規登録
 * @author matuda
 *
 */
public class Hmmn00303Logic extends HmmnLogic {
	
	/**
	 * 担当営業テーブル共通DAO
	 */
	public TantouEigyouDao tantouEigyouDao;
	
	/**
	 * メール受信設定Dao
	 */
	public ReceiptMailDao receiptMailDao;
	
	/**
	 * 契約報告DAO
	 */
	public KeiyakuHoukokuDao keiyakuHoukokuDao;
	
	/**
	 * メール受信選択取得
	 */
	public int[] getTaMailKbn(final Hmmn00303Page page){
		
		return this.receiptMailDao.recMailAppByTaEigyoCd(page.taEigyoCd);
	}
	
	
	/**
	 * 担当営業更新登録データチェック
	 * @param  ページクラス
	 * @return 登録件数
	 */
	public void validateData(final Hmmn00303Page page)
	throws SRuntimeException{
		
		//アップロード画像ファイルのヴァリデーション
		this.hmCommonLogic.validateUploadImg(page.uploadedFile);
	}
	
	
	/**
	 * 担当営業変更
	 * @param  ページクラス
	 * @return 登録件数
	 */
	public int doUpdate(final Hmmn00303Page page)
	throws SRuntimeException,IOException{
		
		
		//ログインＩＤ変更時に先にコードだけ更新
		if( !page.taEigyoCdOld.equals(page.taEigyoCd) )updTaEigyoCd(page);
		
		int cnt = 0;	//登録結果件数
		
		//引数のチェック
		if(null == page) return cnt;
		
		//画面情報をテーブルDTOにセット
		final TantouEigyouDto dto = setTableDto(page);
		//登録
		try{
			cnt = this.tantouEigyouDao.update(dto);
		}catch (NotSingleRowUpdatedRuntimeException e){
			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}
		
		//メール受信区分登録
		setReceiptMail(page);
		//担当営業フォルダー(hm_data/manager/担当営業フォルダー)移動
		moveDirectory(page);
		
		return cnt;
	}

	/**
	 * 担当営業コード更新
	 * @param page
	 */
	private void updTaEigyoCd(final Hmmn00303Page page){
		
			try{
				this.tantouEigyouDao.updateTaEigyoCd(page.taEigyoCdOld, page.taEigyoCd, page.updDate);
			}catch (NotSingleRowUpdatedRuntimeException e){
				//排他エラー
				throw new SRuntimeException("Wapp0001");
			}
		
		
	}
	
	
	/**
	 * 画面情報をテーブルDTOに設定
	 * @param  ページクラス
	 * @return 登録件数
	 */
	private TantouEigyouDto setTableDto(final Hmmn00303Page page){

		TantouEigyouDto tantouEigyouDto = this.tantouEigyouDao.selectById(page.taEigyoCd);//new TantouEigyouDto();
		
		tantouEigyouDto.setTaName(page.taName);											//名前
		tantouEigyouDto.setTaRole(page.taRole);											//役割
		tantouEigyouDto.setTaEigyoCd(page.taEigyoCd);									//担当営業コード(ログインＩＤ)
		tantouEigyouDto.setTaPass(page.taPass);											//パスワード
		tantouEigyouDto.setTaMail(page.taMail);											//メールアドレス
		tantouEigyouDto.setTaTel1(page.taTel1);											//電話番号(市外局番)
//		tantouEigyouDto.setTaTel2(page.taTel2);											//電話番号(市内局番)
//		tantouEigyouDto.setTaTel3(page.taTel3);											//電話番号(利用者番号)
		tantouEigyouDto.setTaMTel1(page.taMTel1);										//携帯電話番号(0から3桁)
//		tantouEigyouDto.setTaMTel2(page.taMTel2);										//携帯電話番号(4から7桁)
//		tantouEigyouDto.setTaMTel3(page.taMTel3);										//携帯電話番号(8から11桁)
		tantouEigyouDto.setTaPostNo1(page.taPostNo1);									//郵便番号1
//		tantouEigyouDto.setTaPostNo2(page.taPostNo2);									//郵便番号2
		tantouEigyouDto.setTaAddCd(page.taAddCd);										//都道府県コード
		tantouEigyouDto.setTaAddress1(page.taAddress1);									//住所1
		tantouEigyouDto.setTaAddress2(page.taAddress2);									//住所2
		tantouEigyouDto.setTaAddress3(page.taAddress3);									//住所3
		tantouEigyouDto.setTaBikou(page.taBikou);										//備考
		tantouEigyouDto.setSysInfo(
				page.regUser, page.regDate, page.getTantouEigyouDto().getTaEigyoCd(), page.updDate);

		//イメージファイル名
		if(true == page.delOption){
			//削除指示のためクリア
			tantouEigyouDto.setTaImage(null);
		}else if(null != page.uploadedFile){
			//アップロードファイル名で
			tantouEigyouDto.setTaImage(GrFile.getFileName(page.uploadedFile.getName()));
		}else{
			//元のまま
			tantouEigyouDto.setTaImage(page.taImage);
		}
		
		
		return tantouEigyouDto;
	}

	
	/**
	 * メール区分を登録
	 * @param  ページクラス
	 * @return 登録件数
	 */
	private void setReceiptMail(final Hmmn00303Page page){

		//1度その担当者の全てのレコードを削除
		this.receiptMailDao.deleteById(page.taEigyoCd);
		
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
	
	/**
	 * 担当営業フォルダー(hm_data/manager/担当営業フォルダー)移動
	 * 担当営業ＩＤ変更時
	 * @param page
	 * @throws IOException
	 */
	private void moveDirectory( final Hmmn00303Page page )
	throws IOException{
		
		//担当営業コード変更時(hm_data/manager/担当営業フォルダー)移動
		if( !page.taEigyoCd.equals(page.taEigyoCdOld) ){
			//更新前の担当営業フォルダー
			String srcDirPath = 
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.TANTOU_EIGYOU_FOLDER__NAME + File.separator +
				page.taEigyoCdOld + File.separator  ;
			//更新後の担当営業フォルダー
			String destDirPath =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.TANTOU_EIGYOU_FOLDER__NAME + File.separator +
				page.taEigyoCd + File.separator  ;
			//フォルダー移動
			GrFile.moveDirectory(srcDirPath, destDirPath);
		}

	}
	
	/**
	 * 担当営業情報削除
	 * @param
	 * @return
	 */
	public int deleteById(Hmmn00303Page page)
	throws Exception{
	
		TantouEigyouDto dto = new TantouEigyouDto();
		dto.setPkey(page.taEigyoCdOld);								//キー情報の設定
		dto.setSysInfo(null, null, page.updUser, page.updDate);	//排他情報の設定

		//削除
		int cnt = 0;
		try{
			cnt = this.tantouEigyouDao.delete(dto);
		}catch (NotSingleRowUpdatedRuntimeException e){
    		//排他警告
			throw new SRuntimeException("Wapp0001");
    	}
		
		//担当営業フォルダーの削除
		deleteDirectory(page.taEigyoCdOld);
		
		return cnt;
	}	
	
	/**
	 * 担当営業フォルダー(hm_data/manager/担当営業コード)削除
	 * 担当営業削除時
	 * @param taEigyoCd
	 * @throws Exception
	 */
	private void deleteDirectory( String taEigyoCd )
	throws Exception{
		
		String delFilePath = 
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.TANTOU_EIGYOU_FOLDER__NAME + File.separator +
			taEigyoCd + File.separator  ;
		
		//フォルダー削除(hm_data/manager/担当営業コード)
		GrFile.del(delFilePath);
	}
	
}
