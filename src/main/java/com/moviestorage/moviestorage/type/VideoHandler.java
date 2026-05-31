package com.moviestorage.moviestorage.type;

import org.apache.ibatis.type.JdbcType;
import org.apache.ibatis.type.TypeHandler;

import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * MyBatis에서 {@link MediaType}과 JDBC 값을 상호 변환한다.
 */
public class VideoHandler implements TypeHandler<MediaType> {

    /**
     * 미디어 타입 enum을 JDBC 파라미터로 설정한다.
     *
     * @param ps PreparedStatement
     * @param i 파라미터 인덱스
     * @param parameter 미디어 타입 값
     * @param jdbcType JDBC 타입
     * @throws SQLException JDBC 처리 실패
     */
    @Override
    public void setParameter(PreparedStatement ps, int i, MediaType parameter, JdbcType jdbcType) throws SQLException {
        ps.setString(i, parameter.getVideoType());
    }

    /**
     * 컬럼 이름으로 미디어 타입 값을 조회한다.
     *
     * @param rs ResultSet
     * @param columnName 컬럼 이름
     * @return 미디어 타입 enum
     * @throws SQLException JDBC 처리 실패
     */
    @Override
    public MediaType getResult(ResultSet rs, String columnName) throws SQLException {
        return MediaType.valueOf(rs.getString(columnName));
    }

    /**
     * 컬럼 인덱스로 미디어 타입 값을 조회한다.
     *
     * @param rs ResultSet
     * @param columnIndex 컬럼 인덱스
     * @return 미디어 타입 enum
     * @throws SQLException JDBC 처리 실패
     */
    @Override
    public MediaType getResult(ResultSet rs, int columnIndex) throws SQLException {
        return MediaType.valueOf(rs.getString(columnIndex));
    }

    /**
     * CallableStatement에서 미디어 타입 값을 조회한다.
     *
     * @param cs CallableStatement
     * @param columnIndex 컬럼 인덱스
     * @return 미디어 타입 enum
     * @throws SQLException JDBC 처리 실패
     */
    @Override
    public MediaType getResult(CallableStatement cs, int columnIndex) throws SQLException {
        return MediaType.valueOf(cs.getString(columnIndex));
    }
}
