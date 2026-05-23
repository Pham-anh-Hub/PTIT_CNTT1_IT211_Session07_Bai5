package session07_bai5.ptit_cntt1_it211_session07_bai5.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import session07_bai5.ptit_cntt1_it211_session07_bai5.entity.TransactionRequest;
import session07_bai5.ptit_cntt1_it211_session07_bai5.service.TransactionService;

@RestController
@RequestMapping("/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping
    public String transfer(
            @RequestBody TransactionRequest request
    ) {

        transactionService.performTransaction(request);
        return "Transaction Success";
    }
}