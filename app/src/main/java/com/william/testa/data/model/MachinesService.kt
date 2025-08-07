package com.william.testa.data.model

import com.william.testa.data.Machine


interface MachinesService {
    suspend fun createMachines(machine: Machine): Machine   // Create data
    suspend fun getAllMachines(): List<Machine>       // Read data
    suspend fun updateMachines(place: Machine): List<Machine>    // Update data
    suspend fun insertImage(fileName: String, fileBytes: ByteArray): String? // upload media
    suspend fun deleteMachine(id:Int)               // Delete data

}