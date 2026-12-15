import java.util.Date;

public class ClearanceRequest {

    private String requestID;
    private Date requestDate;
    private String status;
    private String remarks;

    /**
     * Default constructor
     */
    public ClearanceRequest() {
    }

    // Getters and Setters

    public String getRequestID() {
        return requestID;
    }

    public void setRequestID(String requestID) {
        this.requestID = requestID;
    }

    public Date getRequestDate() {
        return requestDate;
    }

    public void setRequestDate(Date requestDate) {
        this.requestDate = requestDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public void submit() {
        // TODO implement here
    }

    public void updateStatus() {
        // TODO implement here
    }
}