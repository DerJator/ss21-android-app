package com.example.schuldenmanager;

import android.util.Log;

import com.example.schuldenmanager.database.DebtEntry;

import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Money {

    //Convert integer amount in cent into String representing common syntax for money values
    public static String getMoneyString( int amount, boolean withSign, boolean asEuro ){
        String sign = "",moneyString = "";
        if (amount > 0) {
            sign = "+";
        } else if (amount < 0) {
            sign = "-";
            amount *= -1;
        }
        if (withSign) moneyString += sign;

        if(!asEuro) {
            String zeroBuffer = "", decimalBuffer = "", centString = "";
            int euros = amount / 100, cents = amount % 100;
            if (cents == 0) {
                zeroBuffer = "0";
            } else if (cents < 10) {
                decimalBuffer = "0";
            }
            centString = decimalBuffer + cents + zeroBuffer;
            moneyString += euros + "," + centString + "€";
        } else {
            moneyString += amount / 100 + "€";
        }
        return moneyString;
    }


    //Convert a String containing money value into an int value
    public static int getAmountInCent( String moneyString ){
        Pattern euroPattern = Pattern.compile("\\d+");
        Pattern centPattern = Pattern.compile("(?<=[.,])\\d\\d");
        Matcher euroMatcher = euroPattern.matcher(moneyString);
        Matcher centMatcher = centPattern.matcher(moneyString);
        String match = "";
        int amount = 0;
        if(euroMatcher.find()) {
            match += euroMatcher.group();
        }
        if(centMatcher.find()) {
            match += centMatcher.group();
        } else {
            match += "00";
        }

        return Integer.parseInt(match);
    }



    //Checks if String matches valid syntax of money
    public static boolean isValid(String moneyString){
        Pattern patternDecimal = Pattern.compile("\\d+([.,]\\d\\d)?");
        Matcher matcher = patternDecimal.matcher(moneyString);
        return matcher.matches();
    }


    //Trims String containing money value to be of the form E+.cc
    public static String trimMoneyString( String moneyString){
        String trim = "";

        //Remove zeros in the front
        int zeroCounter = 0;
        for(int i = 0; i < moneyString.length(); i++) {
            if(moneyString.charAt(i) == '0') {
                zeroCounter++;
            } else {
                break;
            }
        }
        if(zeroCounter > 1){
            moneyString = moneyString.substring(zeroCounter, moneyString.length());
        }

        //Try to find either a pure integer or a float number with two decimals
        if( moneyString.charAt(0) != '.' ) {
            Pattern patternDecimal = Pattern.compile("(?<!.)\\d+([.,]\\d\\d)?");
            Matcher matcher = patternDecimal.matcher(moneyString);
            if (matcher.find()) {
                trim += matcher.group();
                if(trim.length() == moneyString.length() - 2){
                    trim += moneyString.substring( matcher.end(), matcher.end() + 2);
                    trim += "0";
                }
            }
        //If a point is the first character: See if two decimals follow, then add a zero in the front
        //Else see if one decimal can be found, add zero in front and back
        //If nothing matches, clear string
        } else {
            Pattern patternTwoDecimals = Pattern.compile("[.,]\\d\\d");
            Matcher matcherTwo = patternTwoDecimals.matcher(moneyString);
            trim = "0";
            if( matcherTwo.find() ){
                trim += matcherTwo.group();
            } else {
                Pattern patternSingleDecimals = Pattern.compile("[.,]\\d");
                Matcher matcherSingle = patternSingleDecimals.matcher(moneyString);
                if( matcherSingle.find() ){
                    trim += matcherSingle.group() + "0";
                } else {
                    trim = "";
                }
            }


        }
        return trim;
    }


    //Checks if all values are round euro values for aesthetics
    public static boolean checkIfAllEuro( ArrayList<DebtEntry> dataList ) {
        boolean allEuroValues = true;
        for( DebtEntry entry : dataList) {
            if(entry.amount % 100 != 0){
                allEuroValues = false;
                break;
            }
        }
        return allEuroValues;
    }

    public static int getMoneyColor( int amount ){
        if(amount > 0){
            return R.color.green;
        } else if(amount < 0){
            return R.color.red;
        } else {
            return R.color.gray;
        }
    }

}
