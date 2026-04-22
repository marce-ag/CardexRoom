package com.example.ej26cardexroom.data.local

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine

class CardexRepository(
    private val materiaDao: MateriaDao,
    private val cardexDao: CardexDao
) {

    val materias: Flow<List<MateriaEntity>> = materiaDao.getAllMaterias()
    val materiasFaltantes: Flow<List<MateriaEntity>> = materiaDao.getMateriasFaltantes()
    val creditosAprobados: Flow<Int> = cardexDao.getCreditosAprobados()
    val promedio: Flow<Double> = cardexDao.getPromedio()
    val totalCreditosPlan: Flow<Int> = materiaDao.getTotalCreditosPlan()

    val porcentajeAvance: Flow<Double> =
        combine(creditosAprobados, totalCreditosPlan) { aprobados, total ->
            if (total == 0) 0.0 else (aprobados * 100.0) / total
        }

    fun getRegistros(): Flow<List<CardexDetalle>> = cardexDao.getAllDetalles()

    fun getRegistrosBySemestre(semestre: Int): Flow<List<CardexDetalle>> =
        cardexDao.getDetallesBySemestre(semestre)

    suspend fun insertRegistro(registro: CardexEntity) = cardexDao.insert(registro)
    suspend fun updateRegistro(registro: CardexEntity) = cardexDao.update(registro)
    suspend fun deleteRegistro(registro: CardexEntity) = cardexDao.delete(registro)
    suspend fun getRegistroById(id: Int): CardexEntity? = cardexDao.getById(id)

    suspend fun seedDataSiNecesario() {
        seedMateriasSiNecesario()
        seedCardexSiNecesario()
    }

    private suspend fun seedMateriasSiNecesario() {
        if (materiaDao.countMaterias() == 0) {
            materiaDao.insertAll(
                listOf(
                    // Semestre 1
                    MateriaEntity("ACF0901", "Cálculo Diferencial", 5, 1),
                    MateriaEntity("AED1285", "Fundamentos de Programación", 5, 1),
                    MateriaEntity("ACA0907", "Taller de Ética", 4, 1),
                    MateriaEntity("AEF1041", "Matemáticas Discretas", 5, 1),
                    MateriaEntity("SCH1024", "Taller de Administración", 4, 1),
                    MateriaEntity("ACC0906", "Fundamentos de Investigación", 4, 1),

                    // Semestre 2
                    MateriaEntity("ACF0902", "Cálculo Integral", 5, 2),
                    MateriaEntity("AED1286", "Programación Orientada a Objetos", 5, 2),
                    MateriaEntity("AEC1008", "Contabilidad Financiera", 4, 2),
                    MateriaEntity("AEC1058", "Química", 4, 2),
                    MateriaEntity("ACF0903", "Álgebra Lineal", 5, 2),
                    MateriaEntity("SCF1006", "Física General", 5, 2),
                    MateriaEntity("ACD0908", "Desarrollo Sustentable", 5, 2),

                    // Semestre 3
                    MateriaEntity("ACF0904", "Cálculo Vectorial", 5, 3),
                    MateriaEntity("AED1026", "Estructura de Datos", 5, 3),
                    MateriaEntity("SCA1026", "Taller de Sistemas Operativos", 4, 3),
                    MateriaEntity("SCC1013", "Investigación de Operaciones", 4, 3),
                    MateriaEntity("AEF1031", "Fundamentos de Bases de Datos", 5, 3),
                    MateriaEntity("SCD1018", "Principios Eléctricos Aplicados Digitales", 5, 3),
                    MateriaEntity("AEF1052", "Probabilidad y Estadística", 5, 3),

                    // Semestre 4
                    MateriaEntity("ACF0905", "Ecuaciones Diferenciales", 5, 4),
                    MateriaEntity("SCC1017", "Métodos Numéricos", 4, 4),
                    MateriaEntity("SCD1027", "Tópicos Avanzados de Programación", 5, 4),
                    MateriaEntity("SCA1025", "Taller de Bases de Datos", 4, 4),
                    MateriaEntity("SCD1022", "Simulación", 5, 4),
                    MateriaEntity("SCD1003", "Arquitectura de Computadoras", 5, 4),
                    MateriaEntity("AEC1034", "Fundamentos de Telecomunicaciones", 4, 4),

                    // Semestre 5
                    MateriaEntity("AEB1055", "Programación Web", 5, 5),
                    MateriaEntity("SCD1021", "Redes de Computadoras", 5, 5),
                    MateriaEntity("AEC1061", "Sistemas Operativos", 4, 5),
                    MateriaEntity("SCC1007", "Fundamentos de Ingeniería de Software", 4, 5),
                    MateriaEntity("SCB1001", "Administración de Bases de Datos", 5, 5),
                    MateriaEntity("SCD1015", "Lenguajes y Autómatas I", 5, 5),

                    // Semestre 6
                    MateriaEntity("SCD1016", "Lenguajes y Autómatas II", 5, 6),
                    MateriaEntity("SCD1004", "Conmutación y Enrutamiento de Redes de Datos", 5, 6),
                    MateriaEntity("SCC1005", "Cultura Empresarial", 4, 6),
                    MateriaEntity("SCD1011", "Ingeniería de Software", 5, 6),
                    MateriaEntity("SCC1014", "Lenguajes de Interfaz", 4, 6),
                    MateriaEntity("SCC1010", "Graficación", 4, 6),

                    // Semestre 7
                    MateriaEntity("50", "Actividades Complementarias", 5, 7),
                    MateriaEntity("ACA0909", "Taller de Investigación I", 4, 7),
                    MateriaEntity("SCA1002", "Administración de Redes", 4, 7),
                    MateriaEntity("SCC-1019", "Programación Lógica y Funcional", 4, 7),
                    MateriaEntity("SCC1023", "Sistemas Programables", 4, 7),
                    MateriaEntity("SCG1009", "Gestión de Proyectos de Software", 6, 7),
                    MateriaEntity("WMD-2301", "Proyectos y Planeación de Tecnologías", 5, 7),
                    MateriaEntity("WMD-2302", "E-Business", 5, 7),

                    // Semestre 8
                    MateriaEntity("ACA0910", "Taller de Investigación II", 4, 8),
                    MateriaEntity("SCC1012", "Inteligencia Artificial", 4, 8),
                    MateriaEntity("WMD-2303", "Programación de Dispositivos Móviles para iOS", 5, 8),
                    MateriaEntity("WMD-2304", "Programación de Dispositivos Móviles para Android", 5, 8),
                    MateriaEntity("WMD-2305", "Desarrollo Web Avanzado", 5, 8),

                    // Semestre 9
                    MateriaEntity("100/OO", "Servicio Social", 10, 9),
                    MateriaEntity("RESIDSC", "Residencia", 10, 9)
                )
            )
        }
    }

    private suspend fun seedCardexSiNecesario() {
        if (cardexDao.countCardex() == 0) {
            cardexDao.insertAll(
                listOf(
                    // Semestre 1
                    CardexEntity(0, "ACF0901", 1, 2022, "Agosto-Diciembre", 94),
                    CardexEntity(0, "AED1285", 1, 2022, "Agosto-Diciembre", 86),
                    CardexEntity(0, "ACA0907", 1, 2022, "Agosto-Diciembre", 100),
                    CardexEntity(0, "AEF1041", 1, 2022, "Agosto-Diciembre", 95),
                    CardexEntity(0, "SCH1024", 1, 2022, "Agosto-Diciembre", 91),
                    CardexEntity(0, "ACC0906", 1, 2022, "Agosto-Diciembre", 100),

                    // Semestre 2
                    CardexEntity(0, "ACF0902", 2, 2023, "Enero-Junio", 80),
                    CardexEntity(0, "AED1286", 2, 2023, "Enero-Junio", 94),
                    CardexEntity(0, "AEC1008", 2, 2023, "Enero-Junio", 99),
                    CardexEntity(0, "AEC1058", 2, 2023, "Enero-Junio", 83),
                    CardexEntity(0, "ACF0903", 2, 2023, "Enero-Junio", 96),
                    CardexEntity(0, "SCF1006", 2, 2023, "Enero-Junio", 96),
                    CardexEntity(0, "ACD0908", 2, 2023, "Enero-Junio", 100),

                    // Semestre 3
                    CardexEntity(0, "ACF0904", 3, 2023, "Agosto-Diciembre", 89),
                    CardexEntity(0, "AED1026", 3, 2023, "Agosto-Diciembre", 97),
                    CardexEntity(0, "SCA1026", 3, 2023, "Agosto-Diciembre", 96),
                    CardexEntity(0, "SCC1013", 3, 2023, "Agosto-Diciembre", 93),
                    CardexEntity(0, "AEF1031", 3, 2023, "Agosto-Diciembre", 100),
                    CardexEntity(0, "SCD1018", 3, 2023, "Agosto-Diciembre", 95),
                    CardexEntity(0, "AEF1052", 3, 2023, "Agosto-Diciembre", 95),

                    // Semestre 4
                    CardexEntity(0, "ACF0905", 4, 2024, "Enero-Junio", 100),
                    CardexEntity(0, "SCC1017", 4, 2024, "Enero-Junio", 99),
                    CardexEntity(0, "SCD1027", 4, 2024, "Enero-Junio", 95),
                    CardexEntity(0, "SCA1025", 4, 2024, "Enero-Junio", 80),
                    CardexEntity(0, "SCD1022", 4, 2024, "Enero-Junio", 96),
                    CardexEntity(0, "SCD1003", 4, 2024, "Enero-Junio", 87),
                    CardexEntity(0, "AEC1034", 4, 2024, "Enero-Junio", 76),

                    // Semestre 5
                    CardexEntity(0, "AEB1055", 5, 2024, "Agosto-Diciembre", 96),
                    CardexEntity(0, "SCD1021", 5, 2024, "Agosto-Diciembre", 97),
                    CardexEntity(0, "AEC1061", 5, 2024, "Agosto-Diciembre", 100),
                    CardexEntity(0, "SCC1007", 5, 2024, "Agosto-Diciembre", 94),
                    CardexEntity(0, "SCB1001", 5, 2024, "Agosto-Diciembre", 100),
                    CardexEntity(0, "SCD1015", 5, 2024, "Agosto-Diciembre", 100),

                    // Semestre 6
                    CardexEntity(0, "SCD1016", 6, 2025, "Enero-Junio", 91),
                    CardexEntity(0, "SCD1004", 6, 2025, "Enero-Junio", 100),
                    CardexEntity(0, "SCC1005", 6, 2025, "Enero-Junio", 100),
                    CardexEntity(0, "SCD1011", 6, 2025, "Enero-Junio", 100),
                    CardexEntity(0, "SCC1014", 6, 2025, "Enero-Junio", 84),
                    CardexEntity(0, "SCC1010", 6, 2025, "Enero-Junio", 100),

                    // Semestre 7
                    CardexEntity(0, "50", 7, 2025, "Agosto-Diciembre", 100),
                    CardexEntity(0, "ACA0909", 7, 2025, "Agosto-Diciembre", 100),
                    CardexEntity(0, "SCA1002", 7, 2025, "Agosto-Diciembre", 99),
                    CardexEntity(0, "SCC-1019", 7, 2025, "Agosto-Diciembre", 93),
                    CardexEntity(0, "SCC1023", 7, 2025, "Agosto-Diciembre", 99),
                    CardexEntity(0, "SCG1009", 7, 2025, "Agosto-Diciembre", 86),
                    CardexEntity(0, "WMD-2301", 7, 2025, "Agosto-Diciembre", 78),
                    CardexEntity(0, "WMD-2302", 7, 2025, "Agosto-Diciembre", 98)
                )
            )
        }
    }
}