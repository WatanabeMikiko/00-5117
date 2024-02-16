/**
 *
 */
package jp.co.groony.hm.logic;

import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Pattern;

import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GenerationDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.KokyakuOfficeMappingDao;
import jp.co.groony.hm.dao.TenpoGroupMappingDao;
import jp.co.groony.hm.dto.GenerationDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuOfficeMappingDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;



/**
 * 顧客共通ロジック
 * @author matuda
 *
 */
public class KokyakuLogic{
	/**
	 * 担当営業テーブル共通DAO
	 */
	public KokyakuDao kokyakuDao;
	/**
	 * 販売促進ユーザーDAO
	 */
	public HansokuUserDao hansokuUserDao;
	/**
	 * 店舗グループマッピングDAO
	 */
	public TenpoGroupMappingDao tenpoGroupMappingDao;
	/**
	 * 汎用マスタテーブルDAO
	 */
	public HanyouMastDao hanyouMastDao;

	/**
	 * 年代マスタテーブルDAO
	 */
	public GenerationDao generationDao;

	/**
	 * 顧客所属店舗マッピング DAO
	 */
	public KokyakuOfficeMappingDao kokyakuOfficeMappingDao;

	/**
	 * 顧客情報取得（key）
	 */
	public KokyakuDto selectById(final Integer companyCd, final Integer kokyakuCd){

		return this.kokyakuDao.selectById(companyCd, kokyakuCd);
	}

	/**
	 * 名前存在チェック
	 * @return
	 */
	public boolean chkKyaName(final Integer companyCd, final String chkKyaName, final String kyaKbn){

		//顧客名で検索
		int ret = this.kokyakuDao.selectByKyaName(companyCd, chkKyaName, kyaKbn).size();

		if(0==ret){
			return false;
		}else{
			return true;
		}
	}

	/**
	 * メール存在チェック
	 * @return
	 */
	public boolean chkKyaMailAddress(final Integer companyCd, final String chkKyaMailAddress ){

		if(chkKyaMailAddress == null) return false;

		//メールアドレスで検索
		int ret = this.kokyakuDao.selectByKyaMailAddress(companyCd, chkKyaMailAddress.toLowerCase()).size();

		if(0==ret){
			return false;
		}else{
			return true;
		}
	}

	/**
	 * 会員番号存在チェック
	 * @return
	 */
	public boolean chkKyaKaiinNo(final Integer companyCd, final String chkKyaKaiinNo){

		//会員番号で検索
		int ret = this.kokyakuDao.selectByKyaKaiinNo(companyCd, chkKyaKaiinNo).size();

		if(0==ret){
			return false;
		}else{
			return true;
		}
	}

	/**
	 * メールアドレスで顧客検索
	 * ※複数存在した場合は論理エラーとします。
	 * @author T.Anzawa
	 */
	public KokyakuDto selectByKyaMailAddress(final Integer companyCd, final String kyaMailAddress){

		List<KokyakuDto> kyaDtoList = this.kokyakuDao.selectByKyaMailAddress(companyCd, kyaMailAddress);
		if(0 == kyaDtoList.size()){
			return null;
		}else if(1 < kyaDtoList.size()){
			throw new SRuntimeException("Eapp0015");
		}else{
			return kyaDtoList.get(0);
		}
	}

