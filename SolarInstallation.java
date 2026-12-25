
public class SolarInstallation
{
    private String installationID;
    private String ownerName;
    private String location;
    private double capacityKw;
    private String status;

    public SolarInstallation()
    {
        installationID = null;
        ownerName = null;
        location = null;
        capacityKw = 0.0;
        status = null;
    }

    public SolarInstallation(String installationID, String ownerName, String location, double capacityKw, String status)
    {
        this.installationID = installationID;
        this.ownerName = ownerName;
        this.location = location;
        this.capacityKw = capacityKw;
        this.status = status;
    }

    public void setInstallationID(String installationID) { this.installationID = installationID; }
    public void setOwnerName(String ownerName) { this.ownerName = ownerName; }
    public void setLocation(String location) { this.location = location; }
    public void setCapacityKw(double capacityKw) { this.capacityKw = capacityKw; }
    public void setStatus(String status) { this.status = status; }

    public String getInstallationID() { return installationID; }
    public String getOwnerName() { return ownerName; }
    public String getLocation() { return location; }
    public double getCapacityKw() { return capacityKw; }
    public String getStatus() { return status; }

    public String toString()
    {
        return String.format("[ID: %-10s | Owner: %-18s | Location: %-18s | Capacity: %5.1f kW | Status: %-13s]",
                             installationID, ownerName, location, capacityKw, status);
    }
}