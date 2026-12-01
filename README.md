# CS193-Project
**DESCRIPTION**

Purdue's events website felt a little too overwhelming for my taste, so I figured an alternative I'd like better is one where I can choose what I want to see.

My program is a terminal-based event finder.
1. The program retrieves events from Purdue's public API.
2. Users can select the only event categories they want to hear from. The user's preferences are saved.
3. It then filters that information to display a short list of events matching the user's selected categories.
4. It will show the key details and a link to each event.


**HOW IT WORKS**

TECH STACK
- [x] Java language
- [x] Request Purdue's event data (source: https://events.purdue.edu/api/2/events) using Java's built-in HttpClient.
- [x] Gson to read the returned JSON,
- [x] A .txt file and Java's file tools to save the user's selected categories.
- [x] Java's Scanner to read the user's category choices.

PROGRAM FLOW

![Planned event-finder flow](event-finder.drawio.png)

**SETUP AND USAGE**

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

------------------------
EXAMPLE - No preferences saved
```
Event finder starting

AVAILABLE TOPICS:
Entertainment
Arts and Culture
Education and Teaching
Student Life
Science and Technology

List topics to filter events by. Separate topics by a ",".
```

*entertainment, student life*

```
MATCHING EVENTS:
Men's Tennis -  Purdue at Big Ten Individuals Championships
Location: Ann Arbor, Mich.
Link: https://events.purdue.edu/event/mens-tennis-purdue-at-big-ten-individuals-championships

AAARCC Language & Conversation Practice 
Location not specified
Link: https://events.purdue.edu/event/aaarcc-language-conversation-practice

AAARCC Language & Conversation Practice 
Location not specified
Link: https://events.purdue.edu/event/aaarcc-language-conversation-practice

Soccer -  Purdue at Ohio St.
Location: Columbus, Ohio
Link: https://events.purdue.edu/event/soccer-purdue-at-ohio-st
```

EXAMPLE - Preferences already saved
// Delete saved_filters.txt to choose again
```
Event finder starting

------------------------

MATCHING EVENTS:
Men's Tennis -  Purdue at Big Ten Individuals Championships
Location: Ann Arbor, Mich.
Link: https://events.purdue.edu/event/mens-tennis-purdue-at-big-ten-individuals-championships

AAARCC Language & Conversation Practice 
Location not specified
Link: https://events.purdue.edu/event/aaarcc-language-conversation-practice

AAARCC Language & Conversation Practice 
Location not specified
Link: https://events.purdue.edu/event/aaarcc-language-conversation-practice

Soccer -  Purdue at Ohio St.
Location: Columbus, Ohio
Link: https://events.purdue.edu/event/soccer-purdue-at-ohio-st
```
------------------------




**ROADMAP**

MVP
- [x] User can select and save interests.
- [x] Retrieve events from Purdue’s public API.
- [x] When the program opens, display a short list matching those interests.
- [x] Show key details and a link to each event.

FUTURE PLANS
- [ ] Automatic refreshing/updating.
- [ ] Three user-assigned interest priority levels, with matching events ordered accordingly.
- [ ] Phone home-screen widget.
- [ ] Optional phone notifications for selected categories.


**DEMO**

https://youtube.com/playlist?list=PLSAm8L_AlURc&si=ma_Kj2t_JmjwF2H1
