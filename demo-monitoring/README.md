Microserviciul de monitorizare este responsabil pentru colectarea, procesarea datelor
de consum pentru device-uri. Aceste date sunt generate de un simulator - o aplicatie 
separata si sunt  transmise printr-un sistem de mesagerie RabbitMQ (CloudAMQP). Pastrez coada de mesaje in Cloud.

Ruta Swagger
http://localhost/monitoring-microservices/swagger-ui/index.html#/monitoring-controller/getDay

Endpoint important:
/monitoring/consumption/day?deviceId=21&date=2025-11-26 - Returnează consumul pe ore pentru un device într-o anumită zi.