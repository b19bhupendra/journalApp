package com.bhupendra.journalApp.utils;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

import java.sql.SQLOutput;

@Configuration
@EnableScheduling
public class SchedulingTaskExample {

    //The fixedDelay makes sure that there is delay
    // of n millisecond between the finish time of an execution
    // of a task and the start time of
    // the next execution of the task.
//    @Scheduled(fixedDelay = 1000)
    public void scheduleTaskFixDelay() {
        System.out.println(
                "Fixed delay task - "
                            + System.currentTimeMillis() / 100);
    }

    // The fixedRate property runs the scheduling task at every n millisecond
    // it doesn't check for any previous executions of task
//    @Scheduled(fixedRate = 1000)
    public void scheduledFixedRate(){
        System.out.println("Fixed Rate Task -> "+
                System.currentTimeMillis()/1000);
    }


//    @Value("${cron.expression}")
    private String cronExpression;

    // second, minute, Hour, Day of month, month, Day Of Week
//    @Scheduled(cron = "0 53 21 * * ?")
    public void scheduleTaskCronExample(){
        System.out.println("Cron Task : -> "
            + System.currentTimeMillis() /1000 );
    }

//    @Scheduled(cron = "0 53 6 14 * ?", zone = "MST")
    public void runSaturdayTask(){

    }

//    @Scheduled(cron = "${cron.expression}")
    public void runSaturdayTask1(){

    }
}
