package com.grupo1lapaz.sirejapp.di

import com.grupo1lapaz.sirejapp.presentation.viewmodel.CaseFormViewModel
import com.grupo1lapaz.sirejapp.presentation.viewmodel.CaseListViewModel
import com.grupo1lapaz.sirejapp.presentation.viewmodel.WeatherViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val appModule = module {
    viewModelOf(::CaseListViewModel)
    // Uses the default location (Cochabamba).
    viewModel { WeatherViewModel(repository = get()) }
    // The case id comes from the screen as a parameter: koinViewModel { parametersOf(caseId) }.
    viewModel { params -> CaseFormViewModel(caseId = params.getOrNull(), repository = get()) }
}
