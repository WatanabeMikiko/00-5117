/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma005;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.MailSignatureDao;
import jp.co.groony.hm.dao.MgBakIndividualDao;
import jp.co.groony.hm.dao.MgTmpIndividualDao;
import jp.co.groony.hm.dao.MgsmSendCountDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.MailSignatureDto;
import jp.co.groony.hm.dto.MgsmSendCountDto;
import jp.co.groony.util.GrFile;


/**
 * 配信メルマガ編集画面
 * @author T.Anzawa
 *
 */
public class Hmma00504Logic extends Hmma005Logic {

	/**
	 * 月別配信総数(DI対象)
	 */
	public MgsmSendCountDao mgsmSendCountDao;

	/**
	 * メルマガ署名(DI対象)
	 */
	public MailSignatureDao mailMagazineSignatureDao;

	/**
	 * テンポラリ配信リスト
	 */
	public MgTmpIndividualDao mgTmpIndividualDao;

	/**
	 * テンポラリ配信リストバックアップ
	 */
	public MgBakIndividualDao mgBakIndividualDao;


	/**
	 * 配信メルマガ添付画像フォルダのの画像ファイル名取得
	 * ※フォルダ内には画像が1つのみの前提
	 * @return 無い場合はNULL返却
	 * @throws IOException
	 */
	public String getSmgImage(final Integer smgNo, final HansokuUserDto huDto) throws IOException{

		//配信メルマガ添付画像フォルダ
		String smgImageDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.SMG_FOLDER_NAME + File.separator +
			smgNo.toString() + File.separator +
			HmConst.SMG_IMG_FOLDER_NAME;

		//フォルダ内から画像ファイルを取得
		List<File> imgList = GrFile.getFileListInDir(smgImageDir);
		if(null == imgList || 0 == imgList.size()){
			return null;
		}else{
			return imgList.get(0).getName();	//※フォルダ内には画像が1つのみの前提
		}
	}

	/**
	 * 配信メルマガ添付画像フォルダから配信メルマガ添付画像テンポラリフォルダに画像ファイルをコピーする
	 * ※配信メルマガ添付画像テンポラリフォルダは再作成されます。
	 *
	 * @throws IOException,SRuntimeException
	 */
	public void copySmgImage2Smgtmp(final Integer smgNo, final HansokuUserDto huDto) throws IOException{

		String td = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.SMG_FOLDER_NAME + File.separator +
			smgNo.toString() + File.separator +
			HmConst.SMG_IMG_FOLDER_NAME;

		//作業フォルダーへファイルをコピー
		//コピー元（配信メルマガ添付画像テンポラリフォルダの画像）
		String smgtmpImage =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.SMG_FOLDER_NAME + File.separator +
			HmConst.SMG_IMGTEMP_FOLDER_NAME + "_" + huDto.getHaUserId();
		GrFile.del(smgtmpImage);
		GrFile.makeDirectory(smgtmpImage);

		//コピー
		GrFile.copyDirectory(td, smgtmpImage);

	}

