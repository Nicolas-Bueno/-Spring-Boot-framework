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

    @RequestMapping("/subtraction/{numberOne}/{numberTwo}")
    public Double subtraction(
            @PathVariable("numberOne") Double numberOne,
            @PathVariable("numberTwo") Double numberTwo
        )throws Exception {

            if(!isNumeric(numberOne) || !isNumeric(numberTwo)) {
                throw new UnsupportedMathOperationException("Please set a numeric value!");
            }
        return numberOne - numberTwo;
    }

    @RequestMapping("/multiplication/{numberOne}/{numberTwo}")
    public Double multiplication(
            @PathVariable("numberOne") Double numberOne,
            @PathVariable("numberTwo") Double numberTwo
        )throws Exception {

            if(!isNumeric(numberOne) || !isNumeric(numberTwo)) {
                throw new UnsupportedMathOperationException("Please set a numeric value!");
            }
        return numberOne * numberTwo;
    }

    @RequestMapping("/division/{numberOne}/{numberTwo}")
    public Double division(
            @PathVariable("numberOne") Double numberOne,
            @PathVariable("numberTwo") Double numberTwo
        )throws Exception {

            if(!isNumeric(numberOne) || !isNumeric(numberTwo)) {
                throw new UnsupportedMathOperationException("Please set a numeric value!");
            }
        return numberOne / numberTwo;
    }

    @RequestMapping("/mean/{numberOne}/{numberTwo}")
    public Double mean(
            @PathVariable("numberOne") Double numberOne,
            @PathVariable("numberTwo") Double numberTwo
        )throws Exception {

            if(!isNumeric(numberOne) || !isNumeric(numberTwo)) {
                throw new UnsupportedMathOperationException("Please set a numeric value!");
            }
        return (numberOne + numberTwo) / 2;
    }

    @RequestMapping("/squareRoot/{number}")
    public Double squareRoot(
            @PathVariable("number") Double number
        )throws Exception {

            if(!isNumeric(number)) {
                throw new UnsupportedMathOperationException("Please set a numeric value!");
            }
        return Math.sqrt(number);
    }

    private boolean isNumeric(Double strNumber) {
        if(strNumber == null || strNumber.toString().isEmpty()) return false;
        String number = strNumber.toString().replaceAll(",", ".");
        if(number.matches("[-+]?[0-9]*\\.?[0-9]+"));
        return true;
    }

}
