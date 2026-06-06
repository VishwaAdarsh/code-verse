package com.example.data

import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val id: String = "currentUser",
    val name: String,
    val email: String,
    val xp: Int = 0,
    val streak: Int = 0,
    val rank: String = "Beginner"
)

@Entity(tableName = "courses")
data class CourseEntity(
    @PrimaryKey val id: String,
    val title: String,
    val language: String,
    val description: String,
    val isEnrolled: Boolean = false,
    val progress: Float = 0f
)

@Dao
interface CodeVerseDao {
    @Query("SELECT * FROM users WHERE id = 'currentUser'")
    fun getUser(): Flow<UserEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveUser(user: UserEntity)

    @Query("SELECT * FROM courses")
    fun getAllCourses(): Flow<List<CourseEntity>>

    @Query("SELECT * FROM courses WHERE isEnrolled = 1")
    fun getEnrolledCourses(): Flow<List<CourseEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveCourse(course: CourseEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveCourses(courses: List<CourseEntity>)
}

@Database(entities = [UserEntity::class, CourseEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun dao(): CodeVerseDao
}

class CodeVerseRepository(private val dao: CodeVerseDao) {
    val user: Flow<UserEntity?> = dao.getUser()
    val allCourses: Flow<List<CourseEntity>> = dao.getAllCourses()
    val enrolledCourses: Flow<List<CourseEntity>> = dao.getEnrolledCourses()

    suspend fun saveUser(user: UserEntity) = dao.saveUser(user)
    
    suspend fun initializeDefaultData() {
        val currentUser = dao.getUser()
        // If we want to mock it:
        dao.saveUser(UserEntity(name = "Adarsh", email = "vishwakarma1917adarsh@gmail.com", xp = 1250, streak = 15, rank = "Level 8"))
        
        dao.saveCourses(listOf(
            CourseEntity("1", "Python Masterclass", "Python", "Learn Python from scratch with AI.", true, 0.4f),
            CourseEntity("2", "JavaScript Essentials", "JavaScript", "Master modern JS and DOM.", false, 0f),
            CourseEntity("3", "Java Backend Developer", "Java", "Spring Boot and Enterprise Java.", false, 0f),
            CourseEntity("4", "C++ Algorithms", "C++", "DSA and competitive programming.", false, 0f)
        ))
    }
}
