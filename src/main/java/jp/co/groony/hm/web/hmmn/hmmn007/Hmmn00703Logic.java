/**
 *
 */
package jp.co.groony.hm.web.hmmn.hmmn007;

import java.io.File;
import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.PopDesignDto;
import jp.co.groony.util.GrFile;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * DTPデザイン編集
 * @author ikemoto
 *
 */
public class Hmmn00703Logic extends Hmmn007Logic {


	/**
	 * 担当営業変更
	 * @param  ページクラス
	 * @return 登録件数
	 */
	public int doUpdate(final Hmmn00703Page page)
	throws SRuntimeException,IOException, InterruptedException {

		int cnt = 0;	//登録結果件数

		//引数のチェック
		if(null == page) return cnt;

		//画面情報をテーブルDTOにセット
		PopDesignDto dto = new PopDesignDto();

    	//カテゴリ番号
    	dto.setPcNo(page.pcNo);
    	//デザイン番号
    	dto.setPdNo(page.pdNo);
    	//デザイン名
    	dto.setPdName(null);
    	//デザイン画像
		if(null != page.uploadedFile){
			dto.setPdImage(GrFile.getFileName(page.uploadedFile.getName()));//イメージファイル
		} else {
			dto.setPdImage(page.pdImage);
		}

    	//画像サイズ更新
		dto.setPdSizeX(page.pdSizeX);
		dto.setPdSizeY(page.pdSizeY);
    	//縦フラグ
    	dto.setPdTateFlg(page.pdTateFlg);

    	//拡大比率
    	dto.setPdDispRate(1.0);
    	//表示順序
    	if (page.pdDispOrder != null) {
    		dto.setPdDispOrder(page.pdDispOrder);
    	} else {
    		//最大値の取得
    		Integer maxDispOrder = this.popDesignDao.selectMaxDispOrderByPcNoNotInclude(page.pcNo, page.pdNo);
    		if (maxDispOrder != null) {
    			dto.setPdDispOrder(maxDispOrder+1);
    		} else {
    			dto.setPdDispOrder(1);
    		}
    	}

    	dto.setRegUser(page.regUser);
    	dto.setRegDate(page.regDate);
    	dto.setUpdUser(page.getTantouEigyouDto().getTaEigyoCd());
    	dto.setTimestamp(page.updDate);

		//更新
		try{
			cnt = this.popDesignDao.update(dto);
		}catch (NotSingleRowUpdatedRuntimeException e){
			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		dto = new PopDesignDto();
		dto = this.popDesignDao.selectById(page.pcNo, page.pdNo);

		if (page.uploadedFile != null) {

			//変更前ファイルの削除
    		String oldPath =
    			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    			HmConst.POP_IMG_FOLDER_NAME + File.separator +
    			page.prePcno + File.separator + page.prePdImage;
			GrFile.del(oldPath);

    		double[] imgSize = this.imageUpload(page.uploadedFile, page.pcNo, page.pdNo);

        	//画像サイズ更新
    		dto.setPdSizeX(imgSize[0]);
    		dto.setPdSizeY(imgSize[1]);
    		//画像ファイル名の更新
    		dto.setPdImage(page.pdNo + "." + GrFile.getExtention(GrFile.getFileName(page.uploadedFile.getName())));

    		cnt = this.popDesignDao.update(dto);
		} else {

    		//カテゴリ番号の変更により画像フォルダの変更
			if (page.prePcno.compareTo(page.pcNo) != 0) {
        		String oldPath =
        			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
        			HmConst.POP_IMG_FOLDER_NAME + File.separator +
        			page.prePcno + File.separator + dto.getPdImage();

        		String newPath =
        			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
        			HmConst.POP_IMG_FOLDER_NAME + File.separator +
        			page.pcNo + File.separator + dto.getPdImage();
        		GrFile.moveFile(oldPath, newPath);
			}
		}

		return cnt;
	}

}
