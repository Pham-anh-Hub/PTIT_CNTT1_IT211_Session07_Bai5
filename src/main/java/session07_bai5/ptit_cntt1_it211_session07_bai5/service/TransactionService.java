package session07_bai5.ptit_cntt1_it211_session07_bai5.service;

import org.springframework.stereotype.Service;
import session07_bai5.ptit_cntt1_it211_session07_bai5.entity.TransactionRequest;

@Service
public class TransactionService {

    public void performTransaction(TransactionRequest request) {
        System.out.println("Transaction completed");

    }
}