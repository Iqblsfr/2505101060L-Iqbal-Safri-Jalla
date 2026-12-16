package com.example.modul_07.db

import android.content.ContentValues
import android.content.Context
import com.example.modul_07.model.Student

class StudentDAO(context: Context) {
    private val dbHelper = MyDatabaseHelper(context)

    fun insertStudent(name: String, age: Int): Long {
        val db = dbHelper.writableDatabase
        val values = ContentValues()
        values.put(MyDatabaseHelper.COLUMN_NAME, name)
        values.put(MyDatabaseHelper.COLUMN_AGE, age)
        return db.insert(MyDatabaseHelper.TABLE_NAME, null, values)
    }

    fun getAllStudents(): List<Student> {
        val list = ArrayList<Student>()
        val db = dbHelper.readableDatabase
        val cursor = db.query(MyDatabaseHelper.TABLE_NAME, null, null, null, null, null, null)
        if (cursor.moveToFirst()) {
            do {
                val id = cursor.getInt(cursor.getColumnIndexOrThrow(MyDatabaseHelper.COLUMN_ID))
                val name = cursor.getString(cursor.getColumnIndexOrThrow(MyDatabaseHelper.COLUMN_NAME))
                val age = cursor.getInt(cursor.getColumnIndexOrThrow(MyDatabaseHelper.COLUMN_AGE))
                list.add(Student(id, name, age))
            } while (cursor.moveToNext())
        }
        cursor.close()
        return list
    }

    fun updateStudent(id: Int, name: String, age: Int): Int {
        val db = dbHelper.writableDatabase
        val values = ContentValues()
        values.put(MyDatabaseHelper.COLUMN_NAME, name)
        values.put(MyDatabaseHelper.COLUMN_AGE, age)
        return db.update(MyDatabaseHelper.TABLE_NAME, values,
            MyDatabaseHelper.COLUMN_ID + "=?", arrayOf(id.toString()))
    }

    fun deleteStudent(id: Int): Int {
        val db = dbHelper.writableDatabase
        return db.delete(MyDatabaseHelper.TABLE_NAME,
            MyDatabaseHelper.COLUMN_ID + "=?", arrayOf(id.toString()))
    }
}