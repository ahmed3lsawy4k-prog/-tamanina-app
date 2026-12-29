package com.salati.app;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    public static final String DB_NAME    = "salati.db";
    public static final int    DB_VERSION = 1;

    private static DatabaseHelper instance;

    public static synchronized DatabaseHelper get(Context c) {
        if (instance == null) {
            instance = new DatabaseHelper(c.getApplicationContext());
        }
        return instance;
    }

    private DatabaseHelper(Context c) {
        super(c, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL("CREATE TABLE tasks (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "title TEXT NOT NULL, " +
                "note TEXT, " +
                "done INTEGER DEFAULT 0, " +
                "due_at INTEGER, " +
                "created_at INTEGER)");

        db.execSQL("CREATE TABLE exams (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "subject TEXT NOT NULL, " +
                "exam_at INTEGER NOT NULL, " +
                "note TEXT, " +
                "created_at INTEGER)");

        db.execSQL("CREATE TABLE companion_qa (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "category TEXT, " +
                "question TEXT NOT NULL, " +
                "answer TEXT NOT NULL, " +
                "dalil_json TEXT, " +
                "tags TEXT)");

        db.execSQL("CREATE TABLE prayer_log (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "prayer TEXT NOT NULL, " +
                "day TEXT NOT NULL, " +
                "done_at INTEGER, " +
                "UNIQUE(prayer, day))");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldV, int newV) {
    }

    public long addTask(String title, String note, long dueAt) {
        ContentValues v = new ContentValues();
        v.put("title", title);
        v.put("note", note == null ? "" : note);
        v.put("done", 0);
        v.put("due_at", dueAt);
        v.put("created_at", System.currentTimeMillis());
        return getWritableDatabase().insert("tasks", null, v);
    }

    public List<Task> listTasks() {
        List<Task> out = new ArrayList<>();
        Cursor c = getReadableDatabase().query(
                "tasks", null, null, null, null, null,
                "done ASC, due_at ASC, id ASC");
        try {
            while (c.moveToNext()) {
                Task t = new Task();
                t.id     = c.getLong(c.getColumnIndexOrThrow("id"));
                t.title  = c.getString(c.getColumnIndexOrThrow("title"));
                t.note   = c.getString(c.getColumnIndexOrThrow("note"));
                t.done   = c.getInt(c.getColumnIndexOrThrow("done")) != 0;
                t.dueAt  = c.getLong(c.getColumnIndexOrThrow("due_at"));
                out.add(t);
            }
        } finally {
            c.close();
        }
        return out;
    }

    public void setTaskDone(long id, boolean done) {
        ContentValues v = new ContentValues();
        v.put("done", done ? 1 : 0);
        getWritableDatabase().update("tasks", v,
                "id=?", new String[]{String.valueOf(id)});
    }

    public void deleteTask(long id) {
        getWritableDatabase().delete("tasks",
                "id=?", new String[]{String.valueOf(id)});
    }

    public static class Task {
        public long id;
        public String title;
        public String note;
        public boolean done;
        public long dueAt;
    }

    public long addExam(String subject, long examAt, String note) {
        ContentValues v = new ContentValues();
        v.put("subject", subject);
        v.put("exam_at", examAt);
        v.put("note", note == null ? "" : note);
        v.put("created_at", System.currentTimeMillis());
        return getWritableDatabase().insert("exams", null, v);
    }

    public List<Exam> listExams() {
        List<Exam> out = new ArrayList<>();
        Cursor c = getReadableDatabase().query(
                "exams", null, null, null, null, null, "exam_at ASC");
        try {
            while (c.moveToNext()) {
                Exam e = new Exam();
                e.id      = c.getLong(c.getColumnIndexOrThrow("id"));
                e.subject = c.getString(c.getColumnIndexOrThrow("subject"));
                e.examAt  = c.getLong(c.getColumnIndexOrThrow("exam_at"));
                e.note    = c.getString(c.getColumnIndexOrThrow("note"));
                out.add(e);
            }
        } finally {
            c.close();
        }
        return out;
    }

    public void deleteExam(long id) {
        getWritableDatabase().delete("exams",
                "id=?", new String[]{String.valueOf(id)});
    }

    public static class Exam {
        public long id;
        public String subject;
        public long examAt;
        public String note;
    }

    public long addCompanionQA(String category, String question,
                               String answer, String dalilJson, String tags) {
        ContentValues v = new ContentValues();
        v.put("category", category);
        v.put("question", question);
        v.put("answer", answer);
        v.put("dalil_json", dalilJson);
        v.put("tags", tags);
        return getWritableDatabase().insert("companion_qa", null, v);
    }

    public List<QA> searchCompanion(String query) {
        List<QA> out = new ArrayList<>();
        Cursor c;
        if (query == null || query.trim().isEmpty()) {
            c = getReadableDatabase().query(
                    "companion_qa", null, null, null, null, null, "id ASC");
        } else {
            String like = "%" + query.trim() + "%";
            c = getReadableDatabase().query(
                    "companion_qa", null,
                    "question LIKE ? OR tags LIKE ? OR answer LIKE ?",
                    new String[]{like, like, like},
                    null, null, "id ASC");
        }
        try {
            while (c.moveToNext()) {
                QA q = new QA();
                q.id        = c.getLong(c.getColumnIndexOrThrow("id"));
                q.category  = c.getString(c.getColumnIndexOrThrow("category"));
                q.question  = c.getString(c.getColumnIndexOrThrow("question"));
                q.answer    = c.getString(c.getColumnIndexOrThrow("answer"));
                q.dalilJson = c.getString(c.getColumnIndexOrThrow("dalilJson"));
                q.dalilJson = c.getString(c.getColumnIndexOrThrow("dalil_json"));
                q.tags      = c.getString(c.getColumnIndexOrThrow("tags"));
                out.add(q);
            }
        } finally {
            c.close();
        }
        return out;
    }

    public int countCompanionQA() {
        Cursor c = getReadableDatabase().rawQuery(
                "SELECT COUNT(*) FROM companion_qa", null);
        try {
            return c.moveToFirst() ? c.getInt(0) : 0;
        } finally {
            c.close();
        }
    }

    public static class QA {
        public long id;
        public String category;
        public String question;
        public String answer;
        public String dalilJson;
        public String tags;
    }

    public void markPrayer(String prayer, String day) {
        ContentValues v = new ContentValues();
        v.put("prayer", prayer);
        v.put("day", day);
        v.put("done_at", System.currentTimeMillis());
        getWritableDatabase().insertWithOnConflict(
                "prayer_log", null, v, SQLiteDatabase.CONFLICT_REPLACE);
    }

    public boolean isPrayerDone(String prayer, String day) {
        Cursor c = getReadableDatabase().query(
                "prayer_log", new String[]{"id"},
                "prayer=? AND day=?",
                new String[]{prayer, day},
                null, null, null);
        try {
            return c.moveToFirst();
        } finally {
            c.close();
        }
    }
}
