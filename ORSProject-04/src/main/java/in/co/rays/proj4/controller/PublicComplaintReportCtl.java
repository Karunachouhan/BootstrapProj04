package in.co.rays.proj4.controller;

import java.util.List;

import in.co.rays.proj4.bean.PublicComplaintBean;
import in.co.rays.proj4.model.PublicComplaintModel;
import jakarta.servlet.annotation.WebServlet;
@WebServlet("/ctl/PublicComplaintReportCtl")
public class PublicComplaintReportCtl extends BaseReportCtl<PublicComplaintBean> {

	@Override
	public String getView() {
		return ORSView.PUBLIC_COMPLAINT_REPORT_VIEW;
	}

	@Override
	public String getCompiledReportKey() {
		return "PUBLIC_COMPLAINT_REPORT_KEY";
	}

	@Override
	public List<PublicComplaintBean> getList() {
		PublicComplaintModel model = new PublicComplaintModel();
		PublicComplaintBean bean = new PublicComplaintBean();
		List<PublicComplaintBean> list = model.search(bean, 1, 0);

		return list;
	}

}
