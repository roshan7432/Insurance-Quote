package com.example.Insurance.Quote.Managment.API.controller;

import com.example.Insurance.Quote.Managment.API.Dto.QuoteInputDto;
import com.example.Insurance.Quote.Managment.API.Dto.QuoteOutputDto;
import com.example.Insurance.Quote.Managment.API.service.QuoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController

public class QuoteController
{
    @Autowired
    private QuoteService quoteService;

    @PostMapping("/addQuote")
    public ResponseEntity<String> addQuote(@RequestBody QuoteInputDto quoteInputDto)
    {
        return  ResponseEntity.ok(quoteService.addQuote(quoteInputDto));
    }
    @GetMapping("/getQuoteById")
    public ResponseEntity<QuoteOutputDto> getQuoteById(@RequestParam Long id)
    {
        return ResponseEntity.ok(quoteService.getQuoteById(id));
    }
}
