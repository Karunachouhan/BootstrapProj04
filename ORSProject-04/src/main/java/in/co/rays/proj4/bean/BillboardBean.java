package in.co.rays.proj4.bean;

import java.sql.ResultSet;

public class BillboardBean extends BaseBean {

	private String billBoardCode;
	private String location;
	private double width;
	private double height;
	private double monthlyRent;

	public String getBillBoardCode() {
		return billBoardCode;
	}

	public void setBillBoardCode(String billBoardCode) {
		this.billBoardCode = billBoardCode;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public double getWidth() {
		return width;
	}

	public void setWidth(double width) {
		this.width = width;
	}

	public double getHeight() {
		return height;
	}

	public void setHeight(double height) {
		this.height = height;
	}

	public double getMonthlyRent() {
		return monthlyRent;
	}

	public void setMonthlyRent(double monthlyRent) {
		this.monthlyRent = monthlyRent;
	}

	@Override
	public String getValue() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void setResultSet(ResultSet rs) {

		try {
			setBillBoardCode(rs.getString("billboard_code"));
			setLocation(rs.getString("location"));
			setWidth(rs.getDouble("width"));
			setHeight(rs.getDouble("height"));
			setMonthlyRent(rs.getDouble("monthly_rent"));
		} catch (Exception e) {
			e.printStackTrace();
		}
		super.setResultSet(rs);
	}

}
