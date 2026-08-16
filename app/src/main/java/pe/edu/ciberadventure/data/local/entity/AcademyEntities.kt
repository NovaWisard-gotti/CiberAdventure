package pe.edu.ciberadventure.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Un módulo de la Academia (Privacidad, Contraseñas, Mensajes, Noticias,
 * Permisos, Convivencia Digital, Misión Final). El contenido es fijo y se
 * crea mediante datos semilla; el desbloqueo se calcula en tiempo de
 * ejecución a partir de [ModuleProgress] y [minPointsToUnlock].
 */
@Entity(tableName = "academy_module", indices = [Index(value = ["key"], unique = true)])
data class AcademyModule(
    @PrimaryKey(autoGenerate = true)
    val moduleId: Long = 0L,
    val key: String,
    val title: String,
    val description: String,
    val iconKey: String,
    val orderIndex: Int,
    val minPointsToUnlock: Int
)

@Entity(
    tableName = "lesson",
    foreignKeys = [
        ForeignKey(
            entity = AcademyModule::class,
            parentColumns = ["moduleId"],
            childColumns = ["moduleId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("moduleId")]
)
data class Lesson(
    @PrimaryKey(autoGenerate = true)
    val lessonId: Long = 0L,
    val moduleId: Long,
    val orderIndex: Int,
    val title: String,
    val content: String
)

/**
 * Progreso de un usuario dentro de un módulo concreto. Se actualiza cada vez
 * que el usuario completa una lección o responde un reto de ese módulo.
 */
@Entity(
    tableName = "module_progress",
    foreignKeys = [
        ForeignKey(entity = UserProfile::class, parentColumns = ["userId"], childColumns = ["userId"], onDelete = ForeignKey.CASCADE),
        ForeignKey(entity = AcademyModule::class, parentColumns = ["moduleId"], childColumns = ["moduleId"], onDelete = ForeignKey.CASCADE)
    ],
    indices = [Index(value = ["userId", "moduleId"], unique = true)]
)
data class ModuleProgress(
    @PrimaryKey(autoGenerate = true)
    val progressId: Long = 0L,
    val userId: Long,
    val moduleId: Long,
    val lessonsCompleted: Int = 0,
    val totalLessons: Int = 0,
    val itemsAttempted: Int = 0,
    val itemsCorrect: Int = 0,
    /** Total de retos/escenarios de contenido de este módulo (no confundir con lecciones). */
    val totalItems: Int = 0,
    val isCompleted: Boolean = false,
    val lastAccessed: Long = System.currentTimeMillis()
)
