package appointment;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class afetch {
    public static void main(String[] args) throws Exception {
        String url="jdbc:mysql://localhost:3306/project1 ";
        String username="root";
        String password="root1234";
        String sql="select * from appointment";;
        Connection con= DriverManager.getConnection(url,username,password);
        PreparedStatement st=con.prepareStatement(sql);
        ResultSet rs = st.executeQuery();
        while (rs.next())
            System.out.println(rs.getInt(1)+" "+rs.getString(2)
                    +" "+rs.getInt(3)+" "+rs.getInt(3));
        System.out.println(" fetched successfully");
        st.close();
        con.close();
    }
}
