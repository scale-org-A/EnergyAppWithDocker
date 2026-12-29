Simulatorul se ocupa cu generarea de date pentru un device, pe baza de id, generand date cat mai realiste
in functie de consumul maxim specificat pentru acel device.

Datele generate le introduce intr-o coada RabbitMQ, de unde un microserviciul de monitorizare le poate prelua pentru a le procesa.

Fiecare mesaj trimis catre coada are forma:
{
    "timestamp": "2025-12-03T09:00:00Z",
    "deviceId": "24",
    "value_kwh": 0.0097
}

Exemplu: 
    Device: centrala termica
Sent measurement: {"timestamp":"2025-12-03T09:00:00Z","deviceId":"24","value_kwh":0.0097}
Sent measurement: {"timestamp":"2025-12-03T09:10:00Z","deviceId":"24","value_kwh":0.021}
Sent measurement: {"timestamp":"2025-12-03T09:20:00Z","deviceId":"24","value_kwh":0.0125}
Sent measurement: {"timestamp":"2025-12-03T09:30:00Z","deviceId":"24","value_kwh":0.0058}
Sent measurement: {"timestamp":"2025-12-03T09:40:00Z","deviceId":"24","value_kwh":3.0E-4}
Sent measurement: {"timestamp":"2025-12-03T09:50:00Z","deviceId":"24","value_kwh":0.0029}
Sent measurement: {"timestamp":"2025-12-03T10:00:00Z","deviceId":"24","value_kwh":0.0246}
Totalul pentru ora 09:00 este 0.0522 kWh -> stocat in tabela monitoring/hourly_consumptions -< si afisat mai apoi pe grafic