import java.net.URI;

import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Main {
	public static void main(String[] args)
			throws java.io.IOException,  // communication error
			InterruptedException {  // thread (this one) waiting for response is interrupted
		System.out.println("Event finder starting");

		HttpClient client = HttpClient.newHttpClient();
		HttpRequest request = HttpRequest.newBuilder()
			.uri(URI.create("https://events.purdue.edu/api/2/events"))  // set request destination
			.GET()  // set request setting to retrieve data
			.build();  // create request object

		HttpResponse<String> response =
			client.send(  // Client sends request and waits for response
				request,  // Destination + request settings
				HttpResponse.BodyHandlers.ofString());  // Receive response body (JSON) as String

		System.out.println(response.statusCode());  // 200 for success
		System.out.println(response.body());  // actual content
		
		}
}