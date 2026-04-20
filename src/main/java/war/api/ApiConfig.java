package war.api;

import org.glassfish.jersey.server.ResourceConfig;
import jakarta.ws.rs.ApplicationPath;

@ApplicationPath("/api")
public class ApiConfig extends ResourceConfig {
  public ApiConfig() {
    packages("war.api"); // les ressources sont scannées dans ce package
  }
}
