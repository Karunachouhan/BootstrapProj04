package in.co.rays.proj4.controller;

import in.co.rays.proj4.bean.LostAndFoundBean;
import in.co.rays.proj4.model.LostAndFoundModel;
import in.co.rays.proj4.util.DataUtility;
import in.co.rays.proj4.util.DataValidator;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/ctl/LostAndFoundCtl")
public class LostAndFoundCtl extends BaseCtl<LostAndFoundBean, LostAndFoundModel> {

	@Override
	protected boolean validate(HttpServletRequest request) {

		boolean pass = true;

		if (DataValidator.isNull(request.getParameter("itemName"))) {
			request.setAttribute("itemName", "item name is required");
			pass = false;
		} else if (!DataValidator.isName(request.getParameter("itemName"))) {
			request.setAttribute("itemName", "item name should contain alphabet");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("itemColor"))) {
			request.setAttribute("itemColor", "item color is required");
			pass = false;
		} else if (!DataValidator.isName(request.getParameter("itemColor"))) {
			request.setAttribute("itemColor", "item color should contain alphabet");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("lostLocation"))) {
			request.setAttribute("lostLocation", "lost location is required");
			pass = false;
		} else if (!DataValidator.isName(request.getParameter("lostLocation"))) {
			request.setAttribute("lostLocation", "lost location should contain alphabet");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("lostDate"))) {
			request.setAttribute("lostDate", "lost date is required");
			pass = false;
		} else if (!DataValidator.isDate(request.getParameter("lostDate"))) {
			request.setAttribute("lostDate", "invalid lost date");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("contactNumber"))) {
			request.setAttribute("contactNumber", "contact number is required");
			pass = false;
		} else if (!DataValidator.isPhoneNo(request.getParameter("contactNumber"))) {
			request.setAttribute("contactNumber", "invalid contact number");
			pass = false;
		}
		return pass;
	}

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
		return ORSView.LOST_AND_FOUND_VIEW;
	}

}
