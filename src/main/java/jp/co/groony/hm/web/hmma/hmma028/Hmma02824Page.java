package jp.co.groony.hm.web.hmma.hmma028;

import java.io.UnsupportedEncodingException;
import java.util.List;

import javax.faces.context.FacesContext;
import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.ReservationAccompanyDto;
import jp.co.groony.util.GrDate;

/**
 * 予約管理-新規会員ダイアログ（同行者用）
 * @author shirokawa
 */
public class Hmma02824Page extends Hmma02803Page {

	/**
	 * hmma02823とhmma02824で使用する戻りがhmma02825のフラグ
	 */
	@SubapplicationScope
	public boolean hmma02823Hmma02824BackHmma02825Flag;

	/**
	 * 編集中の同行者リスト
	 */
	@SubapplicationScope
	public List<ReservationAccompanyDto> reservationAccompanyEditItems;

	/**
	 * 顧客追加
	 * @return
	 * @throws UnsupportedEncodingException
	 */
	@Override
	public Class<?> doKyaInsert() throws UnsupportedEncodingException{

		//生年月日が入力されている場合
		if(this.kyaBirthdayYear != 0 || this.kyaBirthdayMonth != 0 || this.kyaBirthdayDay != 0){
			//生年月日整合性チェック
			String kyaBirthday = this.kyaBirthdayYear.toString() + "/" + this.kyaBirthdayMonth.toString() + "/" + this.kyaBirthdayDay.toString();
			if(!GrDate.isParseDate(kyaBirthday, HmConst.FORMAT_YYYYMMDD)){
				String[] args = {kyaBirthday};
				FacesMessageUtil.addInfoComponentMessage(FacesContext.getCurrentInstance(), "hmma02818Form:kyaBirthday", "Wapp1281", args);
				return null;
			}
			//生年月日設定
			this.kyaBirthday = GrDate.changeDate(this.kyaBirthdayYear, this.kyaBirthdayMonth, this.kyaBirthdayDay);
		}

		//顧客登録
		KokyakuDto kyaDto = this.hmma028RegistKokyakuLogic.insertKokyaku(this);

		if(kyaDto != null){

			// 顧客所属店舗マッピングテーブルにレコード追加
			this.hmma028RegistKokyakuLogic.insertKokyakuOfficeMapping(this, kyaDto.getKokyakuCd(), kyaDto.getKyaKaiinNo());

			this.kyaPublicKaiinNoDisp = kyaDto.getKyaPublicKaiinNo();

			//同行者リストに追加
			ReservationAccompanyDto reservationAccompany = new ReservationAccompanyDto();
			reservationAccompany.setKokyakuCd(kyaDto.getKokyakuCd());
			reservationAccompany.setRaKyaName(kyaDto.getKyaName());
			reservationAccompany.setRaKyaFurigana(kyaDto.getKyaFurigana());
			this.reservationAccompanyEditItems.add(reservationAccompany);

			this.insertFlg = true;

			if(this.rezeptLinkMode && !this.kokyakuRegistLinkFlag){
				this.rezeptLinkUrl =
					this.hmma028RegistKokyakuLogic.getRezeptLinkAddNewUrl(
							this.getHansokuUserDto().getCompanyCd(), this.officeCd, kyaDto.getKyaPrimaryKokyakuCd(), kyaDto.getKyaPublicKaiinNo(), this);
			}else{
				this.rezeptLinkUrl = null;
			}

			//保険区分表示フラグ
			this.insuranceKbnDisp = true;
		}

		return null;

	}

	/**
	 * 同行者編集へ
	 * @return
	 */
	@Override
	public Class<?> doNext(){
		return Hmma02825Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	public Class<?> doBack() {
		if(this.hmma02823Hmma02824BackHmma02825Flag) {
			return Hmma02825Page.class;
		}else {
			return Hmma02804Page.class;
		}
	}

	/**
	 * 会員選択ダイアログへ
	 * @return
	 */
	public Class<?> doHmma02823(){
		return Hmma02823Page.class;
	}

	/**
	 * 新規会員ダイアログへ
	 * @return
	 */
	public Class<?> doHmma02824(){
		return Hmma02824Page.class;
	}

}
