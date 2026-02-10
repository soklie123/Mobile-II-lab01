data class Student (
    val id: String, // Unique identifier (e.g., "ST001", "ST002")
    val name: String,
    val email: String?,
    val major: String,
)

data class Course(
    val courseId: String,
    val courseName: String,
    val credits: Int,
)

data class Enroll(
    val studentId: String,
    val courseId: String,
)


