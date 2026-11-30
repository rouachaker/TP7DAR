package org.example;

import org.apache.activemq.broker.BrokerService;

public class EmbededActiveMQ {

    public static void main(String[] args) throws Exception {

        BrokerService broker = new BrokerService();

        broker.setPersistent(false);
        broker.setUseJmx(false);

        broker.addConnector("tcp://0.0.0.0:61616");

        broker.start();
        broker.waitUntilStarted();

        System.out.println("Broker ActiveMQ demarre !");

        broker.waitUntilStopped();
    }
}