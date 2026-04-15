package com.court;

import java.sql.*;
import java.util.Scanner;

public class UpdateCase {
    public static void update() {
        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DBConnection.getConnection();

            System.out.print("Enter Case ID: ");
            int id = sc.nextInt();

            System.out.print("Enter New Status: ");
            String status = sc.next();

            String query = "UPDATE cases SET status=? WHERE case_id=?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, status);
            ps.setInt(2, id);

            ps.executeUpdate();
            System.out.println("Updated!");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}