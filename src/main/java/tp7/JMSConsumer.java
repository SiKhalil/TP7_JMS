package tp7;

import java.util.concurrent.CountDownLatch;
import javax.jms.Connection;
import javax.jms.ConnectionFactory;
import javax.jms.Message;
import javax.jms.MessageConsumer;
import javax.jms.MessageListener;
import javax.jms.Session;
import javax.jms.TextMessage;
import javax.jms.Topic;
import org.apache.activemq.ActiveMQConnectionFactory;

public class JMSConsumer {

    private static final String URL_BROKER = "tcp://localhost:61616";
    private static final String NOM_TOPIC = "TP7.TOPIC";

    public static void main(String[] args) {
        try {
            ConnectionFactory factory = new ActiveMQConnectionFactory(URL_BROKER);

            Connection connection = factory.createConnection();

            Session session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);

            Topic topic = session.createTopic(NOM_TOPIC);

            MessageConsumer consumer = session.createConsumer(topic);

            consumer.setMessageListener(new MessageListener() {
                @Override
                public void onMessage(Message message) {
                    try {
                        if (message instanceof TextMessage) {
                            System.out.println("Message reçu : " + ((TextMessage) message).getText());
                        } else {
                            System.out.println("Message reçu : " + message);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });

            connection.start();
            System.out.println("Consommateur en attente de messages sur le topic " + NOM_TOPIC + " ...");

            new CountDownLatch(1).await();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
