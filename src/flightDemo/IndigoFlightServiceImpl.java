package flightDemo;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class IndigoFlightServiceImpl implements FlightService{
    @Override
    public List<FlightData> getFlights(String src, String destination, Date jDate) {
        List<FlightData> flightData= new ArrayList<>();
        flightData.add(new FlightData(src,destination,jDate,200,FlightProvider.INDIGO,11));
        flightData.add(new FlightData(src,destination,jDate,2000,FlightProvider.INDIGO,12));
        flightData.add(new FlightData(src,destination,jDate,2010,FlightProvider.INDIGO,13));
        flightData.add(new FlightData(src,destination,jDate,20030,FlightProvider.INDIGO,14));
        flightData.add(new FlightData(src,destination,jDate,20030,FlightProvider.INDIGO,15));
        return flightData;

    }
}
