package com.example.taskmanagement.di

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.taskmanagement.data.local.AppDatabase
import com.example.taskmanagement.data.local.dao.TaskDao
import com.example.taskmanagement.data.repository.TaskRepositoryImpl
import com.example.taskmanagement.domain.repository.TaskRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "task_database"
        ).addCallback(object : RoomDatabase.Callback() {
            override fun onCreate(db: androidx.sqlite.db.SupportSQLiteDatabase) {
                super.onCreate(db)
                // Seed some initial groups
                db.execSQL("INSERT INTO task_groups (name, colorHex, iconName) VALUES ('Work', '#6366F1', 'work')")
                db.execSQL("INSERT INTO task_groups (name, colorHex, iconName) VALUES ('Personal', '#EC4899', 'person')")
                db.execSQL("INSERT INTO task_groups (name, colorHex, iconName) VALUES ('Study', '#10B981', 'school')")
            }
        }).build()
    }

    @Provides
    fun provideTaskDao(db: AppDatabase): TaskDao {
        return db.taskDao
    }

    @Provides
    @Singleton
    fun provideTaskRepository(taskDao: TaskDao): TaskRepository {
        return TaskRepositoryImpl(taskDao)
    }
}
