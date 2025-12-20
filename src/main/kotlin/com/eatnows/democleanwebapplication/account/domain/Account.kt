package com.eatnows.democleanwebapplication.account.domain

import java.time.LocalDateTime

class Account private constructor(
    val id: AccountId?,
    val baselineBalance: Money,
    val activityWindow: ActivityWindow,
) {
    companion object {
        fun withoutId(
            baselineBalance: Money,
            activityWindow: ActivityWindow,
        ): Account {
            return Account(null, baselineBalance, activityWindow)
        }

        fun withId(
            accountId: AccountId,
            baselineBalance: Money,
            activityWindow: ActivityWindow,
        ): Account {
            return Account(accountId, baselineBalance, activityWindow)
        }
    }

    fun calculateBalance(): Money {
        return Money.add(baselineBalance, activityWindow.calculateBalance(this.id))
    }

    // 비즈니스 규칙 검증을 도메인 엔티티 내에 구현
    fun withdraw(money: Money, targetAccountId: AccountId): Boolean {
        if (!mayWithdraw(money)) {
            return false
        }

        val withdrawal = Activity(
            this.id,
            this.id,
            targetAccountId,
            LocalDateTime.now(),
            money
        )
        this.activityWindow.addActivity(withdrawal)
        return true
    }

    private fun mayWithdraw(money: Money): Boolean {
        return Money.add(
            this.calculateBalance(),
            money.negate()
        ).isPositiveOrZero()
    }

    fun deposit(money: Money, sourceAccountId: AccountId): Boolean {
        val deposit = Activity(
            this.id,
            sourceAccountId,
            this.id,
            LocalDateTime.now(),
            money
        )
        this.activityWindow.addActivity(deposit)
        return true
    }

    data class AccountId(val value: Long)
}