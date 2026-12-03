package in.co.rays.proj4.controller;

import in.co.rays.proj4.bean.LostAndFoundBean;
import in.co.rays.proj4.model.LostAndFoundModel;
import in.co.rays.proj4.util.DataUtility;
import in.co.rays.proj4.util.DataValidator;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/ctl/LostAndFoundListCtl")
public class LostAndFoundListCtl extends BaseListCtl<LostAndFoundBean, LostAndFoundModel> {

	@Override
	protected LostAndFoundBean populateBean(HttpServletRequest request) {
		LostAndFoundBean bean = new LostAndFoundBean();

		bean.setId(DataUtility.getLong(request.getParameter("id")));
		bean.setItemName(DataUtility.getString(request.getParameter("itemName")));
		bean.setItemColor(DataUtility.getString(request.getParameter("itemColor")));
		bean.setLostDate(DataUtility.getDate(request.getParameter("lostDate")));
		bean.setLostLocation(DataUtility.getString(request.getParameter("lostLocation")));
		bean.setContactNumber(DataUtility.getString(request.getParameter("contactNumber")));

		return bean;
	}

	@Override
	public LostAndFoundModel getModel() {
		return new LostAndFoundModel();
	}

	@Override
	public String getView() {
		return ORSView.LOST_AND_FOUND_LIST_VIEW;
	}

}
