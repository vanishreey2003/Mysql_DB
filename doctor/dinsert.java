package doctor;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class dinsert {
    public static void main(String[] args) throws Exception {
        String url="jdbc:mysql://localhost:3306/project1 ";
        String username="root";
        String password="root1234";
        String sql="insert into doctor (did,dname,specialization) values(?,?,?)";
        Connection con= DriverManager.getConnection(url,username,password);
        PreparedStatement st=con.prepareStatement(sql);
        st.setInt(1,4);
        st.setString(2,"ganu");
        st.setString(3,"Cardiologists");
        int n=st.executeUpdate();
        System.out.println(n+" inserted successfully");
        st.close();
        con.close();

    }
}
