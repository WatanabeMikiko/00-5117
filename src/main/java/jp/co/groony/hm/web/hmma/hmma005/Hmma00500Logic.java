/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma005;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.MgsmSendCountDao;
import jp.co.groony.hm.dao.SendMailMagazineDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.MgsmSendCountDto;
import jp.co.groony.hm.dto.SendMailMagazineDto;

/**
 * 配信メルマガ一覧画面
 * @author T.Anzawa
 *
 */
public class Hmma00500Logic extends Hmma005Logic {

	/**
	 * 配信メルマガTBL DAO
	 */
	public SendMailMagazineDao sendMailMagazineDao;

	/**
	 * 月別配信総数(DI対象)
	 */
	public MgsmSendCountDao mgsmSendCountDao;

	/**
	 * 配信メルマガ全件数取得
	 * @return
	 */
	public int selectSmgDataCnt(final Hmma00500Page page) {

		return this.sendMailMagazineDao.selCntBySchKey(
				page.getHansokuUserDto().getCompanyCd(),
				page.mgNoPd00500,page.schSmgTitle, page.schSmgSendStatus, page.schSmgSendDatetimeFrom, page.schSmgSendDatetimeTo, page.isLimitedDisplayKokyaku1, page.getHansokuUserDto().getHaUserId());
	}

	/**
	 * 配信メルマガ一覧取得
	 * @param
	 * @return
	 */
	public List<SendMailMagazineDto> selectSmgPage(final Hmma00500Page page){

		return this.sendMailMagazineDao.selPageBySchKey(
				page.getHansokuUserDto().getCompanyCd(),
				page.mgNoPd00500,page.schSmgTitle, page.schSmgSendStatus, page.schSmgSendDatetimeFrom, page.schSmgSendDatetimeTo, page.isLimitedDisplayKokyaku1, page.getHansokuUserDto().getHaUserId(),
				page.sortType00500,
				(page.dispCntFrom-1),
				(page.dispCntTo-page.dispCntFrom+1));
	}

	/**
	 * 配信メルマガ削除フラグ更新
	 * @param
	 * @return 削除フラグ=trueにした件数
	 */
	public int updSmgDelFlg(final Integer companyCd, final List<SendMailMagazineDto> smgItems, final boolean isLimitedDisplayKokyaku1, final HansokuUserDto huDto) throws IOException {

		//会社情報
		CompanyDto coDto = this.companyDao.selectById(huDto.getCompanyCd());
		//購入済み回数券数
    	Integer addCnt = this.hmCommonLogic.getIntegerParam(huDto.getCompanyCd(), null, "mg.adda.purchase.cnt");
    	addCnt = coDto.getCoMgKounyuCnt().intValue() * addCnt.intValue();

		//月間配信可能数
		Integer monthlyCnt = this.hmCommonLogic.getIntegerParam(huDto.getCompanyCd(), null, "mg.init.purchase.cnt");
		//毎月の配信数を加える
		if (coDto.getCoMgMonthlyAddCnt() != null && coDto.getCoMgMonthlyAddCnt() > 0) {
			monthlyCnt += (this.hmCommonLogic.getIntegerParam(null, null, "mg.add.monthly.purchase.cnt") * coDto.getCoMgMonthlyAddCnt());
		}

		//回数券利用数
		int coMgKounyuCntUse = 0;

		if (coDto.getCoMgKounyuCntUse() != null) {
			coMgKounyuCntUse = coDto.getCoMgKounyuCntUse();
		}

		int delTrueCnt = 0;
        for(SendMailMagazineDto smgDto : (List<SendMailMagazineDto>) smgItems){

       		//配信済みのメルマガが削除されたら回数券利用数を引く
        	if(smgDto.isSmgDelflg() &&
        			HmConst.SMG_SEND_STATUS_END.equals(smgDto.getSmgSendStatus()) &&
        			HmConst.SMG_SEND_STATUS_ERREND.equals(smgDto.getSmgSendStatus())) {

        		//配信月のメルマガ総配信数を取得
        		int allMgSendCnt = 0;
        		MgsmSendCountDto mgsmSendCountDto = mgsmSendCountDao.selectById(huDto.getCompanyCd(),
        				mailMagazineLogic.getSendMonth(huDto.getCompanyCd(), smgDto.getSmgSendDatetime()));
        		if (mgsmSendCountDto != null) {
        			allMgSendCnt = mgsmSendCountDto.getMgsmCount();
        		}

        		//配信月に配信予定の配信対象顧客数の合計を取得
        		int kokyakuCnt2 = this.mailMagazineLogic.getTotalCntForSendExpectedMg(
        				huDto.getCompanyCd(), smgDto.getSmgSendDatetime(), isLimitedDisplayKokyaku1, huDto.getHaUserId());


        		//月ごとの回数券利用数を取得（月ごとの配信済み＋予定数＋前回配信数－300）
        		//kokyakuCnt2には対象メルマガの配信数も含まれる
        		int monUseCnt =  allMgSendCnt + kokyakuCnt2 - monthlyCnt;

        		//配信件数を取得
        		int kokyakuCnt1 = this.mailMagazineLogic.selMgKokyakuCount(companyCd, smgDto.getMgNo());

        		//月ごとの回数券利用数が0以下ならば回数券を利用していないと判断できる
        		if (monUseCnt > 0) {
            		//月ごとの回数券利用数が配信件数を超えている場合は、配信件数すべてが回数券利用と判断できるので
            		//回数券利用数から配信数すべてを引く
            		if (monUseCnt >= kokyakuCnt1) {
            			coMgKounyuCntUse -= kokyakuCnt1;
            		} else {
            		//月ごとの回数券利用数より配信件数が多い場合は、配信数の一部を回数券利用にしたと判断できるので
            		//回数券利用数から月ごとの回数券利用数を引く
            			coMgKounyuCntUse -= monUseCnt;
            		}
        		}
        	}

        	//配信メルマガ削除フラグを更新
        	this.sendMailMagazineDao.updateSmgDelFlg(companyCd, smgDto.getSmgNo(), smgDto.isSmgDelflg(), huDto.getHaUserId());
        	if(smgDto.isSmgDelflg()) delTrueCnt++;
        }

        //回数券の利用数を更新
        coDto.setCoMgKounyuCntUse(coMgKounyuCntUse);
        this.companyDao.update(coDto);

		return delTrueCnt;
	}
}
