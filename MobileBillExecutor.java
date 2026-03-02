class MobileBillExecutor{

	public static void main(String[] args){
	 
	   
	   
	MobileBill bill = new MobileBill();
	
	
	
	bill.billId = 2343;
	bill.billamount = 655.98;
	bill.billIssueDate = 22-02-2026;
	bill.billDueDate = 05-11-2026;
	bill.isLatestBill = true;
	bill.isOverDue = false;
	
	System.out.println("the bill id is:" + bill.billId);
	System.out.println("the bill amount is:" + bill.billamount);
	System.out.println("the bill issue date is:" + bill.billIssueDate);
	System.out.println("the bill due date is:" + bill.billDueDate);
	System.out.println("Is the bill latest is:" + bill.isLatestBill);
	System.out.println("Is the bill over due is:" + bill.isOverDue);
	
	
	
	}
}