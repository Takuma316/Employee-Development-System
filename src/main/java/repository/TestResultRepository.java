package repository;

import config.DynamoDBConfig;
import model.TestResult;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
import software.amazon.awssdk.enhanced.dynamodb.Key;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;

public class TestResultRepository {
	
	private DynamoDbEnhancedClient client = DynamoDBConfig.getClient();
	
	private DynamoDbTable<TestResult> testTable(){
		return client.table("Testresult", TableSchema.fromBean(TestResult.class));
	}
	
	private DynamoDbTable<TestResult> testResults  = testTable();
	
	public void registerTestResult(TestResult testResult) {
		testResults.putItem(testResult);
	}

	public TestResult getItemTestResult(String employee_id){
	    TestResult testItem = testResults.getItem(Key.builder().partitionValue(employee_id).build());
		return testItem;
	}
}



