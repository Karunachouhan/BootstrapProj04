package in.co.rays.proj4.controller;

import in.co.rays.proj4.bean.PublicComplaintBean;
import in.co.rays.proj4.model.PublicComplaintModel;
import in.co.rays.proj4.util.DataUtility;
import in.co.rays.proj4.util.DataValidator;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/ctl/PublicComplaintCtl")
public class PublicComplaintCtl extends BaseCtl<PublicComplaintBean, PublicComplaintModel> {

	@Override
	protected boolean validate(HttpServletRequest request) {
		boolean pass = true;

		if (DataValidator.isNull(request.getParameter("complaintCode"))) {
			request.setAttribute("complaintCode", "complaint code is required");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("issueCategory"))) {
			request.setAttribute("issueCategory", "issue category is required");
			pass = false;
		} else if (!DataValidator.isName(request.getParameter("issueCategory"))) {
			request.setAttribute("issueCategory", "invalid issue category");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("wardNumber"))) {
			request.setAttribute("wardNumber", "ward number is required");
			pass = false;
		} else if (!DataValidator.isInteger(request.getParameter("wardNumber"))) {
			request.setAttribute("wardNumber", "invalid ward number");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("complaintDate"))) {
			request.setAttribute("complaintDate", "complaint date is required");
			pass = false;
		} else if (!DataValidator.isDate(request.getParameter("complaintDate"))) {
			request.setAttribute("complaintDate", "invalid complaint date");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("resolutionStatus"))) {
			request.setAttribute("resolutionStatus", "resolution status is required");
			pass = false;
		} else if (!DataValidator.isName(request.getParameter("resolutionStatus"))) {
			request.setAttribute("resolutionStatus", "invalid resolution status");
			pass = false;
		}
		return pass;
	}

	@Override
	protected PublicComplaintBean populateBean(HttpServletRequest request) {
		PublicComplaintBean bean = new PublicComplaintBean();

		bean.setId(DataUtility.getLong(request.getParameter("id")));
		bean.setComplaintCode(DataUtility.getString(request.getParameter("complaintCode")));
		bean.setIssueCategory(DataUtility.getString(request.getParameter("issueCategory")));
		bean.setWardNumber(DataUtility.getInt(request.getParameter("wardNumber")));
		bean.setComplaintDate(DataUtility.getDate(request.getParameter("complaintDate")));
		bean.setResolutionStatus(DataUtility.getString(request.getParameter("resolutionStatus")));

		populateDTO(bean, request);
		return bean;

	}

	@Override
	public PublicComplaintModel getModel() {
		return new PublicComplaintModel();

	}

	@Override
	public String getView() {
		return ORSView.PUBLIC_COMPLAINT_VIEW;
	}

}
