package in.co.rays.proj4.controller;

import java.util.List;

import in.co.rays.proj4.bean.PlantCareBean;
import in.co.rays.proj4.model.PlantCareModel;
import jakarta.servlet.annotation.WebServlet;
@WebServlet("/ctl/PlantCareReportCtl")
public class PlantCareReportCtl extends BaseReportCtl<PlantCareBean> {

	@Override
	public String getView() {
		return ORSView.PLANT_CARE_REPORT_VIEW;
	}

	@Override
	public String getCompiledReportKey() {
		return "PLANT_CARE_COMPILED_REPORT";
	}

	@Override
	public List<PlantCareBean> getList() {
		PlantCareModel model = new PlantCareModel();
		PlantCareBean bean = new PlantCareBean();
		List<PlantCareBean> plantCare  = model.search(bean, 1, 0);
		return plantCare;
	}

}
