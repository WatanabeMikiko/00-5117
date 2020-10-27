/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 会員規約 ロジック
 */
package jp.co.groony.hm.web.hmml.hmml001;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.List;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.TemporaryReservationDao;
import jp.co.groony.hm.dao.TemporaryReservationDetailsDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.TemporaryReservationDetailsDto;
import jp.co.groony.hm.dto.TemporaryReservationDto;
import jp.co.groony.util.GrBase64;
import jp.co.groony.util.GrDes;

/**
 * PC用会員ページ － 会員規約 画面
 *
 *  @author abe
 *
 */
public class Hmml00100Logic extends Hmml001Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 一時会員予約 Dao
	 */
	public transient TemporaryReservationDao tempReservDao;

	/**
	 * 一時会員予約詳細 Dao
	 */
	public transient TemporaryReservationDetailsDao tempReservDetailDao;

	/**
	 * 会社 Dao
	 */
	public transient CompanyDao companyDao;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 復号化
	 * @param b64DesStr DESで暗号化され、さらにBase64でエンコードされた文字列
	 * @return 複合化した文字列
	 * @throws IOException, NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, IllegalBlockSizeException, BadPaddingException
	 */
	public String decrypt(String base64Str) throws IOException, NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, IllegalBlockSizeException, BadPaddingException {

		String seedKey = GrDes.createKey(this.hmCommonLogic.getStrParam(null, null, "des.seed.key.login.password"));
		return new String(GrDes.decrypt(GrBase64.decryptBASE64(base64Str), seedKey));
	}

	/**
	 * 一時会員予約番号から一時予約件数取得
	 * @param 一時会員予約番号
	 * @return 件数
	 */
	public Integer selectTempReservCount(Integer tempRegistNum){
		return this.tempReservDao.selectCountById(tempRegistNum);
	}

	/**
	 * 一時会員予約番号から一時予約取得
	 * @param 一時会員予約番号
	 * @return 顧客一時会員予約Dto
	 */
	public TemporaryReservationDto selectTempReserv(Integer tempRegistNum){
		return this.tempReservDao.selectById(tempRegistNum);
	}

	/**
	 * 一時会員予約番号から一時予約詳細取得
	 * @param 一時会員予約番号
	 * @return 顧客一時会員予約Dtoリスト
	 */
	public List<TemporaryReservationDetailsDto> selectTempReservDetails(Integer tempRegistNum) {
		return this.tempReservDetailDao.selectByTemporaryNo(tempRegistNum);
	}

	/**
	 * 会社取得
	 * @param companyCd
	 * @return 販促アプリの購入会社テーブル Dto
	 */
	public CompanyDto selectCompany(Integer companyCd){
		return this.companyDao.selectById(companyCd);
	}

}
