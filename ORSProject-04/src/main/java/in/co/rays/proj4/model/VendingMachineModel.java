package in.co.rays.proj4.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import in.co.rays.proj4.bean.VendingMachineBean;
import in.co.rays.proj4.exception.ApplicationException;
import in.co.rays.proj4.exception.DuplicateRecordException;
import in.co.rays.proj4.util.JDBCDataSource;

public class VendingMachineModel extends BaseModel<VendingMachineBean> {

	@Override
	public long add(VendingMachineBean bean) throws ApplicationException, DuplicateRecordException {
		Connection conn = null;
		long pk = 0;

		VendingMachineBean existBean = findByMachineCode(bean.getMachineCode());

		if (existBean != null) {
			throw new DuplicateRecordException("Machine code allready exist");
		}

		try {
			pk = nextPk();
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn
					.prepareStatement("insert into " + getTable() + " values(?,?,?,?,?,?,?,?,?,?)");
			pstmt.setLong(1, pk);
			pstmt.setString(2, bean.getMachineCode());
			pstmt.setString(3, bean.getMachineLocation());
			pstmt.setInt(4, bean.getTotalSlots());
			pstmt.setInt(5, bean.getAvailableProducts());
			pstmt.setString(6, bean.getMachineStatus());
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
	public void update(VendingMachineBean bean) throws ApplicationException, DuplicateRecordException {
		Connection conn = null;
		VendingMachineBean existBean = findByMachineCode(bean.getMachineCode());

		if (existBean != null && existBean.getId() != bean.getId()) {
			throw new DuplicateRecordException("Machine code allready exist");
		}

		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn.prepareStatement("update " + getTable()
					+ " set machine_code=? , machine_location=? , total_slots=? , available_products=? , machine_status=? , created_by=? , modified_by=? , created_datetime=? , modified_datetime=? where id=?");
			pstmt.setString(1, bean.getMachineCode());
			pstmt.setString(2, bean.getMachineLocation());
			pstmt.setInt(3, bean.getTotalSlots());
			pstmt.setInt(4, bean.getAvailableProducts());
			pstmt.setString(5, bean.getMachineStatus());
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
	public String getWhereClause(VendingMachineBean bean) {
		StringBuffer sql = new StringBuffer("");

		if (bean != null) {
			if (bean.getId() > 0) {
				sql.append(" and id = " + bean.getId());
			}
			if (bean.getMachineCode() != null && bean.getMachineCode().length() > 0) {
				sql.append(" and machine_code like'" + bean.getMachineCode() + "%'");
			}
			if (bean.getMachineLocation() != null && bean.getMachineLocation().length() > 0) {
				sql.append(" and machine_location like'" + bean.getMachineLocation() + "%'");
			}
			if (bean.getTotalSlots() > 0) {
				sql.append(" and total_slots = " + bean.getTotalSlots());
			}
			if (bean.getAvailableProducts() > 0) {
				sql.append(" and available_products = " + bean.getAvailableProducts());
			}
			if (bean.getMachineStatus() != null && bean.getMachineStatus().length() > 0) {
				sql.append(" and machine_status like'" + bean.getMachineStatus() + "%'");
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

	/*
	 * @Override public String getWhereClause(VendingMachineBean bean) {
	 * StringBuilder sql = new StringBuilder("");
	 * 
	 * if (bean != null) {
	 * 
	 * if (bean.getId() > 0) { sql.append(" and id = " + bean.getId()); }
	 * 
	 * if (bean.getMachineCode() != null && !bean.getMachineCode().isEmpty()) {
	 * sql.append(" and machine_code like '" + bean.getMachineCode() + "%'"); }
	 * 
	 * if (bean.getMachineLocation() != null &&
	 * !bean.getMachineLocation().isEmpty()) {
	 * sql.append(" and machine_location like '" + bean.getMachineLocation() +
	 * "%'"); }
	 * 
	 * if (bean.getTotalSlots() > 0) { sql.append(" and total_slots = " +
	 * bean.getTotalSlots()); }
	 * 
	 * if (bean.getAvailableProducts() > 0) {
	 * sql.append(" and available_products = " + bean.getAvailableProducts()); }
	 * 
	 * if (bean.getMachineStatus() != null && !bean.getMachineStatus().isEmpty()) {
	 * sql.append(" and machine_status like '" + bean.getMachineStatus() + "%'"); }
	 * }
	 * 
	 * return sql.toString(); }
	 */

	@Override
	public String getTable() {
		return "vending_machine";
	}

	@Override
	public VendingMachineBean getBean() {
		return new VendingMachineBean();
	}

	public VendingMachineBean findByMachineCode(String machineCode) {

		VendingMachineBean bean = findByUniqueColumn("machine_code", machineCode);
		return bean;
	}
}
