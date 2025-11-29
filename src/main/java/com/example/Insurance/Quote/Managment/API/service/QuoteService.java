package com.example.Insurance.Quote.Managment.API.service;

import com.example.Insurance.Quote.Managment.API.Dto.QuoteInputDto;
import com.example.Insurance.Quote.Managment.API.Dto.QuoteOutputDto;
import com.example.Insurance.Quote.Managment.API.entity.Quote;
import com.example.Insurance.Quote.Managment.API.repository.QuoteRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class QuoteService
{
    @Autowired
    private QuoteRepo quoteRepo;

    public String addQuote(QuoteInputDto quoteInputDto)
    {
        Quote quote= new Quote();
        quote.setBasePremium(quoteInputDto.getBasePremium());
        quote.setClientAge(quoteInputDto.getClientAge());
        quote.setCoverageAmount(quoteInputDto.getCoverageAmount());
        double finalPremium=getFinalPremium(quoteInputDto);
        quote.setFinalPremium(finalPremium);
        quoteRepo.save(quote);
        return "New Quote Added";
    }

    public QuoteOutputDto getQuoteById(Long id)
    {
        Quote quote=quoteRepo.findById(id).orElse(null);
        QuoteOutputDto quoteOutputDto= new QuoteOutputDto();
        assert quote != null;
        quoteOutputDto.setBasePremium(quote.getBasePremium());
        quoteOutputDto.setClientAge(quote.getClientAge());
        quoteOutputDto.setCoverageAmount(quote.getCoverageAmount());
        quoteOutputDto.setFinalPremium(quote.getFinalPremium());
        quoteOutputDto.setId(quote.getId());

        return quoteOutputDto;
    }

    public double getFinalPremium(QuoteInputDto quoteInputDto)
    {
        double basePremium=quoteInputDto.getBasePremium();
        double finalPremium=basePremium;
        if(quoteInputDto.getClientAge()<30)
        {
            finalPremium=finalPremium-basePremium*0.10;
        }
        if(quoteInputDto.getCoverageAmount()>500000)
        {
            finalPremium=finalPremium+basePremium*0.05;
        }
        return finalPremium;
    }

}
