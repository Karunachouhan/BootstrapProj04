package in.co.rays.proj4.bean;

import java.sql.ResultSet;
import java.util.Date;

public class LostAndFoundBean extends BaseBean {

	private String itemName;
	private String itemColor;
	private String lostLocation;
	private Date lostDate;
	private String contactNumber;

	public String getItemName() {
		return itemName;
	}

	public void setItemName(String itemName) {
		this.itemName = itemName;
	}

	public String getItemColor() {
		return itemColor;
	}

	public void setItemColor(String itemColor) {
		this.itemColor = itemColor;
	}

	public String getLostLocation() {
		return lostLocation;
	}

	public void setLostLocation(String lostLocation) {
		this.lostLocation = lostLocation;
	}

	public Date getLostDate() {
		return lostDate;
	}

	public void setLostDate( Date lostDate) {
		this.lostDate = lostDate;
	}

	public String getContactNumber() {
		return contactNumber;
	}

	public void setContactNumber(String contactNumber) {
		this.contactNumber = contactNumber;
	}

	@Override
	public String getValue() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void setResultSet(ResultSet rs) {
		try {
			setItemName(rs.getString("item_name"));
			setItemColor(rs.getString("item_color"));
			setLostLocation(rs.getString("lost_location"));
			setLostDate(rs.getDate("lost_date"));
			setContactNumber(rs.getString("contact_number"));
		} catch (Exception e) {
			e.printStackTrace();
		}
		super.setResultSet(rs);
	}

}
