package jp.co.groony.hm.web.hmma.hmma008;

import java.math.BigDecimal;
import java.util.List;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.dao.PrintUserDao;
import jp.co.groony.hm.dto.PrintUserDto;
import jp.co.groony.hm.dto.PrintUserTypeDto;
import jp.co.groony.util.GrDate;

/**
 * ユーザ定義用紙一覧 ロジック
 * @author shirokawa
 */
public class Hmma00820Logic extends Hmma008Logic {

	/**
	 * DMユーザ定義用紙テーブル共通DAO
	 */
	public PrintUserDao printUserDao;

	/**
	 * DMユーザ定義用紙全件数取得
	 * @return
	 */
	public int selectPutDataCnt(Integer companyCd) {

		return this.printUserDao.selCntByCo(companyCd);
	}

	/**
	 * DMユーザ定義用紙一覧取得
	 * @param
	 * @return
	 */
	public List<PrintUserDto> selectPutPage(final Hmma00820Page page){

		return this.printUserDao.selectByCoCd(
				page.getHansokuUserDto().getCompanyCd(),
				page.sortType00820,
				(page.dispCntFrom-1),
				(page.dispCntTo-page.dispCntFrom+1));
	}

	/**
	 * DMユーザ定義用紙削除
	 * @param
	 * @return
	 */
	public int deletePut(final List<PrintUserDto> userPaperItems){

		int delCnt = 0;
		for(PrintUserDto putDto : (List<PrintUserDto>) userPaperItems){
			//削除チェックありなら削除
			if(true == putDto.isDelFlg()){
				if(putDto.getSheetSpeciation().equals("1")){

					try{
						this.printUserDao.deletePut(putDto.getCompany_cd(),putDto.getPutNo());
						delCnt++;
					}catch (NotSingleRowUpdatedRuntimeException e){
						//排他エラー
						delCnt = 0;	//初期化
						throw new SRuntimeException("Wapp0001");
					}
				}else{
					try{
						this.printUserDao.deletePus(putDto.getCompany_cd(),putDto.getPutNo());
						delCnt++;
					}catch (NotSingleRowUpdatedRuntimeException e){
						//排他エラー
						delCnt = 0;	//初期化
						throw new SRuntimeException("Wapp0001");
					}

				}

			}
		}

		return delCnt;
	}

	/**
	 * テンプレートデータ追加
	 * @param companyCd
	 * @param userId
	 * @return
	 */
	public int insertTtemplateData(Integer companyCd, String userId){

		int cnt = 0;

		PrintUserTypeDto nengatate = new PrintUserTypeDto();
		nengatate.setCompanyCd(companyCd);
		nengatate.setPutName("年賀はがき");
		nengatate.setPutFormY(148d);
		nengatate.setPutFormX(100d);
		nengatate.setPutPrintDest(true);
		nengatate.setPutTextDest(true);
		nengatate.setPutAddWaku("3");
		nengatate.setPutPostSp(true);
		nengatate.setPutAtesaki(true);
		nengatate.setPutSashi(true);
		nengatate.setPutKouY(7.0555553d);
		nengatate.setPutKouX(5.997222d);
		nengatate.setPutAddNoY(12.6999995294118d);
		nengatate.setPutAddNoX(43.0388872941177d);
		nengatate.setPutAtesakiY(46.9194427058824d);
		nengatate.setPutAtesakiX(43.3916650588235d);
		nengatate.setPutSashiY(80.0805525882353d);
		nengatate.setPutSashiX(5.29166647058824d);
		nengatate.setPutFont("3");
		nengatate.setRegUser(userId);
		nengatate.setRegDate(GrDate.getSysTimestamp());
		nengatate.setUpdUser(userId);
		nengatate.setTimestamp(GrDate.getSysTimestamp());
		nengatate.setPutAtesakiAddY(32.4555543529412d);
		nengatate.setPutAtesakiAddX(76.5527749411765d);
		nengatate.setPutSashiAddY(69.8499974117647d);
		nengatate.setPutSashiAddX(19.7555548235294d);
		nengatate.setPutAtesakiTextP("0");
		nengatate.setPutAtesakiAddTextP("0");
		nengatate.setPutSashiTextP("0");
		nengatate.setPutSashiAddTextP("0");
		nengatate.setPutSashiAddNoY(133.349995058824d);
		nengatate.setPutSashiAddNoX(5.29166647058824d);
		nengatate.setPutPostCardStr("2");
		nengatate.setPutFontSizeAtePost(new BigDecimal(22));
		nengatate.setPutFontSizeAteAddress(new BigDecimal(14));
		nengatate.setPutFontSizeAte(new BigDecimal(20));
		nengatate.setPutFontSizeSashiPost(new BigDecimal(11));
		nengatate.setPutFontSizeSashiAddress(new BigDecimal(11.5));
		nengatate.setPutFontSizeSashi(new BigDecimal(12));
		nengatate.setPutFontStyle(false);
		nengatate.setPutTypeKbn("0");

		cnt += this.printUserTypeDao.insert(nengatate);

		return cnt;
	}

}
