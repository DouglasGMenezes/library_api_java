package com.douglasgm.libraryapi.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class TransactionServiceTest {

    @Autowired
    TransactionService transactionService;

    @Test
    void transactionTest(){
        transactionService.trasacao();
    }

    @Test
    void transacaoAtualizarData(){
        transactionService.transacaoAtualizaData();
    }


}
