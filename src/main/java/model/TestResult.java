package model;

import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbBean;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbPartitionKey;



@DynamoDbBean
public class TestResult {
	private String employee_id;
	private int test_score;
	

	@DynamoDbPartitionKey
	public String getEmployee_id() {
		return this.employee_id;
	}

	public int getTest_score() {
		return this.test_score;
	}

	public void setEmployee_id(String employee_id) {
		this.employee_id = employee_id;
	}

	public void setTest_score(int test_score) {
		this.test_score = test_score;
	}
}
