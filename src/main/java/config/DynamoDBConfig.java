package config;


import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.dynamodb.DynamoDbClient;


public class DynamoDBConfig {
	private static final DynamoDbClient dynamoDbClient =
            DynamoDbClient.builder()
                .region(Region.AP_SOUTHEAST_2)
                .build();
	
	private static final DynamoDbEnhancedClient enhancedClient = 
			DynamoDbEnhancedClient.builder()
			    .dynamoDbClient(dynamoDbClient)
			    .build();
	
	public static DynamoDbEnhancedClient getClient() {
		return enhancedClient;
	}
}
