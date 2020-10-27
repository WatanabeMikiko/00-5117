/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma005;

import java.io.IOException;
import java.util.ArrayList;

import jp.co.groony.hm.dao.MgsmSendCountDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.MailMagazineDto;
import jp.co.groony.hm.dto.MgsmSendCountDto;


/**
 * 配信メルマガ作成画面
 * @author T.Anzawa
 *
 */
public class Hmma00516Logic extends Hmma005Logic {

	/**
	 * 月別配信総数(DI対象)
	 */
	public MgsmSendCountDao mgsmSendCountDao;

	/**
	 * 指定されたメルマガについて、メルマガを送信した場合にメルマガ配信数が上限を超えないかチェックする。
	 */
	public boolean isOverMaxMgSendCnt(Hmma00516Page page) throws IOException {

		boolean ret = false;

		//月間配信可能数
		Integer monthlyCnt = this.hmCommonLogic.getIntegerParam(page.getHansokuUserDto().getCompanyCd(), null, "mg.init.purchase.cnt");
		//毎月の配信数を加える
		CompanyDto coDto = companyDao.selectById(page.getHansokuUserDto().getCompanyCd());
		if (coDto.getCoMgMonthlyAddCnt() != null && coDto.getCoMgMonthlyAddCnt() > 0) {
			monthlyCnt += (this.hmCommonLogic.getIntegerParam(null, null, "mg.add.monthly.purchase.cnt") * coDto.getCoMgMonthlyAddCnt());
		}

		//配信月のメルマガ総配信数を取得
		int allMgSendCnt = 0;
		MgsmSendCountDto mgsmSendCountDto = mgsmSendCountDao.selectById(page.getHansokuUserDto().getCompanyCd(),
				mailMagazineLogic.getSendMonth(page.getHansokuUserDto().getCompanyCd(), page.smgSendDate));
		if (mgsmSendCountDto != null) {
			allMgSendCnt = mgsmSendCountDto.getMgsmCount();
		}

		//今回配信分の配信対象顧客数を取得
		MailMagazineDto mgDto = new MailMagazineDto();
        mgDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
        mgDto.setMgNo(page.mgNoPd);
        mgDto.setMgTargetTadd(page.mgTargetTadd);
        mgDto.setMgTargetKbn(page.mgTargetKbn);
        mgDto.setMgTargetKokbn(page.mgTargetKokbn);
        mgDto.setMgTargetSex(page.mgTargetSex);
        mgDto.setMgTargetArea(page.mgTargetArea);
        mgDto.setMgTargetJob(page.mgTargetJob);
        mgDto.setMgTargetGene(page.mgTargetGene);

		int kokyakuCnt1 = this.mailMagazineLogic.selCntTmpIndividualBySessionId(page.request.getRequestedSessionId());

		//配信月に配信予定の配信対象顧客数の合計を取得
		int kokyakuCnt2 = this.mailMagazineLogic.getTotalCntForSendExpectedMg(
				page.getHansokuUserDto().getCompanyCd(), page.smgSendDate, page.isLimitedDisplayKokyaku1, page.getHansokuUserDto().getHaUserId());

		if (page.coDtoItems == null) {
			page.coDtoItems = new ArrayList<CompanyDto>();
			page.coDtoItems.add(companyDao.selectById(page.getHansokuUserDto().getCompanyCd()));
		}
		//月300件を超えている場合は回数券を利用
		if (monthlyCnt < allMgSendCnt + kokyakuCnt1 + kokyakuCnt2) {
			//回数券を購入していない場合はエラー
			if (page.coDtoItems.get(0).getCoMgKounyuCnt() == null || page.coDtoItems.get(0).getCoMgKounyuCnt() <= 0) {
				ret = true;
			} else {
				//今回の回数件利用数
				int useCnt = 0;
				//配信済み、予定で300件までに達していない場合
				if (monthlyCnt >= allMgSendCnt + kokyakuCnt2) {
					useCnt = monthlyCnt - (allMgSendCnt + kokyakuCnt2);
					useCnt = kokyakuCnt1 - useCnt;
				} else {
				//配信済み、予定で300件以上配信している場合
					useCnt = kokyakuCnt1;
				}

				//回数券の利用回数から回数券の残数を取得
        		Integer addCnt = this.hmCommonLogic.getIntegerParam(page.getHansokuUserDto().getCompanyCd(), null, "mg.adda.purchase.cnt");
        		addCnt = page.coDtoItems.get(0).getCoMgKounyuCnt().intValue() * addCnt.intValue();
        		if (page.coDtoItems.get(0).getCoMgKounyuCntUse() == null) {
        			page.coDtoItems.get(0).setCoMgKounyuCntUse(0);
        		}
				Integer kaisuuZan = addCnt - page.coDtoItems.get(0).getCoMgKounyuCntUse();
				//回数券が足りない場合はエラー
				if (kaisuuZan < useCnt) {
					ret = true;
				} else {
					//回数券の利用回数を更新する
					page.coDtoItems.get(0).setCoMgKounyuCntUse(page.coDtoItems.get(0).getCoMgKounyuCntUse()+useCnt);
					ret = false;
				}
			}
		} else {
			ret = false;
		}

		return ret;
	}

}
