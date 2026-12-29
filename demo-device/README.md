
Microserviciul de Device

- in acest microserviciu am gestionat toate functionalitatile legate de device-uri
- am o baza de date MySQL diferita de celelalte microservicii numita devices db, unde tin detaliile legate de device-urile adaugate de admin si asociate userilor
- am adaugat initial si partea de securitate, filtrare si validare de JWT pentru ca nu mergea partea de traefik
- am adaugat ulterior si partea de plugin traefik pentru validarea tokenului in urmatoarele fisiere: dynamic/path.yml, docker-compose si traefik.yml
- endpointurile din acest microserviciu sunt facute pentru a putea face operatiile CRUD pe device-uri, acest lucru putand fi facut doar de catre admin
- porturile sunt ascunse pentru a nu putea fi accesate din experior iar toate requesturile sunt facute prin traefik, normal ruleaza pe portul 8081

Endpointurile importante:
1. C - 'http://localhost/device-microservices/api/devices' - este o metoda de tip POST pentru crearea unui nou device
2. R - 'http://localhost/device-microservices/api/devices' - este o metoda de tip GET pentru afisarea tuturor device-urilor
3. U - 'http://localhost/device-microservices/api/devices/{id}' -o metoda PUT -> se face un save pentru partea de update a unui device
4. D - 'http://localhost/device-microservices/api/devices/{id}' - se face o metoda DELETE pentru stergerea unui device din baza de date

Alte endointuri:
- 'http://localhost/device-microservices/api/devices/{id}' - metoda GET pentru afisarea unui device dupa id
- 'http://localhost/device-microservices/api/devices/user/{id}' - metoda GET pentru afisarea device-urilor asociate unui user
- 'http://localhost/device-microservices/api/devices/assign/{deviceId}/user/{id}' - metoda POST pentru a asocia un device unui user
- 'http://localhost/device-microservices/api/devices/unassign/{deviceId}/user/{id}' - metoda POST pentru a dezasocia un device unui user
- 'http://localhost/device-microservices/api/devices/my' - metoda GET pentru cautarea device-urilor userului logat
- 'http://localhost/device-microservices/api/devices/user/{id}' - metoda GET pentru a returna device-urile unui user dupa id-ul acestuia