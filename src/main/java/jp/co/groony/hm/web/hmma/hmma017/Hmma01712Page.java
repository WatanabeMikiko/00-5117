package jp.co.groony.hm.web.hmma.hmma017;

import java.io.IOException;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.TodoListDto;

/**
 * ToDoから顧客詳細へのクッションページ
 * @author shirokawa
 */
public class Hmma01712Page extends Hmma017Page{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * ToDoリストのID
	 */
	@PageScope
	public Integer todoListId;

	/**
	 * 顧客コード
	 */
	@SubapplicationScope
	public Integer kokyakuCd;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01712Logic hmma01712Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma017_hmma01712";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws IOException,Exception{

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//画面入力パラメータチェック
		if(null == this.todoListId) throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		TodoListDto todoListDto = this.hmma01712Logic.getTodoListById(this.getHansokuUserDto().getCompanyCd(), this.todoListId);

		if(null == todoListDto) throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		if(!HmConst.TODO_KBN_KOKYAKU_AUTO_INSERT.equals(todoListDto.getTodoKbn()))throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		this.hmma01712Logic.closedTodoList(todoListDto);

		KokyakuDto kokyaku = this.hmma01712Logic.getKokyakuData(this.getHansokuUserDto().getCompanyCd(), todoListDto.getTodoId(), true);

		if(kokyaku != null){
			this.kokyakuCd = kokyaku.getKokyakuCd();
			return Hmma01703Page.class;
		}

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//権限設定
		this.setAuthority();

		return null;
	}

/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

}

