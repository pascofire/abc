public class CRC {
    public class SimpleCRC {

        public static String computeCRC(String data, String generator) {
            int genLength = generator.length();
            String paddedData = data + "0".repeat(genLength - 1);
            char[] dataBits = paddedData.toCharArray();
            char[] genBits = generator.toCharArray();

            for (int i = 0; i < data.length(); i++) {
                if (dataBits[i] == '1') {
                    for (int j = 0; j < genLength; j++) {
                        dataBits[i + j] = (dataBits[i + j] == genBits[j]) ? '0' : '1';
                    }
                }
            }
            return new String(dataBits).substring(data.length());
        }

        public static boolean checkCRC(String receivedData, String generator) {
            String remainder = computeCRC(receivedData, generator);
            return remainder.chars().allMatch(c -> c == '0');
        }

        public static void main(String[] args) {
            String data = "1101011011";
            String generator = "10011";

            String crc = computeCRC(data, generator);
            System.out.println("Original Data: " + data);
            System.out.println("Generator: " + generator);
            System.out.println("Calculated CRC (Remainder): " + crc);

            String transmittedData = data + crc;
            System.out.println("Transmitted Data: " + transmittedData);

            boolean isCorrect = checkCRC(transmittedData, generator);
            System.out.println("\nIs data correct? " + isCorrect);

            System.out.println("\n--- Simulating a transmission error ---");
            String corruptedData = "1101011010" + crc;
            System.out.println("Corrupted Data: " + corruptedData);

            boolean isCorrectAfterError = checkCRC(corruptedData, generator);
            System.out.println("Is data correct after corruption? " + isCorrectAfterError);
        }
    }
}
