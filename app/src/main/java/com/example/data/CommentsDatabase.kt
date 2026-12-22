package com.example.data

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "reader_comments")
data class ReaderComment(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val bookId: String,
    val authorName: String,
    val message: String,
    val rating: Int,
    val createdAtMillis: Long = System.currentTimeMillis(),
)

@Dao
interface ReaderCommentDao {
    @Query("SELECT * FROM reader_comments ORDER BY createdAtMillis DESC")
    fun observeAllComments(): Flow<List<ReaderComment>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertComment(comment: ReaderComment)

    @Query("DELETE FROM reader_comments WHERE id = :id")
    suspend fun deleteCommentById(id: Long)
}

@Database(
    entities = [ReaderComment::class],
    version = 1,
    exportSchema = false,
)
abstract class PidiseDatabase : RoomDatabase() {
    abstract fun readerCommentDao(): ReaderCommentDao

    companion object {
        @Volatile
        private var INSTANCE: PidiseDatabase? = null

        fun getInstance(context: Context): PidiseDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    PidiseDatabase::class.java,
                    "pidise_press.db",
                ).build().also { INSTANCE = it }
            }
        }
    }
}

class CommentRepository(private val dao: ReaderCommentDao) {
    val allComments: Flow<List<ReaderComment>> = dao.observeAllComments()

    suspend fun addComment(
        bookId: String,
        authorName: String,
        message: String,
        rating: Int,
    ) {
        val comment = ReaderComment(
            bookId = bookId,
            authorName = authorName.trim().take(MAX_NAME_LENGTH),
            message = message.trim().take(MAX_MESSAGE_LENGTH),
            rating = rating.coerceIn(1, 5),
            createdAtMillis = System.currentTimeMillis(),
        )
        dao.insertComment(comment)
    }

    suspend fun deleteComment(id: Long) {
        dao.deleteCommentById(id)
    }

    companion object {
        const val GENERAL_BOOK_ID = "general"
        const val MAX_NAME_LENGTH = 40
        const val MAX_MESSAGE_LENGTH = 500
    }
}
