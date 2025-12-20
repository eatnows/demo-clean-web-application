package com.eatnows.democleanwebapplication.account.adapter.out.persistence

import com.eatnows.democleanwebapplication.account.application.port.out.LoadAccountPort
import com.eatnows.democleanwebapplication.account.domain.Account
import java.time.LocalDateTime

class AccountPersistenceAdapter : LoadAccountPort {
    override fun loadAccount(
        accountId: Account.AccountId,
        now: LocalDateTime
    ): Account? {
        TODO("Not yet implemented")
    }
}