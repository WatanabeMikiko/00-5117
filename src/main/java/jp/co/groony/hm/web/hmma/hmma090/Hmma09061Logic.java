/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.ArrayList;
import java.util.List;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.PosTermDao;
import jp.co.groony.hm.dto.PosTermDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;



/**
 * 端末設定
 * @author shimajiri;2010/12/07
 *
 */
public class Hmma09061Logic extends Hmma090Logic {

	/**
	 * ＰＯＳ端末情報 Dao
	 * @author shimajiri;2010/12/07
	 */
	public PosTermDao posTermDao;

	/**
	 * 会社情報 Dao
	 * @author shimajiri;2010/12/03
	 */
	public CompanyDao companyDao;

	/**
	 * 端末リスト取得
	 * @author shimajiri;2010/12/07
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public List<PosTermDto> getPosTermList(Integer companyCd,Integer officeCd){
		List<PosTermDto> list = new ArrayList<PosTermDto>();
		list = this.posTermDao.selectOfficeTermList(companyCd, officeCd);

		return list;
	}

	/**
	 * 更新
	 * @author shimajiri;2010/12/07
	 * @param posTermList
	 * @param posTermNewList
	 * @return
	 */
	public int updPosTerm(List<PosTermDto> posTermList,List<PosTermDto> posTermNewList,String updUser){
		Integer res = 0;
		// 同じ端末検索
		for(PosTermDto dto:posTermList){
			for (PosTermDto dto2 : posTermNewList) {
				// 同期番号で
				if(dto.getPotTermIdPara().equals(dto2.getPotTermIdPara()) == false ){
					continue;
				}
				// 更新フラグ
				boolean insFlg = false;
				if(dto.getPotTermId().equals(dto2.getPotTermId()) == false ){

					insFlg = true;
				}
				if( dto.getTermName().equals(dto2.getTermName()) == false ){
					insFlg = true;
				}
				if( (dto.isSyncFlag() == dto2.isSyncFlag()) == false ){
					insFlg = true;
				}
				if( dto.getPotModelKbn().equals(dto2.getPotModelKbn()) == false ){
					insFlg = true;
				}
				if( (dto.isCancelReceivableApplyFlag() == dto2.isCancelReceivableApplyFlag()) == false ){
					insFlg = true;
				}
				if(insFlg){
					// 更新
					try{
						res +=
							this.posTermDao.updateTermId(
									dto.getCompanyCd(),
									dto2.getOfficeCd(),
									dto.getPotTermId(),
									dto2.getPotTermId(),
									GrDate.getSysTimestamp(),
									updUser,dto2.getTermName(),
									dto2.isSyncFlag(),
									dto2.getPotModelKbn()
									,dto2.isCancelReceivableApplyFlag());
					}catch(NotSingleRowUpdatedRuntimeException e){
						// 排他エラー
						throw new SRuntimeException("Wapp0001");
					}
					// SQLから更新時の排他エラーが出ない時のため、自前エラー排出
					if(res.equals(0)){
						// 排他エラー
						throw new SRuntimeException("Wapp0001");
					}
					break;
				}


			}
		}
		return res;

	}

	/**
	 * 削除
	 * @author shimajiri;2010/12/07
	 * @param posTermList
	 * @return
	 */
	public int delPosTerm(Integer companyCd ,Integer officeCd,String posTermId){
		Integer res = 0;
		PosTermDto dto = new PosTermDto();
		dto = this.posTermDao.selectById(companyCd, officeCd, posTermId);
		// 削除
		try{
			res = this.posTermDao.delete(dto);
		}catch(NotSingleRowUpdatedRuntimeException e){
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}
		return res;
	}

	/**
	 * 登録
	 * @author shimajiri;2010/12/07
	 * @param page
	 */
	public void insPosTerm(Hmma09061Page page){

		//端末ID重複チェック
		int cnt = this.posTermDao.selectCount(page.getHansokuUserDto().getCompanyCd(), page.selectOffice, page.termIdIns);
		if (cnt > 0) throw new SRuntimeException("Eapp1934");

		Integer posCnt = this.posTermDao.selectUnycName(page.getHansokuUserDto().getCompanyCd(), page.selectOffice, page.termNameIns);
		// 同じ名前はエラー
		if(posCnt.equals(1) == true){
			throw new SRuntimeException("Eapp1912");
		}

		PosTermDto dto = new PosTermDto();
		// いろいろセット
		dto.setCompanyCd( page.getHansokuUserDto().getCompanyCd() );
		dto.setOfficeCd( page.selectOffice );
		dto.setSyncFlag(true);
		dto.setTermName( page.termNameIns );
		dto.setPotTermId( page.termIdIns );
		dto.setChangeAutoUpdateFlag(false);
		dto.setRegUser( page.getHansokuUserDto().getHaUserId() );
		dto.setRegDate( GrDate.getSysTimestamp() );
		dto.setUpdUser( page.getHansokuUserDto().getHaUserId() );
		dto.setTimestamp( GrDate.getSysTimestamp() );
        dto.setPotModelKbn(HmConst.MODEL_KBN_ANDROID);
		dto.setCancelReceivableApplyFlag(page.cancelReceivableApplyFlagIns);	//WEB管理ページからの売掛入金取消を反映するフラグ(ture:有効、false:無効)

		// 登録
		try{
			this.posTermDao.insert( dto );
		}catch(NotSingleRowUpdatedRuntimeException e){
			// 排他エラー
			throw new SRuntimeException( "Wapp0001" );
		}
	}

	/**
	 * 端末ID取得
	 * @author shimajiri;2010/12/07
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public String getNextTermId(Integer companyCd,Integer officeCd){
		String res = this.posTermDao.selectMaxTermId(companyCd, officeCd);
		// nullチェック（端末登録ない時、1をリターン）
		if(GrStr.isBlank(res) == true){
			return "1";
		}
		res = Integer.toString(Integer.parseInt(res) + 1 ) ;

		return res;
	}

	/**
	 * 全端末台数取得（会社）
	 * @author shimajiri;2010/12/03
	 * @param companyCd
	 * @return
	 */
	public Integer getCAllPtCnt(Integer companyCd){
		Integer ptCAllCnt = 0;
		ptCAllCnt = this.posTermDao.selectByCompanyCd(companyCd);
		return ptCAllCnt;
	}

	/**
	 * 端末契約可能台数
	 * @author shimajiri;2010/12/03
	 * @param companyCd
	 * @return
	 */
	public Integer getCPosTermCnt(Integer companyCd){
		return this.companyDao.selectPosTermCnt(companyCd);
	}

}
