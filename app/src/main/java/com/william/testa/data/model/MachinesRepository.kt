package com.william.testa.data.model

import com.william.testa.data.Machine

import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.storage.Storage
import io.github.jan.supabase.storage.UploadStatus
import io.github.jan.supabase.storage.storage
import io.github.jan.supabase.storage.uploadAsFlow

class MachinesRepository : MachinesService{



    val supabase = createSupabaseClient(
        supabaseUrl = "https://sqxvwtprjedpgekjyylf.supabase.co",
        supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6InNxeHZ3dHByamVkcGdla2p5eWxmIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NTQzOTMxNjEsImV4cCI6MjA2OTk2OTE2MX0.6ymw204VHHxalSgWGtxJVPxsD-1IFvzzE_PgDJ5PMvg"
    ) {
        install(Auth)
        install(Postgrest)
        install(Storage)
        //install other modules
    }

    override suspend fun createMachines(machine: Machine): Machine {
        return  supabase.from("machines").insert(machine) {
            select()
        }.decodeSingle<Machine>()
    }

    override suspend fun getAllMachines(): List<Machine> {
        TODO("Not yet implemented")
    }

    override suspend fun updateMachines(machine: Machine): List<Machine> {
        return supabase.from("machines").select().decodeList()
    }

    override suspend fun insertImage(
        fileName: String,
        fileBytes: ByteArray
    ): String? {
        val bucket = supabase.storage.from("testaapp")
        var uploadedUrl: String? = null

        bucket.uploadAsFlow(fileName, fileBytes).collect { status ->
            when (status) {
                is UploadStatus.Progress -> {
                    val percent = status.totalBytesSend.toFloat() / status.contentLength * 100
                    println("Progress: $percent%")
                }
                is UploadStatus.Success -> {
                    println("Upload successful!")
                    uploadedUrl = bucket.publicUrl(fileName)
                }
            }
        }
        return uploadedUrl
    }



    override suspend fun deleteMachine(id: Int) {
        TODO("Not yet implemented")
    }

}


