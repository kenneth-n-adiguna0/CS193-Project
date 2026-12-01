import java.net.URI;

import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.google.gson.JsonParser;  // parses JSON
import com.google.gson.JsonObject;  // treats JSON result as object
import com.google.gson.JsonArray;  // a JSON list

import java.util.Scanner;

import java.nio.file.Path;
import java.nio.file.Files;

import java.util.LinkedHashSet;


public class Main {
	public static void main(String[] args)
			throws java.io.IOException,  // communication error
			InterruptedException {  // thread (this one) waiting for response is interrupted
		
		System.out.println("Event finder starting\n");

		////// OBTAIN EVENT DATA IN JSON FORMAT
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



		////// PARSE EVENT DATA AND GIVE IT TO USER
		/*
		{                                         // ROOT: entire object
			"events": [                           // "EVENTS" ARRAY
			
				{                                 // *wrapper object (item container)
					"event": {                    // EVENT-DETAILS OBJECT
						"title": "Tennis",

						"filters": {              // FILTERS OBJECT
							"event_topic": [      // TOPICS ARRAY
								{
									"name": "Entertainment",
									"id": 123
								},
								{                 // Second topic object
									"name": "Student Life",
									"id": 456
								}
							]
						}
					}
				},
				{                                 // *wrapper
					"event": {						// EVENT-DETAILS OBJECT
						"title": "Piano concert"
						"filters": {}				// FILTERS OBJECT
					}
				}
			],


			"page": {                             // Pagination object
				"current": 1,
				"total_items": 2
			},


			"date": {                             // Date-range object
				"first": "2026-11-30",
				"last": "2026-12-01"
			}
		}
		*/
		

		// ROOT
		JsonObject root =
			JsonParser.parseString(response.body()).getAsJsonObject();

		// "EVENTS" ARRAY w/in root
		JsonArray events = root.getAsJsonArray("events");

		

		//// SAVED CATEGORIES EXIST?
		Path saved_filters_path = Path.of("saved_filters.txt");
		String filter_topics_text;

		// YES: saved_filters.txt DOES exist
		if (Files.exists(saved_filters_path)) {

			filter_topics_text = Files.readString(saved_filters_path);

		} else {
			// NO: saved_filters.txt does NOT exist
		
			LinkedHashSet<String> available_topics = new LinkedHashSet<>();

			for (int i = 0; i < events.size(); i++) {
					
				// EVENT w/in events
				JsonObject event = events.get(i)  // get event CONTAINER at i
					.getAsJsonObject()  // treats event CONTAINER as an object
					.getAsJsonObject("event");  // open the field w/in container named "event" - gives you event details
				

				// "FILTERS" w/in event
				JsonObject filters = event.getAsJsonObject("filters");

				// AVAILABLE_TOPICS <- COLLECT AVAILABLE TOPIC NAMES
				if (filters.has("event_topic")) {
					// EVENT_TOPIC
					JsonArray topics = filters.getAsJsonArray("event_topic");
					
					// Collect available topic names
					for (int j = 0; j < topics.size(); j++) {
						String topic_name = topics.get(j)
							.getAsJsonObject()
							.get("name")
							.getAsString();
						
						available_topics.add(topic_name);
					}
				}

			}

			// PRINT ALL AVAILABLE TOPICS
			System.out.println("AVAILABLE TOPICS:");
			for (String topic_name : available_topics) {
				System.out.println(topic_name);
			}
			
			Scanner scanner = new Scanner(System.in);
			System.out.println("\nList topics to filter events by. Separate topics by a \",\".");
			System.out.println();

			filter_topics_text = scanner.nextLine();

			// Create saved_filters.txt
			Files.writeString(saved_filters_path, filter_topics_text);
			
		}

		String[] filter_topics = filter_topics_text.split(",");




		//// FILTERING: CHECK + SHOW EVENT IF IT FITS PREFERENCES
		int numMatches = 0;

		System.out.println("------------------------\n\nMATCHING EVENTS:");

		for (int i = 0; i < events.size(); i++) {
			// EVENT w/in events
			JsonObject event = events.get(i)  // get event CONTAINER at i
				.getAsJsonObject()  // treats event CONTAINER as an object
				.getAsJsonObject("event");  // open the field w/in container named "event" - gives you event details
			

			// "FILTERS" w/in event
			JsonObject filters = event.getAsJsonObject("filters");
			boolean matches = false;  // reset for each event

			if (filters.has("event_topic")) {
				// EVENT_TOPIC
				JsonArray topics = filters.getAsJsonArray("event_topic");
				
				// TOPIC_NAME = SELECTED_TOPIC?
				for (int j = 0; j < topics.size(); j++) {
					String topic_name = topics.get(j)
						.getAsJsonObject()
						.get("name")
						.getAsString();
					
					for (String selected_topic : filter_topics) {
						
						if (
							topic_name.equalsIgnoreCase(
							selected_topic.trim())
						) {
							matches = true;
						}

					}
				}
			}
						
			
			if (matches) {
				numMatches += 1;

				/// EVENT FIELDS
				System.out.println(
					event.get("title").getAsString()
				);
				
				String location = event.get("location").getAsString();
				if (location.isBlank()) {
					System.out.println("Location not specified");
				} else {
					System.out.println("Location: " + location);
				}

				System.out.println(
					"Link: " + event.get("localist_url").getAsString() + "\n"
				);
			}
		}


		if (numMatches == 0) {
			System.out.println("No matching events found");
		}
			

		
	}
}