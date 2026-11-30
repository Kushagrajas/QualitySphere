
package com.qualitysphere.database;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DatabaseTest {

    // Test 1: Verify total user records
    @Test
    public void verifyUserRecordsInDatabase() throws SQLException {

        String query = "SELECT COUNT(*) FROM users";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {

            resultSet.next();

            int totalUsers = resultSet.getInt(1);

            System.out.println("Total users: " + totalUsers);

            Assert.assertEquals(totalUsers, 5,
                    "Database should contain exactly 5 users");
        }
    }

    // Test 2: Verify standard user status
    @Test
    public void verifyStandardUserStatus() throws SQLException {

        verifyUserStatus("standard_user", "ACTIVE");
    }

    // Test 3: Verify locked user status
    @Test
    public void verifyLockedUserStatus() throws SQLException {

        verifyUserStatus("locked_user", "LOCKED");
    }

    // Test 4: Verify inactive user status
    @Test
    public void verifyInactiveUserStatus() throws SQLException {

        verifyUserStatus("test_user", "INACTIVE");
    }

    // Reusable helper method for checking user status
    private void verifyUserStatus(String username, String expectedStatus)
            throws SQLException {

        String query = "SELECT status FROM users WHERE username = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setString(1, username);

            try (ResultSet resultSet = statement.executeQuery()) {

                Assert.assertTrue(resultSet.next(),
                        username + " should exist in database");

                String actualStatus = resultSet.getString("status");

                System.out.println(username + " status: " + actualStatus);

                Assert.assertEquals(actualStatus, expectedStatus,
                        "Incorrect status for " + username);
            }
        }
    }

    // Test 5: Verify non-existing user
    @Test
    public void verifyNonExistingUser() throws SQLException {

        String query = "SELECT * FROM users WHERE username = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setString(1, "unknown_user");

            try (ResultSet resultSet = statement.executeQuery()) {

                Assert.assertFalse(resultSet.next(),
                        "Unknown user should not exist in database");

                System.out.println(
                        "Non-existing user validation passed!");
            }
        }
    }
}
