package tp7;

import javax.jms.Connection;
import javax.jms.ConnectionFactory;
import javax.jms.DeliveryMode;
import javax.jms.MessageProducer;
import javax.jms.Session;
import javax.jms.TextMessage;
import javax.jms.Topic;
import org.apache.activemq.ActiveMQConnectionFactory;

public class JMSProducer {

    private static final String URL_BROKER = "tcp://localhost:61616";
    private static final String NOM_TOPIC = "TP7.TOPIC";
    private static final String EXPEDITEUR = "Fattoum Mohamed Khalil";

    public static void main(String[] args) {
        try {
            ConnectionFactory factory = new ActiveMQConnectionFactory(URL_BROKER);

            Connection connection = factory.createConnection();
            connection.start();

            Session session = connection.createSession(true, Session.AUTO_ACKNOWLEDGE);

            Topic topic = session.createTopic(NOM_TOPIC);

            MessageProducer producer = session.createProducer(topic);
            producer.setDeliveryMode(DeliveryMode.NON_PERSISTENT);

            TextMessage message = session.createTextMessage("Hello World! From: " + EXPEDITEUR);
            producer.send(message);
            session.commit();
            System.out.println("Message envoyé : " + message.getText());

            session.close();
            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
