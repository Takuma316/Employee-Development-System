package main;
import config.DynamoDBConfig;
import model.*;
import reader.*;
import repository.*;

public class main {

    public static void main(String[] args) {

        ServeyReader serveyReader = new ServeyReader();

        serveyReader.serveyReadJson();

        EmployeeRepository employeeRepository = new EmployeeRepository();

        for (Employee employee: serveyReader.serveyList){
            employeeRepository.registerEmployee(employee);
        }

        TestReader testReader = new TestReader();

        testReader.testReadJson();

        TestResultRepository testRepository = new TestResultRepository();

        for (TestResult testResult: testReader.testList) {
            testRepository.registerTestResult(testResult);
        }

        String[] allEmployeeId = new String[]{"E001", "E002", "E003", "E004", "E005", "E006", "E007", "E008", "E009", "E010"};

        for (String id: allEmployeeId){

            Employee getEmployee = employeeRepository.getItemEmployee(id);
            TestResult getTestResult = testRepository.getItemTestResult(id);

            String personal_id = getEmployee.getEmployee_id();
            String personal_department = getEmployee.getDepartment();
            String personal_position = getEmployee.getPosition();
            int personal_self_evaluation = getEmployee.getSelf_evaluation();
            String personal_self_evaluation_reason = getEmployee.getSelf_evaluation_reason();
            int personal_score = getTestResult.getTest_score();
            String personal_interests = getEmployee.getInterests();

            System.out.println(String.format("%s | %s | %s | %d | %s | %d | %s", personal_id, personal_department, personal_position, personal_self_evaluation,personal_self_evaluation_reason, personal_score, personal_interests));

        }

    }

}
