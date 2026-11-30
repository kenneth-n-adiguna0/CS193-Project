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

		// OBTAIN EVENT DATA IN JSON FORMAT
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

		// PARSE EVENT DATA AND GIVE IT TO USER
		JsonObject root =
			JsonParser.parseString(response.body()).getAsJsonObject();

		JsonArray events = root.getAsJsonArray("events");
		System.out.println(events.size());

		// Do this for every event in events
		for (int i = 0; i < events.size(); i++) {
			/*
			{        # EVENT CONTAINER                     
				"event": {                # "EVENT" FIELD  
					"title": "Tennis tournament"     # EVENT FIELDS
				}
			}
			*/

			JsonObject event = events.get(i)  // get event CONTAINER at i
				.getAsJsonObject()  // treats event CONTAINER as an object
				.getAsJsonObject("event");  // open the field w/in container named "event" - gives you event details

			System.out.println(
				event.get("title").getAsString()
			);
			
			String location = event.get("location").getAsString();
			if (location.isBlank()) {
				System.out.println("Location not specified");
			} else {
				System.out.println(location);
			}

			System.out.println(
				event.get("localist_url").getAsString() + "\n"
			);
		}

		
	}
}