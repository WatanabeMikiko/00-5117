/**
 * 
 */
package jp.co.groony.hm;

import javax.faces.event.PhaseEvent;
import javax.faces.event.PhaseId;
import javax.faces.event.PhaseListener;


/**
 * 
 * @author ootsubo
 *
 */
public class HmPhaseListener implements PhaseListener {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -3635149286786262847L;

	public void afterPhase( PhaseEvent event ) {
	}

	public void beforePhase( PhaseEvent event ) {
	}

	public PhaseId getPhaseId() {
		return PhaseId.RENDER_RESPONSE;
	}

}
