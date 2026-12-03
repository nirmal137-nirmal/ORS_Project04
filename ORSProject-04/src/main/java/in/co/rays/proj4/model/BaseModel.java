package in.co.rays.proj4.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import in.co.rays.proj4.bean.BaseBean;
import in.co.rays.proj4.exception.ApplicationException;
import in.co.rays.proj4.exception.DatabaseException;
import in.co.rays.proj4.exception.DuplicateRecordException;
import in.co.rays.proj4.util.JDBCDataSource;

public abstract class BaseModel<T extends BaseBean> { // T ka meaning Generic Type hai. BaseModel kisi bhi aise Bean ke
														// saath kaam karega jo BaseBean ko extend karta hai.

	public abstract long add(T bean) throws ApplicationException, DuplicateRecordException;

	public abstract void update(T bean) throws ApplicationException, DuplicateRecordException;

	public abstract String getWhereClause(T bean);

	public abstract String getTable();

	public abstract T getBean();

	// Find By PK
	public Integer nextPk() throws DatabaseException {

		Connection conn = null;
		int pk = 0;

		try {

			conn = JDBCDataSource.getConnection();
			PreparedStatement pstmt = conn.prepareStatement("Select MAX(ID) FROM " + getTable());

			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {
				pk = rs.getInt(1);
			}
			rs.close();

		} catch (Exception e) {
			throw new DatabaseException("Exception: Exception in getting PK");
		} finally {
			JDBCDataSource.closeConnection(conn);
		}
		return pk + 1;

	}

	// Delete Method
	public void delete(int id) throws DatabaseException, ApplicationException {
		Connection conn = null;

		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement("delete from " + getTable() + " where id = ?");
			pstmt.setInt(1, id);
			int i = pstmt.executeUpdate();
			System.out.println("Record Deleted: " + i);
			conn.commit();

		} catch (Exception e) {
			e.printStackTrace();
			JDBCDataSource.trnRollBack(conn);
			throw new ApplicationException("excpetion in delete");
		} finally {
			JDBCDataSource.closeConnection(conn);
		}
	}

	public T findByPk(long id) throws ApplicationException {

		Connection conn = null;
		T bean = null;

		try {
			conn = JDBCDataSource.getConnection();

			PreparedStatement pstmt = conn.prepareStatement("select * from " + getTable() + " where id = ?");
			pstmt.setLong(1, id);
			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {
				bean = getBean();
				bean.setResultSet(rs);
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw new ApplicationException("excpetion in findByPk");
		} finally {
			JDBCDataSource.closeConnection(conn);
		}
		return bean;

	}

	public List<T> search(T bean, int pageNo, int pageSize) {
		Connection conn = null;
		List<T> list = new ArrayList<T>();

		StringBuffer sql = new StringBuffer("select * from " + getTable() + " where 1 = 1");
		sql.append(getWhereClause(bean));

		if (pageSize > 0) {
			pageNo = (pageNo - 1) * pageSize;
			sql.append(" limit " + pageNo + "," + pageSize);
		}

		System.out.println("Sql ===> " + sql.toString());

		try {
			conn = JDBCDataSource.getConnection();
			PreparedStatement pstmt = conn.prepareStatement(sql.toString());

			ResultSet rs = pstmt.executeQuery();
			while (rs.next()) {
				bean = getBean();
				bean.setResultSet(rs);
				list.add(bean);
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw new ApplicationException("excpetion in search");
		} finally {
			JDBCDataSource.closeConnection(conn);
		}

		return list;

	}

	// find By UniqueColumn // Bussiness Validation
	public T findByUniqueColumn(String column, String Value) {
		Connection conn = null;
		T bean = null;

		try {
			conn = JDBCDataSource.getConnection();

			PreparedStatement pstmt = conn
					.prepareStatement("select * from " + getTable() + " where " + column + " = ?");

			pstmt.setString(1, Value);

			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {
				bean = getBean();
				bean.setResultSet(rs);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new ApplicationException("excpetion in findByUniqueColumn");
		} finally {
			JDBCDataSource.closeConnection(conn);
		}
		return bean;
	}

}
