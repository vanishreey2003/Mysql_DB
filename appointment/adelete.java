package appointment;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class adelete {
    public static void main(String[] args) throws Exception{
        String url="jdbc:mysql://localhost:3306/project1 ";
        String username="root";
        String password="root1234";
        String sql="delete from appointment where aid=?";
        Connection con= DriverManager.getConnection(url,username,password);
        PreparedStatement st=con.prepareStatement(sql);
        st.setInt(1,1);
        int n=st.executeUpdate();
        System.out.println(n+" deleted successfully");
        st.close();
        con.close();
    }
}