	/**
	 * 販促ユーザの所属店舗から会員番号を作成
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	public String createKaiinNoByHaUser(final Integer companyCd, final String haUserId){
		//販促ユーザ取得
		HansokuUserDto hansokuUser = this.hansokuUserDao.selectById(companyCd, haUserId);
		//所属店舗グループ内の一番小さいオフィスコードを取得
		Integer officeCd = this.tenpoGroupMappingDao.selectOfficeCdByTenpoGroupNo(hansokuUser.getTenpoGroupNo());
		return this.createKaiinNoByOfficeCd(companyCd, officeCd);
	}

	/**
	 * オフィスコードから会員番号を作成
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public String createKaiinNoByOfficeCd(final Integer companyCd, final Integer officeCd){
		//顧客シーケンス取得
		String KyaKaiinNoSeq  = this.kokyakuDao.getNextvalKyaKaiinNoSeq();
		//組み合わせて会員番号を作成
		return officeCd.toString() + "-" + HmConst.POS_SERVER_TERM_ID + "-" + KyaKaiinNoSeq;
	}

	/**
	 * 会員番号を作成（引数なし）
	 * @return
	 */
	public String createKaiinNo(){
		//顧客シーケンス取得
		String KyaKaiinNoSeq  = this.kokyakuDao.getNextvalKyaKaiinNoSeq();
		//組み合わせて会員番号を作成
		return HmConst.POS_SERVER_OFFICE_CD + "-" + HmConst.POS_SERVER_TERM_ID + "-" + KyaKaiinNoSeq;
	}

