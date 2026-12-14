package my.edu.my.campusconnect.partA

import java.io.Serializable

data class StudentS(
    val name: String,
    val matric: String,
    val cgpa: Double
) : Serializable
