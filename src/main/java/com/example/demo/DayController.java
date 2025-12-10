package com.example.demo;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
public class DayController{

    @GetMapping("/find-day")
    public String getDay(@RequestParam int day, @RequestParam int month, @RequestParam int year){
        int date = day;
        if(!isValid(date,month,year)){
            //System.out.println("Date Invalid!!");
            return "Invalid Date!!";
        }
        return findDay(date,month,year);

    }
    public static boolean isValid(int date, int month, int year){
        if(month==1 || month==3 || month==5 || month==7 || month==8 || month==10 || month ==12){
            if(date>31){
                return false;
            }
            return true;
        }
        else if(month==2){
            if(isLeapYear(year)){
                if(date>29){
                    return false;
                }
                return true;
            }
            else{
                if(date>28){
                    return false;
                }
                return true;
            }
        }
        else{
            if(date>30){
                return false;
            }
            return true;
        }
    }
    public static String findDay(int date,int month, int year){
        int[] months = new int[12];
        months[0]=6;
        months[1]=2;
        months[2]=2;
        months[3]=5;
        months[4]=0;
        months[5]=3;
        months[6]=5;
        months[7]=1;
        months[8]=4;
        months[9]=6;
        months[10]=2;
        months[11]=4;
        if(isLeapYear(year)){
            months[0]--;
            months[1]--;   
        }
        int yn = year%400;
            int ynn ;
            if(yn>=0 && yn<=99){
                ynn=yn+(yn/4);
            }
            else if(yn>=100 && yn<=199){
                yn=yn-100;
                ynn = 5+yn+(yn/4);
            }
            else if(yn>=100 && yn<=299){
                yn=yn-200;
                ynn=3+yn+(yn/4);
            }
            else{
                yn=yn-300;
                ynn=1+yn+(yn/4);
            }
            int add = (date + months[month-1] +ynn)%7;

            switch(add){
                case 0:
                    return "Sunday";
                case 1:
                    return "Monday";
                case 2:
                    return "Tuedsay";
                case 3:
                    return "Wednesday";
                case 4:
                    return "Thursday";
                case 5:
                    return "Friday";
                case 6:
                    return "Saturday";
                default:
                    return "GOODDAY";
            }

    }
    
    public static boolean isLeapYear(int year){
        if(year%100==0){
            if(year%400==0){
                return true;
            }
            return false;
        }
        else{
            if(year%4==0){
                return true;
            }
            return false;
        }
    }
}