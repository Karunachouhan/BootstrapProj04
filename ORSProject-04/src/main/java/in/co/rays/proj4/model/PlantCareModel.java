package in.co.rays.proj4.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import in.co.rays.proj4.bean.PlantCareBean;
import in.co.rays.proj4.exception.ApplicationException;
import in.co.rays.proj4.exception.DuplicateRecordException;
import in.co.rays.proj4.util.JDBCDataSource;

public class PlantCareModel extends BaseModel<PlantCareBean> {

	@Override
	public long add(PlantCareBean bean) throws ApplicationException, DuplicateRecordException {
		Connection conn = null;
		long pk = 0;

		PlantCareBean existBean = findByPlantName(bean.getPlantName());
		if (existBean != null) {
			throw new DuplicateRecordException("plant name allready exist");
		}

		try {
			pk = nextPk();
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn
					.prepareStatement("insert into " + getTable() + " values(?,?,?,?,?,?,?,?,?,?)");
			pstmt.setLong(1, pk);
			pstmt.setString(2, bean.getPlantName());
			pstmt.setString(3, bean.getPlantType());
			pstmt.setInt(4, bean.getWateringinterval());
			pstmt.setString(5, bean.getSunlightRequirement());
			pstmt.setDate(6, new java.sql.Date(bean.getPurchaseDate().getTime()));
			pstmt.setString(7, bean.getCreatedBy());
			pstmt.setString(8, bean.getModifiedBy());
			pstmt.setTimestamp(9, bean.getCreatedDatetime());
			pstmt.setTimestamp(10, bean.getModifiedDatetime());

			int i = pstmt.executeUpdate();
			conn.commit();
			System.out.println("record successfully inserted " + i + " row affected");
		} catch (SQLException e) {
			e.printStackTrace();
			JDBCDataSource.trnRollBack(conn);
		} finally {
			JDBCDataSource.closeConnection(conn);
		}
		return pk;
	}

	@Override
	public void update(PlantCareBean bean) throws ApplicationException, DuplicateRecordException {
		Connection conn = null;

		PlantCareBean existBean = findByPlantName(bean.getPlantName());
		if (existBean != null && existBean.getId() != bean.getId()) {
			throw new DuplicateRecordException("plant name allready exist");
		}

		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn.prepareStatement("update " + getTable()
					+ " set plantName=?, plantType=?, wateringinterval=?, sunlightRequirement=?, purchaseDate=?, created_by=?, modified_by=?, created_datetime=?, modified_datetime=? where id=?");
			pstmt.setString(1, bean.getPlantName());
			pstmt.setString(2, bean.getPlantType());
			pstmt.setInt(3, bean.getWateringinterval());
			pstmt.setString(4, bean.getSunlightRequirement());
			pstmt.setDate(5, new java.sql.Date(bean.getPurchaseDate().getTime()));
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
	public String getWhereClause(PlantCareBean bean) {
		StringBuffer sql = new StringBuffer("");

		if (bean != null) {
			if (bean.getId() > 0) {
				sql.append(" and id =" + bean.getId());
			}
			if (bean.getPlantName() != null && bean.getPlantName().length() > 0) {
				sql.append(" and plant_name like '" + bean.getPlantName() + "%'");
			}
			if (bean.getPlantType() != null && bean.getPlantType().length() > 0) {
				sql.append(" and plant_type like '" + bean.getPlantType() + "%'");
			}
			if (bean.getWateringinterval() > 0) {
				sql.append(" and wateringinterval = " + bean.getWateringinterval());
			}
			if (bean.getSunlightRequirement() != null && bean.getSunlightRequirement().length() > 0) {
				sql.append(" and sunlight_requirement like '" + bean.getSunlightRequirement() + "%'");
			}
			if (bean.getPurchaseDate() != null) {
				sql.append(" and purchase_date like '" + new java.sql.Date(bean.getPurchaseDate().getTime()) + "%'");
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
		return "plant_care";
	}

	@Override
	public PlantCareBean getBean() {
		return new PlantCareBean();
	}

	public PlantCareBean findByPlantName(String plantName) {
		PlantCareBean bean = findByUniqueColumn("plant_name", plantName);
		return bean;
	}

}
