package justtest;

import java.io.*;
import java.net.*;

public class checker {

    public String check(String userId , String DOB) {
        try {
            String loginUrl = "http://bbabca.collegeautomationbrc.org.in/student/";

            // ---------------- STEP 1: GET ----------------
            URL getUrl = new URL(loginUrl);
            HttpURLConnection getConn = (HttpURLConnection) getUrl.openConnection();
            getConn.setRequestMethod("GET");
            getConn.connect();

            // Get session cookie
            String cookie = getConn.getHeaderField("Set-Cookie");
            String sessionId = null;

            if (cookie != null && cookie.contains("ASP.NET_SessionId")) {
                sessionId = cookie.split(";", 2)[0];
            }

            // Read HTML
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(getConn.getInputStream()));
            StringBuilder html = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                html.append(line);
            }
            reader.close();

            String page = html.toString();

            // Extract hidden fields
            String viewState = page.split("id=\"__VIEWSTATE\" value=\"")[1].split("\"")[0];
            String eventValidation = page.split("id=\"__EVENTVALIDATION\" value=\"")[1].split("\"")[0];
            String viewStateGenerator = page.split("id=\"__VIEWSTATEGENERATOR\" value=\"")[1].split("\"")[0];





            // ---------------- STEP 2: POST ----------------
            URL postUrl = new URL(loginUrl);
            HttpURLConnection conn = (HttpURLConnection) postUrl.openConnection();

            conn.setRequestMethod("POST");
            conn.setDoOutput(true);
            conn.setInstanceFollowRedirects(false);

            conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            conn.setRequestProperty("Cookie", sessionId); // ✅ IMPORTANT

            String params =
                    "__VIEWSTATE=" + URLEncoder.encode(viewState, "UTF-8") +
                            "&__VIEWSTATEGENERATOR=" + URLEncoder.encode(viewStateGenerator, "UTF-8") +
                            "&__EVENTVALIDATION=" + URLEncoder.encode(eventValidation, "UTF-8") +
                            "&txt_user=" + URLEncoder.encode(userId, "UTF-8") +
                            "&txt_pass=" + URLEncoder.encode(DOB, "UTF-8") +
                            "&btn_login=Login";

            OutputStream os = conn.getOutputStream();
            os.write(params.getBytes());
            os.flush();
            os.close();

            int responseCode = conn.getResponseCode();

            // ---------------- RESULT ----------------
            if (responseCode == 302) {
                System.out.println("\n\n\n Login Successful");
                System.out.println("Final Session ID: " + sessionId);
                System.out.println("id ->"+userId);
                System.out.println("dob ->"+DOB);


                
                return sessionId;
            } 
            else {
                System.out.println(DOB+" not work");
                return null;
            }


        } catch (Exception e) {
            e.printStackTrace();
        }


        return null;
    }
}