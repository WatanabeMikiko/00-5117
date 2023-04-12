/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma000;

import java.util.List;

import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.KokyakuSKey;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.util.GrStr;


/**
 * 顧客検索
 * @author ikemoto
 *
 */
public class Hmma00013Logic extends HmmaLogic {


	/**
	 * 顧客TBL DAO
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * 店舗グループDAO
	 */
	public TenpoGroupDao tenpoGroupDao;

	/**
	 * 全件数取得
	 * @return
	 */
	public int selectGoodsCnt(final Hmma00013Page page) {

		KokyakuSKey skey = this.setKokyakuSKey(page);

		return this.kokyakuDao.selCntBySchKeyAndKokyakuGrpItem(skey, null, null, null);
	}

	/**
	 * 顧客一覧取得
	 * @param
	 * @return
	 */
	public List<KokyakuDto> selectGoodsBySkey(final Hmma00013Page page){

		KokyakuSKey skey = this.setKokyakuSKey(page);

		return this.kokyakuDao.selPageBySchKeyAndKokyakuGrpItem( skey, page.sortType00013, (page.dispCntFrom-1), (page.dispCntTo-page.dispCntFrom+1), null, null, null);

	}

	/**
	 * 検索キーの設定
	 */
	private KokyakuSKey setKokyakuSKey(final Hmma00013Page page){

		KokyakuSKey skey = new KokyakuSKey();

		//住所カットサイズの取得
		Integer addCutSize = this.hmCommonLogic.getIntegerParam(page.getHansokuUserDto().getCompanyCd(), null, "hmma01700.add.cutsize");
		//メールアドレスカットサイズの取得
		Integer mailCutSize = this.hmCommonLogic.getIntegerParam(page.getHansokuUserDto().getCompanyCd(), null, "hmma01700.mail.cutsize");

		//顧客TBL 検索キー
		//ログイン者会社コードセット
		skey.setSchCompanyCd(page.getHansokuUserDto().getCompanyCd());
		//住所表示文字数
		skey.setCutAddressSize(addCutSize.intValue());
		//メールアドレス表示文字数
		skey.setCutMeilSize(mailCutSize.intValue());
		//顧客名セット
		String kyaName = page.kyaNameCond00013;
		if (kyaName != null) {
    		kyaName = kyaName.toLowerCase();
    		kyaName = kyaName.replace("　", "");
    		kyaName = kyaName.replace(" ", "");
    		kyaName = GrStr.AlphabetZenkakuToHankaku(kyaName);
		}
		skey.setSchKyaName(kyaName);
		//メールアドレスセット
		skey.setSchKyaMailAddress(page.kyaMailAddressCond00013);
		//住所セット
		skey.setSchKyaAddress(page.kyaAddressCond00013);
		//頭文字セット
		skey.setSchKyaKashira(page.schKashira00013);
		//会員番号
		skey.setSchKyaKaiinNo(page.kyaKaiinNo00013);

		//会員のみ
		skey.setSchKaiinFlg(true);

		// 限定検索設定：Ｃパラメータによる限定検索設定が有効かつログインユーザーの所属店舗グループが「全店」以外
		skey.setLimitedDisplayKokyaku1(page.isLimitedDisplayKokyaku1() & page.affiliationNotAllOffice);

		// ログインユーザー
		skey.setHansokuUserId(page.getHansokuUserDto().getHaUserId());

		// 所属店舗コード
		skey.setSchKokyakuOfficeCd(page.schKokyakuOfficeCd);

		return skey;
	}

	/**
	 * 指定された販促ユーザーの所属店舗グループを取得する
	 * @param companyCd 会社コード
	 * @param haUserId 販促ユーザーＩＤ
	 * @return 店舗グループ情報
	 */
	public TenpoGroupDto getUserTenpoGroup(Integer companyCd, String haUserId) {return this.tenpoGroupDao.selectSyozokuTenpoGroup(companyCd, haUserId);}

}
