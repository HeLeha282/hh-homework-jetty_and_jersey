package by.Alexeiop;


import org.eclipse.jetty.ee11.servlet.ServletContextHandler;
import org.eclipse.jetty.ee11.servlet.ServletHolder;
import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.server.handler.ResourceHandler;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.servlet.ServletContainer;

public class Main {
  public static void main(String[] args) throws Exception {
    Server server = new Server(8080);

    ServletContextHandler context = new ServletContextHandler();

    ResourceConfig rc = new ResourceConfig();
    rc.register(ReservationResource.class);

    rc.register(LoggingFilter.class);

    ServletContainer sc = new ServletContainer(rc);
    ServletHolder sh = new ServletHolder(sc);

    context.addServlet(sh, "/*");

    server.setHandler(context);

    try {
      server.start();
      server.join();
    } finally {
      server.destroy();
    }
  }
}