package com.loc.newsapp.domain.usecases.app_entry

import com.loc.newsapp.domain.manager.LocalUserManager
import kotlinx.coroutines.flow.Flow

class ReadAppEntry(
    private val localUserManager: LocalUserManager

) {
    operator fun invoke(): Flow<Boolean> = localUserManager.readAppEntry()
}

//the operator keyword is applied to the invoke function, enabling the SaveAppEntry class to be invoked like a function.