package session07_bai5.ptit_cntt1_it211_session07_bai5.entity;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class TransactionRequest {
    private String fromWallet;
    private String toWallet;
    private double amount;
}