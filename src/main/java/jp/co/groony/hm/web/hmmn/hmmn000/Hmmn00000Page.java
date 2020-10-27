/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn000;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.dto.TantouEigyouDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.web.hmmn.HmmnPage;
import jp.co.groony.util.GrStr;

import org.seasar.framework.aop.annotation.RemoveSession;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * HMMAログインPage
 * @author T.Anzawa
 *
 */
public class Hmmn00000Page extends HmmnPage{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	/**
	 * ログインID
	 */
	@Required
	@PageScope
	public String loginId;
	/**
	 * パスワード
	 */
	@Required
	@PageScope
	public String password;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 画面ロジック
	 */
	public transient Hmmn00000Logic hmmn00000Logic;
	/**
	 * システム共通ロジック
	 */
	public transient HmCommonLogic hmCommonLogic;

	
	/**
	 * ログイン処理
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public String doLogin() {
		//ログイン処理　※ログイン不可の場合、SRuntimeExceptionをスローしてきます。
		TantouEigyouDto teDto = null;
		try{
			teDto = this.hmmn00000Logic.loginProc(this.loginId, this.password);
		}catch(SRuntimeException e){
			FacesMessageUtil.addInfoMessage(e.getMessageCode());
			return null;
		}
		
		//販売促進ユーザ情報をセッションスコープのメンバに設定
		this.tantouEigyouDto.setTaEigyoCd(teDto.getTaEigyoCd());
		this.tantouEigyouDto.setTaName(teDto.getTaName());
		this.tantouEigyouDto.setTaPass(teDto.getTaPass());
		this.tantouEigyouDto.setTaMail(teDto.getTaMail());
		this.tantouEigyouDto.setTaTel1(teDto.getTaTel1());
		this.tantouEigyouDto.setTaTel2(teDto.getTaTel2());
		this.tantouEigyouDto.setTaTel3(teDto.getTaTel3());
		this.tantouEigyouDto.setTaMTel1(teDto.getTaMTel1());
		this.tantouEigyouDto.setTaMTel2(teDto.getTaMTel2());
		this.tantouEigyouDto.setTaMTel3(teDto.getTaMTel3());
		this.tantouEigyouDto.setTaAddress(teDto.getTaAddress());
		this.tantouEigyouDto.setTaImage(teDto.getTaImage());
		this.tantouEigyouDto.setTaBikou(teDto.getTaBikou());
		this.tantouEigyouDto.setTaRole(teDto.getTaRole());
		this.tantouEigyouDto.setRegUser(teDto.getRegUser());
		this.tantouEigyouDto.setRegDate(teDto.getRegDate());
		this.tantouEigyouDto.setUpdUser(teDto.getUpdUser());
		this.tantouEigyouDto.setTimestamp(teDto.getTimestamp());
		
		//デフォルト画面を取得
		String initPage = this.hmCommonLogic.getStrParam(null, null, "defalt.hmmn.initdsp.page");
		
		//初期表示画面未設定の場合
		if(GrStr.isBlank(initPage)){
			//メッセージを設定
			throw new SRuntimeException("Eapp0012");
		}
		
		return initPage;
	}

	/**
	 * ログインページ初期処理
	 * ※画面を最初に表示したとき、セッションからログイン者情報をremoveする。
	 * @return
	 */
	@RemoveSession(name={"tantouEigyouDto"})
	public Class initialize() {
		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {
		return null;
	}
	
	/**
	 * Gc実行
	 * @return
	 */
	public Class doGc() {
		
//		String str = new String("a");
//		for( int i=0; i<20; i++ ) {
//			str += str;
//		}
		
		Runtime.getRuntime().gc();
		
		return Hmmn00000Page.class;
	}

}
