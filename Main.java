import java.net.URI;

import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.google.gson.JsonParser;  // parses JSON
import com.google.gson.JsonObject;  // treats JSON result as object
import com.google.gson.JsonArray;  // a JSON list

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

		if (response.statusCode() != 200) {
			System.out.println(response.statusCode());  // 200 for success
			return;
		}

		JsonObject root =
			JsonParser.parseString(response.body()).getAsJsonObject();

		JsonArray events = root.getAsJsonArray("events");
		System.out.println(events.size());

		JsonObject firstEvent = events.get(0)  // get first event
				.getAsJsonObject()  // treat it as an object
				.getAsJsonObject("event");  // retrieve the event-details objects inside it

		System.out.println(
			firstEvent.get("title").getAsString());
		
		System.out.println(
			firstEvent.get("location").getAsString());

		System.out.println(
			firstEvent.get("localist_url").getAsString());
	}
}
