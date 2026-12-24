package in.co.rays.proj4.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import in.co.rays.proj4.bean.ATMBean;
import in.co.rays.proj4.bean.BillboardBean;
import in.co.rays.proj4.exception.ApplicationException;
import in.co.rays.proj4.exception.DuplicateRecordException;
import in.co.rays.proj4.util.JDBCDataSource;

public class BillboardModel extends BaseModel<BillboardBean> {

	@Override
	public long add(BillboardBean bean) throws ApplicationException, DuplicateRecordException {
		Connection conn = null;
		long pk = 0;
		
		BillboardBean existBean = findByBillboardCode(bean.getBillBoardCode());
		if(existBean != null) {
			throw new DuplicateRecordException("Code already exist..");
		}

		try {
			pk = nextPk();
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn
					.prepareStatement("insert into " + getTable() + " values(?,?,?,?,?,?,?,?,?,?)");
			pstmt.setLong(1, pk);
			pstmt.setString(2, bean.getBillBoardCode());
			pstmt.setString(3, bean.getLocation());
			pstmt.setDouble(4, bean.getWidth());
			pstmt.setDouble(5, bean.getHeight());
			pstmt.setDouble(6, bean.getMonthlyRent());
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
	public void update(BillboardBean bean) throws ApplicationException, DuplicateRecordException {
		Connection conn = null;
		
		BillboardBean existBean = findByBillboardCode(bean.getBillBoardCode());
		if(existBean != null && existBean.getId() != bean.getId()) {
			throw new DuplicateRecordException("Code already exist..");
		}

		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn.prepareStatement("update " + getTable()
					+ " set billboard_code =?, location =?, width =?, height =?, monthly_rent =?, created_by =?, modified_by =?, created_datetime =?, modified_datetime =? where id =?");
			pstmt.setString(1, bean.getBillBoardCode());
			pstmt.setString(2, bean.getLocation());
			pstmt.setDouble(3, bean.getWidth());
			pstmt.setDouble(4, bean.getHeight());
			pstmt.setDouble(5, bean.getMonthlyRent());
			pstmt.setString(6, bean.getCreatedBy());
			pstmt.setString(7, bean.getModifiedBy());
			pstmt.setTimestamp(8, bean.getCreatedDatetime());
			pstmt.setTimestamp(9, bean.getModifiedDatetime());
			pstmt.setLong(10, bean.getId());

			int i = pstmt.executeUpdate();
			conn.commit();
		} catch (SQLException e) {
			e.printStackTrace();
			JDBCDataSource.trnRollBack(conn);
		} finally {
			JDBCDataSource.closeConnection(conn);
		}

	}

	@Override
	public String getWhereClause(BillboardBean bean) {
		StringBuffer sql = new StringBuffer("");
		if (bean != null) {
			if (bean.getBillBoardCode() != null && bean.getBillBoardCode().length() > 0) {
				sql.append(" and billboard_code like '" + bean.getBillBoardCode() + "%'");
			}
			if (bean.getLocation() != null && bean.getLocation().length() > 0) {
				sql.append(" and location like '" + bean.getLocation() + "%'");
			}
			if (bean.getWidth() > 0) {
				sql.append(" and width = " + bean.getWidth());
			}
			if (bean.getHeight() > 0) {
				sql.append(" and height = " + bean.getHeight());
			}
			if (bean.getMonthlyRent() > 0) {
				sql.append(" and monthly_rent = " + bean.getMonthlyRent());
			}
		}
		return sql.toString();
	}

	@Override
	public String getTable() {
		return "bill_board";
	}

	@Override
	public BillboardBean getBean() {
		return new BillboardBean();
	}
	
	public BillboardBean findByBillboardCode(String billboardCode) {
	 BillboardBean bean	= findByUniqueColumn("billboard_code", billboardCode);
	return bean;
	}

}
