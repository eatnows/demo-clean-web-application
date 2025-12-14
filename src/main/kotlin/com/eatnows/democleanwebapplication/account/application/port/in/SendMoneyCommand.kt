package com.eatnows.democleanwebapplication.account.application.port.`in`

import com.eatnows.democleanwebapplication.account.domain.Account
import com.eatnows.democleanwebapplication.account.domain.Money
import com.eatnows.democleanwebapplication.shared.SelfValidating
import org.jetbrains.annotations.NotNull
import java.math.BigInteger

data class SendMoneyCommand(
    @NotNull
    val sourceAccountId: Account.AccountId,
    @NotNull
    val targetAccountId: Account.AccountId,
    @NotNull
    val money: Money,
) : SelfValidating<SendMoneyCommand>() {
    init {
        require(money.amount > BigInteger.ZERO) { "money must be positive" }
        this.validateSelf()
    }
}