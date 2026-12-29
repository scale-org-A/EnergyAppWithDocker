
Microserviciul de USER

-in acest microserviciu am gestionat toate functionalitatile legate de useri
-am o baza de date MySQL diferita de primul microserviciu numita users db, unde tin detaliile legate de conturile userilor care se inregistreaza sau se logheaza
-am adaugat initial si partea de securitate, filtrare si validare de JWT pentru ca nu mergea partea de traefik
-am adaugat ulterior si partea de plugin traefik pentru validarea tokenului in urmatoarele fisiere: dynamic/path.yml, docker-compose si traefik.yml
-endpointurile din acest microserviciu sunt facute pentru a putea face operatiile CRUD pe useri, acest lucru putand fi facut doar de catre admin
-porturile sunt ascunse pentru a nu putea fi accesate din experior iar toate requesturile sunt facute prin traefik, normal ruleza pe portul 8082
-pe baza de rol, in partea de frontend mi se afiseaza doua pagini diferite, pagina de admin unde pot vedea toti userii si toate device-urile, si partea de user normal unde se afiseaza doar device-urile asociate userului logat
Endpointuri importante:

1. C - 'http://localhost/user-microservices/api/users' - este o metoda de tip POST pentru crearea unui nou user
2. R - 'http://localhost/user-microservices/api/users' - este o metoda de tip GET pentru afisarea tuturor userilor
3. U - 'http://localhost/user-microservices/api/users/{id}' -o metoda PUT -> se face un save pentru partea de update a unui user
4. D - 'http://localhost/user-microservices/api/users/{id}' - se face o metoda DELETE pentru stergerea unui user din baza de date

In folderul swagger am adaugat documentatia pentru acest microserviciu, unde se pot vedea toate endpointurile si se pot testa fiecare in parte.
