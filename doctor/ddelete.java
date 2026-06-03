package doctor;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class ddelete {
    public static void main(String[] args) throws  Exception{
        String url="jdbc:mysql://localhost:3306/project1 ";
        String username="root";
        String password="root1234";
        String sql="delete from doctor where did=?";
        Connection con= DriverManager.getConnection(url,username,password);
        PreparedStatement st=con.prepareStatement(sql);
        st.setInt(1,3);
        int n=st.executeUpdate();
        System.out.println(n+" deleted successfully");
        st.close();
        con.close();
    }
}
