package com.kemalkeskin.task_pulse.business.concretes;

import com.kemalkeskin.task_pulse.entities.Task;
import com.kemalkeskin.task_pulse.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class TaskNotificationService {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private JavaMailSender javaMailSender;



    @Scheduled(cron = "0 36 23 * * *") //periyodik görevleri zamanlamak için kullanılan bir anotasyondur. Yani belirli aralıklarla veya belirli bir saatte otomatik olarak bir metodun çalışmasını sağlar.
    // 0=> saniye anlamına gelir(0-59)
    // 24=> dakika(0-59)
    //19=> saat (0-23)
    //*=>Gün (1-31)
    //*=> Ay (1-12)
    //*=>Haftanın günü (0-7) (Pazar=0 veya 7)
    public void notifyTasksEndingTomorrow(){
        LocalDate tomorrow = LocalDate.now().plusDays(1);

        List<Task>tasks=taskRepository.findByTaskEndDate(tomorrow);

        for (Task task:tasks){
            sendNotification(task);
            sendEmail(task);
        }

    }

    public void sendNotification( Task task){

        System.out.println(task.getTaskHeader()+"Görevin bitmesine 1 gün kaldı"+" "+task.getUser().getEmail()+"Unutmayınız.");

    }

    public void sendEmail(Task task){
        SimpleMailMessage message=new SimpleMailMessage();
        message.setTo(task.getUser().getEmail());
        message.setSubject(task.getTaskHeader());
        message.setText(task.getDescription());
        message.setFrom("keskinailepc@gmail.com");

        javaMailSender.send(message);
    }


}
