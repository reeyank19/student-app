package com.college.dao;

import com.college.model.Mark;
import java.util.ArrayList;
import java.util.List;

// In-memory storage for demonstration. Data resets when the application restarts.
public class MarkDAO {
    private static final List<Mark> marks = new ArrayList<>();
    public static synchronized void add(Mark mark) { marks.add(mark); }
    public static synchronized List<Mark> getAll() { return new ArrayList<>(marks); }
}
