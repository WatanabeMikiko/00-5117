/**
 *
 */
package jp.co.groony.hm.web.hmmn.hmmn007;

import java.io.IOException;

import jp.co.groony.hm.dto.PopDesignDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

import org.seasar.framework.exception.SRuntimeException;

/**
 * DTPデザイン新規登録
 * @author ikemoto
 *
 */
public class Hmmn00701Logic extends Hmmn007Logic {

	/**
	 * DTPデザイン新規登録
	 * @param  ページクラス
	 * @return 登録件数
	 */
	public int doInsert(final Hmmn00701Page page)
	throws IOException, InterruptedException, SRuntimeException{

		int cnt = 0;	//登録結果件数

		//画面情報をテーブルDTOにセット
		PopDesignDto dto = new PopDesignDto();

    	//カテゴリ番号
    	dto.setPcNo(page.pcNo);
    	//デザイン名
    	dto.setPdName(null);
    	//デザイン画像
		if(null != page.uploadedFile){
			dto.setPdImage("dummy");
		}
    	//縦フラグ
    	dto.setPdTateFlg(page.pdTateFlg);

    	//画像横サイズ
    	dto.setPdSizeX(0.0);
    	//画像縦サイズ
    	dto.setPdSizeY(0.0);
    	//拡大比率
    	dto.setPdDispRate(1.0);
    	//表示順序
    	if (page.pdDispOrder != null) {
    		dto.setPdDispOrder(page.pdDispOrder);
    	} else {
    		//最大値の取得
    		Integer maxDispOrder = this.popDesignDao.selectMaxDispOrderByPcNo(page.pcNo);
    		if (maxDispOrder != null) {
    			dto.setPdDispOrder(maxDispOrder+1);
    		} else {
    			dto.setPdDispOrder(1);
    		}
    	}

    	//登録日付など
		dto.setSysInfo(
				page.getTantouEigyouDto().getTaEigyoCd(), GrDate.getSysTimestamp(), page.getTantouEigyouDto().getTaEigyoCd(), GrDate.getSysTimestamp());

		//登録
		cnt = this.popDesignDao.insert(dto);

		Integer pdNo = this.popDesignDao.getCurrvalPdNoSeq();

		dto = new PopDesignDto();
		dto = this.popDesignDao.selectById(page.pcNo, pdNo);

		double[] imgSize = this.imageUpload(page.uploadedFile, page.pcNo, pdNo);

    	//画像サイズ更新
		dto.setPdSizeX(imgSize[0]);
		dto.setPdSizeY(imgSize[1]);
		//画像ファイル名の更新
		dto.setPdImage(pdNo + "." + GrFile.getExtention(GrFile.getFileName(page.uploadedFile.getName())));

		cnt = this.popDesignDao.update(dto);

		return cnt;
	}

}
