/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma004;


import java.io.File;
import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CouponTemplateDao;
import jp.co.groony.hm.dto.CouponTemplateDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

import org.seasar.framework.exception.SRuntimeException;

/**
 * テンプレート新規登録画面ロジッククラス
 * @author ikemoto
 *
 */
public class Hmma00413Logic extends Hmma004Logic {

	/**
	 * クーポンテンプレートテーブル共通DAO
	 */
	public CouponTemplateDao couponTemplateDao;

	/**
	 * INSERTデータのテンプレート番号
	 */
	private Integer insCtNo;

	/**
	 * テンプレート新規登録
	 * @param  ページクラス
	 * @return 登録件数
	 */
	public int doInsert(final Hmma00413Page page)
	throws SRuntimeException{

		int cnt = 0;	//登録結果件数

		//画面情報をテーブルDTOにセット
		final CouponTemplateDto dto = setTableDto(page);

		//登録
		cnt = this.couponTemplateDao.insert(dto);

		//INSERTデータのテンプレートコードをメンバに設定
		this.insCtNo = new Integer(this.couponTemplateDao.getCurrvalCtNoSeq());

		return cnt;
	}

	/**
	 * 本文画像パスの変更
	 * @throws IOException
	 */
	public void updMgcTemplate(final Hmma00413Page page) throws IOException{

		this.couponTemplateDao.updateTextAndFooter(page.insCtNo, page.ctText);

	}


	/**
	 * 画面情報をテーブルDTOに設定
	 * @param  ページクラス
	 * @return 登録件数
	 */
	private CouponTemplateDto setTableDto(final Hmma00413Page page){

		CouponTemplateDto couponTemplateDto = new CouponTemplateDto();

		//mgTemplateDto.setMgNo(page.mgNoPd);
		couponTemplateDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		couponTemplateDto.setCtName(page.ctName);
		couponTemplateDto.setCtCouponHtml(page.ctText);

		couponTemplateDto.setSysInfo(
				page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(), page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());

		return couponTemplateDto;
	}

	public Integer getInsCtNo() {
		return insCtNo;
	}

	/**
	 * メール使用画像の一時フォルダを正規フォルダに移動する
	 * @throws IOException、SRuntimeException
	 */
	public void moveMgcttmp(final Hmma00413Page page) throws IOException{

		//テンポラリフォルダ再作成
		String srcDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			page.getHansokuUserDto().getCompanyCd() + File.separator + HmConst.CT_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + page.ctTempDir + File.separator +
			HmConst.IMAGE_FOLDER__NAME + File.separator;

		//メルマガフォルダ
		String destDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			page.getHansokuUserDto().getCompanyCd() + File.separator + HmConst.CT_FOLDER_NAME + File.separator +
			page.insCtNo + File.separator +
			HmConst.IMAGE_FOLDER__NAME + File.separator;

		//フォルダ移動
		GrFile.moveDirectory(srcDir, destDir);
		//一時フォルダの削除
		GrFile.del(srcDir);

	}

}
