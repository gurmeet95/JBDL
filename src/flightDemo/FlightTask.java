package flightDemo;

import java.util.Date;
import java.util.List;
import java.util.concurrent.Callable;

public class FlightTask implements Callable<List<FlightData>> {
    private String src;
    private String destiantion;
    private Date jDate;
    private FlightService flightService;

    public FlightTask(String src, String destiantion, Date jDate, FlightService flightService) {
        this.src = src;
        this.destiantion = destiantion;
        this.jDate = jDate;
        this.flightService = flightService;
    }

    @Override
    public List<FlightData> call() throws Exception {
        return flightService.getFlights(src,destiantion,jDate);

    }




}
