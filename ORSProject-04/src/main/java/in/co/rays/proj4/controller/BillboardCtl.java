package in.co.rays.proj4.controller;

import in.co.rays.proj4.bean.BillboardBean;
import in.co.rays.proj4.model.BillboardModel;
import in.co.rays.proj4.util.DataUtility;
import in.co.rays.proj4.util.DataValidator;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/ctl/BillboardCtl")
public class BillboardCtl extends BaseCtl<BillboardBean, BillboardModel> {

	@Override
	protected boolean validate(HttpServletRequest request) {
		boolean pass = true;

		if (DataValidator.isNull(request.getParameter("billboardCode"))) {
			request.setAttribute("billboardCode", "bill board code is required");
			pass = false;
		} else if (!DataValidator.isRollNo(request.getParameter("billboardCode"))) {
			request.setAttribute("billboardCode", "invalid bill board code");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("location"))) {
			request.setAttribute("location", "location is required");
			pass = false;
		} else if (!DataValidator.isName(request.getParameter("location"))) {
			request.setAttribute("location", "invalid location");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("width"))) {
			request.setAttribute("width", "width is required");
			pass = false;
		} else if (!DataValidator.isDouble(request.getParameter("width"))) {
			request.setAttribute("width", "invalid width");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("height"))) {
			request.setAttribute("height", "height is required");
			pass = false;
		} else if (!DataValidator.isDouble(request.getParameter("height"))) {
			request.setAttribute("height", "invalid height");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("monthlyRent"))) {
			request.setAttribute("monthlyRent", "monthly rent is required");
			pass = false;
		} else if (!DataValidator.isDouble(request.getParameter("monthlyRent"))) {
			request.setAttribute("monthlyRent", "invalid monthly rent");
			pass = false;
		}
		return pass;

	}

	@Override
	protected BillboardBean populateBean(HttpServletRequest request) {
		BillboardBean bean = new BillboardBean();

		bean.setId(DataUtility.getLong(request.getParameter("id")));
		bean.setBillBoardCode(DataUtility.getString(request.getParameter("billboardCode")));
		bean.setLocation(DataUtility.getString(request.getParameter("location")));
		bean.setWidth(DataUtility.getDouble(request.getParameter("width")));
		bean.setHeight(DataUtility.getDouble(request.getParameter("height")));
		bean.setMonthlyRent(DataUtility.getDouble(request.getParameter("monthlyRent")));

		populateDTO(bean, request);
		return bean;
	}

	@Override
	public BillboardModel getModel() {
		return new BillboardModel();
	}

	@Override
	public String getView() {
		return ORSView.BILL_BOARD_VIEW;
	}

}
