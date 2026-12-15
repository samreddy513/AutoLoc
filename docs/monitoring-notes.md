# AutoLoc - Monitoring Documentation



## 1. Overview



AutoLoc uses Prometheus and Grafana to monitor the Spring Boot application.



The monitoring system collects application metrics and displays them in a Grafana dashboard.



## 2. Monitoring Architecture



The architecture contains three main components:



1\. **Spring Boot API:** Runs on port 8081 inside the application container and exposes metrics through `/actuator/prometheus`.

2\. **Prometheus:** Collects metrics from the API every 5 seconds.

3\. **Grafana:** Connects to Prometheus and displays the metrics in dashboards.



The API container is accessible through host port 8082. Prometheus runs on port 9090, and Grafana runs on port 3000.



## 3. Selected Metrics



The AutoLoc Grafana dashboard contains five panels:



- **API Status:** `up{job="autoloc-api"}` - checks whether Prometheus can scrape the API.

- **CPU Usage:** `process\_cpu\_usage` - monitors application CPU usage.

- **JVM Memory Usage:** `jvm\_memory\_used\_bytes / 1024 / 1024` - monitors JVM memory consumption in MB.

- **HTTP Requests:** `http\_server\_requests\_seconds\_count` - displays HTTP request counts.

- **Database Connections:** `hikaricp\_connections` - monitors database connection pool activity.



## 4. Prometheus Configuration



Prometheus uses the configuration file `monitoring/prometheus.yml`.



The scrape interval is 5 seconds.



The target is `host.docker.internal:8082`, which reaches the API container through its published host port.



The Prometheus Targets page confirmed that the `autoloc-api` target was UP.



## 5. Grafana Dashboard



Grafana is accessible at:



`http://localhost:3000`



The Prometheus data source uses:



`http://prometheus:9090`



The dashboard is named **AutoLoc Monitoring Dashboard** and contains five monitoring panels.



## 6. Issue Resolved



During monitoring setup, Prometheus needed to reach the API running in Docker.



Using `localhost` from inside the Prometheus container would refer to the Prometheus container itself, not the API container.



This was resolved by configuring the target as `host.docker.internal:8082`, allowing Prometheus to reach the API through the host-published port.



After the configuration change, the Prometheus target status became UP.



## 7. Conclusion



Prometheus and Grafana were successfully integrated into AutoLoc. The application metrics can be collected and visualized through the monitoring dashboard.



