// package utils;

// import models.Address;
// import org.apache.commons.csv.CSVFormat;
// import org.apache.commons.csv.CSVParser;
// import org.apache.commons.csv.CSVPrinter;
// import org.apache.commons.csv.CSVRecord;

// import java.io.BufferedWriter;
// import java.io.FileWriter;
// import java.io.IOException;
// import java.io.Reader;
// import java.util.ArrayList;
// import java.util.List;

// public class CSVHelper {

//     public static List<Address> readAddresses(String filePath) {

//         List<Address> addresses = new ArrayList<>();

//         try {
//             Reader reader = Helper.getFileReader(filePath);

//             CSVFormat format = CSVFormat.DEFAULT.builder()
//                     .setHeader(Constant.CSV_HEADERS)
//                     .setSkipHeaderRecord(true)
//                     .setTrim(true)
//                     .build();

//             CSVParser csvParser = new CSVParser(reader, format);

//             for (CSVRecord record : csvParser) {

//                 Address address = new Address(
//                         record.get("idNumber"),
//                         record.get("firstName"),
//                         record.get("lastName"),
//                         record.get("streetAddress"),
//                         record.get("city"),
//                         record.get("state"),
//                         record.get("zipCode"),
//                         record.get("country")
//                 );

//                 addresses.add(address);
//             }

//             csvParser.close();

//         } catch (Exception e) {
//             e.printStackTrace();
//         }

//         return addresses;
//     }

//     public static void writeCSV(String filePath, List<Address> addresses) {
//         try (
//             BufferedWriter writer = new BufferedWriter(new FileWriter(filePath));
//             CSVPrinter csvPrinter = new CSVPrinter(writer,
//                     CSVFormat.DEFAULT.builder()
//                             .setHeader(Constant.CSV_HEADERS)
//                             .build())
//         ) {

//             for (Address a : addresses) {
//                 csvPrinter.printRecord(
//                         a.getIdNumber(),
//                         a.getFirstName(),
//                         a.getLastName(),
//                         a.getStreetAddress(),
//                         a.getCity(),
//                         a.getState(),
//                         a.getZipCode(),
//                         a.getCountry()
//                 );
//             }

//             csvPrinter.flush();
//             csvPrinter.close();

//         } catch (IOException e) {
//             e.printStackTrace();
//         }
//     }

//     public static void appendCSV(String filePath, Address address) {

//         try (
//             BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, true));
//             CSVPrinter csvPrinter = new CSVPrinter(writer, CSVFormat.DEFAULT)
//         ) {

//             csvPrinter.printRecord(
//                     address.getIdNumber(),
//                     address.getFirstName(),
//                     address.getLastName(),
//                     address.getStreetAddress(),
//                     address.getCity(),
//                     address.getState(),
//                     address.getZipCode(),
//                     address.getCountry()
//             );

//             csvPrinter.flush();
//             csvPrinter.close();

//         } catch (IOException e) {
//             e.printStackTrace();
//         }
//     }

//     public static void main(String[] args) {

//         String path = Constant.CSV_WRITE_PATH;

//         List<Address> sampleData = new ArrayList<>();

//         sampleData.add(new Address("1","John", "Doe", "123 Main St", "Anytown", "CA", "12345", "USA"));
//         sampleData.add(new Address("2","Jane", "Smith", "456 Elm St", "Othertown", "NY", "67890", "USA"));
//         sampleData.add(new Address("3","Alice", "Johnson", "789 Oak St", "Sometown", "TX", "54321", "USA"));
//         sampleData.add(new Address("4","Bob", "Brown", "321 Pine St", "Anycity", "FL", "98765", "USA"));

//         writeCSV(path, sampleData);

//         appendCSV(path,
//             new Address("5", "Charlie", "Davis", "654 Cedar St", "Othercity", "WA", "11223", "USA")
//         );

//         System.out.println("\nFINAL DATA:");

//         List<Address> finalList = readAddresses("xml/addresses.csv"); 

//         for (Address address : finalList) {
//             System.out.println(address);
//         }
//     }
// }