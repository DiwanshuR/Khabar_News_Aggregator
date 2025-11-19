package com.loc.newsapp.data.manager

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import com.loc.newsapp.domain.manager.LocalUserManager
import com.loc.newsapp.util.Constants
import com.loc.newsapp.util.Constants.APP_ENTRY
import com.loc.newsapp.util.Constants.USER_SETTINGS
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

//as data layer can access domain so  we create a fake repository interface in domain and implementing it here
class LocalUserInterfaceImplementation (private val context: Context) : LocalUserManager {
    override suspend fun saveAppEntry() {
        context.dataStore.edit { settings ->
            settings[PreferencesKeys.APP_ENTRY] = true

        }
    }

    override fun readAppEntry(): Flow<Boolean> {
        //TODO("Not yet implemented")
        return context.dataStore.data.map { preferences ->
            preferences[PreferencesKeys.APP_ENTRY] ?: false
        }
        //from all the keys we want this mapped one, if it is null return false
    }
    //after this we create use case for these functions


}
//EXTENSION value for instance of datastore, we can use context to access datastorein the saveApp entry
private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = USER_SETTINGS)

//TO save key value pairs in datastore preferences we need preferences Keys
private object PreferencesKeys {
    //we have one key here
    val APP_ENTRY = booleanPreferencesKey(name = Constants.APP_ENTRY)   //Constants.appentry because we had same name
}
//now we can implement those aboive 2 functions