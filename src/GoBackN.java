public class GoBackN {
}
import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;

public class GoBackNProtocol {

    private static final int WINDOW_SIZE = 4;
    private static final int TOTAL_PACKETS = 10;
    private static final int PACKET_LOSS_RATE = 20; // in percent
    private static final int TIMEOUT_LIMIT = 5; // Simulates cycles before timeout

    private static int nextPacketToSend = 0;
    private static int lastAckReceived = -1;
    private static Queue<Integer> networkChannel = new LinkedList<>();
    private static Random rand = new Random();
    private static int timeoutCounter = 0;

    public static void main(String[] args) {
        System.out.println("Starting Go-Back-N simulation without using Thread.sleep().\n");
        while (lastAckReceived < TOTAL_PACKETS - 1) {
            sender();
            receiver();

            timeoutCounter++;
            if (timeoutCounter >= TIMEOUT_LIMIT) {
                if (nextPacketToSend > lastAckReceived + 1) {
                    System.out.println("Sender: Timeout! Packet " + (lastAckReceived + 1) + " not acknowledged. Retransmitting from here.");
                    nextPacketToSend = lastAckReceived + 1;
                    timeoutCounter = 0;
                }
            }
        }
        System.out.println("\nAll packets have been successfully transmitted.");
    }

    private static void sender() {
        if (nextPacketToSend < lastAckReceived + WINDOW_SIZE + 1 && nextPacketToSend < TOTAL_PACKETS) {
            System.out.println("Sender: Sending packet " + nextPacketToSend);
            networkChannel.add(nextPacketToSend);
            nextPacketToSend++;
            timeoutCounter = 0;
        }
    }

    private static void receiver() {
        int expectedPacket = lastAckReceived + 1;

        if (!networkChannel.isEmpty()) {
            int receivedPacket = networkChannel.peek();

            if (rand.nextInt(100) < PACKET_LOSS_RATE) {
                System.out.println("Receiver: Packet " + receivedPacket + " was lost!");
                networkChannel.poll();
                return;
            }

            if (receivedPacket == expectedPacket) {
                System.out.println("Receiver: Received and acknowledged packet " + receivedPacket);
                lastAckReceived = receivedPacket;
                networkChannel.poll();
                timeoutCounter = 0;
            } else {
                System.out.println("Receiver: Received out-of-order packet " + receivedPacket + ". Discarding.");
            }
        }
    }
}
