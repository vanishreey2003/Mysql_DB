package appointment;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class ainsert {
    public static void main(String[] args) throws Exception {
        String url="jdbc:mysql://localhost:3306/project1 ";
        String username="root";
        String password="root1234";
        String sql="insert into appointment (aid,adate,did,pid) values(?,?,?,?)";
        Connection con= DriverManager.getConnection(url,username,password);
        PreparedStatement st=con.prepareStatement(sql);
        st.setInt(1,3);
        st.setString(2,"20-26-2026");
        st.setInt(3,1);
        st.setInt(4,2);

        int n=st.executeUpdate();
        System.out.println(n+" inserted successfully");
        st.close();
        con.close();

    }
}
