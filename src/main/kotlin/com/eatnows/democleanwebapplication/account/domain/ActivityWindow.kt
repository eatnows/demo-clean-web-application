package com.eatnows.democleanwebapplication.account.domain

import java.time.LocalDateTime
import java.util.Arrays

class ActivityWindow {
    private val activities: MutableList<Activity>

    constructor(activities: List<Activity>) {
        this.activities = activities.toMutableList()
    }

    constructor(vararg activities: Activity) {
        this.activities = activities.toMutableList()
    }

    fun getStartTimestamp(): LocalDateTime {
        return activities
            .minByOrNull { it.timestamp }
            ?.timestamp
            ?: throw IllegalStateException()
    }

    fun getEndTimestamp(): LocalDateTime {
        return activities
            .maxByOrNull { it.timestamp }
            ?.timestamp
            ?: throw IllegalStateException()
    }

    fun calculateBalance(accountId: Account.AccountId?): Money {
        val depositBalance = activities
            .filter { it.targetAccountId == accountId }
            .map { it.money }
            .fold(Money.ZERO) { acc, money -> Money.add(acc, money) }

        val withdrawalBalance = activities
            .filter { it.sourceAccountId == accountId }
            .map { it.money }
            .fold(Money.ZERO) { acc, money -> Money.add(acc, money) }

        return Money.add(depositBalance, withdrawalBalance)
    }

    fun getActivities(): List<Activity> {
        return activities.toList()
    }

    fun addActivity(activity: Activity) {
        activities.add(activity)
    }
}
