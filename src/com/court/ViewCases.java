package com.court;

import java.sql.*;

public class ViewCases {
    public static void view() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM cases");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("case_id") + " | " +
                    rs.getString("case_title") + " | " +
                    rs.getString("status")
                );
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}