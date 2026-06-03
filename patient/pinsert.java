package patient;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class pinsert {
    public static void main(String[] args) throws Exception {
        String url="jdbc:mysql://localhost:3306/project1 ";
        String username="root";
        String password="root1234";
        String sql="insert into patient (pid,pname,disease) values(?,?,?)";
        Connection con= DriverManager.getConnection(url,username,password);
        PreparedStatement st=con.prepareStatement(sql);
        st.setInt(1,2);
        st.setString(2,"ajay");
        st.setString(3,"coronary artery");
        int n=st.executeUpdate();
        System.out.println(n+" inserted successfully");
        st.close();
        con.close();

    }
}
