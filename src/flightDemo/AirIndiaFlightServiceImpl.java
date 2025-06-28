package flightDemo;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class AirIndiaFlightServiceImpl implements FlightService{
    @Override
    public List<FlightData> getFlights(String src, String destination, Date jDate) {
        List<FlightData> flightData= new ArrayList<>();
        flightData.add(new FlightData(src,destination,jDate,200,FlightProvider.AIR_INDIA,1));
        flightData.add(new FlightData(src,destination,jDate,2000,FlightProvider.AIR_INDIA,2));
        flightData.add(new FlightData(src,destination,jDate,2010,FlightProvider.AIR_INDIA,3));
        flightData.add(new FlightData(src,destination,jDate,20030,FlightProvider.AIR_INDIA,5));
        return flightData;
    }
}
