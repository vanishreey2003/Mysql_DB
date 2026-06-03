package appointment;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class aupdate {
    public static void main(String[] args) throws Exception{
        String url="jdbc:mysql://localhost:3306/project1 ";
        String username="root";
        String password="root1234";
        String sql="update appointment set adate=?,did=?,pid=? where aid=?";
        Connection con= DriverManager.getConnection(url,username,password);
        PreparedStatement st=con.prepareStatement(sql);
        st.setString(1,"25-07-2026");
        st.setInt(2,1);
        st.setInt(3,1);
        st.setInt(4,1);
        int n=st.executeUpdate();
        System.out.println(n+" updated successfully");

        st.close();
        con.close();
    }
}
