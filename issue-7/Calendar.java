import java.net.URI;
import java.net.http.*;
import java.time.*;
import org.jsoup.Jsoup;
import org.jsoup.nodes.*;

public class Calendar {
  public static void main(String[] a) throws Exception {
    HttpClient c = HttpClient.newBuilder().followRedirects(HttpClient.Redirect.NORMAL).build();
    LocalDate today = LocalDate.now(ZoneId.of("Asia/Seoul"));
    for (String url : new String[] {"https://github.com/" + a[0], "https://github.com/users/" + a[0] + "/contributions"}) {
      HttpResponse<String> r = c.send(HttpRequest.newBuilder(URI.create(url)).build(), HttpResponse.BodyHandlers.ofString());
      Document d = Jsoup.parse(r.body());
      System.out.println(url + " -> HTTP " + r.statusCode() + ", cells=" + d.select("td.ContributionCalendar-day").size());
      for (int i = 0; i < 4; i++) {
        LocalDate day = today.minusDays(i);
        Element cell = d.selectFirst("td.ContributionCalendar-day[data-date='" + day + "']");
        System.out.println("  " + day + " level=" + (cell == null ? "no cell (code returns 0)" : cell.attr("data-level")));
      }
    }
  }
}
