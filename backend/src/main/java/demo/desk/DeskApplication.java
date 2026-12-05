package demo.desk;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import java.time.LocalDate;
@SpringBootApplication
public class DeskApplication {
 public static void main(String[] args) { SpringApplication.run(DeskApplication.class,args); }
 @Bean CommandLineRunner seed(DeskRepository repo) {
  return args -> { if (repo.all().isEmpty()) {
  repo.insert("1",new DeskRecord.Input("Sample phone repair sheet","East catalogue editor","Phones","Queued","LINK-17",LocalDate.now().plusDays(2),"Review the first observation against the approved plan.",1,3));
  repo.insert("2",new DeskRecord.Input("Tablet catalogue parts link","Operations desk","Tablets","Reviewing","LINK-18",LocalDate.now().plusDays(6),"The assigned reviewer has a follow-up check scheduled.",2,4));
  repo.insert("3",new DeskRecord.Input("Dryer instructions link","West review team","Tumble dryers","Verified","LINK-19",LocalDate.now().plusDays(10),"The team confirmed the result and kept a note of the evidence.",3,3));
  repo.insert("4",new DeskRecord.Input("Phone model revision","East catalogue editor","Phones","Queued","LINK-21",LocalDate.now().plusDays(14),"Ask the coordinator to review before completion.",1,2));
  repo.insert("5",new DeskRecord.Input("Tablet support entry","Operations desk","Tablets","Reviewing","LINK-22",LocalDate.now().plusDays(18),"Compare the remaining work with the agreed reference.",2,3));
  repo.insert("6",new DeskRecord.Input("Compact dryer page","West review team","Tumble dryers","Verified","LINK-23",LocalDate.now().plusDays(22),"The reviewer resolved the gap and recorded the outcome.",4,4));
  }};
 }
}
