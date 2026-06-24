// package providers;

// import data.DataLoader;
// import org.testng.annotations.DataProvider;

// import java.util.List;
// import java.util.Map;

// public class PurchaseDataProvider {

//     @SuppressWarnings("unchecked")
//     @DataProvider(name = "purchaseData")
//     public static Object[][] purchaseData() {

//         List<Map<String, Object>> list = (List<Map<String, Object>>) DataLoader.get("purchase.json", "purchasePolicy");

//         Object[][] data = new Object[list.size()][1];

//         for (int i = 0; i < list.size(); i++) {
//             data[i][0] = list.get(i);
//         }

//         return data;
//     }
// }