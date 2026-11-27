package tp7;

import org.apache.activemq.broker.BrokerService;

public class BrokerStarter {
    public static void main(String[] args) {
        try {
            BrokerService broker = EmbededActiveMQ.demarrer();
            broker.waitUntilStopped();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
