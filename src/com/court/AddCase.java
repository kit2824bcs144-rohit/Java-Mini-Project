package com.court;

import java.sql.*;
import java.util.Scanner;

public class AddCase {
    public static void add() {
        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DBConnection.getConnection();

            System.out.print("Enter Case Title: ");
            String title = sc.nextLine();

            System.out.print("Enter Case Type: ");
            String type = sc.nextLine();

            System.out.print("Enter Filing Date (YYYY-MM-DD): ");
            String date = sc.nextLine();

            System.out.print("Enter Status: ");
            String status = sc.nextLine();

            String query = "INSERT INTO cases(case_title, case_type, filing_date, status) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, title);
            ps.setString(2, type);
            ps.setDate(3, Date.valueOf(date));
            ps.setString(4, status);

            ps.executeUpdate();
            System.out.println("Case Added!");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}