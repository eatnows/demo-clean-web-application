package com.eatnows.democleanwebapplication.account.application.port.`in`

import com.eatnows.democleanwebapplication.account.domain.Account
import com.eatnows.democleanwebapplication.account.domain.Money

interface GetAccountBalanceQuery {
    fun getAccountBalance(accountId: Account.AccountId): Money?
}