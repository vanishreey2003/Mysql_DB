package doctor;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class dupdate {
    public static void main(String[] args) throws  Exception {
        String url="jdbc:mysql://localhost:3306/project1 ";
        String username="root";
        String password="root1234";
        String sql="update doctor set dname=?,specialization=? where did=?";
        Connection con= DriverManager.getConnection(url,username,password);
        PreparedStatement st=con.prepareStatement(sql);
        st.setString(1,"janu");
        st.setString(2,"Neurologists");
        st.setInt(3,4);
        int n=st.executeUpdate();
        System.out.println(n+" updated successfully");

        st.close();
        con.close();

    }
}
