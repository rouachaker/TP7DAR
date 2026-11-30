package org.example;

import org.apache.activemq.ActiveMQConnectionFactory;
import javax.jms.*;

public class JMSProducer {

    public static void main(String[] args) throws Exception {

        ConnectionFactory factory =
                new ActiveMQConnectionFactory("tcp://localhost:61616");

        Connection connection = factory.createConnection();
        connection.start();

        Session session = connection.createSession(true, Session.AUTO_ACKNOWLEDGE);

        Topic topic = session.createTopic("MonTopic");

        MessageProducer producer = session.createProducer(topic);

        producer.setDeliveryMode(DeliveryMode.NON_PERSISTENT);

        TextMessage message = session.createTextMessage("Hello World! From: Roua");

        producer.send(message);

        session.commit();

        System.out.println("Message envoye : " + message.getText());

        session.close();
        connection.close();
    }
}