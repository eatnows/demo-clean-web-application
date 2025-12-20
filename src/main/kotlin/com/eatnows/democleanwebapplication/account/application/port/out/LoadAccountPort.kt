package com.eatnows.democleanwebapplication.account.application.port.out

import com.eatnows.democleanwebapplication.account.domain.Account
import java.time.LocalDateTime

interface LoadAccountPort {
    fun loadAccount(accountId: Account.AccountId, now: LocalDateTime): Account?
}