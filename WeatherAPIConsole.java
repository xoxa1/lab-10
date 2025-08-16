import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class WeatherAPIConsole {

    private static final String API_KEY = "29ef6b293f3c7d262b872b652130b5ca";
    private static final String BASE_URL = "https://api.openweathermap.org/data/2.5/weather";

    public static void main(String[] args) {
        try {
            String city = "Toronto";
            String urlString = BASE_URL + "?q=" + city + "&appid=" + API_KEY + "&units=metric";

            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            int responseCode = conn.getResponseCode();
            if (responseCode == 200) {
                BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                String inputLine;
                StringBuilder content = new StringBuilder();

                while ((inputLine = in.readLine()) != null) {
                    content.append(inputLine);
                }

                in.close();
                conn.disconnect();

                System.out.println("Weather Data for " + city + ":");
                System.out.println(content.toString());
            } else {
                System.out.println("Error: HTTP response code " + responseCode);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
