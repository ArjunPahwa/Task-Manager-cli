#Task manager cli

#Features
 
Menu implemented into python cli 
Create Task
Get all tasks
Get incompleted tasks
Delete task 
Update task

Project uses http services and Restful API to send and recieve json data



##Setup 

Copy the template config from application.properties.template into
your application.properties file

Open mysql workbench and create a database called taskdb

edit application.properties with your own database credentials

run the springboot API :
mvn spring-boot:run 

go to http://localhost:8080/tasks/test

 
run the python cli from cd python-cli:
python3 app.py



