/** *  */
package interceptor;

import com.opensymphony.xwork2.Action;
import com.opensymphony.xwork2.ActionInvocation;
import com.opensymphony.xwork2.interceptor.AbstractInterceptor;

import persistence.factories.DAOFactories;
import persistence.factories.DAOFactory;
import persistence.utils.HibernateSessionManager;

/** * @author Bram van Huele (De Jonge Oppergod van Java) Since: */
public class HibernateSessionInterceptor extends AbstractInterceptor {
	/** * */
	private static final long serialVersionUID = -4986134131287730428L;

	/** * @see com.opensymphony.xwork2.interceptor.AbstractInterceptor#init() */
	@Override
	public void init() {
		DAOFactory.setTheFactory(DAOFactories.HIBERNATE.getTheFactory());
		super.init();
	}

	/** * @see com.opensymphony.xwork2.interceptor.AbstractInterceptor#destroy() */
	@Override
	public void destroy() {
		DAOFactory.setTheFactory(null);
		super.destroy();
	}

	/**
	 * * @see
	 * com.opensymphony.xwork2.interceptor.AbstractInterceptor#intercept(com.opensymphony.xwork2.ActionInvocation)
	 */
	@Override
	public String intercept(ActionInvocation invocation) throws Exception {
		HibernateSessionManager.getSessionFactory().getCurrentSession().beginTransaction();
		String result;
		try {
			result = invocation.invoke();
			HibernateSessionManager.getSessionFactory().getCurrentSession().getTransaction().commit();
		} catch (Exception e) {
			e.printStackTrace();
			HibernateSessionManager.getSessionFactory().getCurrentSession().getTransaction().rollback();
			return Action.ERROR;
		}
		return result;
	}
}
