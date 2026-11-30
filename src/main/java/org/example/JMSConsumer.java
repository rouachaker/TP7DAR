package org.example;

import org.apache.activemq.ActiveMQConnectionFactory;
import javax.jms.*;
import java.util.concurrent.CountDownLatch;

public class JMSConsumer {

    public static void main(String[] args) throws Exception {

        ConnectionFactory factory = new ActiveMQConnectionFactory("tcp://localhost:61616");

        Connection connection = factory.createConnection();

        Session session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);

        Topic topic = session.createTopic("MonTopic");

        MessageConsumer consumer = session.createConsumer(topic);

        consumer.setMessageListener(message -> {

            try {
                if (message instanceof TextMessage) {

                    TextMessage text = (TextMessage) message;

                    System.out.println("Message recu : " + text.getText());
                }

            } catch (JMSException e) {
                e.printStackTrace();
            }
        });

        connection.start();

        System.out.println("En attente de messages...");

        new CountDownLatch(1).await();
    }
}