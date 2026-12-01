# CS193-Project
**GOAL**

My planned alternative to Purdue's website is a terminal-based program where users can select and save their interests as event categories.

It retrieves events from Purdue's public API and filters that information to display a short list matching the user's selected categories when the program opens.

It will show the key details and a link to each event.


**MVP**

On the terminal,
- [ ] Select and save interests.
- [x] Retrieve events from Purdue’s public API.
- [ ] When the program opens, display a short list matching those interests.
- [x] Show key details and a link to each event.
**Partially implemented: prints first event's title, location, and link.


**Future Plans**

- Phone home-screen widget.
- Automatic refreshing/updating.
- Three user-assigned interest priority levels, with matching events ordered accordingly.
- Optional phone notifications for selected categories.


**Tech Stack**

- [x] I will use the Java language
- [x] and request Purdue's event data (source: https://events.purdue.edu/api/2/events) using Java's built-in HttpClient.
- [x] I will use Gson to read the returned JSON,
- [ ] and I will use a .txt file and Java's file tools to save the user's selected categories.
- [ ] I will use Java's Scanner to read the user's category choices.


**Setup and Run**

You must have:
- JDK 25
- Internet access

Run this code:
```
git clone https://github.com/kenneth-n-adiguna0/CS193-Project.git
cd CS193-Project
javac -cp ".:lib/gson.jar" Main.java
java -cp ".:lib/gson.jar" Main
```

**How It Works**

Planned flow:

![Planned event-finder flow](event-finder.drawio.png)

Implemented:
1. Start the program.
2. Send a request to the server to retrieve data from Purdue's event websites's API.
3. Read the server's response -> parse it using Gson -> print event fields

Unfinished:
- Selecting, saving, and reloading categories.
- Filtering events by those categories.
- Adding a Schedule feature.


**Demo**
https://youtube.com/playlist?list=PLSAm8L_AlURc&si=ma_Kj2t_JmjwF2H1
