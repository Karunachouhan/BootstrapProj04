package in.co.rays.proj4.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import in.co.rays.proj4.bean.LostAndFoundBean;
import in.co.rays.proj4.exception.ApplicationException;
import in.co.rays.proj4.exception.DuplicateRecordException;
import in.co.rays.proj4.util.JDBCDataSource;

public class LostAndFoundModel extends BaseModel<LostAndFoundBean> {

	@Override
	public long add(LostAndFoundBean bean) throws ApplicationException, DuplicateRecordException {
		Connection conn = null;
		long pk = 0;

		try {
			pk = nextPk();
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn
					.prepareStatement("insert into " + getTable() + " values(?,?,?,?,?,?,?,?,?,?)");
			pstmt.setLong(1, pk);
			pstmt.setString(2, bean.getItemName());
			pstmt.setString(3, bean.getItemColor());
			pstmt.setString(4, bean.getLostLocation());
			pstmt.setDate(5, new java.sql.Date(bean.getLostDate().getTime()));
			pstmt.setString(6, bean.getContactNumber());
			pstmt.setString(7, bean.getCreatedBy());
			pstmt.setString(8, bean.getModifiedBy());
			pstmt.setTimestamp(9, bean.getCreatedDatetime());
			pstmt.setTimestamp(10, bean.getModifiedDatetime());

			int i = pstmt.executeUpdate();
			conn.commit();
		} catch (SQLException e) {
			JDBCDataSource.trnRollBack(conn);
		} finally {
			JDBCDataSource.closeConnection(conn);
		}
		return pk;

	}

	@Override
	public void update(LostAndFoundBean bean) throws ApplicationException, DuplicateRecordException {
		Connection conn = null;

		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn.prepareStatement("update " + getTable()
					+ " set itemName=?, itemColor=?, lostLocation=?, lostDate=?, contactNumber=?, created_by=?, modified_by=?, created_datetime=?, modified_datetime=? 8where id=?");
			pstmt.setString(1, bean.getItemName());
			pstmt.setString(2, bean.getItemColor());
			pstmt.setString(3, bean.getLostLocation());
			pstmt.setDate(4, new java.sql.Date(bean.getLostDate().getTime()));
			pstmt.setString(5, bean.getContactNumber());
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
	public String getWhereClause(LostAndFoundBean bean) {
		StringBuffer sql = new StringBuffer("");

		if (bean != null) {
			if (bean.getId() > 0) {
				sql.append(" and id =" + bean.getId());
			}
			if (bean.getItemName() != null && bean.getItemName().length() > 0) {
				sql.append(" and itemName like '" + bean.getItemName() + "%'");
			}
			if (bean.getItemColor() != null && bean.getItemColor().length() > 0) {
				sql.append(" and itemColor like ' " + bean.getItemColor() + "%'");
			}

			if (bean.getLostLocation() != null && bean.getLostLocation().length() > 0) {
				sql.append(" and lostLocation like '" + bean.getLostLocation() + "%'");
			}
			if (bean.getLostDate() != null) {
				sql.append(" and lostDate = '" + new java.sql.Date(bean.getLostDate().getTime()) + "'");
			}

			if (bean.getContactNumber() != null && bean.getContactNumber().length() > 0) {
				sql.append(" and contactNumber like '" + bean.getContactNumber() + "%'");
			}
			if (bean.getCreatedBy() != null && bean.getCreatedBy().length() > 0) {
				sql.append(" and created_by like'" + bean.getCreatedBy() + "'");
			}
			if (bean.getModifiedBy() != null && bean.getModifiedBy().length() > 0) {
				sql.append(" and modified_by like'" + bean.getModifiedBy() + "'");
			}
			if (bean.getCreatedDatetime() != null) {
				sql.append(" and created_datetime like'" + bean.getCreatedDatetime() + "'");
			}
			if (bean.getModifiedDatetime() != null) {
				sql.append(" and modified_datetime like'" + bean.getModifiedDatetime() + "'");
			}

		}
		return sql.toString();

	}

	@Override
	public String getTable() {
		return "lost_and_found";
	}

	@Override
	public LostAndFoundBean getBean() {
		return new LostAndFoundBean();
	}

}
