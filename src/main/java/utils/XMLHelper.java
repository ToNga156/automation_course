// package utils;

// import models.*;

// import org.w3c.dom.*;
// import javax.xml.parsers.*;
// import java.io.File;
// import java.io.IOException;
// import java.time.LocalDateTime;
// import java.util.ArrayList;
// import java.util.List;
// import org.xml.sax.SAXException;

// public class XMLHelper {

//     private String filePath;

//     public XMLHelper(String filePath) {
//         this.filePath = filePath;
//     }

//     private String getText(Element parent, String tagName) {
//         NodeList list = parent.getElementsByTagName(tagName);
//         if (list.getLength() > 0 && list.item(0) != null) {
//             String value = list.item(0).getTextContent();
//             return value != null ? value.trim() : "";
//         }
//         return "";
//     }

//     private LocalDateTime parseDate(String value) {
//         if (value == null || value.isEmpty()) {
//             return null;
//         }
//         return LocalDateTime.parse(value);
//     }

//     public List<OrderModel> readXML() throws SAXException, IOException, ParserConfigurationException {

//         List<OrderModel> orders = new ArrayList<>();

//         DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
//         factory.setNamespaceAware(false);

//         Document doc = factory.newDocumentBuilder().parse(new File(this.filePath));
//         doc.getDocumentElement().normalize();

//         NodeList nodeList = doc.getElementsByTagName("order");

//         for (int i = 0; i < nodeList.getLength(); i++) {

//             Element eleOrder = (Element) nodeList.item(i);

//             OrderModel order = new OrderModel();
//             order.setId(eleOrder.getAttribute("id"));
//             order.setCustomerId(eleOrder.getAttribute("customerId"));
//             order.setStatus(eleOrder.getAttribute("status"));
//             order.setPriority(eleOrder.getAttribute("priority"));

//             Element eleOrderInfo = (Element) eleOrder
//                     .getElementsByTagName("orderInfo")
//                     .item(0);

//             if (eleOrderInfo != null) {
//                 OrderInfoModel orderInfo = new OrderInfoModel();

//                 orderInfo.setOrderDate(parseDate(getText(eleOrderInfo, "orderDate")));
//                 orderInfo.setShipDate(parseDate(getText(eleOrderInfo, "shipDate")));
//                 orderInfo.setDeliveryDate(parseDate(getText(eleOrderInfo, "deliveryDate")));
//                 orderInfo.setPaymentMethod(getText(eleOrderInfo, "paymentMethod"));
//                 orderInfo.setPaymentStatus(getText(eleOrderInfo, "paymentStatus"));

//                 order.setOrderInfo(orderInfo);
//             }

//             Element eleCustomer = (Element) eleOrder
//                     .getElementsByTagName("customer")
//                     .item(0);

//             if (eleCustomer != null) {
//                 CustomerModel customer = new CustomerModel(
//                         getText(eleCustomer, "name"),
//                         getText(eleCustomer, "email"),
//                         getText(eleCustomer, "phone")
//                 );
//                 order.setCustomer(customer);
//             }

//             Element shipAddr = (Element) eleOrder
//                     .getElementsByTagName("shippingAddress")
//                     .item(0);

//             if (shipAddr != null) {
//                 AddressModel address = new AddressModel(
//                         getText(shipAddr, "street"),
//                         getText(shipAddr, "city"),
//                         getText(shipAddr, "state"),
//                         getText(shipAddr, "zipCode"),
//                         getText(shipAddr, "country")
//                 );
//                 order.setShippingAddress(address);
//             }

//             Element billAddr = (Element) eleOrder
//                     .getElementsByTagName("billingAddress")
//                     .item(0);

//             if (billAddr != null) {
//                 AddressModel address = new AddressModel(
//                         getText(billAddr, "street"),
//                         getText(billAddr, "city"),
//                         getText(billAddr, "state"),
//                         getText(billAddr, "zipCode"),
//                         getText(billAddr, "country")
//                 );
//                 order.setBillingAddress(address);
//             }

