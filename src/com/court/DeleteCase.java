package com.court;

import java.sql.*;
import java.util.Scanner;

public class DeleteCase {
    public static void delete() {
        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DBConnection.getConnection();

            System.out.print("Enter Case ID: ");
            int id = sc.nextInt();

            String query = "DELETE FROM cases WHERE case_id=?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);

            ps.executeUpdate();
            System.out.println("Deleted!");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}