	/**
	 * 携帯電話の番号か判定する
	 * true:携帯電話番号 false:携帯以外の電話番号
	 * @param tel
	 * @return
	 */
	public boolean isMobileTel(final String tel){
		//数字を抜き出す
		String telnum = tel.replaceAll("[^0-9]","");

		//先頭090,080,070で4桁目0以外の場合携帯電話の番号
		if(Pattern.matches("0[789]0[^0]*",telnum)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * アドレス区分取得
	 * @param mailAddress
	 * @return
	 */
	public String getMakKbn(String mailAddress){
		//メールドメイン取得
		String itemCd = mailAddress.substring(mailAddress.indexOf("@"));
		//汎用マスター携帯ドメイン一覧チェック
		HanyouMastDto dto = this.hanyouMastDao.selectById(HmConst.HCD_MOBILE_MAIL, itemCd);
		if( dto == null || GrStr.isBlank(dto.getItemName()) ){
			return HmConst.MAK_KBN_PC;
		}else{
			return HmConst.MAK_KBN_MB;
		}
	}

	/**
	 * 会員番号から公開会員番号を取得
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	public String getPublicKaiinNo(Integer companyCd, String kaiinNo){

		KokyakuDto kya = this.kokyakuDao.selectByKaiinNo(companyCd, kaiinNo);

		if(kya == null){
			return null;
		}

		return kya.getKyaPublicKaiinNo();

	}

	/**
	 * {会員番号:公開会員番号}が格納された会社単位のHashMapを作成し返す
	 * companyCdがnullだった場合は、要素0のMapではなくnullを返す
	 * @param companyCd 会社コード
	 * @return HashMap<String, String>
	 */
	public HashMap<String, String> getKyaPublicKaiinNoMap(Integer companyCd) {
		if (companyCd == null) {
			return null;
		}
		HashMap<String, String> publicKaiinNoMap = new HashMap<String, String>();
		List<KokyakuDto> publicKaiinNoList = this.kokyakuDao.selectKyaPublicKaiinNoList(companyCd);
		if (publicKaiinNoList != null) {
			for (KokyakuDto kokyakuForPublicKaiinNo : publicKaiinNoList) {
				String keyKaiinNo           = kokyakuForPublicKaiinNo.getKyaKaiinNo();
				String valuePublicKaiinNo   = kokyakuForPublicKaiinNo.getKyaPublicKaiinNo();
				publicKaiinNoMap.put(
						keyKaiinNo,
						valuePublicKaiinNo
				);
			}
		}
		return publicKaiinNoMap;
	}

	/**
	 * 顧客の年齢、年代を合わせる
	 * @param kokyakuDto
	 * @return
	 */
	public KokyakuDto mathcKokyakuAge(KokyakuDto kokyakuDto){

		//生年月日有り
		if(kokyakuDto.getKyaBirthday() != null){

			//生年月日により年代の更新
			kokyakuDto = this.mathcKokyakuAgeByBirthday(kokyakuDto);

		//年代のみ
		}else if(kokyakuDto.getKyaNendai() != null){

			//年代を合わせる処理が行われたことが無い
			if(kokyakuDto.getKyaTempBirthday() == null){

				//年代により年代の更新
				kokyakuDto = this.mathcKokyakuAgeByNendai(kokyakuDto);

			//年代を合わせる処理後に画面から年代が更新された
			}else if(!kokyakuDto.getKyaNendai().equals(this.getNendai(kokyakuDto.getKyaAge(), kokyakuDto.getCompanyCd()))) {

				//年代により年代の更新
				kokyakuDto = this.mathcKokyakuAgeByNendai(kokyakuDto);

			//[年代]による生年月日により年代を合わせる
			}else{

				//[年代]による生年月日により年代の更新
				kokyakuDto = this.mathcKokyakuAgeByBirthday(kokyakuDto);
			}
		}

		return kokyakuDto;
	}

	/**
	 * 生年月日による年代の更新
	 *
	 * @param kokyakuDto
	 */
	private KokyakuDto mathcKokyakuAgeByBirthday(KokyakuDto kokyakuDto) {

		Integer kyaAge = null;
		if (kokyakuDto.getKyaBirthday() != null) {
			kyaAge = this.getAgeFromBirthDay(kokyakuDto.getKyaBirthday());
		} else {
			kyaAge = this.getAgeFromBirthDay(kokyakuDto.getKyaTempBirthday());
		}

		String kyaNendai = this.getNendai(kyaAge, kokyakuDto.getCompanyCd());

		kokyakuDto.setKyaAge(kyaAge);
		kokyakuDto.setKyaNendai(kyaNendai);

		return kokyakuDto;
	}

	/**
	 * 年代による年代の更新
	 *
	 * @param kokyakuDto
	 */
	private KokyakuDto mathcKokyakuAgeByNendai(KokyakuDto kokyakuDto) {

		//[年代]による年齢
		Integer kyaAge = this.getAgeByNendai(kokyakuDto.getKyaNendai());
		if (kyaAge == null) {
			return kokyakuDto;
		}
		//[年代]による生年月日
		Integer regYear = Integer.parseInt(new SimpleDateFormat("yyyy").format(kokyakuDto.getRegDate()));
		Date kyaTempBirthday = GrDate.changeDate((regYear-kyaAge),1,1);

		kyaAge = this.getAgeFromBirthDay(kyaTempBirthday);

		String kyaNendai = getNendai(kyaAge, kokyakuDto.getCompanyCd());

		kokyakuDto.setKyaAge(kyaAge);
		kokyakuDto.setKyaTempBirthday(kyaTempBirthday);
		kokyakuDto.setKyaNendai(kyaNendai);

		return kokyakuDto;
	}

	/**
	 * 生年月日から年齢取得
	 *
	 * @param birthDay
	 * @param nowDate
	 * @return
	 */
	private Integer getAgeFromBirthDay(Date birthDay) {

		if (birthDay == null) {
			return -1;
		}

		Calendar nowDateCal = Calendar.getInstance();
		nowDateCal.setTimeInMillis(System.currentTimeMillis());

		Calendar birthDayCal = Calendar.getInstance();
		birthDayCal.setTime(birthDay);

		Integer age = nowDateCal.get(Calendar.YEAR) - birthDayCal.get(Calendar.YEAR);

		if (nowDateCal.get(Calendar.MONTH) == birthDayCal.get(Calendar.MONTH)) {
			if (nowDateCal.get(Calendar.DATE) < birthDayCal.get(Calendar.DATE)) {
				age--;
			}
		} else if (nowDateCal.get(Calendar.MONTH) < birthDayCal.get(Calendar.MONTH)) {
			age--;
		}

		nowDateCal = null;
		birthDayCal = null;

		return age;
	}

	/**
	 * 生年月日から年代取得
	 *
	 * @param age
	 * @return
	 */
	private String getNendai(Integer age, Integer companyCd) {

		String nendai = null;

/* Change start n.shinki 年代マスタの設定 */
//		if (age <= 14) {
//
//			nendai = HmConst.KYA_NENDAI_UNDER_14;
//		} else if (age >= 15 && age <= 19) {
//
//			nendai = HmConst.KYA_NENDAI_15_19;
//		} else if (age >= 20 && age <= 29) {
//
//			nendai = HmConst.KYA_NENDAI_20_29;
//		} else if (age >= 30 && age <= 45) {
//
//			nendai = HmConst.KYA_NENDAI_30_45;
//		} else if (age >= 46 && age <= 65) {
//
//			nendai = HmConst.KYA_NENDAI_46_65;
//		} else if (age >= 66) {
//
//			nendai = HmConst.KYA_NENDAI_OVER_66;
//		}

		//年代マスタから年代リストを取得する
		List<GenerationDto> generationDto = this.generationDao.selectListByCompanyCdSortHabaDesc( companyCd );

		for (GenerationDto dto : generationDto) {
			//比較演算子が「未満」の場合
			if (dto.getOperatorKbn().equals(HmConst.OPERATOR_KBN_LESS) ) {
				if (age < dto.getGenHaba()) {
					nendai = dto.getGenerationCd();
					break;
				}
			} else {
				if (age >= dto.getGenHaba()) {
					nendai = dto.getGenerationCd();
					break;
				}
			}
		}
/* Change end n.shinki 年代マスタの設定 */

		return nendai;
	}

	/**
	 * 年代による仮の年齢
	 *
	 * @param age
	 * @return
	 */
	private Integer getAgeByNendai(String nendai) {

		//14歳以下：14歳
		if (HmConst.KYA_NENDAI_UNDER_14.equals(nendai)) {
			return 14;

		//15歳～19歳：18歳
		} else if (HmConst.KYA_NENDAI_15_19.equals(nendai)) {
			return 18;

		//20歳～29歳：25歳
		} else if (HmConst.KYA_NENDAI_20_29.equals(nendai)) {
			return 25;

		//30歳～45歳：38歳
		} else if (HmConst.KYA_NENDAI_30_45.equals(nendai)) {
			return 38;

		//46歳～65歳：55歳
		} else if (HmConst.KYA_NENDAI_46_65.equals(nendai)) {
			return 55;

		//66歳以上：66歳
		} else if (HmConst.KYA_NENDAI_OVER_66.equals(nendai)) {
			return 66;
		} else {
			return null;
		}
	}

	/**
	 * 所属店舗設定
	 * @param companyCd
	 * @param kokyakuItems
	 */
	public void setKokyakuOfficeStr(Integer companyCd, List<KokyakuDto> kokyakuItems) {
		List<Integer> kokyakuCdList = new ArrayList<Integer>();
		for (KokyakuDto kDto : kokyakuItems) {
			kokyakuCdList.add(kDto.getKokyakuCd());
		}
		if (kokyakuCdList.size() > 0) {
			List<KokyakuOfficeMappingDto> komList = this.kokyakuOfficeMappingDao.selectOfNameDispByKokyakuCd(companyCd,
					kokyakuCdList);
			Integer kokyakuCd = null;
			String kokyakuOfficeStr = "";
			for (KokyakuOfficeMappingDto komDto : komList) {
				if (kokyakuCd == null || !kokyakuCd.equals(komDto.getKokyakuCd())) {
					if (kokyakuCd != null) {
						for (KokyakuDto kDto : kokyakuItems) {
							if (kokyakuCd.equals(kDto.getKokyakuCd())) {
								kDto.setKokyakuOfficeStr(kokyakuOfficeStr);
								break;
							}
						}
					}
					kokyakuCd = komDto.getKokyakuCd();
					kokyakuOfficeStr = "";
				}
				if (kokyakuOfficeStr.length() > 0)
					kokyakuOfficeStr += "/";
				kokyakuOfficeStr += komDto.getOfNameDisp();
			}
			if (kokyakuCd != null) {
				for (KokyakuDto kDto : kokyakuItems) {
					if (kokyakuCd.equals(kDto.getKokyakuCd())) {
						kDto.setKokyakuOfficeStr(kokyakuOfficeStr);
						break;
					}
				}
			}
		}
	}
}
