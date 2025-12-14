package com.eatnows.democleanwebapplication.account.application.port.`in`

interface SendMoneyUseCase {
    fun sendMoney(sendMoneyCommand: SendMoneyCommand)
}