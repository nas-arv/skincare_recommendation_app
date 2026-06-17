package com.example.recommendations_app

import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
//todo: remove. this will go through the flask script
object SupabaseClient {
    val supabase = createSupabaseClient(
        supabaseUrl = "https://vlafvbxgxyllevzuhrei.supabase.co",
        supabaseKey = "sb_publishable_3HwqVeNl5nQV-_H6Kb-H8w_EiC4UQd7"
    ) {
        install(Postgrest)
    }
}