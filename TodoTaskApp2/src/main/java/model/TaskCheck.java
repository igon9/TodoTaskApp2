package model;

import java.util.ArrayList;
import java.util.List;

public class TaskCheck {
    public static List<String> validate(TaskInfo task) {
        List<String> errors = new ArrayList<>();

        if(task.getTaskName() == null || task.getTaskName().isEmpty()) {
            errors.add("タスク名称が空白です");
        } else if(task.getTaskName().length() > 50) {
            errors.add("タスク名称が長すぎます");
        }

        if(task.getTaskContents() == null || task.getTaskContents().isEmpty()) {
            errors.add("タスク内容が空白です");
        } else if(task.getTaskContents().length() > 100) {
            errors.add("タスク内容が長すぎます");
        }

        if(task.getTaskUser() == null || task.getTaskUser().isEmpty()) {
            errors.add("タスク担当者が空白です");
        } else if(task.getTaskUser().length() > 20) {
            errors.add("タスク担当者が長すぎます");
        }

        return errors;
    }
}