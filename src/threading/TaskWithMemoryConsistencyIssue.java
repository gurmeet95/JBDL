package threading;

public class TaskWithMemoryConsistencyIssue implements Runnable {
  private String type;
  private static volatile int data;
  public TaskWithMemoryConsistencyIssue(String type){
      this.type=type;
  }


    @Override
    public void run() {
      if(type.equalsIgnoreCase("W")){
          while(data !=5){
              data++;
              System.out.println("Wrote data: "+data);
              try {
                  Thread.sleep(1000);
              } catch (InterruptedException e) {
                  throw new RuntimeException(e);
              }

          }
      }else{
          int temp=0;
          while(true){
              if(temp !=data){
                  System.out.println("Read data: "+data);
                  temp=data;
              }
          }
      }


    }

}
//Two thread of diffrent type
// W- writing the data
// R - Reading the data
// data is a shared variable.