package flightDemo;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class VistaraFlightServiceImpl implements FlightService {
    @Override
    public List<FlightData> getFlights(String src, String destination, Date jDate) {
        List<FlightData> flightData= new ArrayList<>();
        flightData.add(new FlightData(src,destination,jDate,200,FlightProvider.VISTARA,6));
        flightData.add(new FlightData(src,destination,jDate,2000,FlightProvider.VISTARA,7));
        flightData.add(new FlightData(src,destination,jDate,2010,FlightProvider.VISTARA,8));
        flightData.add(new FlightData(src,destination,jDate,20030,FlightProvider.VISTARA,9));
        flightData.add(new FlightData(src,destination,jDate,20030,FlightProvider.VISTARA,10));
        return flightData;
    }
}

