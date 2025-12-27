package ru.itis.shop.accounts.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import ru.itis.shop.accounts.dto.AccountDto;
import ru.itis.shop.accounts.dto.NewAccountDto;
import ru.itis.shop.accounts.entity.Account;
import ru.itis.shop.accounts.service.AccountService;

import java.util.List;

import static java.util.Objects.nonNull;

@Controller
@RequestMapping("/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @RequestMapping(method = RequestMethod.GET, path = "/{account_id}")
    public ModelAndView getAccountById(@PathVariable("account_id") Integer accountId) {
        AccountDto accountDto = accountService.getAccountById(accountId);
        ModelAndView modelAndView = new ModelAndView("account_page");
        modelAndView.addObject("account", accountDto);
        return modelAndView;
    }

    @RequestMapping(method = RequestMethod.GET)
    public ModelAndView getAccounts(@RequestParam(value = "q", required = false) String query) {
        ModelAndView modelAndView = new ModelAndView("accounts_page");
        List<AccountDto> accounts = accountService.getAll();
        if (nonNull(query)) {
            accounts = accounts.stream()
                    .filter(it -> search(it, query))
                    .toList();
        }
        modelAndView.addObject("accounts", accounts);
        return modelAndView;
    }

    public boolean search(AccountDto accounts, String query) {
        return checkField(accounts.getFirstName(), query)
                || checkField(accounts.getLastName(), query)
                || checkField(accounts.getEmail(), query);
    }

    public boolean checkField(String field, String query) {
        return field.toLowerCase().contains(query.toLowerCase());
    }

    @RequestMapping(method = RequestMethod.POST, path = "/new")
    public ModelAndView addNewAccount(NewAccountDto newAccountDto) {
        accountService.addAccount(
                new Account(
                        newAccountDto.getFirstName(),
                        newAccountDto.getLastName(),
                        newAccountDto.getEmail(),
                        newAccountDto.getPassword(),
                        null
                )
        );

        return new ModelAndView("redirect:/accounts");
    }
}
