### Test SSE Application 
Start the application

Open the browser and navigate to `http://localhost:8080/index.html` to see SSE in action

### Test WebSocket Application
Testing the Bidirectional FlowBoot your Spring Boot application.

Open http://localhost:8080/index.html in two separate browser windows side-by-side.

Type a message in Window 1 and hit Send.

The result: The message immediately hits the Java backend's handleTextMessage logic, which instantly reflects and broadcasts the message to Window 2.