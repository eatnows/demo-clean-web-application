package com.eatnows.democleanwebapplication.account.application

import com.eatnows.democleanwebapplication.account.application.port.`in`.GetAccountBalanceQuery
import com.eatnows.democleanwebapplication.account.application.port.out.LoadAccountPort
import com.eatnows.democleanwebapplication.account.domain.Account
import com.eatnows.democleanwebapplication.account.domain.Money
import java.time.LocalDateTime

class GetAccountBalanceService(
    private val loadAccountPort: LoadAccountPort
) : GetAccountBalanceQuery {
    override fun getAccountBalance(accountId: Account.AccountId): Money? {
        return loadAccountPort.loadAccount(accountId, LocalDateTime.now())
            ?.calculateBalance()
    }
}