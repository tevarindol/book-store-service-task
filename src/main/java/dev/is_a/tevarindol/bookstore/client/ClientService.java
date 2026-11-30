package dev.is_a.tevarindol.bookstore.client;

import dev.is_a.tevarindol.bookstore.account.Account;
import dev.is_a.tevarindol.bookstore.account.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ClientService {
  private final AccountService accounts;

  public Page<Account> getClients(Pageable pageable) {
    return accounts.customers(pageable);
  }

  public void setBlocked(long id, boolean blocked) {
    accounts.setCustomerBlocked(id, blocked);
  }
}
