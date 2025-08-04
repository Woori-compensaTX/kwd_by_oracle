package com.fisa.controller;

import com.fisa.dto.CheckAmountDTO;
import com.fisa.entity.UserBank;
import com.fisa.service.MsiService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/checkamount")
@RequiredArgsConstructor
public class CheckAmountController {

    private final MsiService msiService;

    // 계좌(원화) 금액 조회
    @GetMapping
    public CheckAmountDTO getUserBankAmount() {
        // 예시: "1"번 userid 기준. 필요시 파라미터로 교체
        Optional<UserBank> userBankOpt = msiService.findWonhwaByUserId("1");
        if (userBankOpt.isPresent()) {
            UserBank userBank = userBankOpt.get();
            CheckAmountDTO dto = new CheckAmountDTO();
            dto.setUserid(userBank.getUserId());    // 필드명 맞게 수정
            dto.setBase(userBank.getBase());        // 필드명 맞게 수정
            dto.setBase_account(String.valueOf(userBank.getId())); // 계좌번호(필드명에 맞게 수정)
            dto.setBase_amount(userBank.getAccount()); // 계좌 금액
            return dto;
        } else {
            // 없는 경우 예외처리 또는 null/기본값 반환(적절히 조정)
            throw new RuntimeException("해당 userid의 계좌 정보가 없습니다.");
        }
    }
}