//             List<ItemModel> items = new ArrayList<>();
//             NodeList itemList = eleOrder.getElementsByTagName("item");

//             for (int j = 0; j < itemList.getLength(); j++) {

//                 Element itemEle = (Element) itemList.item(j);

//                 ItemModel item = new ItemModel(
//                         itemEle.getAttribute("id"),
//                         itemEle.getAttribute("sku"), 
//                         getText(itemEle, "name"),
//                         getText(itemEle, "category"),
//                         Integer.parseInt(getText(itemEle, "quantity")),
//                         Double.parseDouble(getText(itemEle, "unitPrice")),
//                         Double.parseDouble(getText(itemEle, "discount")),
//                         Double.parseDouble(getText(itemEle, "tax")),
//                         Double.parseDouble(getText(itemEle, "totalPrice"))
//                 );

//                 items.add(item);
//             }

//             order.setItems(items);

//             Element eleTotal = (Element) eleOrder
//                     .getElementsByTagName("totals")
//                     .item(0);

//             if (eleTotal != null) {
//                 TotalModel total = new TotalModel(
//                         Double.parseDouble(getText(eleTotal, "subtotal")),
//                         Double.parseDouble(getText(eleTotal, "discountAmount")),
//                         Double.parseDouble(getText(eleTotal, "taxAmount")),
//                         Double.parseDouble(getText(eleTotal, "shippingCost")),
//                         Double.parseDouble(getText(eleTotal, "grandTotal"))
//                 );
//                 order.setTotal(total);
//             }

//             Element eleShipping = (Element) eleOrder
//                     .getElementsByTagName("shipping")
//                     .item(0);

//             if (eleShipping != null) {
//                 ShippingModel shipping = new ShippingModel(
//                         getText(eleShipping, "carrier"),
//                         getText(eleShipping, "trackingNumber"),
//                         getText(eleShipping, "method")
//                 );
//                 order.setShipping(shipping);
//             }

//             orders.add(order);
//         }

//         return orders;
//     }

//     // public static void main(String[] args) {
//     //     try {
//     //         String filePath = "D:\\Study\\automation_course\\Maven_Project\\src\\main\\resources\\xml\\orders.xml";

//     //         XMLHelper helper = new XMLHelper(filePath);

//     //         List<OrderModel> orders = helper.readXML();
//     //         System.out.println("Billing Address: " + orders.get(4).getBillingAddress().getStreet());
//     //         // int count = 1;

//     //         // for (OrderModel order : orders) {
//     //             // System.out.println("ORDER " + count);

//     //             // System.out.println("ID: " + order.getId());
//     //             // System.out.println("CustomerId: " + order.getCustomerId());
//     //             // System.out.println("Status: " + order.getStatus());
//     //             // System.out.println("Priority: " + order.getPriority());

//     //             // if (order.getOrderInfo() != null) {
//     //             //     System.out.println("Order Date: " + order.getOrderInfo().getOrderDate());
//     //             //     System.out.println("Ship Date: " + order.getOrderInfo().getShipDate());
//     //             //     System.out.println("Delivery Date: " + order.getOrderInfo().getDeliveryDate());
//     //             // }

//     //             // if (order.getCustomer() != null) {
//     //             //     System.out.println("Customer Name: " + order.getCustomer().getName());
//     //             //     System.out.println("Email: " + order.getCustomer().getEmail());
//     //             // }

//     //             // if (order.getItems() != null) {
//     //             //     System.out.println("--- Items ---");
//     //             //     for (ItemModel item : order.getItems()) {
//     //             //         System.out.println(item.getName() + " - " + item.getTotalPrice());
//     //             //     }
//     //             // }

//     //             // System.out.println("________________________\n");

//     //             // count++;
//     //         // }
//     //         //System.out.println("Total Orders: " + orders.size());

//     //     } catch (Exception e) {
//     //         e.printStackTrace();
//     //     }
//     // }
// }