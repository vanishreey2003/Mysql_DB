package patient;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class pupdate {
    public static void main(String[] args) throws Exception{
        String url="jdbc:mysql://localhost:3306/project1 ";
        String username="root";
        String password="root1234";
        String sql="update patient set pname=?,disease=? where pid=?";
        Connection con= DriverManager.getConnection(url,username,password);
        PreparedStatement st=con.prepareStatement(sql);
        st.setString(1,"Ganu");
        st.setString(2,"thyroid disorders");
        st.setInt(3,1);
        int n=st.executeUpdate();
        System.out.println(n+" updated successfully");

        st.close();
        con.close();
    }
}
