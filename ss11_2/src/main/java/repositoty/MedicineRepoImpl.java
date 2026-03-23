package repositoty;

import entity.Medicine;
import utility.DBUtility;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MedicineRepoImpl implements MedicineRepo{
    @Override
    public List<Medicine> getMedicine() {
        List<Medicine> medicines = new ArrayList<>();
        Connection con = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try{
            con = DBUtility.getConnection();
            stmt = con.prepareStatement("select * from pharmacies");
            rs = stmt.executeQuery();
            while(rs.next()) {
                Medicine medicine = new Medicine(
                        rs.getInt("medicine_id"),
                        rs.getInt("stock"),
                        rs.getString("medicine_name")
                );
                medicines.add(medicine);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            DBUtility.closeAll(con, stmt, rs);
        }
        return medicines;
    }
}
