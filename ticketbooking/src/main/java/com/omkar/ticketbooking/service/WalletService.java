package com.omkar.ticketbooking.service;

import com.omkar.ticketbooking.dto.DebitRequest;
import com.omkar.ticketbooking.dto.DebitResponse;
import com.omkar.ticketbooking.entity.Wallet;
import com.omkar.ticketbooking.exception.ResourceNotFoundException;
import com.omkar.ticketbooking.repository.WalletRepository;
import java.math.BigDecimal;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class WalletService {

    private final WalletRepository walletRepository;

    public DebitResponse debit(final DebitRequest request) {
        Wallet wallet = walletRepository.findByUser_Id(request.userId())
                .orElseThrow(() -> new ResourceNotFoundException("Wallet", request.userId()));

        if (wallet.getBalance().compareTo(request.amount()) < 0) {
            return new DebitResponse(false, "Insufficient balance");
        }

        wallet.setBalance(wallet.getBalance().subtract(request.amount()));
        walletRepository.save(wallet);
        return new DebitResponse(true, "Debit successful");
    }
}
