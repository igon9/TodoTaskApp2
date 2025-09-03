package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.TaskInfo;

public class TodoTaskDAO {
    private final String URL = "jdbc:postgresql://localhost:5432/todotask";
    private final String USER = "postgres";
    private final String PASS = "nonoy999";

    private Connection getConnection() throws SQLException {
 //       return DriverManager.getConnection(URL, USER, PASS);
    

    try {
        Class.forName("org.postgresql.Driver");
        System.out.println("PostgreSQL JDBC Driver loaded!");
    } catch (ClassNotFoundException e) {
        e.printStackTrace();
    }
    
    return DriverManager.getConnection(URL, USER, PASS);
    
    }
    
    // ログイン認証
    public boolean loginCheck(String userId, String userPass) {
        String sql = "SELECT * FROM login WHERE user_id=? AND user_pass=?";
        try(Connection conn = getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, userId);
            ps.setString(2, userPass);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch(SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // タスク一覧取得
    public List<TaskInfo> findAll() {
        List<TaskInfo> list = new ArrayList<>();
        String sql = "SELECT t.*, s.task_label, s.task_progress "
                   + "FROM taskinfo t JOIN taskstatus s "
                   + "ON t.task_status = s.task_status "
                   + "ORDER BY t.task_id";
        try(Connection conn = getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
            while(rs.next()) {
                TaskInfo taskInfo = new TaskInfo();
                taskInfo.setTaskId(rs.getInt("task_id"));
                taskInfo.setTaskName(rs.getString("task_name"));
                taskInfo.setTaskContents(rs.getString("task_contents"));
                taskInfo.setTaskLimitDate(rs.getDate("task_limitdate"));
                taskInfo.setTaskUpdate(rs.getTimestamp("task_update"));
                taskInfo.setTaskDelete(rs.getTimestamp("task_delete"));
                taskInfo.setTaskUser(rs.getString("task_user"));
                taskInfo.setTaskStatus(rs.getInt("task_status"));
                taskInfo.setTaskLabel(rs.getString("task_label"));
                list.add(taskInfo);
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // タスク新規登録
    public boolean insert(TaskInfo task) {
        String sql = "INSERT INTO taskinfo(task_name, task_contents, task_limitdate, task_user, task_status, task_update) "
                   + "VALUES (?, ?, ?, ?, ?, CURRENT_TIMESTAMP)";
        try(Connection conn = getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, task.getTaskName());
            ps.setString(2, task.getTaskContents());
            ps.setDate(3, task.getTaskLimitDate());
            ps.setString(4, task.getTaskUser());
            ps.setInt(5, task.getTaskStatus());
            return ps.executeUpdate() > 0;
        } catch(SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // タスク更新
    public boolean update(TaskInfo task) {
        String sql = "UPDATE taskinfo SET task_name=?, task_contents=?, task_limitdate=?, task_user=?, task_status=?, task_update=CURRENT_TIMESTAMP WHERE task_id=?";
        try(Connection conn = getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, task.getTaskName());
            ps.setString(2, task.getTaskContents());
            ps.setDate(3, task.getTaskLimitDate());
            ps.setString(4, task.getTaskUser());
            ps.setInt(5, task.getTaskStatus());
            ps.setInt(6, task.getTaskId());
            return ps.executeUpdate() > 0;
        } catch(SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // タスク削除（削除日時をセット）
    public boolean delete(int taskId) {
        String sql = "UPDATE taskinfo SET task_delete=CURRENT_TIMESTAMP WHERE task_id=?";
        try(Connection conn = getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, taskId);
            return ps.executeUpdate() > 0;
        } catch(SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

	public TaskInfo findById(int id) {
		// TODO 自動生成されたメソッド・スタブ
		return null;
	}
}