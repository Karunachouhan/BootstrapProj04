package in.co.rays.proj4.bean;

import java.sql.ResultSet;
import java.util.Date;

public class PublicComplaintBean extends BaseBean{
     
	private String complaintCode;
	private String issueCategory;
	private int wardNumber;
	private Date complaintDate;
	private String resolutionStatus;
	
	
	public String getComplaintCode() {
		return complaintCode;
	}


	public void setComplaintCode(String complaintCode) {
		this.complaintCode = complaintCode;
	}


	public String getIssueCategory() {
		return issueCategory;
	}


	public void setIssueCategory(String issueCategory) {
		this.issueCategory = issueCategory;
	}


	public int getWardNumber() {
		return wardNumber;
	}


	public void setWardNumber(int wardNumber) {
		this.wardNumber = wardNumber;
	}


	public Date getComplaintDate() {
		return complaintDate;
	}


	public void setComplaintDate(Date complaintDate) {
		this.complaintDate = complaintDate;
	}


	public String getResolutionStatus() {
		return resolutionStatus;
	}


	public void setResolutionStatus(String resolutionStatus) {
		this.resolutionStatus = resolutionStatus;
	}


	@Override
	public String getValue() {
		// TODO Auto-generated method stub
		return null;
	}
	
	@Override
	public void setResultSet(ResultSet rs) {
		try {
			setComplaintCode(rs.getString("complaint_code"));
			setIssueCategory(rs.getString("issue_category"));
			setWardNumber(rs.getInt("ward_number"));
			setComplaintDate(rs.getDate("complaint_date"));
			setResolutionStatus(rs.getString("resolution_status"));
		}catch(Exception e) {
			e.printStackTrace();
		}
		super.setResultSet(rs);
	}

}
