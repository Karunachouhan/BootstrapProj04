package in.co.rays.proj4.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import in.co.rays.proj4.bean.PetAdoptionBean;
import in.co.rays.proj4.exception.ApplicationException;
import in.co.rays.proj4.exception.DuplicateRecordException;
import in.co.rays.proj4.util.JDBCDataSource;

public class PetAdoptionModel extends BaseModel<PetAdoptionBean> {

	@Override
	public long add(PetAdoptionBean bean) throws ApplicationException, DuplicateRecordException {
		Connection conn = null;
		long pk = 0;

		PetAdoptionBean existBean = findByPetType(bean.getPetType());
		if (existBean != null) {
			throw new DuplicateRecordException("pet type already exist");
		}

		try {
			pk = nextPk();
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn
					.prepareStatement("insert into " + getTable() + " values(?,?,?,?,?,?,?,?,?,?)");
			pstmt.setLong(1, pk);
			pstmt.setString(2, bean.getPetName());
			pstmt.setString(3, bean.getPetType());
			pstmt.setString(4, bean.getBreed());
			pstmt.setInt(5, bean.getAge());
			pstmt.setString(6, bean.getAdoptionStatus());
			pstmt.setString(7, bean.getCreatedBy());
			pstmt.setString(8, bean.getModifiedBy());
			pstmt.setTimestamp(9, bean.getCreatedDatetime());
			pstmt.setTimestamp(10, bean.getModifiedDatetime());

			int i = pstmt.executeUpdate();
			conn.commit();
			System.out.println("record inserted successfully " + i + " row affected");
		} catch (SQLException e) {
			e.printStackTrace();
			JDBCDataSource.trnRollBack(conn);
		} finally {
			JDBCDataSource.closeConnection(conn);
		}

		return pk;
	}

	@Override
	public void update(PetAdoptionBean bean) throws ApplicationException, DuplicateRecordException {
		Connection conn = null;

		PetAdoptionBean existBean = findByPetType(bean.getPetType());
		if (existBean != null && existBean.getId() != bean.getId()) {
			throw new DuplicateRecordException("pet type already exist");
		}

		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn.prepareStatement("update " + getTable()
					+ " set petName=?, petType=?, breed=?, age=?, adoptionStatus=?, createdBy=?, modifiedBy=?, createdDatetime=?, modifiedDatetime=? where id=?");
			pstmt.setString(1, bean.getPetName());
			pstmt.setString(2, bean.getPetType());
			pstmt.setString(3, bean.getBreed());
			pstmt.setInt(4, bean.getAge());
			pstmt.setString(5, bean.getAdoptionStatus());
			pstmt.setString(6, bean.getCreatedBy());
			pstmt.setString(7, bean.getModifiedBy());
			pstmt.setTimestamp(8, bean.getCreatedDatetime());
			pstmt.setTimestamp(9, bean.getModifiedDatetime());
			pstmt.setLong(10, bean.getId());

			int i = pstmt.executeUpdate();

			conn.commit();

			System.out.println("record updated successfully " + i + " row affected");
		} catch (SQLException e) {
			JDBCDataSource.trnRollBack(conn);
		} finally {
			JDBCDataSource.closeConnection(conn);
		}

	}

	@Override
	public String getWhereClause(PetAdoptionBean bean) {
		StringBuffer sql = new StringBuffer("");

		if (bean != null) {
			if (bean.getId() > 0) {
				sql.append(" and id = " + bean.getId());
			}
			if (bean.getPetName() != null && bean.getPetName().length() > 0) {
				sql.append(" and petName like '" + bean.getPetName() + "%'");
			}
			if (bean.getPetType() != null && bean.getPetType().length() > 0) {
				sql.append(" and petType like '" + bean.getPetType() + "%'");
			}
			if (bean.getBreed() != null && bean.getBreed().length() > 0) {
				sql.append(" and breed like '" + bean.getBreed() + "%'");
			}
			if (bean.getAge() > 0) {
				sql.append(" and age = " + bean.getAge());
			}
			if (bean.getAdoptionStatus() != null && bean.getAdoptionStatus().length() > 0) {
				sql.append(" and adoptionStatus like '" + bean.getAdoptionStatus() + "%'");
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
		return "pet_adoption";
	}

	@Override
	public PetAdoptionBean getBean() {
		return new PetAdoptionBean();
	}

	public PetAdoptionBean findByPetType(String petType) {
		PetAdoptionBean bean = findByUniqueColumn("pet_type", petType);
		return bean;
	}

}
