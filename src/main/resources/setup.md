Rabbit MQ installation steps -
- docker pull rabbitmq:4.1.1-management
- docker run --rm -it -p 15672:15672 -p 5672:5672 rabbitmq:4.1.1-management
- here 15672 is port to access management console and 5672 is for connecting through spring boot application.
- Next we can access the ui at above port. Username and password is guest

http://localhost:15672/