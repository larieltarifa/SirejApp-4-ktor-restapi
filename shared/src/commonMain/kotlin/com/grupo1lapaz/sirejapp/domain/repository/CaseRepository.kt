package com.grupo1lapaz.sirejapp.domain.repository

import com.grupo1lapaz.sirejapp.domain.model.JudicialCase
import kotlinx.coroutines.flow.Flow

interface CaseRepository {
    /** Emits the full list every time the data changes. */
    fun getAllCases(): Flow<List<JudicialCase>>

    /** Emits cases matching [query] and, unless null or "Todos", [matterFilter]. */
    fun searchCases(query: String, matterFilter: String? = null): Flow<List<JudicialCase>>

    suspend fun getCaseById(id: String): JudicialCase?

    suspend fun insertCase(judicialCase: JudicialCase)

    /** Updates the case with the same id as [judicialCase]. */
    suspend fun updateCase(judicialCase: JudicialCase)

    suspend fun deleteCase(id: String)

    /** True if another case (other than [excludeId]) already uses [caseNumber], ignoring case. */
    suspend fun isCaseNumberTaken(caseNumber: String, excludeId: String? = null): Boolean
}
