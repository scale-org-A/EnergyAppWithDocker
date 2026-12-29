package ro.tuc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;

public class Simulator {

    private static final ObjectMapper om = new ObjectMapper();
    private static final Random random = new Random();

    public static void main(String[] args) throws Exception {

        Properties props = new Properties();
        props.load(Simulator.class.getClassLoader().getResourceAsStream("application.properties"));

        String amqpUrl = props.getProperty("simulator.amqp-url");
        String exchange = props.getProperty("simulator.exchange", "data_exchange");
        String routingKey = props.getProperty("simulator.routing-key", "measurement.new");
        long intervalMs = Long.parseLong(props.getProperty("simulator.interval-ms", "600000"));

        Map<Long, Double> devices = Arrays.stream(
                        props.getProperty("simulator.devices").split(",")
                ).map(s -> s.split(":"))
                .collect(Collectors.toMap( arr -> Long.parseLong(arr[0]), arr -> Double.parseDouble(arr[1])
                ));

        ConnectionFactory factory = new ConnectionFactory();
        factory.setUri(amqpUrl);

        try (Connection connection = factory.newConnection();
             Channel channel = connection.createChannel()) {

            System.out.println("Simulator started...");
            System.out.println("Using exchange: " + exchange);
            System.out.println("Devices: " + devices);

            //Random random = new Random();
            Instant simulatedTime = Instant.now().minus(10, ChronoUnit.HOURS);

            while (true) {
                for (Map.Entry<Long, Double> entry : devices.entrySet()) {
                    Long deviceId = entry.getKey();
                    Double max = entry.getValue();

//                    double value = (0.1 + 0.4 * random.nextDouble()) * max;
//                    value = Math.round(value * 100.0) / 100.0;
//
//                    long rounded = (simulatedTime.getEpochSecond() / 600) * 600;
//                    Instant roundedTs = Instant.ofEpochSecond(rounded);

                    LocalDateTime localTs = LocalDateTime.ofInstant(simulatedTime, ZoneOffset.UTC);
                    int hour = localTs.getHour();

                    double todFactor = getTimeOfDayFactor(hour);

                    double generatedW = generateDeviceConsumption(deviceId, max, todFactor);

                    double kwh = generatedW / 6000.0;
                    kwh = Math.round(kwh * 10000.0) / 10000.0;

                    long rounded = (simulatedTime.getEpochSecond() / 600) * 600;
                    Instant roundedTs = Instant.ofEpochSecond(rounded);

                    Map<String, Object> event = Map.of(
                            "deviceId", deviceId.toString(),
                            "timestamp", roundedTs.toString(),
                            "value_kwh", kwh //value
                    );

                    String json = om.writeValueAsString(event);
                    channel.basicPublish(exchange, routingKey, null, json.getBytes());

                    System.out.println("Sent measurement: " + json);

                    simulatedTime = simulatedTime.plusSeconds(600);
                }
                Thread.sleep(intervalMs);
            }
        }
    }

    private static double getTimeOfDayFactor(int hour) {
        if (hour >= 0 && hour < 6)
            return rand(0.1, 0.3);
        if (hour >= 18 && hour <= 23)
            return rand(0.5, 1.0);
        return rand(0.2, 0.6);
    }

    private static double generateDeviceConsumption(long deviceId, double maxW, double todFactor) {
        if (maxW <= 20) {
            return simulateSmallDevice(maxW, todFactor);
        }
        if (maxW <= 300) {
            return simulateFridgeLike(maxW, todFactor);
        }
        if (maxW >= 2000) {
            return simulateBigAppliance(maxW, todFactor);
        }
        return simulateGeneric(maxW, todFactor);
    }

    //led, alexa -> 70% sanse sa fie pornit, daca nu atunci consumul e 0
    private static double simulateSmallDevice(double maxW, double todFactor) {
        boolean on = random.nextDouble() < 0.7;
        if (!on) return 0;
        double base = rand(0.3, 1.0);
        return maxW * base * todFactor;
    }
    //cuptor, masina de spalat -> 10% sanse sa fie pornit, daca nu atunci consumul e foarte mic
    private static double simulateBigAppliance(double maxW, double todFactor) {
        boolean running = random.nextDouble() < 0.1;
        if (!running) return rand(0.0, 0.04) * maxW;

        double load = rand(0.45, 1.0);
        return maxW * load * todFactor;
    }

    //frigider -> 35% sanse sa fie pornit compresorul, daca nu 0
    private static double simulateFridgeLike(double maxW, double todFactor) {
        boolean compressorOn = random.nextDouble() < 0.35;
        if (!compressorOn) return 0;
        double power = rand(0.35, 1.0);
        return maxW * power * todFactor;
    }

    private static double simulateGeneric(double maxW, double todFactor) {
        double load = rand(0.15, 1.0);
        return maxW * load * todFactor;
    }

    private static double rand(double min, double max) {
        return min + (max - min) * random.nextDouble();
    }
}
