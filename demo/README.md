
Microserviciul de AUTENTIFICARE

- este folosit pentru a gestiona autentificarea utilizatorilor într-o aplicație bazată pe microservicii.
- cele mai importante functionalitati de aici sunt partea de login si register
- am folosit autentificare pe baza de JWT Token, am folosit pachetul jsonwebtoken pentru a genera si verifica token-urile
- am folosit bcrypt pentru a cripta parolele utilizatorilor inainte de a le salva in baza de date
- am folosit ca si baza de date MySQL
- la partea de register, pe langa faptul ca apelez salvarea in baza de date corelata cu microserviciul de autentificare - credentials db,fac apel si la microserviciul urmatoru de user cu ajutorul webClient ca sa stochez detaliile referitoare la user in momentul in care se creaza un cont nou
- am si partea de traefik aici, iar cand apelez al doilea microserviciu il apelez intern nu prin traefik -> .baseUrl("http://spring-demo-user:8082/api/users"), normal acest microserviciu ruleaza pe portul 8080
- am partea de JWTService unde gestionez tot flow-ul JWT-ului si pastrez cheia secreta
- iar in partea de configurari: am JWTFilter care intercepteaza toate request-urile si verifica daca exista un token valid in header-ul Authorization, iar in SecurityConfig practic configurez toate regulile de securitate pentru aplicatie

Endpointuri importante:

In Postman si in Frontend, pentru a testa functionalitatile de autentificare, folosesc urmatoarele endpoint-uri:    
    
http://localhost/auth-microservices/api/auth/register  -> pentru autentificare

@PostMapping("/register")
    public String register(@RequestBody RegisterRequestDTO request) {
    return credentialsService.register(request);
}

http://localhost/auth-microservices/api/auth/login -> pentru inregistrare
@PostMapping("/login")
    public String login(@RequestBody LoginRequestDTO request) throws InvalidCredentialException {
    return credentialsService.login(request);
}

In folderul swagger am adaugat documentatia pentru acest microserviciu, unde se pot vedea toate endpointurile si se pot testa fiecare in parte.


