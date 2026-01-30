import java.io.BufferedReader;
import java.io.FileReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class CargarCSV {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/politica_db";
        String user = "root";
        String password = "31deoctubreA.";

        String archivoCSV = "C:\\Users\\crist\\Downloads\\politica.csv";

        String sql = "INSERT INTO campanias "
                + "(id, candidato, partido_politico, evento, fecha_evento, ubicacion, asistentes_estimados, campania_activa) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            BufferedReader br = new BufferedReader(new FileReader(archivoCSV));
            PreparedStatement ps = conn.prepareStatement(sql);

            String linea;

            // saltar la primera fila (encabezados del CSV)
            br.readLine();

            while ((linea = br.readLine()) != null) {

                String[] datos = linea.split(",");

                int id = Integer.parseInt(datos[0]);
                String candidato = datos[1];
                String partido = datos[2];
                String evento = datos[3];
                java.sql.Date fecha = java.sql.Date.valueOf(datos[4]);
                String ubicacion = datos[5];
                int asistentes = Integer.parseInt(datos[6]);
                boolean activa = datos[7].equalsIgnoreCase("True");

                ps.setInt(1, id);
                ps.setString(2, candidato);
                ps.setString(3, partido);
                ps.setString(4, evento);
                ps.setDate(5, fecha);
                ps.setString(6, ubicacion);
                ps.setInt(7, asistentes);
                ps.setBoolean(8, activa);

                ps.executeUpdate();
            }

            System.out.println("Datos insertados correctamente.");

            br.close();
            ps.close();
            conn.close();

        } catch (Exception e) {
            System.out.println("Error al cargar el CSV:");
            e.printStackTrace();
        }
    }
}
