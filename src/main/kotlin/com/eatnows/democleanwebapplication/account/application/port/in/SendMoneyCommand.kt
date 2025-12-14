package com.eatnows.democleanwebapplication.account.application.port.`in`

import com.eatnows.democleanwebapplication.account.domain.Account
import com.eatnows.democleanwebapplication.account.domain.Money
import java.math.BigInteger

data class SendMoneyCommand(
    val sourceAccountId: Account.AccountId,
    val targetAccountId: Account.AccountId,
    val money: Money,
) {
    init {
        requireNotNull(sourceAccountId) { "sourceAccountId can not be null" }
        requireNotNull(targetAccountId) { "targetAccountId can not be null" }
        requireNotNull(money) { "money can not be null" }
        require(money.amount > BigInteger.ZERO) { "money must be positive" }
    }
}