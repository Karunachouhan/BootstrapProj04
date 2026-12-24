package in.co.rays.proj4.controller;

import in.co.rays.proj4.bean.PlantCareBean;
import in.co.rays.proj4.model.PlantCareModel;
import in.co.rays.proj4.util.DataUtility;
import in.co.rays.proj4.util.DataValidator;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/ctl/PlantCareCtl")
public class PlantCareCtl extends BaseCtl<PlantCareBean, PlantCareModel> {

	@Override
	protected boolean validate(HttpServletRequest request) {
		boolean pass = true;

		if (DataValidator.isNull(request.getParameter("plantName"))) {
			request.setAttribute("plantName", "plant name is required");
			pass = false;
		} else if (!DataValidator.isName(request.getParameter("plantName"))) {
			request.setAttribute("plantName", "plant name must contain alphabet");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("plantType"))) {
			request.setAttribute("plantType", "plant type is required");
			pass = false;
		} else if (!DataValidator.isName(request.getParameter("plantType"))) {
			request.setAttribute("plantType", "plant type must contain alphabet");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("wateringinterval"))) {
			request.setAttribute("wateringinterval", "watering interval is required");
			pass = false;
		} else if (!DataValidator.isName(request.getParameter("wateringinterval"))) {
			request.setAttribute("wateringinterval", "invalid watering interval");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("sunlightRequirement"))) {
			request.setAttribute("sunlightRequirement", "sunlight requirement is required");
			pass = false;
		} else if (!DataValidator.isName(request.getParameter("sunlightRequirement"))) {
			request.setAttribute("sunlightRequirement", "sunlight requirement must contain alphabet");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("purchaseDate"))) {
			request.setAttribute("purchaseDate", "purchase date is required");
			pass = false;
		} else if (DataValidator.isDate(request.getParameter("purchaseDate"))) {
			request.setAttribute("purchaseDate", "invalid purchase date");
			pass = false;
		}
		return pass;
	}

	@Override
	protected PlantCareBean populateBean(HttpServletRequest request) {
		PlantCareBean bean = new PlantCareBean();

		bean.setId(DataUtility.getLong(request.getParameter("id")));
		bean.setPlantName(DataUtility.getString(request.getParameter("plantName")));
		bean.setPlantType(DataUtility.getString(request.getParameter("plantType")));
		bean.setWateringinterval(DataUtility.getInt(request.getParameter("wateringinterval")));
		bean.setSunlightRequirement(DataUtility.getString(request.getParameter("sunlightRequirement")));
		bean.setPurchaseDate(DataUtility.getDate(request.getParameter("purchaseDate")));
        
		populateDTO(bean, request);
		return bean;
	}

	@Override
	public PlantCareModel getModel() {
		return new PlantCareModel();
	}

	@Override
	public String getView() {
		return ORSView.PLANT_CARE_VIEW;
	}

}
