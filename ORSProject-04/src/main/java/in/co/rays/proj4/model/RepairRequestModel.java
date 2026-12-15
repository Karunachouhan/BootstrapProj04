package in.co.rays.proj4.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import in.co.rays.proj4.bean.RepairRequestBean;
import in.co.rays.proj4.exception.ApplicationException;
import in.co.rays.proj4.exception.DuplicateRecordException;
import in.co.rays.proj4.util.JDBCDataSource;

public class RepairRequestModel extends BaseModel<RepairRequestBean>{

	@Override
	public long add(RepairRequestBean bean) throws ApplicationException, DuplicateRecordException {
		Connection conn = null;
		long pk = 0;
		
		RepairRequestBean existBean = findByDeviceName(bean.getDeviceName());
		if(existBean != null) {
			throw new DuplicateRecordException("device name already exist");
		}
		
		try {
			pk = nextPk();
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn
					.prepareStatement("insert into " + getTable() + " values(?,?,?,?,?,?,?,?,?,?)");
			pstmt.setLong(1, pk);
			pstmt.setString(2, bean.getDeviceName());
			pstmt.setString(3, bean.getDeviceBrand());
			pstmt.setString(4, bean.getProblemDescription());
			pstmt.setDouble(5, bean.getRepairCost());
			pstmt.setString(6, bean.getRepairStatus());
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
	public void update(RepairRequestBean bean) throws ApplicationException, DuplicateRecordException {
		Connection conn = null;
		
		RepairRequestBean existBean = findByDeviceName(bean.getDeviceName());
		if(existBean != null && existBean.getId() != bean.getId()) {
			throw new DuplicateRecordException("device name already exist");
		}
		
		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement("update " + getTable()
					+ " set device_name=? , device_brand=? , problem_description=? , repair_cost=? , repair_status=? , created_by=? , modified_by=? , created_datetime=? , modified_datetime=? where id=?");
			pstmt.setString(1, bean.getDeviceName());
			pstmt.setString(2, bean.getDeviceBrand());
			pstmt.setString(3, bean.getProblemDescription());
			pstmt.setDouble(4, bean.getRepairCost());
			pstmt.setString(5, bean.getRepairStatus());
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
	public String getWhereClause(RepairRequestBean bean) {
		StringBuffer sql = new StringBuffer();

		if (bean != null) {
			if (bean.getId() > 0) {
				sql.append(" and id = " + bean.getId());
			}
			if (bean.getDeviceName() != null && bean.getDeviceName().length() > 0) {
				sql.append(" and device_name like '" + bean.getDeviceName() + "%'");
			}
			if (bean.getDeviceBrand() != null && bean.getDeviceBrand().length() > 0) {
				sql.append(" and device_brand like '" + bean.getDeviceBrand() + "%'");
			}
			if (bean.getProblemDescription() != null && bean.getProblemDescription().length() > 0) {
				sql.append(" and problem_description like '" + bean.getProblemDescription() + "%'");
			}
			if (bean.getRepairCost() > 0) {
				sql.append(" and repair_cost = " + bean.getRepairCost());
			}
			if (bean.getRepairStatus() != null && bean.getRepairStatus().length() > 0) {
				sql.append(" and repair_status like '" + bean.getRepairStatus() + "%'");
			}
		}
		return sql.toString();
	}

	@Override
	public String getTable() {
		return "st_repair_request";
	}

	@Override
	public RepairRequestBean getBean() {
		return new RepairRequestBean();
	}
	
	public RepairRequestBean findByDeviceName(String deviceName) {
		RepairRequestBean bean = findByUniqueColumn("device_name", deviceName);
		return bean;
	}

}


