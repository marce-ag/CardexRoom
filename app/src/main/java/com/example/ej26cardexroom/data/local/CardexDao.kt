package com.example.ej26cardexroom.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface CardexDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(registro: CardexEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(registros: List<CardexEntity>)

    @Update
    suspend fun update(registro: CardexEntity)

    @Delete
    suspend fun delete(registro: CardexEntity)

    @Query("SELECT * FROM cardex WHERE id = :id LIMIT 1")
    suspend fun getById(id: Int): CardexEntity?

    @Query("SELECT COUNT(*) FROM cardex")
    suspend fun countCardex(): Int

    @Query("""
        SELECT 
            c.id,
            c.materiaClave,
            m.nombre,
            m.creditos,
            m.semestrePlan,
            c.semestreCursado,
            c.anio,
            c.periodo,
            c.calificacion
        FROM cardex c
        INNER JOIN materias m ON m.clave = c.materiaClave
        ORDER BY c.semestreCursado, c.anio, c.periodo
    """)
    fun getAllDetalles(): Flow<List<CardexDetalle>>

    @Query("""
        SELECT 
            c.id,
            c.materiaClave,
            m.nombre,
            m.creditos,
            m.semestrePlan,
            c.semestreCursado,
            c.anio,
            c.periodo,
            c.calificacion
        FROM cardex c
        INNER JOIN materias m ON m.clave = c.materiaClave
        WHERE c.semestreCursado = :semestre
        ORDER BY c.anio, c.periodo
    """)
    fun getDetallesBySemestre(semestre: Int): Flow<List<CardexDetalle>>

    @Query("""
        SELECT COALESCE(SUM(m.creditos), 0)
        FROM cardex c
        INNER JOIN materias m ON m.clave = c.materiaClave
    """)
    fun getCreditosAprobados(): Flow<Int>

    @Query("SELECT COALESCE(AVG(calificacion), 0) FROM cardex")
    fun getPromedio(): Flow<Double>
}