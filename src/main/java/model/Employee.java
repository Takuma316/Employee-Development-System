package model;

import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbBean;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbPartitionKey;



@DynamoDbBean
public class Employee {
	private String employee_id;
	private String department;
	private String position;
	private int self_evaluation;
	private String self_evaluation_reason;
	private String interests;
	

	@DynamoDbPartitionKey
	public String getEmployee_id() {
		return this.employee_id;
	}

	public String getDepartment() {
		return this.department;
	}

	public String getPosition() {
		return this.position;
	}

	public int getSelf_evaluation() {
		return this.self_evaluation;
	}
	public String getSelf_evaluation_reason() {
		return this.self_evaluation_reason;
	}

	public String getInterests() {
		return this.interests;
	}

	public void setEmployee_id(String employee_id) {
		this.employee_id = employee_id;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public void setPosition(String position) {
		this.position = position;
	}

	public void setSelf_evaluation(int self_evaluation) {
		this.self_evaluation = self_evaluation;
	}

	public void setSelf_evaluation_reason(String self_evaluation_reason) {
		this.self_evaluation_reason = self_evaluation_reason;
	}

	public void setInterests(String interests) {
		this.interests = interests;
	}

}
