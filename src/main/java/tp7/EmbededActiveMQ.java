package tp7;

import org.apache.activemq.broker.BrokerService;

public class EmbededActiveMQ {

    public static final String URL_ECOUTE = "tcp://0.0.0.0:61616";

    public static BrokerService demarrer() throws Exception {
        BrokerService broker = new BrokerService();
        broker.setBrokerName("brokerTP7");
        broker.setPersistent(false);
        broker.setUseJmx(false);
        broker.addConnector(URL_ECOUTE);
        broker.start();
        System.out.println("Broker ActiveMQ démarré, écoute sur " + URL_ECOUTE);
        return broker;
    }
}
