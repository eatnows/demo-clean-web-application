package com.eatnows.democleanwebapplication.account.application

import com.eatnows.democleanwebapplication.account.application.port.`in`.SendMoneyUseCase
import com.eatnows.democleanwebapplication.account.application.port.out.LoadAccountPort
import com.eatnows.democleanwebapplication.account.application.port.out.UpdateAccountStatePort

class SendMoneyService(
    private val loadAccountPort: LoadAccountPort,
    private val updateAccountStatePort: UpdateAccountStatePort,
): SendMoneyUseCase {
    override fun process() {
        this.loadAccountPort
    }
}