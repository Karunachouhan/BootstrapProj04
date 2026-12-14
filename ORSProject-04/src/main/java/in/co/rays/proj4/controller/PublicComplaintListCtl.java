package in.co.rays.proj4.controller;

import in.co.rays.proj4.bean.PublicComplaintBean;
import in.co.rays.proj4.model.PublicComplaintModel;
import in.co.rays.proj4.util.DataUtility;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
@WebServlet("/ctl/PublicComplaintListCtl")
public class PublicComplaintListCtl extends BaseListCtl<PublicComplaintBean, PublicComplaintModel> {

	@Override
	protected PublicComplaintBean populateBean(HttpServletRequest request) {
		PublicComplaintBean bean = new PublicComplaintBean();

		bean.setId(DataUtility.getLong(request.getParameter("id")));
		bean.setComplaintCode(DataUtility.getString(request.getParameter("complaintCode")));
		bean.setIssueCategory(DataUtility.getString(request.getParameter("issueCategory")));
		bean.setWardNumber(DataUtility.getInt(request.getParameter("wardNumber")));
		bean.setComplaintDate(DataUtility.getDate(request.getParameter("complaintDate")));
		bean.setResolutionStatus(DataUtility.getString(request.getParameter("resolutionStatus")));
		
		return bean;
	}

	@Override
	public PublicComplaintModel getModel() {
		return new PublicComplaintModel();
	}

	@Override
	public String getView() {
		return ORSView.PUBLIC_COMPLAINT_LIST_VIEW;
	}

}
