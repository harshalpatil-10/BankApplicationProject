package com.Exponent.SBI.Entity;

public class Account {
	private long accountno;
	private String accountholdername;
	private long mobileno;
	private long dateofbirth;
	private long aadharno;
	private String pancardno;
	private double accbalance;
	private String accounttype;
	public String getAccounttype() {
		return accounttype;
	}
	public void setAccounttype(String accounttype) {
		this.accounttype = accounttype;
	}
	public long getAccountno() {
		return accountno;
	}
	public void setAccountno(long accountno) {
		this.accountno = accountno;
	}
	public String getAccountholdername() {
		return accountholdername;
	}
	public void setAccountholdername(String accountholdername) {
		this.accountholdername = accountholdername;
	}
	public long getMobileno() {
		return mobileno;
	}
	public void setMobileno(long mobileno) {
		this.mobileno = mobileno;
	}
	public long getAadharno() {
		return aadharno;
	}
	public void setAadharno(long aadharno) {
		this.aadharno = aadharno;
	}
	public String getPancardno() {
		return pancardno;
	}
	public void setPancardno(String pancardno) {
		this.pancardno = pancardno;
	}
	public double getAccbalance() {
		return accbalance;
	}
	public void setAccbalance(double accbalance) {
		this.accbalance = accbalance;
	}
	public long getDateofbirth() {
		return dateofbirth;
	}
	public void setDateofbirth(long dateofbirth) {
		this.dateofbirth = dateofbirth;
	}
	@Override
	public String toString() {
		return "Account [accountno=" + accountno + ", accountholdername=" + accountholdername + ", mobileno=" + mobileno
				+ ", aadharno=" + aadharno + ", pancardno=" + pancardno + ", accbalance=" + accbalance + "]";
	}
	

}
