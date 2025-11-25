package com.dsw.todoapp.app.db

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DataBaseHelper(
    context: Context?,
) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {
    companion object {
        private const val DATABASE_NAME = "todo.db"
        private const val DATABASE_VERSION = 1

        // 用户表和表的字段
        const val TABLE_NAME = "user"
        const val COLUMN_ID = "id"
        const val COLUMN_USERNAME = "username"
        const val COLUMN_PASSWORD = "password"

        // 建表语句
        const val CREATE_TABLE_USER_SQL =
            "CREATE TABLE $TABLE_NAME ($COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT, $COLUMN_USERNAME TEXT UNIQUE NOT NULL, $COLUMN_PASSWORD TEXT NOT NULL)"
    }

    override fun onCreate(db: SQLiteDatabase?) {
        // 创建用户表
        db?.execSQL(CREATE_TABLE_USER_SQL)
    }

    override fun onUpgrade(
        db: SQLiteDatabase?,
        oldVersion: Int,
        newVersion: Int
    ) {

    }

    // 注册用户
    fun registerUser(username: String, password: String): Boolean {
        // 获取数据库
        val db = writableDatabase
        // 创建ContentValues对象, 用于封装要插入的数据
        val values = ContentValues()
        values.put(COLUMN_USERNAME, username)
        values.put(COLUMN_PASSWORD, password)

        // 执行插入操作，返回插入成功记录的行号
        val result = db.insert(TABLE_NAME, null, values)
        db.close()

        // 判断是否插入成功，返回-1L表示插入失败
        return result != -1L
    }

    // 判断用户是否已经注册
    fun isUserRegistered(username: String): Boolean {
        // 获取数据库
        val db = readableDatabase
        // 查询用户名是否存在
        val cursor = db.query(
            TABLE_NAME,
            arrayOf(COLUMN_USERNAME),
            "$COLUMN_USERNAME = ?",
            arrayOf(username),
            null,
            null,
            null,
        )
        val isRegistered = cursor.count > 0

        cursor.close()
        db.close()

        return isRegistered
    }
}