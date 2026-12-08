package in.co.rays.proj4.model;

import in.co.rays.proj4.bean.PublicComplaintBean;
import in.co.rays.proj4.exception.ApplicationException;
import in.co.rays.proj4.exception.DuplicateRecordException;

public class PublicComplaintModel extends BaseModel<PublicComplaintBean> {

	@Override
	public long add(PublicComplaintBean bean) throws ApplicationException, DuplicateRecordException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void update(PublicComplaintBean bean) throws ApplicationException, DuplicateRecordException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public String getWhereClause(PublicComplaintBean bean) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getTable() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public PublicComplaintBean getBean() {
		// TODO Auto-generated method stub
		return null;
	}

}