	/**
	 * 指定されたメルマガについて、メルマガを送信した場合にメルマガ配信数が上限を超えないかチェックする。
	 */
	public boolean isOverMaxMgSendCnt(Hmma00504Page page) throws IOException {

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
		int kokyakuCnt1 = mailMagazineLogic.selCntTmpIndividualBySessionId(page.request.getRequestedSessionId());

		//配信月に配信予定の配信対象顧客数の合計を取得
		int kokyakuCnt2 = this.mailMagazineLogic.getTotalCntForSendExpectedMg(
				page.getHansokuUserDto().getCompanyCd(), page.smgSendDate, page.isLimitedDisplayKokyaku1, page.getHansokuUserDto().getHaUserId());

		//当メルマガ更新前の配信予定を引く
		kokyakuCnt2 -= page.initSendCnt;

		//回数券利用数
		int coMgKounyuCntUse = 0;
		if (page.coDtoItems == null) {
			page.coDtoItems = new ArrayList<CompanyDto>();
			page.coDtoItems.add(companyDao.selectById(page.getHansokuUserDto().getCompanyCd()));
		}
		if (page.coDtoItems.get(0).getCoMgKounyuCntUse() != null) {
			coMgKounyuCntUse = page.coDtoItems.get(0).getCoMgKounyuCntUse();
		}
		//更新前の回数券利用数を引く
		//月ごとの回数券利用数を取得（月ごとの配信済み＋予定数＋更新前配信数－300）
		int monUseCnt =  allMgSendCnt + kokyakuCnt2 + page.initSendCnt - monthlyCnt;
		//月ごとの回数券利用数が0以下ならば回数券を利用していないと判断できる
		if (monUseCnt > 0) {
    		//月ごとの回数券利用数が更新前の配信件数を超えている場合は、更新前配信件数すべてが回数券利用と判断できるので
    		//回数券利用数から更新前配信数すべてを引く
    		if (monUseCnt >= page.initSendCnt) {
    			coMgKounyuCntUse -= page.initSendCnt;
    		} else {
    		//月ごとの回数券利用数より更新前の配信件数が多い場合は、配信数の一部を回数券利用にしたと判断できるので
    		//回数券利用数から月ごとの回数券利用数を引く
    			coMgKounyuCntUse -= monUseCnt;
    		}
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
					page.coDtoItems.get(0).setCoMgKounyuCntUse(coMgKounyuCntUse + useCnt);
					ret = false;
				}
			}
		} else {
			ret = false;
		}

		return ret;
	}

	/**
	 * メルマガ配信除外顧客検索
	 * @param Integer addDspSize[任意] : 住所カットサイズ（指定しない場合はNULL）
	 * @return
	 */
	public List<KokyakuDto> selMgExceptKokyaku(final Integer companyCd, final Integer mgNo, final String schKyaMailAddress, final String schKyaName, final Integer addDspSize){

		Integer dispCnt = this.hmCommonLogic.getIntegerParam(companyCd, null, "mg.except.kokyaku.limit");

		int paddDspSize = 0;
		if(null == addDspSize){
			paddDspSize = 10000;
		}else{
			paddDspSize = addDspSize.intValue();
		}
		//検索キーの設定
		return this.kokyakuDao.selPageMgExceptKokyaku(companyCd, mgNo, schKyaMailAddress, schKyaName, paddDspSize, HmConst.SORT_MAIL_ADDRESS_ASC, 0, dispCnt);
	}

	/**
	 * メルマガ署名の一覧を返す
	 *
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> getMgSignatureDtoList(Integer companyCd) {

		List<MailSignatureDto> list = this.mailMagazineSignatureDao.selectAllOnCompany( companyCd );
		List<FormListDto> retList = new ArrayList<FormListDto>();

       	for(MailSignatureDto dto : (List<MailSignatureDto>) list) {
       		retList.add(new FormListDto(dto.getSigName(), dto.getSigNo().toString()));
       	}

       	return retList;
	}

	/**
	 * メルマガ署名の取得
	 *
	 * @param companyCd
	 * @return
	 */
	public MailSignatureDto getMgSignatureDto(Integer companyCd, Integer mmsNo) {

		return mailMagazineSignatureDao.selectById(companyCd, mmsNo);
	}

	/**
	 * 配信リストからテンポラリ配信リストを登録
	 * @param mgNo
	 * @param companyCd
	 * @param userId
	 * @param sessionId
	 */
	public void regMgTmpIndividual(int mgNo, int  companyCd, String userId, String sessionId) {
		this.mgTmpIndividualDao.deleteBySessionId(sessionId);
		this.mgBakIndividualDao.deleteBySessionId(sessionId);
		this.mgTmpIndividualDao.insertMgTmpIndividualByReal(mgNo, companyCd, userId, sessionId);
	}
}
