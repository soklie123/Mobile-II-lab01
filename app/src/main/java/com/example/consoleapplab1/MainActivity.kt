
val students = mutableListOf<Student>()
val courses = mutableListOf<Course>()
val enrollments = mutableListOf<Enroll>()

var studentIdCounter = 1
var courseIdCounter = 1

fun generateStudentId(): String {
    return "ST${studentIdCounter.toString().padStart(3, '0')}"
}
fun generateCourseId(): String {
    return "CS${courseIdCounter.toString().padStart(3, '0')}"
}

// =================================================================================
fun registerStudent() {
    println("\n==== Register New Student ===")

    print("Enter student name: ")
    val name = readLine()?.trim() ?: ""
    if (name.isEmpty()) {
        println("Name cannot be empty!")
        return
    }
    print("Enter student email (or press Enter to skip): ")
    val emailInput = readLine()?.trim()
    val email = if (emailInput.isNullOrEmpty()) null else emailInput

    print("Enter student major: ")
    val major = readLine()?.trim() ?: ""
    if (major.isEmpty()){
        println("Major cannot be empty!")
        return
    }
    val studentId = generateStudentId()
    val student = Student(studentId, name, email, major)
    students.add(student)
    studentIdCounter++

    println("Student registered successfully!")
    println("ID: ${student.id}")
    println("Name: ${student.name}")
    println("Email: ${student.email ?: "N/A"}")
    println("Major: ${student.major}")
}
// =================================================================================


fun createCourse() {
    println("\n=== Create New Course ===")
    print("Enter course name: ")
    val courseName = readLine()?.trim() ?: ""
    if (courseName.isEmpty()){
        println("Course name cannot be empty!")
        return
    }
    print("Enter course credits: ")
    val credits = readLine()?.toIntOrNull()
    if (credits == null || credits <= 0){
        println("Invalid credits. Please enter a positive number")
        return
    }

    val courseId = generateCourseId()
    val course = Course(courseId, courseName, credits)
    courses.add(course)
    courseIdCounter++

    println("*** Course created successfully!")
    println("    Course ID: ${course.courseId}")
    println("    Course Name: ${course.courseName}")
    println("    Credits: ${course.credits}")
}
// =================================================================================

fun enrollStudent() {
    println("\n=== Enroll Student in Course ===")

    if (students.isEmpty()) {
        println("No students registered yet!")
        return
    }

    if (courses.isEmpty()) {
        println("No courses created yet!")
        return
    }

    // Show available students
    println("\nAvailable Students:")
    students.forEach {
        println("  ${it.id} - ${it.name} (${it.major})")
    }

    print("\nEnter student ID: ")
    val studentIdInput = readLine()?.trim()?.uppercase()
    if (studentIdInput.isNullOrEmpty()) {
        println("Student ID cannot be empty!")
        return
    }

    val student = students.find { it.id == studentIdInput }
    if (student == null) {
        println("Student not found!")
        return
    }

    // Show available courses
    println("\nAvailable Courses:")
    courses.forEach {
        println("  ${it.courseId} - ${it.courseName} (${it.credits} credits)")
    }

    print("\nEnter course ID: ")
    val courseIdInput = readLine()?.trim()?.uppercase()
    if (courseIdInput.isNullOrEmpty()) {
        println("Course ID cannot be empty!")
        return
    }

    val course = courses.find { it.courseId == courseIdInput }
    if (course == null) {
        println("Course not found!")
        return
    }

    // Check if already enrolled
    if (enrollments.any { it.studentId == studentIdInput && it.courseId == courseIdInput }) {
        println("${student.name} is already enrolled in ${course.courseName}!")
        return
    }

    enrollments.add(Enroll(studentIdInput, courseIdInput))
    println("${student.name} enrolled in ${course.courseName} successfully!")
}
// =================================================================================

fun viewCourseStudents() {
    println("\\n=== View Students by Course ===")

    if(courses.isEmpty()){
        println("No courses available!")
        return
    }
    courses.forEach { course ->
        val enrolledStudentIds = enrollments
            .filter { it.courseId == course.courseId }
            .map{it.studentId}
        val enrolledStudents = students.filter { it.id in enrolledStudentIds}

        println("\n ${course.courseId} - ${course.courseName} (${course.credits} credits")
        if (enrolledStudents.isEmpty()){
            println("No students enrolled ")
        }else{
            println("Enrolled Students: ")
            enrolledStudents.forEach { student ->
                println("• ${student.id} - ${student.name} (${student.major}")
            }
        }
    }
}
// =================================================================================

fun viewAllStudents() {
    println("\n=== All students ===")
    if (students.isEmpty()) {
        println("No students registered yet!")
        return
    }
    students.forEach { student ->
        val enrolledCourseIds = enrollments
            .filter {it.studentId == student.id}
            .map{it.courseId}
        val enrolledCourses = courses.filter {it.courseId in enrolledCourseIds}
        println("\n ${student.name} (${student.id})")
        println("Email: ${student.email ?: "N/A"}")
        println("Major: ${student.major}")
        if (enrolledCourses.isEmpty()){
            println("No courses enrolled")
        }else{
            println("Enrolled Courses:")
            enrolledCourses.forEach { course ->
                println("      - ${course.courseId}: ${course.courseName} (${course.credits} credits)")
            }
            val totalCredits = enrolledCourses.sumOf { it.credits }
            println("   Total Credits: $totalCredits")
        }
    }
}
// =================================================================================

fun viewAllCourses() {
    println("\n=== All Courses ===")

    if (courses.isEmpty()) {
        println("No courses created yet!")
        return
    }

    courses.forEach { course ->
        val studentCount = enrollments.count { it.courseId == course.courseId }
        println("\n${course.courseId} - ${course.courseName}")
        println("   Credits: ${course.credits}")
        println("   Enrolled Students: $studentCount")
    }
}
// =================================================================================


fun main() {
    var choice: Int?

    println("🎓 Welcome to Student Course Registration System")

    do {
        println("\n" + "=".repeat(50))
        println("MAIN MENU")
        println("=".repeat(50))
        println("1. Register new Student")
        println("2. Create new Course")
        println("3. Enroll Student in Course")
        println("4. View Students by Course")
        println("5. View All Students")
        println("6. View All Courses")
        println("7. Exit")
        println("=".repeat(50))
        print("Choose option (1-7): ")

        choice = readLine()?.toIntOrNull()

        when (choice) {
            1 -> registerStudent()
            2 -> createCourse()
            3 -> enrollStudent()
            4 -> viewCourseStudents()
            5 -> viewAllStudents()
            6 -> viewAllCourses()
            7 -> println("\n👋 Thank you for using the system. Goodbye!")
            else -> println("\n❌ Invalid choice. Please enter a number between 1 and 7.")
        }

        if (choice != 7) {
            print("\nPress Enter to continue...")
            readLine()
        }

    } while (choice != 7)
}
