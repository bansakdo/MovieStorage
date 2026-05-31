package com.moviestorage.moviestorage.type;

import org.apache.ibatis.type.JdbcType;
import org.apache.ibatis.type.TypeHandler;

import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * MyBatis에서 {@link GenderType}과 JDBC 값을 상호 변환한다.
 */
public class SexHandler implements TypeHandler<GenderType> {

    /**
     * 성별 enum을 JDBC 파라미터로 설정한다.
     *
     * @param ps PreparedStatement
     * @param i 파라미터 인덱스
     * @param parameter 성별 값
     * @param jdbcType JDBC 타입
     * @throws SQLException JDBC 처리 실패
     */
    @Override
    public void setParameter(PreparedStatement ps, int i, GenderType parameter, JdbcType jdbcType) throws SQLException {
        ps.setString(i, parameter.getGender());
    }

    /**
     * 컬럼 이름으로 성별 값을 조회한다.
     *
     * @param rs ResultSet
     * @param columnName 컬럼 이름
     * @return 성별 enum
     * @throws SQLException JDBC 처리 실패
     */
    @Override
    public GenderType getResult(ResultSet rs, String columnName) throws SQLException {
        return GenderType.valueOf(rs.getString(columnName));
    }

    /**
     * 컬럼 인덱스로 성별 값을 조회한다.
     *
     * @param rs ResultSet
     * @param columnIndex 컬럼 인덱스
     * @return 성별 enum
     * @throws SQLException JDBC 처리 실패
     */
    @Override
    public GenderType getResult(ResultSet rs, int columnIndex) throws SQLException {
        return GenderType.valueOf(rs.getString(columnIndex));
    }

    /**
     * CallableStatement에서 성별 값을 조회한다.
     *
     * @param cs CallableStatement
     * @param columnIndex 컬럼 인덱스
     * @return 성별 enum
     * @throws SQLException JDBC 처리 실패
     */
    @Override
    public GenderType getResult(CallableStatement cs, int columnIndex) throws SQLException {
        return GenderType.valueOf(cs.getString(columnIndex));
    }
}
