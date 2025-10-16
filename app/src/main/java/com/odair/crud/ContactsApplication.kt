package com.odair.crud

import android.app.Application
import com.odair.crud.data.AppDatabase
import com.odair.crud.data.ContactRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob

class ContactsApplication : Application() {
    val applicationScope = CoroutineScope(SupervisorJob())

    val database by lazy { AppDatabase.getDatabase(this) }
    val repository by lazy { ContactRepository(database.contactDao()) }
}