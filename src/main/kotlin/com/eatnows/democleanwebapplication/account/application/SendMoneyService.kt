package com.eatnows.democleanwebapplication.account.application

import com.eatnows.democleanwebapplication.account.application.port.`in`.SendMoneyCommand
import com.eatnows.democleanwebapplication.account.application.port.`in`.SendMoneyUseCase
import com.eatnows.democleanwebapplication.account.application.port.out.LoadAccountPort
import com.eatnows.democleanwebapplication.account.application.port.out.UpdateAccountStatePort
import org.springframework.transaction.annotation.Transactional

@Transactional
class SendMoneyService(
    private val loadAccountPort: LoadAccountPort,
    private val accountLock: AccountLock,
    private val updateAccountStatePort: UpdateAccountStatePort,
): SendMoneyUseCase {
    override fun sendMoney(sendMoneyCommand: SendMoneyCommand) {
        // todo: 비즈니스 규칙 검증
        // todo: 모델 상태 조작
        // todo: 출력값 반환
    }
}