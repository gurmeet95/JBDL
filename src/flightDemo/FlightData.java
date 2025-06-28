package flightDemo;
import java.util.Date;

public class FlightData {
    private String src;
    private String destination;
    private Date jDate;
    private int cost;
    private FlightProvider provider;
    private int id;

    public FlightData(String src, String destination, Date jDate, int cost, FlightProvider provider, int id) {
        this.src = src;
        this.destination = destination;
        this.jDate = jDate;
        this.cost = cost;
        this.provider = provider;
        this.id = id;
    }

//    public String getSrc() {
//        return src;
//    }
//
//    public String getDestination() {
//        return destination;
//    }
//
//    public Date getjDate() {
//        return jDate;
//    }
//
//    public int getCost() {
//        return cost;
//    }
//
//    public FlightProvider getProvider() {
//        return provider;
//    }
//
//    public int getId() {
//        return id;
//    }

    @Override
    public String toString() {
        return "FlightData{" +
                "src='" + src + '\'' +
                ", destination='" + destination + '\'' +
                ", jDate=" + jDate +
                ", cost=" + cost +
                ", provider=" + provider +
                ", id=" + id +
                '}';
    }
}
