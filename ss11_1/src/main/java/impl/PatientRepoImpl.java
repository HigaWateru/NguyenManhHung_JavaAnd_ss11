package impl;

import Utility.DBContext;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PatientRepoImpl {
    public List<String> getPatients() {
        List<String> list = new ArrayList<>();
        Connection con = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            con = DBContext.getConnection();
            stmt = con.prepareStatement("select full_name from patients");
            rs = stmt.executeQuery();

            while (rs.next()) list.add(rs.getString("full_name"));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        finally {
            DBContext.closeAll(con, stmt, rs);
        }
        return list;
    }
}
