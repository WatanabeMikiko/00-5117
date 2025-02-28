package jp.co.groony.hm.web.hmma.hmma028;

import java.util.List;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.ReservationAccompanyDto;

/**
 * 予約管理-会員選択ダイアログ（同行者用）
 * @author shirokawa
 */
public class Hmma02823Page extends Hmma02802Page {

	/**
	 * hmma02823とhmma02824で使用する戻りがhmma02825のフラグ
	 */
	@SubapplicationScope
	public boolean hmma02823Hmma02824BackHmma02825Flag;

	/**
	 * ダイアログメッセージ
	 */
	@PageScope
	public String alertMessage = null;

	/**
	 * 編集中の同行者リスト
	 */
	@SubapplicationScope
	public List<ReservationAccompanyDto> reservationAccompanyEditItems;

	/**
	 * 会員選択
	 * @return
	 */
	@Override
	public Class<?> doKyaSelect(){
		//選択された会員を設定
		KokyakuDto kya = this.kokyakuItems.get(this.kokyakuIndex);

		for(ReservationAccompanyDto reservationAccompany : this.reservationAccompanyEditItems) {
			if(kya.getKokyakuCd().equals(reservationAccompany.getKokyakuCd())) {
				this.alertMessage = "同じ顧客が選択されました。\n顧客を選択し直してください";
				return null;
			}
		}

		//同行者リストに追加
		ReservationAccompanyDto reservationAccompany = new ReservationAccompanyDto();
		reservationAccompany.setKokyakuCd(kya.getKokyakuCd());
		reservationAccompany.setRaKyaName(kya.getKyaName());
		reservationAccompany.setRaKyaFurigana(kya.getKyaFurigana());
		this.reservationAccompanyEditItems.add(reservationAccompany);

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

	/**
	 * 会員のオンクリックイベント
	 * @return
	 */
	@Override
	public String getdoKyaSelectLinkOnclick() {
		String ret = super.getdoKyaSelectLinkOnclick();
		if(ret != null) {
			ret = ret.replace( "hmma02802Form", "hmma02823Form");
		}
		return ret;
	}

	/**
	 * 電話番号
	 * @return
	 */
	@Override
	public String getkyaTel(){
		//顧客一覧の外で使用された場合の対策
		if(this.kokyakuIndex == null) {
			return null;
		}
		return super.getkyaTel();
	}

}
