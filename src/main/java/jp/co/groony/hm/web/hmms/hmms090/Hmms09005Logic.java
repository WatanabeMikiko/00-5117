/**
 *
 */
package jp.co.groony.hm.web.hmms.hmms090;

import java.sql.Timestamp;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.OcrKokyakuEditTermDao;
import jp.co.groony.hm.dto.OcrKokyakuEditTermDto;
import jp.co.groony.util.GrDate;

import org.apache.log4j.Logger;



/**
 * 他社レセコン連携
 * QRコードを表示する前に実行
 * 顧客編集中テーブル作成
 *
 * これはレセコン用（POSはs2axis2の[createOutsideRezeptOcrKokyakuQrcode()]でやってる）
 *
 */
public class Hmms09005Logic extends Hmms090Logic {

/*----------------------------------------------*/
/* 変数											*/
/*----------------------------------------------*/


	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms09005Logic.class);


/*----------------------------------------------*/
/* メンバ変数（Logic）							*/
/*----------------------------------------------*/


/*----------------------------------------------*/
/* メンバ変数（DAO）							*/
/*----------------------------------------------*/

	/**
	 * OCR顧客編集中テーブルDao
	 */
	public OcrKokyakuEditTermDao ocrKokyakuEditTermDao;


/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/

	/**
	 * OCR顧客編集中の登録
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param exeKbn
	 * @param editPkKokyakuCd
	 * @param editOutsideRezeptKokyakuCd
	 * @param rezeptLinkKey
	 * @return
	 */
	public void ocrStartPost(Integer companyCd, Integer officeCd,
			String exeKbn, String editPkKokyakuCd, String editOutsideRezeptKokyakuCd, String rezeptLinkKey) {

		OcrKokyakuEditTermDto ocrKokyakuEditTermDto = this.ocrKokyakuEditTermDao.selectById(companyCd, officeCd, exeKbn, editPkKokyakuCd, editOutsideRezeptKokyakuCd);
		if (ocrKokyakuEditTermDto == null) {

			ocrKokyakuEditTermDto = new OcrKokyakuEditTermDto();
			Timestamp timestamp = GrDate.getSysTimestamp();

			//会社コード
			ocrKokyakuEditTermDto.setCompanyCd(companyCd);
			//店舗コード
			ocrKokyakuEditTermDto.setOfficeCd(officeCd);
			//起動区分
			ocrKokyakuEditTermDto.setExeKbn(exeKbn);
			//PK顧客コード
			ocrKokyakuEditTermDto.setEditPkKokyakuCd(editPkKokyakuCd);
			//レセコン患者識別コード
			ocrKokyakuEditTermDto.setEditOutsideRezeptKokyakuCd(editOutsideRezeptKokyakuCd);
			//顧客連携キー
			ocrKokyakuEditTermDto.setRezeptLinkKey(rezeptLinkKey);
			ocrKokyakuEditTermDto.setRegUser(HmConst.WEB_SYSTEM_USERID);
			ocrKokyakuEditTermDto.setRegDate(timestamp );
			ocrKokyakuEditTermDto.setUpdUser(HmConst.WEB_SYSTEM_USERID);
			ocrKokyakuEditTermDto.setTimestamp(timestamp );

			this.ocrKokyakuEditTermDao.insert(ocrKokyakuEditTermDto);
		}

	}
}
