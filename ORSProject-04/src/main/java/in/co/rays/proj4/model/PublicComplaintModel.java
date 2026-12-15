package in.co.rays.proj4.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import in.co.rays.proj4.bean.PublicComplaintBean;
import in.co.rays.proj4.bean.UserBean;
import in.co.rays.proj4.exception.ApplicationException;
import in.co.rays.proj4.exception.DuplicateRecordException;
import in.co.rays.proj4.util.JDBCDataSource;

public class PublicComplaintModel extends BaseModel<PublicComplaintBean> {

	@Override
	public long add(PublicComplaintBean bean) throws ApplicationException, DuplicateRecordException {
		Connection conn = null;
		long pk = 0;

		PublicComplaintBean existBean = findByComplaintCode(bean.getComplaintCode());
		if (existBean != null) {
			throw new DuplicateRecordException("record already exist");
		}

		try {
			pk = nextPk();
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn
					.prepareStatement("insert into " + getTable() + " values(?,?,?,?,?,?,?,?,?,?)");
			pstmt.setLong(1, pk);
			pstmt.setString(2, bean.getComplaintCode());
			pstmt.setString(3, bean.getIssueCategory());
			pstmt.setInt(4, bean.getWardNumber());
			pstmt.setDate(5, new java.sql.Date(bean.getComplaintDate().getTime()));
			pstmt.setString(6, bean.getResolutionStatus());
			pstmt.setString(7, bean.getCreatedBy());
			pstmt.setString(8, bean.getModifiedBy());
			pstmt.setTimestamp(9, bean.getCreatedDatetime());
			pstmt.setTimestamp(10, bean.getModifiedDatetime());

			int i = pstmt.executeUpdate();
			conn.commit();
		} catch (SQLException e) {
			e.printStackTrace();
			JDBCDataSource.trnRollBack(conn);
		} finally {
			JDBCDataSource.closeConnection(conn);
		}
		return pk;

	}

	@Override
	public void update(PublicComplaintBean bean) throws ApplicationException, DuplicateRecordException {
		Connection conn = null;

		PublicComplaintBean existBean = findByComplaintCode(bean.getComplaintCode());
		if (existBean != null && existBean.getId() != bean.getId()) {
			throw new DuplicateRecordException("record already exist");
		}

		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn.prepareStatement("update " + getTable()
					+ " set complaint_code=?, issue_category=?, ward_number=?, complaint_date=?, resolution_status=?, created_by=?, modified_by=?, created_datetime=?, modified_datetime=? where id = ?  ");

			pstmt.setString(1, bean.getComplaintCode());
			pstmt.setString(2, bean.getIssueCategory());
			pstmt.setInt(3, bean.getWardNumber());
			pstmt.setDate(4, new java.sql.Date(bean.getComplaintDate().getTime()));
			pstmt.setString(5, bean.getResolutionStatus());
			pstmt.setString(6, bean.getCreatedBy());
			pstmt.setString(7, bean.getModifiedBy());
			pstmt.setTimestamp(8, bean.getCreatedDatetime());
			pstmt.setTimestamp(9, bean.getModifiedDatetime());
			pstmt.setLong(10, bean.getId());

			int i = pstmt.executeUpdate();
			conn.commit();

		} catch (SQLException e) {
			JDBCDataSource.trnRollBack(conn);
		} finally {
			JDBCDataSource.closeConnection(conn);
		}

	}

	@Override
	public String getWhereClause(PublicComplaintBean bean) {
		StringBuffer sql = new StringBuffer("");

		if (bean != null) {
			if (bean.getId() > 0) {
				sql.append(" and id = " + bean.getId());
			}
			if (bean.getComplaintCode() != null && bean.getComplaintCode().length() > 0) {
				sql.append(" and complaint_code like '" + bean.getComplaintCode() + "%'");
			}
			if (bean.getIssueCategory() != null && bean.getIssueCategory().length() > 0) {
				sql.append(" and issue_category like '" + bean.getIssueCategory() + "%'");
			}
			if (bean.getWardNumber() > 0) {
				sql.append(" and ward_number = " + bean.getWardNumber());
			}
			if (bean.getComplaintDate() != null) {
				sql.append(" and complaint_date = '" + new java.sql.Date(bean.getComplaintDate().getTime()) + "'");
			}
			if (bean.getResolutionStatus() != null && bean.getResolutionStatus().length() > 0) {
				sql.append(" and resolution_status like '" + bean.getResolutionStatus() + "%'");
			}
			if (bean.getCreatedBy() != null && bean.getCreatedBy().length() > 0) {
				sql.append(" and created_by like'" + bean.getCreatedBy() + "%'");
			}
			if (bean.getModifiedBy() != null && bean.getModifiedBy().length() > 0) {
				sql.append(" and modified_by like'" + bean.getModifiedBy() + "%'");
			}
			if (bean.getCreatedDatetime() != null) {
				sql.append(" and created_datetime like'" + bean.getCreatedDatetime() + "%'");
			}
			if (bean.getModifiedDatetime() != null) {
				sql.append(" and modified_datetime like'" + bean.getModifiedDatetime() + "%'");
			}
		}
		return sql.toString();
	}

	/*
	 * @Override public String getWhereClause(PublicComplaintBean bean) {
	 * 
	 * StringBuffer sql = new StringBuffer("");
	 * 
	 * if (bean != null) {
	 * 
	 * if (bean.getId() > 0) { sql.append(" and id = " + bean.getId()); }
	 * 
	 * if (bean.getComplaintCode() != null &&
	 * !bean.getComplaintCode().trim().isEmpty()) {
	 * sql.append(" and complaint_code like '" + bean.getComplaintCode().trim() +
	 * "%'"); }
	 * 
	 * if (bean.getIssueCategory() != null &&
	 * !bean.getIssueCategory().trim().isEmpty()) {
	 * sql.append(" and issue_category like '" + bean.getIssueCategory().trim() +
	 * "%'"); }
	 * 
	 * if (bean.getWardNumber() > 0) { sql.append(" and ward_number = " +
	 * bean.getWardNumber()); }
	 * 
	 * if (bean.getComplaintDate() != null) { sql.append(" and complaint_date = '" +
	 * new java.sql.Date(bean.getComplaintDate().getTime()) + "'"); }
	 * 
	 * if (bean.getResolutionStatus() != null &&
	 * !bean.getResolutionStatus().trim().isEmpty()) {
	 * sql.append(" and resolution_status like '" +
	 * bean.getResolutionStatus().trim() + "%'"); } }
	 * 
	 * return sql.toString(); }
	 */

	@Override
	public String getTable() {
		return "public_complaint";
	}

	@Override
	public PublicComplaintBean getBean() {
		return new PublicComplaintBean();
	}

	public PublicComplaintBean findByComplaintCode(String complaintCode) {

		PublicComplaintBean bean = findByUniqueColumn("complaint_code", complaintCode);
		return bean;
	}

}
