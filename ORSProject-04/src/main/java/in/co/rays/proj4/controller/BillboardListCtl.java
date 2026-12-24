package in.co.rays.proj4.controller;

import in.co.rays.proj4.bean.BillboardBean;
import in.co.rays.proj4.model.BillboardModel;
import in.co.rays.proj4.util.DataUtility;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/ctl/BillboardListCtl")
public class BillboardListCtl extends BaseListCtl<BillboardBean, BillboardModel> {

	@Override
	protected BillboardBean populateBean(HttpServletRequest request) {

		BillboardBean bean = new BillboardBean();

		bean.setId(DataUtility.getLong(request.getParameter("id")));
		bean.setBillBoardCode(DataUtility.getString(request.getParameter("billboardCode")));
		bean.setLocation(DataUtility.getString(request.getParameter("location")));
		bean.setWidth(DataUtility.getDouble(request.getParameter("width")));
		bean.setHeight(DataUtility.getDouble(request.getParameter("height")));
		bean.setMonthlyRent(DataUtility.getDouble(request.getParameter("monthlyRent")));

		return bean;
	}

	@Override
	public BillboardModel getModel() {
		return new BillboardModel();
	}

	@Override
	public String getView() {
		return ORSView.BILL_BOARD_LIST_VIEW;
	}

}
