package Package1;


/**
 * @author pc
 * @version 1.0
 * @created 17-Dec-2026 4:00:02 AM
 */
public class ClearanceRecord {

	private String recordid;
	private String requestid;
	private Date clearanceDate;
	private String status;
	public ClearanceCertificate m_ClearanceCertificate;

	public ClearanceRecord(){

	}

	public void finalize() throws Throwable {

	}
	public void updateRecord(){

	}

	public String getRecord(){
		return "";
	}
}//end ClearanceRecord