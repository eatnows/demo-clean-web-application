package com.eatnows.democleanwebapplication.account.adapter.`in`.web

import com.eatnows.democleanwebapplication.account.application.port.`in`.SendMoneyUseCase

class AccountController(
    private val snedMoneyUseCase: SendMoneyUseCase,
) {
    fun process() {
        this.snedMoneyUseCase.sendMoney()
    }
}