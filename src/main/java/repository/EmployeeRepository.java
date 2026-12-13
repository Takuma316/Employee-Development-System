package repository;

import config.DynamoDBConfig;
import model.Employee;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
import software.amazon.awssdk.enhanced.dynamodb.Key;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;

public class EmployeeRepository {
	
	private DynamoDbEnhancedClient client = DynamoDBConfig.getClient();
	
	private DynamoDbTable<Employee> employeeTable(){
		return client.table("Employee", TableSchema.fromBean(Employee.class));
	}
	
	private DynamoDbTable<Employee> employees  = employeeTable();
	
	public void registerEmployee(Employee employee) {
		employees.putItem(employee);
	}

   

    public Employee getItemEmployee(String employee_id){
	    Employee employeeItem = employees.getItem(Key.builder().partitionValue(employee_id).build());
		return employeeItem;
	}
	}

	
