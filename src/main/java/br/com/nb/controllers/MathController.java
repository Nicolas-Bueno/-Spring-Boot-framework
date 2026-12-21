package br.com.nb.controllers;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.nb.exception.UnsupportedMathOperationException;

@RestController
@RequestMapping("/math")
public class MathController {
    
    @RequestMapping("/sum/{numberOne}/{numberTwo}")
    public Double sum(
            @PathVariable("numberOne") Double numberOne,
            @PathVariable("numberTwo") Double numberTwo
        )throws Exception {

            if(!isNumeric(numberOne) || !isNumeric(numberTwo)) {
                throw new UnsupportedMathOperationException("Please set a numeric value!");
            }
        return numberOne + numberTwo;
    }

    private boolean isNumeric(Double strNumber) {
        if(strNumber == null || strNumber.toString().isEmpty()) return false;
        String number = strNumber.toString().replaceAll(",", ".");
        if(number.matches("[-+]?[0-9]*\\.?[0-9]+"));
        return true;
    }

}
