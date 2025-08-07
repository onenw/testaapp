package com.william.testa.data

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.william.testa.data.model.MachinesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class HomeViewModel: ViewModel() {
    // states
    private val _Machines = MutableStateFlow<List<Machine>>(listOf())
    val machines: StateFlow<List<Machine>> get() = _Machines

    private val machinesRepository = MachinesRepository() // instance of the places repository

    // init
    init {
        getMachines()
    }

    // methods
    fun getMachines()
    {
        viewModelScope.launch {  _Machines.value = machinesRepository.getAllMachines() }
    }

    fun createPlace(machine: Machine){
        viewModelScope.launch {
            machinesRepository.createMachines(machine)
            getMachines()
        }
    }

    fun insertImage(fileName:String, fileBytes: ByteArray ){
        viewModelScope.launch {
            machinesRepository.insertImage(fileName, fileBytes)
        }
    }
}