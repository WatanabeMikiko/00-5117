/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma004;

import jp.co.groony.hm.dao.MgExceptionDao;
import jp.co.groony.hm.dao.MgIndividualDao;
import jp.co.groony.hm.dto.MailMagazineDto;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;
import jp.co.groony.util.GrStr;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;





/**
 * メルマガ管理－購読フォーム　ロジック
 * @author ikemoto
 *
 */
public class Hmma00460Logic extends Hmma004Logic {

	/**
	 * 配信除外顧客TBL DAO
	 */
	public MgExceptionDao mgExceptionDao;
	/**
	 * 個別指定配信顧客TBL DAO
	 */
	public MgIndividualDao mgIndividualDao;
	/**
	 * ダイナミックタスク制御用共通ロジック（API）
	 */
	public transient HmDynamicTaskLogic hmDynamicTaskLogic;


	/**
	 * 購読フォーム情報の取得
	 * @param  ページクラス
	 * @return メルマガTBLの登録件数
	 */
	public MailMagazineDto getFormInfo(final Integer companyCd, final Integer mgNo)
	throws SRuntimeException{
		return this.mailMagazineDao.selectById(companyCd, mgNo);
	}

	/**
	 * 購読フォーム更新
	 * @param  ページクラス
	 * @return メルマガTBLの登録件数
	 */
	public int doUpdate(final Hmma00460Page page)
	throws SRuntimeException{

		int cnt = 0;	//更新結果件数

		//読者グループを取得
		MailMagazineDto mgDto = this.getFormInfo(page.getHansokuUserDto().getCompanyCd(), page.mgNoPd00460);
		//画面の購読フォーム情報をテーブルDTOにセット

        //設置タイプ
        mgDto.setMgHtmltype(page.linktype);
        //メールアドレス
        mgDto.setMgIMailaddress(page.maddflg);
        //名前
        mgDto.setMgIName(page.nameflg);
        //電話番号
        mgDto.setMgITel(page.telflg);
        //携帯電話
        mgDto.setMgICell_tel(page.mphoneflg);
        //生年月日
        mgDto.setMgIBirthday(page.birthflg);
        //性別
        mgDto.setMgISex(page.sexflg);
        //郵便番号
        mgDto.setMgIPostNo(page.postflg);
        //都道府県
        mgDto.setMgIAddCd(page.addcdflg);
        //住所１
        mgDto.setMgIAdd1(page.add1flg);
        //住所２
        mgDto.setMgIAdd2(page.add2flg);
        //住所３
        mgDto.setMgIAdd3(page.add3flg);
        //職業
        mgDto.setMgIJob(page.jobflg);
        //備考
        mgDto.setMgINote(page.bikoflg);
        //リンクテキスト
        mgDto.setMgLinkText(page.linktextstr);
        //空メール登録リンクテキスト
        mgDto.setMgEmpRegLinkText(page.empMailReglinktextstr);
        //空メール解除リンクテキスト
        mgDto.setMgEmpQuiLinkText(page.empMailQuitlinktextstr);
        //背景色
        mgDto.setMgBackGroundColor(page.bgcolfield);
        //文字色
        mgDto.setMgCharColor(page.fontcolfield);
        //ボーダー色
        mgDto.setMgBoderColor(page.bdcolfield);

        // 埋め込み用お知らせテキスト
        mgDto.setAnnounceTextFrame(GrStr.newlineToBrtag(page.announceTextFrame));
        // PCリンク用お知らせテキスト
        mgDto.setAnnounceTextPcLink(GrStr.newlineToBrtag(page.announceTextPcLink));
        // 携帯リンク用お知らせテキスト
        mgDto.setAnnounceTextMoLink(GrStr.newlineToBrtag(page.announceTextMoLink));
        // 空メール用お知らせテキスト
        mgDto.setAnnounceTextEmpt(GrStr.newlineToBrtag(page.announceTextEmpt));
        // 備考項目名
        mgDto.setBikouItemName(page.bikouItemName);

        //2010/05/27 ikemoto 空メール送信で登録するとメールアドレス入力チェックが外れていたので追加
        if ("4".equals(page.linktype)) {
        	mgDto.setMgIMailaddress(true);
        }
		//読者グループ情報更新
		try{
			cnt = this.mailMagazineDao.update(mgDto);
		}catch (NotSingleRowUpdatedRuntimeException e){
			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}


		return cnt;
	}

}
