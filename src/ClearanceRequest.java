package Package1;


/**
 * @author pc
 * @version 1.0
 * @created 17-Dec-2026 3:59:46 AM
 */
public class ClearanceRequest {

	private String requestid;
	private Date requestDate;
	private String status;
	private String remarks;
	public ClearanceRecord m_ClearanceRecord;

	public ClearanceRequest(){

	}

	public void finalize() throws Throwable {

	}
	public void submit(){

	}

	public void updateStatus(){

	}

	public String getStatus(){
		return "";
	}
}//end ClearanceRequest